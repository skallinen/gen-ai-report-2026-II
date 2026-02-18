const { chromium } = require('playwright');

(async () => {
    const browser = await chromium.launch();
    const page = await browser.newPage({ viewport: { width: 1920, height: 1080 } });

    console.log('--- Loading page ---');
    await page.goto('http://localhost:8088', { waitUntil: 'networkidle' });
    await page.waitForTimeout(2000);

    // Navigate to Timeline then to Conclusion
    // Timeline is view:timeline. Conclusion is view:conclusion.
    // From Start: Click Intro -> Timeline -> Conclusion.
    // Intro has onClick => next (timeline)

    await page.click('.slide--intro');
    await page.waitForTimeout(500);

    // Now on timeline. Click right arrow to go to conclusion?
    // navigate! :next on timeline goes to conclusion.

    await page.keyboard.press('ArrowRight');
    await page.waitForTimeout(500);

    // Check if we are on Synthesis
    const title = await page.textContent('h2');
    console.log('Current Title:', title);

    if (title === 'Synthesis') {
        console.log('✅ Reached Synthesis slide');

        // Click on the slide body (or a card)
        console.log('--- Clicking on Synthesis body ---');
        await page.click('.slide--conclusion');
        await page.waitForTimeout(1000);

        // Check title again
        const titleAfterClick = await page.textContent('h2');
        console.log('Title after click:', titleAfterClick);

        if (titleAfterClick === 'Synthesis') {
            console.log('✅ Stayed on Synthesis slide (Success)');
        } else {
            console.log('❌ Navigated away! (Failure)');
            console.log('New title:', titleAfterClick);
        }

    } else {
        console.log('❌ Did not reach Synthesis slide');
    }

    await browser.close();
})();
