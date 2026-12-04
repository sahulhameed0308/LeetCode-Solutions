class Solution {
    public String discountPrices(String sentence, int discount) {
        String[] words = sentence.split(" ");
        for (int i = 0; i < words.length; i++) {
            if (isPrice(words[i])) {
                long price = Long.parseLong(words[i].substring(1));
                double discounted = price * (100 - discount) / 100.0;
                words[i] = String.format("$%.2f", discounted);
            }
        }
        return String.join(" ", words);
    }
    private boolean isPrice(String word) {
        if (word.length() <= 1 || word.charAt(0) != '$') {
            return false;
        }
        for (int i = 1; i < word.length(); i++) {
            if (!Character.isDigit(word.charAt(i))) {
                return false;
            }
        }
        return true;
    }
}