const { chromium } = require('playwright');

(async () => {
    const browser = await chromium.launch();
    const page = await browser.newPage({ viewport: { width: 1920, height: 1080 } });

    console.log('--- Loading page ---');
    await page.goto('http://localhost:8088', { waitUntil: 'networkidle' });
    await page.waitForTimeout(2000);

    // Navigate to timeline
    await page.keyboard.press('ArrowRight');
    await page.waitForTimeout(500);

    // Check for the new event node
    const titles = await page.$$eval('.node-title', nodes => nodes.map(n => n.innerText));
    const spotifyEventIndex = titles.findIndex(t => t.includes('Spotify Zero Code'));

    console.log('Spotify event found index:', spotifyEventIndex);

    if (spotifyEventIndex !== -1) {
        console.log('✅ Spotify event exists on timeline');

        // Click it
        const nodes = await page.$$('.timeline-node');
        await nodes[spotifyEventIndex].click();
        await page.waitForTimeout(500);

        // Check detail
        const detailTitle = await page.textContent('.detail-title');
        console.log('Detail title:', detailTitle);

        const detailBody = await page.textContent('.detail-body');
        console.log('Detail text includes "Honk":', detailBody.includes('Honk'));

        await page.screenshot({ path: 'screenshots/v4-spotify-event.png', fullPage: false });
    } else {
        console.log('❌ Spotify event NOT found');
    }

    await browser.close();
})();
