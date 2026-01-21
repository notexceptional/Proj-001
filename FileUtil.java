package util;

import java.io.*;
import java.util.*;

public class FileUtil {

    public static List<String> read(String file) {
        List<String> list = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                list.add(line);
            }
        } catch (Exception ignored) {}
        return list;
    }

    public static void write(String file, String text) {
        try (FileWriter fw = new FileWriter(file, true)) {
            fw.write(text + "\n");
        } catch (Exception ignored) {}
    }
}
