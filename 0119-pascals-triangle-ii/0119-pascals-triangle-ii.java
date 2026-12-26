class Solution {
    public List<Integer> getRow(int rowIndex) {
        List<Integer> res = new ArrayList<>();
        long prev = 1;
        res.add((int) prev);

        for (int col = 1; col <= rowIndex; col++) {
            prev = prev * (rowIndex - col + 1) / col;
            res.add((int) prev);
        }

        return res;
    }
}