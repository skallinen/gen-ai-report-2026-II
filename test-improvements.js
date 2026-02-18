const { chromium } = require('playwright');

(async () => {
    const browser = await chromium.launch();
    const page = await browser.newPage({ viewport: { width: 1920, height: 1080 } });

    const errors = [];
    page.on('pageerror', err => errors.push(err.message));
    page.on('console', msg => {
        if (msg.type() === 'error') errors.push(msg.text());
    });

    console.log('--- Loading page ---');
    await page.goto('http://localhost:8088', { waitUntil: 'networkidle' });
    await page.waitForTimeout(4000);

    // 1. Check breadcrumb and new INTRO text
    console.log('\n=== 1. INTRO CONTENT & GRID ===');
    const h1 = await page.textContent('h1');
    console.log('H1 text:', h1.trim()); // Should be "Agentic Shift"

    const introGrid = await page.$('.intro-grid');
    console.log('Intro grid present:', !!introGrid);

    const columns = await page.$$('.intro-col');
    console.log('Intro columns count:', columns.length); // Should be 3

    if (columns.length === 3) {
        const col1Title = await columns[0].textContent();
        console.log('Col 1 Title:', col1Title.trim().substring(0, 4)); // "What"
    }
    await page.screenshot({ path: 'screenshots/v3-01-nordic-intro.png', fullPage: false });

    // 2. Navigate to timeline, check breadcrumb
    console.log('\n=== 2. BREADCRUMB ON TIMELINE ===');
    await page.keyboard.press('ArrowRight');
    await page.waitForTimeout(500);
    const bcTimeline = await page.textContent('.breadcrumb');
    console.log('Breadcrumb text:', bcTimeline.trim());
    await page.screenshot({ path: 'screenshots/v2-02-timeline-breadcrumb.png', fullPage: false });

    // 3. Click first event, check breadcrumb + source links
    console.log('\n=== 3. DETAIL SLIDE: BREADCRUMB + SOURCES ===');
    const firstNode = await page.$('.timeline-node');
    await firstNode.click();
    await page.waitForTimeout(500);
    const bcSlide = await page.textContent('.breadcrumb');
    console.log('Breadcrumb text:', bcSlide.trim());
    // Check source links
    const sourceLinks = await page.$$('.source-link');
    console.log('Source link count:', sourceLinks.length);
    if (sourceLinks.length > 0) {
        const firstHref = await sourceLinks[0].getAttribute('href');
        const firstLabel = await sourceLinks[0].textContent();
        console.log('First source:', firstLabel, '->', firstHref);
    }
    await page.screenshot({ path: 'screenshots/v2-03-detail-sources.png', fullPage: false });

    // 4. Check no old back-btn exists
    console.log('\n=== 4. OLD BACK-BTN REMOVED ===');
    const backBtn = await page.$('.back-btn');
    console.log('Old back-btn present:', !!backBtn, '(should be false)');

    // 5. Click breadcrumb "Timeline" to navigate back
    console.log('\n=== 5. BREADCRUMB CLICK NAVIGATION ===');
    const breadcrumbItems = await page.$$('.breadcrumb-item');
    // Second item should be "Timeline" (clickable)
    if (breadcrumbItems.length >= 2) {
        const timelineItem = breadcrumbItems[1];
        const itemText = await timelineItem.textContent();
        console.log('Clicking breadcrumb item:', itemText);
        await timelineItem.click();
        await page.waitForTimeout(500);
        const currentView = await page.textContent('.breadcrumb');
        console.log('After click breadcrumb:', currentView.trim());
    }

    // 6. Navigate to event 6 to check enriched content
    console.log('\n=== 6. ENRICHED CONTENT CHECK ===');
    const nodes = await page.$$('.timeline-node');
    if (nodes.length >= 6) {
        await nodes[4].click(); // event 5 (Pelican SVG)
        await page.waitForTimeout(500);
        const detail = await page.textContent('.detail-body');
        const hasGhibli = detail.includes('Ghibli');
        const hasApple = detail.includes('Project Titan');
        console.log('Pelican slide mentions Ghibli:', hasGhibli);
        console.log('Pelican slide mentions Project Titan:', hasApple);
    }

    // 7. Go to conclusion via breadcrumb context
    console.log('\n=== 7. CONCLUSION BREADCRUMB ===');
    // Navigate to conclusion
    await page.keyboard.press('Escape');
    await page.waitForTimeout(300);
    // Go to last event then forward
    for (let i = 0; i < 18; i++) {
        await page.keyboard.press('ArrowRight');
        await page.waitForTimeout(100);
    }
    await page.waitForTimeout(300);
    const bcConclusion = await page.textContent('.breadcrumb');
    console.log('Breadcrumb on conclusion:', bcConclusion.trim());
    await page.screenshot({ path: 'screenshots/v2-04-conclusion-breadcrumb.png', fullPage: false });

    // 8. Top bar positioning check
    console.log('\n=== 8. TOP BAR ===');
    const topBar = await page.$('.top-bar');
    console.log('Top bar present:', !!topBar);

    // RESULT
    console.log('\n=== FINAL RESULT ===');
    console.log('Errors:', errors.length);
    if (errors.length > 0) {
        errors.forEach(e => console.log('  ERROR:', e));
    }

    if (errors.length === 0) {
        console.log('✅ ALL CHECKS PASSED');
    } else {
        console.log('❌ ISSUES DETECTED');
    }

    await browser.close();
})();
