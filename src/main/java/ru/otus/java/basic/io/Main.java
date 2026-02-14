package ru.otus.java.basic.io;

import java.io.*;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        File rootDir = new File(".");
        File[] files = rootDir.listFiles((dir, name) -> name.endsWith(".txt"));

        if (files == null || files.length == 0) {
            System.out.println("Текстовые файлы не найдены.");
            return;
        }

        System.out.println("Список текстовых файлов:");
        for (File file : files) {
            System.out.println("- " + file.getName());
        }

        Scanner scanner = new Scanner(System.in);
        System.out.print("\nВведите имя файла для работы: ");
        String fileName = scanner.nextLine();

        File selectedFile = new File(fileName);

        if (!selectedFile.exists()) {
            System.out.println("Файл не существует.");
            return;
        }

        System.out.println("\nСодержимое файла:");
        try (BufferedReader reader = new BufferedReader(new FileReader(selectedFile))) {
            String line;
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }
        } catch (IOException e) {
            System.out.println("Ошибка чтения файла.");
            return;
        }

        System.out.println("\nВведите строки для добавления в файл (для выхода введите 'exit'):");

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(selectedFile, true))) {
            while (true) {
                String input = scanner.nextLine();
                if (input.equalsIgnoreCase("exit")) {
                    break;
                }
                writer.write(input);
                writer.newLine();
                writer.flush();
            }
        } catch (IOException e) {
            System.out.println("Ошибка записи в файл.");
        }

        System.out.println("Работа завершена.");
    }
}
