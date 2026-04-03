import java.util.Scanner;
import java.util.Arrays;
import java.util.LinkedList;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Nhập vào chuỗi theo ký tự tăng dần :");
        String input = scanner.nextLine();
        char[] arr = input.toCharArray();
        LinkedList<Character> max = new LinkedList<>();
        LinkedList<Character> current = new LinkedList<>();

        for (int i = 0; i < arr.length ; i++) {
            current.clear();
            current.add(arr[i]);
            for (int j = i + 1; j < arr.length; j++) {
                char lastChar = current.getLast();
                if (arr[j] > lastChar) {
                    current.add(arr[j]);

                }
            }
            if (current.size() > max.size()) {
                max.clear();
                max.addAll(current);
            }


        }
        System.out.println("Chuỗi tăng dần lớn nhất là : ");
        for(Character ch : max){
            System.out.print(ch);
        }
        System.out.println();
    }


}


