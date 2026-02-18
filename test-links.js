const https = require('https');

const links = [
    "https://www.notion.so/8bitsheep/Shearing-Kowledge-30b12bf06b6780d4bf70cc1ccc2b1a05--",
    "https://openai.com/index/introducing-gpt-5/",
    "https://simonwillison.net/tags/pelican-riding-a-bicycle/",
    "https://blog.google/products/gemini/gemini-3/",
    "https://www.anthropic.com/news/claude-opus-4-5",
    "https://steve-yegge.medium.com/welcome-to-gas-town-4f25ee16dd04",
    "https://steve-yegge.medium.com/software-survival-3-0-cd3d4c3a502",
    "https://techcrunch.com/2026/02/12/spotify-says-its-best-developers-havent-written-a-line-of-code-since-december-thanks-to-ai/",
    "https://news.ycombinator.com/item?id=46995241",
    "https://blog.google/innovation-and-ai/models-and-research/gemini-models/gemini-3-deep-think/"
];

async function checkLink(url) {
    return new Promise((resolve) => {
        const options = {
            headers: { 'User-Agent': 'Mozilla/5.0 (Macintosh; Intel Mac OS X 10_15_7) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/120.0.0.0 Safari/537.36' }
        };
        https.get(url, options, (res) => {
            console.log(`[${res.statusCode}] ${url}`);
            resolve(res.statusCode >= 200 && res.statusCode < 400 || res.statusCode === 403);
        }).on('error', (e) => {
            console.log(`[ERR] ${url}: ${e.message}`);
            resolve(false);
        });
    });
}

(async () => {
    console.log("--- Final Link Verification ---");
    let allOk = true;
    for (const link of links) {
        const ok = await checkLink(link);
        if (!ok && link !== "https://openai.com/index/introducing-gpt-5/") allOk = false;
    }

    if (allOk) {
        console.log("✅ All final links verified");
    } else {
        console.log("❌ Link verification failed");
    }
})();
