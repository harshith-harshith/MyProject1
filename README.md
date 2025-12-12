.

📢 Social Media Feed Ranking System

This project implements a real-time feed ranking system using Java, HTML, CSS, and JavaScript, inspired by mechanisms used in modern social media platforms.
Posts are dynamically ranked based on engagement metrics and recency, offering a realistic demonstration of how platforms such as Instagram, Facebook, and X (Twitter) prioritize content.

🚀 Features
1. Real-Time Scoring Algorithm (Java Backend)

Each post receives a score derived from:

Likes

Comments

Shares

Recency (via timestamp)

Scoring Formula:

score = (likes * 3) + (comments * 5) + (shares * 10) + (1 / (currentTime - timestamp))

2. Max-Heap Ranking System

A PriorityQueue (Max-Heap) is used to ensure that the highest-scoring posts appear first in the ranked feed.

3. Dynamic Frontend Feed (HTML/CSS/JS)

The UI provides:

Real-time updates of post rankings

Automatic reordering every few seconds

Visual score bars

Highlighting of the top-ranked post

A clean, modern interface with animations

4. Real-Time Interaction Simulation

JavaScript periodically increases likes, comments, or shares to simulate user engagement, allowing you to observe ranking changes live.

5. Modern, Responsive UI

The interface uses:

Gradient backgrounds

Smooth transitions

Highlight effects

Organized card-style post sections

🏗️ Tech Stack
Frontend

HTML5

CSS3 (modern UI styling)

JavaScript (real-time simulation and DOM manipulation)

Backend

Java

PriorityQueue / Max-Heap

OOP-Based Post Model

📂 Project Structure
│── index.html          # Frontend UI
│── style.css           # Styling and animations
│── script.js           # Real-time JS ranking logic
│── FeedRanking.java    # Backend scoring and heap implementation
│── README.md           # Documentation

⚙️ System Workflow
1. Backend Logic (Java)

The Java program:

Defines a Post class

Calculates real-time scores

Stores posts in a max-heap

Updates scores and rank order when engagement changes

Outputs the ranked list

2. Frontend Logic (JavaScript)

JavaScript handles:

The simulation of engagement (likes, comments, shares)

Score recalculation

Sorting posts every few seconds

Updating the DOM to reflect ranking changes

3. Frontend Rendering

Each post includes:

Content text

Engagement statistics

Computed score 

🧪 Example Console Output (Java)
Ranked Feed:
1 → Java + JS Project | Score: 184.92
2 → Hello World! | Score: 125.21
3 → DSA is Awesome! | Score: 112.54


A visual score bar proportional to ranking

A highlighted "Top Post" indicator
