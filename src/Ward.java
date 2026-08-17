public class Ward {
    private String[][] bedLayout;
    private final int ROWS = 4;
    private final int COLS = 5;

    public Ward() {
        bedLayout = new String[ROWS][COLS];
        int bedNumber = 1;

        for (int i = 0; i < ROWS; i++) {
            for (int j = 0; j < COLS; j++) {
                bedLayout[i][j] = String.format("B%02d", bedNumber);
                bedNumber++;
            }
        }
    }
    public void displayWardLayout() {
        System.out.println("\n--- WARD BED LAYOUT ---");
        for (int i = 0; i < ROWS; i++) {
            for (int j = 0; j < COLS; j++) {
                System.out.print(bedLayout[i][j] + "   ");
            }
            System.out.println();
        }
    }
    public boolean isBedAvailable(int bedNum) {
        if (bedNum < 1 || bedNum > 20) return false;
        int row = (bedNum - 1) / COLS;
        int col = (bedNum - 1) % COLS;
        return bedLayout[row][col].startsWith("B");
    }
    public boolean allocateBed(int bedNum, String patientId) {
        if (!isBedAvailable(bedNum)) {
            return false;
        }
        int row = (bedNum - 1) / COLS;
        int col = (bedNum - 1) % COLS;
        bedLayout[row][col] = patientId;
        return true;
    }
    public boolean releaseBed(int bedNum) {
        if (bedNum < 1 || bedNum > 20) return false;
        int row = (bedNum - 1) / COLS;
        int col = (bedNum - 1) % COLS;

        if (bedLayout[row][col].startsWith("B")) {
            return false;
        }

        bedLayout[row][col] = String.format("B%02d", bedNum);
        return true;
    }

    public int getOccupiedBedCount() {
        int count = 0;
        for (int i = 0; i < ROWS; i++) {
            for (int j = 0; j < COLS; j++) {
                if (!bedLayout[i][j].startsWith("B")) {
                    count++;
                }
            }
        }
        return count;
    }
}