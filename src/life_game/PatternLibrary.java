package life_game;
public class PatternLibrary {
    // 滑翔机坐标 (向右下)
    private static final int[][] GLIDER = {{1,0},{2,1},{0,2},{1,2},{2,2}};
    // 振荡子
    private static final int[][] BLINKER = {{0,1},{1,1},{2,1}};
    // 高斯帕机枪 (简化坐标)
    private static final int[][] GOSPER_GUN = {
            {24,0},{22,1},{24,1},{12,2},{13,2},{20,2},{21,2},{34,3},{35,3},
            {11,4},{15,4},{20,4},{21,4},{34,4},{35,4},{0,5},{1,5},{10,5},
            {16,5},{20,5},{21,5},{0,6},{1,6},{10,6},{14,6},{16,6},{17,6},
            {22,6},{24,6},{10,7},{16,7},{24,7},{11,8},{15,8},{12,9},{13,9}
    };

    public static void placeGlider(Grid grid, int offsetX, int offsetY) {
        placePattern(grid, GLIDER, offsetX, offsetY);
    }

    public static void placeBlinker(Grid grid, int offsetX, int offsetY) {
        placePattern(grid, BLINKER, offsetX, offsetY);
    }

    public static void placeGosperGun(Grid grid, int offsetX, int offsetY) {
        placePattern(grid, GOSPER_GUN, offsetX, offsetY);
    }

    private static void placePattern(Grid grid, int[][] coords, int ox, int oy) {
        for (int[] c : coords) {
            grid.setCell(ox + c[0], oy + c[1], true);
        }
    }
}