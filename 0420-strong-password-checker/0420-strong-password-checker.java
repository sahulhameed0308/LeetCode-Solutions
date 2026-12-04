class Solution {
    public int strongPasswordChecker(String password) {
        int n = password.length();
        boolean hasLower = false, hasUpper = false, hasDigit = false;
        for (char c : password.toCharArray()) {
            if (Character.isLowerCase(c)) hasLower = true;
            else if (Character.isUpperCase(c)) hasUpper = true;
            else if (Character.isDigit(c)) hasDigit = true;
        }
        int missingTypes = (hasLower ? 0 : 1) + (hasUpper ? 0 : 1) + (hasDigit ? 0 : 1);
        int replace = 0;
        int oneMod = 0; // Repeating runs where length % 3 == 0 (1 deletion saves 1 replacement)
        int twoMod = 0; // Repeating runs where length % 3 == 1 (2 deletions save 1 replacement)

        int i = 0;
        while (i < n) {
            int j = i;
            while (j < n && password.charAt(j) == password.charAt(i)) {
                j++;
            }
            int len = j - i;
            if (len >= 3) {
                replace += len / 3;
                if (len % 3 == 0) oneMod++;
                else if (len % 3 == 1) twoMod++;
            }
            i = j;
        }
        if (n < 6) {
            return Math.max(6 - n, Math.max(missingTypes, replace));
        } else if (n <= 20) {
            return Math.max(missingTypes, replace);
        } else {
            int del = n - 20;
            // Spend mandatory deletions where they save the most replacements
            int use1 = Math.min(del, oneMod);
            replace -= use1;
            del -= use1;
            int use2 = Math.min(del, twoMod * 2);
            replace -= use2 / 2;
            del -= use2;
            replace = Math.max(0, replace - del / 3);
            return (n - 20) + Math.max(missingTypes, replace);
        }
    }
}