package com.back;

import java.util.Scanner;

public class Main {
    static void main() {
        }

    public static class App {
        private final Scanner scanner;

        public App(Scanner scanner) {
            this.scanner = scanner;
        }

        public void run() {
            System.out.println("==명언 앱==");
                while (true) {
                    System.out.println("명령 )");
                    String cmd = scanner.nextLine().trim();
                switch (cmd) {
                    case "등록" ->{
                        System.out.println("명언 :");
                        String content = scanner.nextLine().trim();
                        System.out.println("작가 :");
                        String author = scanner.nextLine().trim();

                    }
                    case "종료" ->{
                        System.out.println("프로그램이 종료 되었습니다.");
                        return;
                    }
                }
                }

        }
    }
}
