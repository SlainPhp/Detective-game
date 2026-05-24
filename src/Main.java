import java.util.HashSet;
import java.util.Scanner;


public class Main {
    public static void main(String[] args) {
        HashSet<String> evidence = new HashSet<>();
        HashSet<String> dataBase = new HashSet<>();
        Scanner scanner = new Scanner(System.in);

        dataBase.add("Отпечатки пальцев");
        dataBase.add("Кровь на полу");
        dataBase.add("Волосы на теле");

        System.out.println("Добро пожаловать в детективную игру!");
        System.out.println("Вывберите действие:");
        System.out.println("0 - Меню");
        System.out.println("1 - Добавить улику");
        System.out.println("2 - Проверить наличие улики");
        System.out.println("3 - Удалить улику");
        System.out.println("4 - Сравнить с базой данных");
        System.out.println("5 - Показать все найденные улики");
        System.out.println("6 - Выход");


        while (true) {
            int input = scanner.nextInt();
            scanner.nextLine();
        if(input == 0) {
            System.out.println("Вывберите действие:");
            System.out.println("0 - Меню");
            System.out.println("1 - Добавить улику");
            System.out.println("2 - Проверить наличие улики");
            System.out.println("3 - Удалить улику");
            System.out.println("4 - Сравнить с базой данных");
            System.out.println("5 - Показать все найденные улики");
            System.out.println("6 - Выход");
        }
        if(input == 1) {
            int size = evidence.size();
            System.out.println("Введите новую улику");
            String newEvidence = scanner.nextLine();
            evidence.add(newEvidence);
            if(size == evidence.size()) {
                System.out.println("Такая улика уже есть");
            }else{
                System.out.println("Добавлена улика " + newEvidence);
            }
        }if(input == 2) {
                System.out.println("Введите название новой улики");
                String foundEvidence = scanner.nextLine();
                if (evidence.contains(foundEvidence)) {
                    System.out.println("Улика найдена");
                }else{
                    System.out.println("Улика не найдена");
                }
            }
        if(input == 3){
            System.out.println("Введите улику, которую хотите удалить");
            String deletedEvidence = scanner.nextLine();
            if(evidence.contains(deletedEvidence)) {
                evidence.remove(deletedEvidence);
                System.out.println("Удалена улика : " + deletedEvidence);
            }else{
                System.out.println("Такой улики не существует");
            }
        }
        if(input == 4) {
            System.out.println("Сравнение найденных улик с базой данных :");
           HashSet<String> copyEvidence = new HashSet<>(evidence);
           copyEvidence.retainAll(dataBase);
            System.out.println("Совпадающие улики :" + copyEvidence);
        }
        if(input == 5) {
            if(evidence.isEmpty()) {
                System.out.println("Пока нет найденных улик");
            }else{
                System.out.println("Найденные улики :" + evidence);
            }
        }
        if(input == 6) {
            System.out.println("Выходим из программы");
            scanner.close();
            break;
            }
        }
    }
}