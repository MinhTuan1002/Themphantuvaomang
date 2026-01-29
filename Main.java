import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Bước 1: Khởi tạo mảng có sẵn giá trị
        int[] arr = {10, 4, 6, 7, 8, 0, 0, 0, 0, 0};
        int n = 5; // số phần tử thực tế đang có (10,4,6,7,8)

        // In mảng ban đầu
        System.out.println("Mảng ban đầu:");
        for (int i = 0; i < n; i++) {
            System.out.print(arr[i] + " ");
        }

        // Bước 2: Nhập giá trị X
        System.out.print("\nNhập giá trị cần chèn X: ");
        int x = sc.nextInt();

        // Bước 3: Nhập vị trí index
        System.out.print("Nhập vị trí index cần chèn: ");
        int index = sc.nextInt();

        // Bước 4: Kiểm tra index hợp lệ
        if (index < 0 || index > n) {
            System.out.println("Không thể chèn phần tử vào mảng!");
        } else {
            // Bước 5: Dịch phần tử sang phải để chèn
            for (int i = n; i > index; i--) {
                arr[i] = arr[i - 1];
            }

            arr[index] = x;
            n++; // tăng số phần tử

            // Bước 6: In mảng sau khi chèn
            System.out.println("Mảng sau khi chèn:");
            for (int i = 0; i < n; i++) {
                System.out.print(arr[i] + " ");
            }
        }
    }
}

