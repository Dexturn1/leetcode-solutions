class Solution {
    public void rotate(int[][] matrix) {

        int n = matrix.length;

        for(int i = 0; i<n; i++){
            //transpose
            for(int j = i+1; j<n; j++){
                int temp = matrix[i][j];
                matrix[i][j] = matrix[j][i];
                matrix[j][i] = temp;
            }
        }

        //now reverse 
        for(int i = 0; i<n; i++){
            reverse(matrix, i);
        }
      
        
    }

      void reverse(int[][]matrix, int i){
            int left = 0;
            int right = matrix[0].length-1;

            while(left < right){
                int temp = matrix[i][left];
                matrix[i][left] =  matrix[i][right];
                matrix[i][right] = temp; 
                left++;
                right--;
            }

        }
    



}