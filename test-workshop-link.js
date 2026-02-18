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

    // Navigate to slide 6 (The Logistics)
    // 0 is start, so we need 6 nexts?
    // Let's check the title to be sure

    for (let i = 0; i < 6; i++) {
        await page.keyboard.press('ArrowRight');
        await page.waitForTimeout(200);
    }

    await page.waitForTimeout(1000);

    const title = await page.textContent('h1.detail-title');
    console.log('Current Slide Title:', title);

    if (title.includes('The Logistics')) {
        console.log('✅ Correct slide reached');

        // Check for the link
        const link = await page.$('a[href*="notion.so"]');
        if (link) {
            const href = await link.getAttribute('href');
            const text = await link.innerText();
            console.log('✅ Link found:', text, '->', href);

            if (href.includes('Shearing-Kowledge')) {
                console.log('✅ URL matches requested pattern');
            } else {
                console.log('❌ URL mismatch');
            }

        } else {
            console.log('❌ Link NOT found');
        }

        await page.screenshot({ path: 'screenshots/v5-workshop-link.png', fullPage: false });

    } else {
        console.log('❌ Wrong slide. Expected "The Logistics"');
    }

    await browser.close();
})();
