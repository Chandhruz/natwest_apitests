package com.apiwebservice.utilities.fileManager;

import java.nio.file.Files;
import java.nio.file.Paths;

public final class FileUtils {

    private FileUtils() {}

    public static String read(final String filename) {
        final String file = "data/" + filename + ".json";
        String json = "";

        try {
            json = new String(
                    Files.readAllBytes(Paths.get(ClassLoader.getSystemResource(file).toURI())));
        } catch (Exception e) {
            e.printStackTrace();
        }

        return json;
    }
}
