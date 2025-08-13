package com.Test.Ada.service;

import com.Test.Ada.dto.GeneradorPalabrasResponseDto;
import lombok.extern.slf4j.Slf4j;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Service;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.*;
import java.util.stream.Collectors;

@Service
@Slf4j
public class GeneradorPalabrasService {

    private static final char[] CADENA = {
        'w','e','r','f','b','h','j','i','u','y','t','r','e','d','f','g','y','u','i','o','l','k','m','n','b','v','f','r','e','w',
        's','x','f','g','y','u','i','k','m','n','b','v','f','r','e','w','w','r','t','y','u','i','o','k','m','n','b','v','w','s',
        'x','c','f','g','y','u','i','o','l','k','n','b','v','f','d','e','w','a','z','x','c','g','h','u','i','o','p','u','y','t',
        'r','e','w','q','s','d','f','g','k','j','v','c','x'
    };

    private static final Set<Character> VOCALES = Set.of('a', 'e', 'i', 'o', 'u');

    private final Random random = new Random();
    private final Map<Character, Integer> inventarioLetras;
    private final List<String> diccionario;

    public GeneradorPalabrasService() {
        this.inventarioLetras = construirInventario(CADENA);
        this.diccionario = cargarDiccionario();
        log.info("Diccionario cargado: {} palabras", diccionario.size());
    }

    public GeneradorPalabrasResponseDto generarPalabrasDesdeCaracteres(Integer numeroPalabras) {
        try {
            int n = (numeroPalabras == null || numeroPalabras < 1) ? 5 : Math.min(numeroPalabras, 200);

            Map<Character, Integer> inventarioDisponible = new HashMap<>(inventarioLetras);

            List<String> candidatasIniciales = diccionario.stream()
                .filter(palabra -> sePuedeFormarConInventario(palabra))
                .collect(Collectors.toList());

            if (candidatasIniciales.isEmpty()) {
                return GeneradorPalabrasResponseDto.builder()
                    .exitoso(false)
                    .mensaje("No se pudieron formar palabras con los caracteres disponibles. Agrega un diccionario más grande.")
                    .build();
            }

            Collections.shuffle(candidatasIniciales, random);

            List<String> palabrasSeleccionadas = new ArrayList<>();
            List<String> candidatasRestantes = new ArrayList<>(candidatasIniciales);

            while (palabrasSeleccionadas.size() < n && !candidatasRestantes.isEmpty()) {
                String palabraSeleccionada = null;
                int indiceEncontrado = -1;

                for (int i = 0; i < candidatasRestantes.size(); i++) {
                    String candidata = candidatasRestantes.get(i);
                    if (sePuedeFormarConInventarioDisponible(candidata, inventarioDisponible)) {
                        palabraSeleccionada = candidata;
                        indiceEncontrado = i;
                        break;
                    }
                }

                if (palabraSeleccionada == null) {
                    break;
                }

                palabrasSeleccionadas.add(palabraSeleccionada);
                consumirLetrasDelInventario(palabraSeleccionada, inventarioDisponible);
                candidatasRestantes.remove(indiceEncontrado);

                Collections.shuffle(candidatasRestantes, random);
            }

            if (palabrasSeleccionadas.isEmpty()) {
                return GeneradorPalabrasResponseDto.builder()
                    .exitoso(false)
                    .mensaje("No se pudieron formar palabras con los caracteres disponibles.")
                    .build();
            }

            String estadisticas = String.format("Palabras generadas: %d | Longitud promedio: %.1f | Letras consumidas del inventario",
                palabrasSeleccionadas.size(),
                palabrasSeleccionadas.stream().mapToInt(String::length).average().orElse(0));

            return GeneradorPalabrasResponseDto.builder()
                .palabras(palabrasSeleccionadas)
                .algoritmoUtilizado("ALEATORIO_SCRABBLE")
                .totalPalabrasGeneradas(palabrasSeleccionadas.size())
                .estadisticas(estadisticas)
                .exitoso(true)
                .mensaje("Palabras generadas aleatoriamente con inventario consumible")
                .build();
        } catch (Exception e) {
            log.error("Error generando palabras: {}", e.getMessage());
            return GeneradorPalabrasResponseDto.builder()
                .exitoso(false)
                .mensaje("Error: " + e.getMessage())
                .build();
        }
    }

    private Map<Character, Integer> construirInventario(char[] fuente) {
        Map<Character, Integer> inv = new HashMap<>();
        for (char c : fuente) {
            char l = Character.toLowerCase(c);
            if (l >= 'a' && l <= 'z') {
                inv.put(l, inv.getOrDefault(l, 0) + 1);
            }
        }
        return Collections.unmodifiableMap(inv);
    }

    private boolean sePuedeFormarConInventario(String palabra) {
        if (palabra == null || palabra.length() < 2) return false;
        Map<Character, Integer> req = new HashMap<>();
        for (char c : palabra.toCharArray()) {
            if (c < 'a' || c > 'z') return false;
            req.put(c, req.getOrDefault(c, 0) + 1);
        }
        for (Map.Entry<Character, Integer> e : req.entrySet()) {
            if (inventarioLetras.getOrDefault(e.getKey(), 0) < e.getValue()) return false;
        }
        return palabra.chars().anyMatch(ch -> VOCALES.contains((char) ch));
    }

    private boolean sePuedeFormarConInventarioDisponible(String palabra, Map<Character, Integer> inventario) {
        if (palabra == null || palabra.length() < 2) return false;
        Map<Character, Integer> req = new HashMap<>();
        for (char c : palabra.toCharArray()) {
            if (c < 'a' || c > 'z') return false;
            req.put(c, req.getOrDefault(c, 0) + 1);
        }
        for (Map.Entry<Character, Integer> e : req.entrySet()) {
            if (inventario.getOrDefault(e.getKey(), 0) < e.getValue()) return false;
        }
        return palabra.chars().anyMatch(ch -> VOCALES.contains((char) ch));
    }

    private void consumirLetrasDelInventario(String palabra, Map<Character, Integer> inventario) {
        for (char c : palabra.toCharArray()) {
            inventario.put(c, inventario.get(c) - 1);
        }
    }

    private int compararCalidad(String a, String b) {
        int cmp = Integer.compare(b.length(), a.length());
        if (cmp != 0) return cmp;
        int sa = scoreRareza(a);
        int sb = scoreRareza(b);
        cmp = Integer.compare(sb, sa);
        if (cmp != 0) return cmp;
        return a.compareTo(b);
    }

    private int scoreRareza(String palabra) {
        int maxFreq = inventarioLetras.values().stream().mapToInt(i -> i).max().orElse(1);
        int sum = 0;
        for (char c : palabra.toCharArray()) {
            int f = inventarioLetras.getOrDefault(c, 1);
            sum += (maxFreq + 1 - f);
        }
        return sum;
    }

    private List<String> cargarDiccionario() {
        List<String> palabras = new ArrayList<>();
        try {
            ClassPathResource res = new ClassPathResource("dictionaries/en_words.txt");
            if (res.exists()) {
                try (BufferedReader br = new BufferedReader(new InputStreamReader(res.getInputStream(), StandardCharsets.UTF_8))) {
                    String line;
                    while ((line = br.readLine()) != null) {
                        String w = line.trim().toLowerCase();
                        if (!w.isEmpty() && w.chars().allMatch(ch -> ch >= 'a' && ch <= 'z')) {
                            palabras.add(w);
                        }
                    }
                }
            }
        } catch (Exception ex) {
            log.warn("No se pudo cargar diccionario externo: {}", ex.getMessage());
        }
        if (palabras.isEmpty()) {
            palabras = List.of(
                "the","and","for","are","but","not","you","all","can","had","her","was","one","our","out",
                "day","get","has","him","his","how","man","new","now","old","see","two","way","who","boy",
                "did","let","put","say","she","too","use","big","end","far","got","may","off","red","run",
                "set","top","try","yet","ask","bed","web","word","work","time","life","year","week","home",
                "help","good","best","find","give","know","love","make","take","come","need","feel","keep",
                "live","move","play","show","turn","used","very","well","back","down","here","just","like",
                "long","look","most","only","over","part","some","than","this","what","when","will","your",
                "after","again","being","every","first","great","group","hand","high","large","last","left",
                "light","might","never","next","other","place","right","small","state","still","such","three",
                "under","water","where","while","world","would","their","there","could","think","people","before",
                "between","another","because","different","together"
            );
        }
        return palabras.stream().distinct().collect(Collectors.toList());
    }

    public Map<String, Object> obtenerEstadisticasCadena() {
        Map<String, Object> stats = new HashMap<>();
        stats.put("longitudTotal", CADENA.length);
        stats.put("caracteresUnicos", inventarioLetras.size());
        stats.put("frecuenciaCaracteres", inventarioLetras);
        stats.put("tamDiccionario", diccionario.size());
        return stats;
    }
}
