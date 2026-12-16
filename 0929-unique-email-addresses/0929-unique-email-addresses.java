class Solution {
    public int numUniqueEmails(String[] emails) {
        HashSet<String> set = new HashSet<>();
        for (String email : emails) {
            String[] parts = email.split("@");
            String local = parts[0].split("\\+")[0];
            local = local.replace(".", "");
            String result = local + "@" + parts[1];
            set.add(result);
        }
        return set.size();
    }
}