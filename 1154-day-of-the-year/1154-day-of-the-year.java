class Solution {

    boolean isLeap(int year) {
        return (year % 400 == 0) || (year % 4 == 0 && year % 100 != 0);
    }

    public int dayOfYear(String date) {
        HashMap<Integer, Integer> map = new HashMap<>();

        map.put(1, 31);
        map.put(2, 28);
        map.put(3, 31);
        map.put(4, 30);
        map.put(5, 31);
        map.put(6, 30);
        map.put(7, 31);
        map.put(8, 31);
        map.put(9, 30);
        map.put(10, 31);
        map.put(11, 30);
        map.put(12, 31);

        int year = ((date.charAt(0) - '0') * 1000) + ((date.charAt(1) - '0') * 100) +
                ((date.charAt(2) - '0') * 10) + (date.charAt(3) - '0');
        if (isLeap(year))
            map.put(2, 29);

        int month = ((date.charAt(5) - '0') * 10) + (date.charAt(6) - '0');
        int day = ((date.charAt(8) - '0') * 10) + (date.charAt(9) - '0');

        for (int i = 1; i < month; i++) {
            day += map.get(i);
        }

        return day;
    }
}