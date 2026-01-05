package RazorPayProgram;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class MultipleDimArray0_0 {
	public static void main(String[] args) {

		int[][] a = { { 1, 0, 0, 1 }, { 1, 1, 1, 1 }, { 1, 1, 1, 0 }, { 1, 1, 1, 1 } };
		System.out.println(Arrays.deepToString(a));
		List row = new ArrayList<Integer>();
		List col = new ArrayList<Integer>();
		
		for (int i = 0; i < a.length; i++) {
			for(int j=0; j<a[i].length; j++) {
				if(a[i][j]==0) {
					row.add(i);
					col.add(j);
				}
			}
		}
		for(int i=0;i<a.length;i++) {
				for(int j=0;j<a[i].length;j++) {
					if(row.contains(i)||col.contains(j))
						a[i][j]=0;
			}
		}
		System.out.println(Arrays.deepToString(a));
	}
}
