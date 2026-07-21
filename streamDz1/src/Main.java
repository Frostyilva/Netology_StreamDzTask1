import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) throws IOException {

        StringBuilder log = new StringBuilder();

        List<String> directories = new ArrayList<>(List.of(
                "D:/Games/src",
                "D:/Games/res",
                "D:/Games/savegames",
                "D:/Games/temp",
                "D:/Games/src/main",
                "D:/Games/src/test",
                "D:/Games/res/drawables",
                "D:/Games/res/vectors",
                "D:/Games/res/icons"
        ));

        log.append("Создание основных папок:\n");
        for (String pathName : directories) {
            createDirectory(pathName, log);
        }

        log.append("Создание файлов в rc/main:\n");
        createFile("D:/Games/src/main", "Main.java", log);
        createFile("D:/Games/src/main", "Utils.java", log);

        String logFilePath = "D:/Games/temp/temp.txt";
        log.append("Создание файла лога:\n");
        createFile("D:/Games/temp", "temp.txt", log);

        log.append("Работа программы завершена");

        try (FileWriter writer = new FileWriter(logFilePath)) {
            writer.write(log.toString());
            System.out.println("Лог успешно записан в: " + logFilePath);
        } catch (IOException e) {
            System.out.println("Ошибка при записи лога: " + e.getMessage());
        }

    }

    public static void createDirectory(String pathName, StringBuilder log) {
        File dir = new File(pathName);
        boolean created = dir.mkdirs();
        if (created) {
            log.append("Создана папка в: ").append(pathName).append("\n");
            System.out.println("Папка создана в: " + pathName);
        } else if (dir.exists()) {
            log.append("Папка уже существует в: ").append(pathName).append("\n");
        } else {
            log.append("Папка не создана в: ").append(pathName).append("\n");
        }
    }

    public static void createFile(String path, String fileName, StringBuilder log) {
        File file = new File(path, fileName);

        try {
            if (file.createNewFile()) {
                System.out.println("Файл создан в: " + path);
                log.append("Файл создан ").append(path).append("\n");
            } else if (file.exists()) {
                log.append("Файл уже существует ").append(path).append("\n");
            } else {
                log.append("Файл не создан ").append(path).append("\n");
            }
        } catch (IOException ex) {
            System.out.println("Ошибка: " + ex.getMessage());
            log.append("Файл не создан ").append(path).append("\n");
        }
    }
}