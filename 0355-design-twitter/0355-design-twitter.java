class Twitter {
    private int time = 0;
    private Map<Integer, Set<Integer>> following = new HashMap<>();
    private Map<Integer, List<int[]>> tweets = new HashMap<>();
    public Twitter() {}
    public void postTweet(int userId, int tweetId) {
        tweets.computeIfAbsent(userId, k -> new ArrayList<>())
              .add(new int[]{time++, tweetId});
    }
    public List<Integer> getNewsFeed(int userId) {
        PriorityQueue<int[]> maxHeap = new PriorityQueue<>((a, b) -> b[0] - a[0]);
        Set<Integer> users = new HashSet<>(following.getOrDefault(userId, Collections.emptySet()));
        users.add(userId);
        for (int u : users) {
            List<int[]> userTweets = tweets.get(u);
            if (userTweets != null && !userTweets.isEmpty()) {
                int lastIdx = userTweets.size() - 1;
                int[] t = userTweets.get(lastIdx);
                maxHeap.offer(new int[]{t[0], t[1], u, lastIdx});
            }
        }
        List<Integer> feed = new ArrayList<>();
        while (!maxHeap.isEmpty() && feed.size() < 10) {
            int[] curr = maxHeap.poll();
            feed.add(curr[1]);
            int u = curr[2], idx = curr[3];
            if (idx > 0) {
                int[] prev = tweets.get(u).get(idx - 1);
                maxHeap.offer(new int[]{prev[0], prev[1], u, idx - 1});
            }
        }
        return feed;
    }
    public void follow(int followerId, int followeeId) {
        if (followerId != followeeId) {
            following.computeIfAbsent(followerId, k -> new HashSet<>()).add(followeeId);
        }
    }
    public void unfollow(int followerId, int followeeId) {
        if (following.containsKey(followerId)) {
            following.get(followerId).remove(followeeId);
        }
    }
}