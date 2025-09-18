package basic.course.lesson7;

public class MainApp {
    public static void main(String[] args) {
        int[][] arr = {{1, -2}, {3, 4}, {-5,9}};
        int res = sumOfPositiveElements(arr);
        System.out.println("сумма положительных чисел:" + res);
    }

    public static int sumOfPositiveElements(int[][] arr) {
        int sum = 0;
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[i].length; j++) {
                if (arr[i][j] > 0) {
                    sum+=arr[i][j];
                }
            }
        }
        return sum;
    }
}
