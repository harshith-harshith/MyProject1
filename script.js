let posts = [
    { id: 1, content: "Hello World!", likes: 10, comments: 3, shares: 1 },
    { id: 2, content: "Learning DSA today!", likes: 5, comments: 10, shares: 2 },
    { id: 3, content: "Java + JavaScript Project", likes: 15, comments: 5, shares: 3 }
];

// Score calculation (same as backend)
function getScore(p) {
    return (p.likes * 3) + (p.comments * 5) + (p.shares * 10);
}

function updateFeed() {
    // Sort posts by score
    posts.sort((a, b) => getScore(b) - getScore(a));

    const feed = document.getElementById("feed");
    feed.innerHTML = "";

    const maxScore = getScore(posts[0]); // for score bar proportion

    posts.forEach((p, index) => {
        feed.innerHTML += `
            <div class="post ${index === 0 ? 'top' : ''}">
                <h3>${p.content}</h3>
                <div class="metrics">
                    👍 ${p.likes} |
                    💬 ${p.comments} |
                    🔁 ${p.shares} |
                    ⭐ Score: ${getScore(p)}
                </div>
                <div class="score-bar" style="width:${(getScore(p)/maxScore)*100}%"></div>
            </div>
        `;
    });
}

// Simulate real-time updates
setInterval(() => {
    const p = posts[Math.floor(Math.random() * posts.length)];
    // Randomly update likes, comments, or shares
    const choice = Math.floor(Math.random() * 3);
    if (choice === 0) p.likes++;
    else if (choice === 1) p.comments++;
    else p.shares++;

    updateFeed();
}, 2000);

// Optional: Add new post dynamically
setInterval(() => {
    if (Math.random() < 0.3) { // 30% chance
        const newId = posts.length + 1;
        posts.push({
            id: newId,
            content: `New post #${newId}`,
            likes: Math.floor(Math.random()*5),
            comments: Math.floor(Math.random()*5),
            shares: Math.floor(Math.random()*5)
        });
    }
}, 5000);

updateFeed();
