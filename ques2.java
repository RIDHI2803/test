public class ques2 {
  
    public int bestClosingTime(String customers) {
        int penalty = 0;

        // initial penalty if close at 0 → all Y count
        for (char c : customers.toCharArray()) {
            if (c == 'Y') penalty++;
        }

        int minPenalty = penalty;
        int ans = 0;

        for (int i = 0; i < customers.length(); i++) {

            // move closing hour forward
            if (customers.charAt(i) == 'Y') {
                penalty--;   // this Y is no longer after closing
            } else {
                penalty++;   // N before closing → penalty
            }

            if (penalty < minPenalty) {
                minPenalty = penalty;
                ans = i + 1;
            }
        }

        return ans;
    }


}
