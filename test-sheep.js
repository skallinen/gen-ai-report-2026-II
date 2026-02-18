const { chromium } = require('playwright');

(async () => {
    const browser = await chromium.launch();
    const page = await browser.newPage({ viewport: { width: 1920, height: 1080 } });

    console.log('--- Loading page ---');
    await page.goto('http://localhost:8088', { waitUntil: 'networkidle' });
    await page.waitForTimeout(2000);

    // Enter workshop mode
    console.log('--- Entering workshop mode ---');
    await page.keyboard.press('w');
    await page.waitForTimeout(1000);

    // Navigate to slide 5 (The Vision/Metaphor)
    // 0 is start. Slide 5 is index 5?
    // Let's navigate until we find "The Metaphor"

    let found = false;
    for (let i = 0; i < 10; i++) {
        const content = await page.textContent('.slide');
        if (content.includes('The Metaphor')) {
            found = true;
            console.log('✅ Found slide with "The Metaphor"');
            break;
        }
        await page.keyboard.press('ArrowRight');
        await page.waitForTimeout(200);
    }

    if (found) {
        // Check for image
        const img = await page.$('img[src="shearing-sheep.avif"]');
        if (img) {
            console.log('✅ Found sheep image');
            const isVisible = await img.isVisible();
            console.log('Image visible:', isVisible);
        } else {
            console.log('❌ Image NOT found');
        }

        // Check for caption
        const caption = await page.textContent('p.dim');
        if (caption && caption.includes('Guardian')) {
            console.log('✅ Found caption:', caption);
        } else {
            console.log('❌ Caption NOT found or different');
            // Helper to see what p.dims are there
            const captions = await page.$$eval('p.dim', els => els.map(e => e.innerText));
            console.log('Available captions:', captions);
        }

        await page.screenshot({ path: 'screenshots/v5-sheep-image.png', fullPage: false });

    } else {
        console.log('❌ Could not find "The Metaphor" section');
    }

    await browser.close();
})();
