import java.util.*;

class Post {
    int id;
    String content;
    int likes, comments, shares;
    long timestamp;

    public Post(int id, String content, int likes, int comments, int shares, long timestamp) {
        this.id = id;
        this.content = content;
        this.likes = likes;
        this.comments = comments;
        this.shares = shares;
        this.timestamp = timestamp;
    }

    // Score formula: likes, comments, shares, and recency
    public double getScore() {
        return (likes * 3) + (comments * 5) + (shares * 10) + (1.0 / (System.currentTimeMillis() - timestamp + 1));
    }

    @Override
    public String toString() {
        return id + " -> " + content + " | Likes: " + likes + " | Comments: " + comments + " | Shares: " + shares + " | Score: " + getScore();
    }
}

class FeedRanking {

    private PriorityQueue<Post> maxHeap;
    private HashMap<Integer, Post> postMap;

    public FeedRanking() {
        // Max-heap based on score
        maxHeap = new PriorityQueue<>((a, b) -> Double.compare(b.getScore(), a.getScore()));
        postMap = new HashMap<>();
    }

    public void addPost(Post post) {
        postMap.put(post.id, post);
        maxHeap.add(post);
    }

    public List<Post> getRankedFeed() {
        List<Post> ranked = new ArrayList<>(maxHeap);
        ranked.sort((a, b) -> Double.compare(b.getScore(), a.getScore()));
        return ranked;
    }

    public void updatePost(int id, int likes, int comments, int shares) {
        if (!postMap.containsKey(id)) return;

        Post p = postMap.get(id);
        maxHeap.remove(p);

        p.likes += likes;
        p.comments += comments;
        p.shares += shares;

        maxHeap.add(p);
    }

    // Display feed in console
    public void displayFeed() {
        System.out.println("====== Ranked Feed ======");
        for (Post p : getRankedFeed()) {
            System.out.println(p);
        }
    }

    public static void main(String[] args) throws InterruptedException {
        FeedRanking system = new FeedRanking();

        // Add initial posts
        system.addPost(new Post(1, "Hello World!", 10, 3, 1, System.currentTimeMillis()));
        system.addPost(new Post(2, "Learning DSA today!", 5, 10, 2, System.currentTimeMillis()));
        system.addPost(new Post(3, "Java + JavaScript Project", 15, 5, 3, System.currentTimeMillis()));

        system.displayFeed();

        // Simulate real-time updates
        Random rand = new Random();
        for (int i = 0; i < 5; i++) {
            Thread.sleep(2000); // wait 2 seconds
            int postId = rand.nextInt(3) + 1; // select random post
            int likes = rand.nextInt(3);      // random likes
            int comments = rand.nextInt(2);   // random comments
            int shares = rand.nextInt(2);     // random shares
            system.updatePost(postId, likes, comments, shares);

            System.out.println("\n--- After Update ---");
            system.displayFeed();
        }
    }
}
