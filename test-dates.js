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

    // Slide 1 should now specificy Oct 2025
    // Go to next slide (idx 1)
    await page.keyboard.press('ArrowRight');
    await page.waitForTimeout(500);

    const slide1Title = await page.textContent('h1.detail-title');
    console.log('Slide 1 Title:', slide1Title);

    if (slide1Title.includes('Oct 2025') || slide1Title.includes('October 2025')) {
        console.log('✅ Slide 1 updated to October');
    } else {
        console.log('❌ Slide 1 NOT updated');
    }

    // Go to Delta Experiment slide (Slide 4, index 4)
    // Currently at index 1. Need 3 more rights.
    for (let i = 0; i < 3; i++) {
        await page.keyboard.press('ArrowRight');
        await page.waitForTimeout(200);
    }
    await page.waitForTimeout(500);

    const slide4Title = await page.textContent('h1.detail-title');
    console.log('Slide 4 Title:', slide4Title); // Should be "The Delta Experiment"

    const slide4Content = await page.textContent('.detail-body');
    console.log('Slide 4 Content excerpt:', slide4Content.substring(0, 100));

    if (slide4Content.includes('October 2025')) {
        console.log('✅ Slide 4 content updated to October');
    } else {
        console.log('❌ Slide 4 content NOT updated');
    }

    await browser.close();
})();
