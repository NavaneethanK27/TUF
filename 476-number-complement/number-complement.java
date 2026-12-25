class Solution {
    public int findComplement(int num) {

        String binary = Integer.toBinaryString(num);

        StringBuilder result = new StringBuilder();

        for (int i = 0; i < binary.length(); i++) {

            if (binary.charAt(i) == '0') {
                result.append('1');
            } else {
                result.append('0');
            }
        }

        return Integer.parseInt(result.toString(), 2);
    }
}