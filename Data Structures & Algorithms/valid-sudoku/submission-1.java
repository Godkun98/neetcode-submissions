

class Solution {
    public boolean isValidSudoku(char[][] board) {

        // 1. Row validation
        for (int row = 0; row < 9; row++) {
            HashSet<Character> set = new HashSet<>();

            for (int col = 0; col < 9; col++) {
                char num = board[row][col];

                if (num != '.') {
                    if (!set.add(num)) {
                        return false;
                    }
                }
            }
        }

        // 2. Column validation
        for (int col = 0; col < 9; col++) {
            HashSet<Character> set = new HashSet<>();

            for (int row = 0; row < 9; row++) {
                char num = board[row][col];

                if (num != '.') {
                    if (!set.add(num)) {
                        return false;
                    }
                }
            }
        }

        // 3. 3x3 box validation
        for (int row = 0; row < 9; row += 3) {
            for (int col = 0; col < 9; col += 3) {

                HashSet<Character> set = new HashSet<>();

                for (int i = 0; i < 3; i++) {
                    for (int j = 0; j < 3; j++) {
                        char num = board[row + i][col + j];

                        if (num != '.') {
                            if (!set.add(num)) {
                                return false;
                            }
                        }
                    }
                }
            }
        }

        return true;
    }
}