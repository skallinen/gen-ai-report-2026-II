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

    // Find Gemini 3 Deep Think event
    const titles = await page.$$eval('.node-title', nodes => nodes.map(n => n.innerText));
    const geminiIndex = titles.findIndex(t => t.includes('Gemini 3 Deep Think'));

    console.log('Gemini 3 Deep Think event found index:', geminiIndex);

    if (geminiIndex !== -1) {
        console.log('✅ Gemini 3 Deep Think event exists on timeline');

        // Click it
        const nodes = await page.$$('.timeline-node');
        await nodes[geminiIndex].click();
        await page.waitForTimeout(500);

        // Check detail
        const detailTitle = await page.textContent('.detail-title');
        console.log('Detail title:', detailTitle);

        const detailBody = await page.textContent('.detail-body');
        console.log('Detail body:', detailBody.substring(0, 100) + '...');

        if (detailBody.includes('Codeforces') && detailBody.includes('IMO 2025')) {
            console.log('✅ Detail text matches requirements (Codeforces & IMO)');
        } else {
            console.log('❌ Detail text missing key info', detailBody);
        }

        await page.screenshot({ path: 'screenshots/v6-gemini-event.png', fullPage: false });
    } else {
        console.log('❌ Gemini 3 event NOT found');
    }

    await browser.close();
})();
