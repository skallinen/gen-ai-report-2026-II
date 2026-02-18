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

    // Navigate to finding "The Logistics" first, then "Group Work"
    let logisticsFound = false;
    let groupWorkFound = false;

    for (let i = 0; i < 20; i++) {
        const title = await page.textContent('h1.detail-title');
        if (title && title.includes('The Logistics')) {
            logisticsFound = true;
            console.log('✅ Found slide: The Logistics');
        }
        if (title && title.includes('Group Work: Best Practices')) {
            if (logisticsFound) {
                groupWorkFound = true;
                console.log('✅ Found slide: Group Work (AFTER Logistics)');
                break;
            } else {
                console.log('❌ Found Group Work BEFORE Logistics - Wrong Order');
                break;
            }
        }
        await page.keyboard.press('ArrowRight');
        await page.waitForTimeout(200);
    }

    if (groupWorkFound) {
        const content = await page.textContent('.detail-body');
        // Check key phrases
        if (content.includes('Context Control') && content.includes('The Guardrails') && content.includes('Miro Tip')) {
            console.log('✅ Content matches requirements (Phases + Tips)');
        } else {
            console.log('❌ Content missing key phrases');
        }

        await page.screenshot({ path: 'screenshots/v6-group-work.png', fullPage: false });
    } else {
        console.log('❌ Slide NOT found');
    }

    await browser.close();
})();
