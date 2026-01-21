package bt_venha5;
import java.util.Scanner;
import java.util.Arrays;
public class BT55 {

        // a. Hiển thị mảng
        public static void hienThiMang(int[] a) {
            for (int x : a) {
                System.out.print(x + " ");
            }
            System.out.println();
        }

        // b. Đảo ngược mảng
        public static void daoNguocMang(int[] a) {
            int left = 0, right = a.length - 1;
            while (left < right) {
                int temp = a[left];
                a[left] = a[right];
                a[right] = temp;
                left++;
                right--;
            }
        }

        // c. Hiển thị các số chẵn
        public static void hienThiSoChan(int[] a) {
            for (int x : a) {
                if (x % 2 == 0) {
                    System.out.print(x + " ");
                }
            }
            System.out.println();
        }

        // d. Tính tổng các phần tử chia hết cho 3 và 5
        public static int tongChiaHetCho3Va5(int[] a) {
            int sum = 0;
            for (int x : a) {
                if (x % 3 == 0 && x % 5 == 0) {
                    sum += x;
                }
            }
            return sum;
        }

        // e. Sắp xếp mảng tăng dần
        public static void sapXepTangDan(int[] a) {
            Arrays.sort(a);
        }

        // f. Sắp xếp mảng giảm dần
        public static void sapXepGiamDan(int[] a) {
            Arrays.sort(a);
            for (int i = 0; i < a.length / 2; i++) {
                int temp = a[i];
                a[i] = a[a.length - 1 - i];
                a[a.length - 1 - i] = temp;
            }
        }

        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);

            System.out.print("Nhap so phan tu cua mang: ");
            int n = sc.nextInt();

            int[] a = new int[n];

            System.out.println("Nhap cac phan tu:");
            for (int i = 0; i < n; i++) {
                a[i] = sc.nextInt();
            }

            System.out.println("a) Mang vua nhap:");
            hienThiMang(a);

            System.out.println("b) Mang sau khi dao nguoc:");
            daoNguocMang(a);
            hienThiMang(a);

            System.out.println("c) Cac so chan trong mang:");
            hienThiSoChan(a);

            System.out.println("d) Tong cac so chia het cho 3 va 5: "
                    + tongChiaHetCho3Va5(a));

            System.out.println("e) Mang sap xep tang dan:");
            sapXepTangDan(a);
            hienThiMang(a);

            System.out.println("f) Mang sap xep giam dan:");
            sapXepGiamDan(a);
            hienThiMang(a);
        }
    }


