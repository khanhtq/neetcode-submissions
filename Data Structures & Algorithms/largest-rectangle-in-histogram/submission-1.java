//Truong Thi My Duyen
class Solution {
    public int largestRectangleArea(int[] heights) {
        Deque<int[]> st = new ArrayDeque<>();
        int maxArea = 0;

        for (int i = 0; i < heights.length; i++) {
            int start = i;

            while (!st.isEmpty() && heights[i] < st.peek()[1]) {
                int[] top = st.pop();

                int index = top[0];
                int height = top[1];

                int area = height * (i-index);
                maxArea = Math.max(maxArea, area);
                
                start = index;
            }

            st.push(new int[]{start, heights[i]});
        }

        while (!st.isEmpty()) {
            int[] top = st.pop();

                int index = top[0];
                int height = top[1];

                int area = height * (heights.length-index);
                maxArea = Math.max(maxArea, area);
        }

        return maxArea;
    }
}
