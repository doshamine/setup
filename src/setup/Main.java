package setup;

import java.io.*;
import java.util.Arrays;
import java.util.Collection;

public class Main {

    public static void main(String[] args) {
        File gamesDir = new File(System.getProperty("user.home") + "/Games");

        File srcDir = new File (gamesDir, "/src");
        File mainDir = new File (srcDir, "/main");
        File mainFile = new File (mainDir, "Main.java");
        File utilsFile = new File (mainDir, "Utils.java");

        File testDir = new File (srcDir, "/test");

        File resDir = new File (gamesDir, "/res");
        File drawablesDir = new File (resDir, "/drawables");
        File vectorsDir = new File (resDir, "/vectors");
        File iconsDir = new File (resDir, "/icons");

        File savegamesDir = new File (gamesDir, "/savegames");

        File tempDir = new File (gamesDir, "/temp");
        File tempFile = new File (tempDir, "temp.txt");

        Collection<File> dirsList = Arrays.asList(
                srcDir, mainDir, testDir, resDir,
                drawablesDir, vectorsDir, iconsDir,
                savegamesDir, tempDir
        );

        Collection<File> filesList = Arrays.asList(
                mainFile, utilsFile, tempFile
        );

        StringBuilder sb = new StringBuilder();

        for (File dir : dirsList) {
            if (!dir.mkdir()) {
                sb.append("Ошибка при создании ");
            } else {
                sb.append("Успешное создание ");
            }

            sb.append(dir.getName()).append("\n");
        }

        for (File file : filesList) {
            try {
                if (!file.createNewFile()) {
                    sb.append("Ошибка при создании ");
                } else {
                    sb.append("Успешное создание ");
                }
                sb.append(file.getName()).append("\n");
            } catch (IOException e) {
                System.out.println(e.getMessage());
            }
        }

        try (Writer bw = new BufferedWriter(new FileWriter(tempFile))) {
            bw.write(sb.toString());
            bw.flush();
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }
}
