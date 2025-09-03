package utils;

import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.util.Arrays;
import java.util.Collections;
import java.util.Map;
import java.util.stream.Collectors;

public class ApiUtils {

    public static Map<String, String> parseQueryParams(String query) {
        if (query == null || query.isEmpty()) {
            return Collections.emptyMap();
        }
        return Arrays.stream(query.split("&"))
                .map(pair -> {
                    try {
                        String[] parts = pair.split("=", 2);
                        if (parts.length == 2) {
                            String key = URLDecoder.decode(parts[0], "UTF-8");
                            String value = URLDecoder.decode(parts[1], "UTF-8");
                            return new String[]{key, value};
                        }
                        return null;
                    } catch (UnsupportedEncodingException e) {
                        return null;
                    }
                })
                .filter(pair -> pair != null)
                .collect(Collectors.toMap(pair -> pair[0], pair -> pair[1], (v1, v2) -> v1));
    }
}