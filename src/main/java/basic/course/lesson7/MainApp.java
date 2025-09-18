package basic.course.lesson7;

public class MainApp {
    public static void main(String[] args) {
        int[][] arr = {{1, -2}, {3, 4}, {-5, 9}};
        int res = sumOfPositiveElements(arr);
        System.out.println("сумма положительных чисел:" + res);

        printSquare(5);

        int[][] arr1 = {{1, 2, 3, 4}, {3, 4, 5, 6}, {-5, 9, 8, 4}, {3, 8, -3, -8}};
        nulOfDiagram(arr1);

        int[][] array = {{1, 4}, {5, 9}, {2, 4}};
        int result = findMax(array);
        System.out.println("максимальное число:" + result);

        int[][] arr2 = {{2, 4, 5}, {4, 5, 6}};
        int r = countNumbers(arr2);
        System.out.println("сумма второй строки:" + r);
    }

    public static int sumOfPositiveElements(int[][] arr) {
        int sum = 0;
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[i].length; j++) {
                if (arr[i][j] > 0) {
                    sum += arr[i][j];
                }
            }
        }
        return sum;
    }

    public static void printSquare(int size) {
        size = 10;
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                System.out.print("*");
            }
            System.out.println();
        }

    }

    public static void nulOfDiagram(int[][] arr1) {
        for (int i = 0; i < arr1.length; i++) {
            for (int j = 0; j < arr1[i].length; j++) {
                if (i == j) {
                    arr1[i][j] = 0;
                }
                System.out.print(arr1[i][j] + "\t");
            }
            System.out.println();
        }
    }

    public static int findMax(int[][] array) {
        int max = array[0][0];
        for (int i = 0; i < array.length; i++) {
            for (int j = 0; j < array[i].length; j++) {
                if (array[i][j] > max) {
                    max = array[i][j];
                }
            }
        }
        return max;
    }

    public static int countNumbers(int[][] arr2) {
        int sum = 0;
        int number = -1;
        if (arr2.length >= 2) {
            for (int j = 0; j < arr2[1].length; j++) {
                sum += arr2[1][j];
            }
            return sum;
        } else {
            return number;
        }
    }

}
