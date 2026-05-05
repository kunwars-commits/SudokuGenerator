public class SudokuGenerator {
    public static void main(String[] args) {
        int[] nums = {1,2,3,4,5,6,7,8,9};
        int[][] board = makeBoard(nums);
        print(board);
    }

    static int[][] makeBoard(int[] nums) {
        int[][] b = new int[9][9];

        for (int r = 0; r < 9; r++)
            for (int c = 0; c < 9; c++)
                b[r][c] = nums[(r * 3 + r / 3 + c) % 9];

        return b;
    }

    static void print(int[][] b) {
        line();

        for (int r = 0; r < 9; r++) {
            for (int c = 0; c < 9; c++) {
                if (c % 3 == 0) System.out.print("| ");
                System.out.print(b[r][c] + " ");
            }

            System.out.println("|");

            if (r % 3 == 2) line();
        }
    }

    static void line() {
        System.out.println("+-------+-------+-------+");
    }
}
