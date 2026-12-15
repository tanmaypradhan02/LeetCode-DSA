class Solution {
    public String convertDateToBinary(String date) {
        String year = date.substring(0, 4);
        String month = date.substring(5, 7);
        String day = date.substring(8, 10);

        String y = Integer.toBinaryString(Integer.parseInt(year));
        String m = Integer.toBinaryString(Integer.parseInt(month));
        String d = Integer.toBinaryString(Integer.parseInt(day));

        return y + "-" + m + "-" + d;
    }
}