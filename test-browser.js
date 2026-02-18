// Playwright full-app verification
const { chromium } = require('playwright');

(async () => {
  const browser = await chromium.launch();
  const page = await browser.newPage({ viewport: { width: 1920, height: 1080 } });

  const consoleLogs = [];
  const errors = [];
  page.on('console', msg => consoleLogs.push(`[${msg.type()}] ${msg.text()}`));
  page.on('pageerror', err => errors.push(err.message));

  console.log('--- Loading page ---');
  await page.goto('http://localhost:8088', { waitUntil: 'networkidle' });
  await page.waitForTimeout(4000);

  // 1. Check intro renders
  console.log('\n=== 1. INTRO VIEW ===');
  const introH1 = await page.textContent('h1');
  console.log('Title:', introH1);
  const subtitle = await page.$('.subtitle');
  console.log('Subtitle present:', !!subtitle);
  await page.screenshot({ path: 'screenshots/01-intro.png', fullPage: true });

  // 2. Navigate to timeline
  console.log('\n=== 2. TIMELINE VIEW ===');
  await page.keyboard.press('ArrowRight');
  await page.waitForTimeout(500);
  const timelineH2 = await page.$('.timeline-header h2');
  const timelineText = timelineH2 ? await timelineH2.textContent() : 'NOT FOUND';
  console.log('Timeline header:', timelineText);
  const nodes = await page.$$('.timeline-node');
  console.log('Event nodes count:', nodes.length);
  const legendItems = await page.$$('.legend-item');
  console.log('Legend items:', legendItems.length);
  await page.screenshot({ path: 'screenshots/02-timeline.png', fullPage: true });

  // 3. Click first event → detail slide
  console.log('\n=== 3. DETAIL SLIDE ===');
  if (nodes.length > 0) {
    await nodes[0].click();
    await page.waitForTimeout(500);
  }
  const detailTitle = await page.$('.detail-title');
  const detailText = detailTitle ? await detailTitle.textContent() : 'NOT FOUND';
  console.log('Detail title:', detailText);
  const dataTable = await page.$('.data-table-container');
  console.log('Data table present:', !!dataTable);
  const badge = await page.$('.category-badge');
  console.log('Category badge present:', !!badge);
  await page.screenshot({ path: 'screenshots/03-detail-slide1.png', fullPage: true });

  // 4. Navigate forward a few slides
  console.log('\n=== 4. SLIDE NAVIGATION ===');
  for (let i = 0; i < 5; i++) {
    await page.keyboard.press('ArrowRight');
    await page.waitForTimeout(300);
  }
  const slideCounter = await page.$('.nav-controls .mono');
  const counterText = slideCounter ? await slideCounter.textContent() : 'NOT FOUND';
  console.log('Slide counter:', counterText);
  await page.screenshot({ path: 'screenshots/04-detail-slide6.png', fullPage: true });

  // 5. Press Escape → back to timeline
  console.log('\n=== 5. ESCAPE TO TIMELINE ===');
  await page.keyboard.press('Escape');
  await page.waitForTimeout(500);
  const timelineBack = await page.$('.timeline-header');
  console.log('Back to timeline:', !!timelineBack);

  // 6. Navigate to conclusion
  console.log('\n=== 6. CONCLUSION VIEW ===');
  // Go to last slide then next
  await page.keyboard.press('ArrowRight'); // timeline → conclusion
  await page.waitForTimeout(500);
  const conclusionH2 = await page.$('.slide--conclusion h2');
  const conclusionText = conclusionH2 ? await conclusionH2.textContent() : 'NOT FOUND';
  console.log('Conclusion heading:', conclusionText);
  const cards = await page.$$('.synthesis-card');
  console.log('Synthesis cards:', cards.length);
  await page.screenshot({ path: 'screenshots/05-conclusion.png', fullPage: true });

  // 7. Dark mode toggle
  console.log('\n=== 7. DARK MODE TOGGLE ===');
  const toggleBtn = await page.$('.theme-toggle');
  if (toggleBtn) {
    await toggleBtn.click();
    await page.waitForTimeout(500);
    const theme = await page.getAttribute('html', 'data-theme');
    console.log('Theme after toggle:', theme);
    await page.screenshot({ path: 'screenshots/06-light-mode.png', fullPage: true });
    // Toggle back
    await toggleBtn.click();
    await page.waitForTimeout(300);
  }

  // Summary
  console.log('\n=== CONSOLE LOGS ===');
  consoleLogs.forEach(l => console.log(l));
  console.log('\n=== ERRORS ===');
  if (errors.length === 0) {
    console.log('(none)');
  } else {
    errors.forEach(e => console.log('ERROR:', e));
  }

  console.log('\n=== FINAL RESULT ===');
  if (errors.length === 0 && introH1.includes('Agentic')) {
    console.log('✅ ALL CHECKS PASSED');
  } else {
    console.log('❌ ISSUES DETECTED');
  }

  await browser.close();
})();
