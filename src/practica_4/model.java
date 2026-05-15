package practica_4;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class model {

    public List<String> buscarRegEx(String texto, String regex) {
        List<String> resultados = new ArrayList<>();
        if (texto == null || regex == null || regex.isEmpty()) {
            return resultados;
        }

        try {
            Pattern pattern = Pattern.compile(regex, Pattern.CASE_INSENSITIVE);
            Matcher matcher = pattern.matcher(texto);

            while (matcher.find()) {
                resultados.add(matcher.group());
            }
        } catch (Exception e) {
            System.err.println("Error en la expresión regular: " + e.getMessage());
        }
        return resultados;
    }
}