public class water {
    public static void main(String[] args) {
        int[][] map = {
			{100, 99, 200, 200, 200, 200, 200, 200, 200, 200}, 
			{200, 98, 200, 200, 200, 200, 200, 200, 200, 200},
			{200, 97, 96, 200, 200, 200, 200, 200, 200, 200},
			{200, 200, 95, 200, 200, 200, 85, 84, 83, 200},
			{200, 200, 94, 93, 92, 200, 86, 200, 82, 200},
			{200, 150, 200, 200, 91, 200, 87, 200, 81, 200},
			{200, 200, 200, 200, 90, 89, 88, 200, 80, 200},
			{200, 150, 100, 200, 200, 200, 200, 200, 79, 200},
			{200, 200, 200, 200, 200, 200, 200, 200, 78, 77},
			{200, 98, 200, 200, 200, 200, 200, 200, 200, 76}		
	};
	water water = new water();
	System.out.println(water.canFlowOff(map, 4, 5));
	
}
		
public boolean canFlowOff(int[][] map, int row, int col) {

    if(row == 0 || row == map.length - 1 || col == 0 || col == map[0].length - 1) {
        return true;
    }

    //left
    if(col > 0 && map[row][col] > map[row][col-1]) {
        if(canFlowOff(map, row, col-1)) {
            return true;
        }
    }

    //up
    if(row > 0 && map[row][col] > map[row-1][col]) {
        if(canFlowOff(map, row-1, col)) {
            return true;
        }
    }

    //down
    if(row < map.length-1 && map[row][col] > map[row+1][col]) {
        if(canFlowOff(map, row+1, col)) {
            return true;
        }
    }

    //right
    if(col < map[0].length-1 && map[row][col] > map[row][col+1]) {
        if(canFlowOff(map, row, col+1)) {
            return true;
        }
    }
    return false;
    }
}   
