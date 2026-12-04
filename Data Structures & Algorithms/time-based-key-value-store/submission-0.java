//Truong Thi My Duyen
class TimeMap {
    private static class Node {
        String value;
        int timestamp;

        Node(String value, int timestamp) {
            this.value = value;
            this.timestamp = timestamp;
        }
    }

    private final Map<String, List<Node>> map;

    public TimeMap() {
        map = new HashMap<>();
    }
    
    public void set(String key, String value, int timestamp) {
        map.computeIfAbsent(key, k -> new ArrayList<>())
        .add(new Node(value, timestamp));
    }
    
    public String get(String key, int timestamp) {
        List<Node> list = map.get(key);

        if (list == null) return "";

        int left = 0;
        int right = list.size()-1;

        while (left <= right) {
            int mid = left + (right-left)/2;

            if (list.get(mid).timestamp <= timestamp) {
                left = mid+1;
            }
            else {
                right = mid-1;
            }
        }   

        return right < 0 ? "" : list.get(right).value;
    }
}
