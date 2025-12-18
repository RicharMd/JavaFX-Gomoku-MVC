package org.example;

import java.util.Arrays;

import java.util.Arrays;

public class Test {
    public static void main(String[] args) {
        int[][] matrix = {
                {1, 0, 0,0},
                {0, 1, 0,0},
                {0, 0, 1,0},
                {0,0,0,1}
        };
        for (int[] i:matrix) {
            System.out.println(Arrays.toString(i));
        }

        testdia(matrix);
    }

    public static void testdia(int[][] cb) {
        int cnt=0;
        int m = cb.length;
        int n = cb[0].length;
        int di = 0;
        //右上左下检索方向
        int[][] dirs1 = {{-1,1},
                        {1,-1}};

        //左上右下检索方向
        int[][] dirs2 = {{1, 1},
                         {-1, -1}};
        //右上左下起始位置
        int row1= 0,col1 = 0;

        //左上右下起始位置
        int row2= 0,col2 = n-1;

//右上到左下
        for (int i = 0; i < m * n; i++) {
            if(cb[row1][col1]==1){
                cnt++;
            } else {
                cnt=0;
            }

            if(cnt==3){
                System.out.println(true);
            }
            row1 = row1 + dirs1[di][0];
            col1 = col1 + dirs1[di][1];

            if (col1 >= n) {
                col1 = n - 1;
                row1 += 2;
                di = 1 - di;
            }
            if (row1>= m) {
                row1= m - 1;
                col1 += 2;
                di = 1 - di;
            }
            if (row1 < 0) {
                row1 = 0;
                di = 1 - di;
            }
            if (col1 < 0) {
                col1 = 0;
                di = 1 - di;
            }
        }

        //左上到右下
            di=0;
        for (int i = 0; i < m * n; i++) {
            if (cb[row2][col2] == 1) {
                cnt++;
            } else {
                cnt = 0;
            }
            if (cnt == 3) {
                System.out.println(true);
                return;
            }
             row2 = row2 + dirs2[di][0];
             col2 = col2 + dirs2[di][1];
            if (col2 < 0) {
                col2 = 0;
                row2 += 2;
                di = 1 - di;
                cnt=0;
            }
            if (row2 >= m) {
                row2 = m - 1;
                col2 -= 2;
                di = 1 - di;
                cnt=0;
            }
            if (col2 >= n) {
                col2 = n - 1;
                di = 1 - di;
                cnt=0;
            }

            if (row2 < 0) {
                row2 = 0;
                di = 1 - di;
                cnt=0;
            }


        }

        System.out.println(false);
    }
}