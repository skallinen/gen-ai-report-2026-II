const { chromium } = require('playwright');

(async () => {
    const browser = await chromium.launch();
    const page = await browser.newPage();

    page.on('console', msg => {
        if (msg.type() === 'error' || msg.type() === 'warning') {
            console.log(`[Browser ${msg.type().toUpperCase()}] ${msg.text()}`);
        }
    });
    page.on('pageerror', err => {
        console.log(`[Browser EXCEPTION] ${err.message}`);
    });

    try {
        await page.goto('http://localhost:8088');
        await page.waitForTimeout(2000);

        // 1. Check title
        const title = await page.title();
        console.log(`Page Title: ${title}`);

        // 2. Toggle Workshop Mode
        await page.keyboard.press('w');
        await page.waitForTimeout(500);
        let content = await page.content();

        if (content.includes("Workshop Agenda")) {
            console.log("[PASS] Entered Workshop Mode - Agenda Visible");
        } else {
            console.log("[FAIL] Workshop Mode Toggle Failed");
        }

        // 3. Navigate to Slide 1
        await page.keyboard.press('ArrowRight');
        await page.waitForTimeout(200);
        content = await page.content();
        if (content.includes("Internal View (Aug 2025)")) {
            console.log("[PASS] Navigated to Slide 1");
        } else {
            console.log("[FAIL] Navigation to Slide 1 Failed");
        }

        // 4. Navigate to Slide 2
        await page.keyboard.press('ArrowRight');
        await page.waitForTimeout(200);
        content = await page.content();
        if (content.includes("External Reality (Feb 2026)")) {
            console.log("[PASS] Navigated to Slide 2");
        } else {
            console.log("[FAIL] Navigation to Slide 2 Failed");
        }

        // 5. Navigate to Slide 3
        await page.keyboard.press('ArrowRight');
        await page.waitForTimeout(200);
        content = await page.content();
        if (content.includes("Strategic Takeaways")) {
            console.log("[PASS] Navigated to Slide 3");
        } else {
            console.log("[FAIL] Navigation to Slide 3 Failed");
        }

        // 6. Navigate to Slide 4 (Delta)
        await page.keyboard.press('ArrowRight');
        await page.waitForTimeout(200);
        content = await page.content();
        if (content.includes("The Delta Experiment")) {
            console.log("[PASS] Navigated to Slide 4 (Delta)");
            if (content.includes("Start Delta Experiment")) {
                console.log("[PASS] Link 'Start Delta Experiment' Found");
            } else {
                console.log("[FAIL] Link NOT Found");
            }
        } else {
            console.log("[FAIL] Navigation to Slide 4 Failed");
        }

        // 7. Navigate to Slide 5
        await page.keyboard.press('ArrowRight');
        await page.waitForTimeout(200);
        content = await page.content();
        if (content.includes("The Vision: Sharing Knowledge")) {
            console.log("[PASS] Navigated to Slide 5");
        } else {
            console.log("[FAIL] Navigation to Slide 5 Failed");
        }

        // 8. Navigate to Slide 6
        await page.keyboard.press('ArrowRight');
        await page.waitForTimeout(200);
        content = await page.content();
        if (content.includes("The Logistics")) {
            console.log("[PASS] Navigated to Slide 6");
            if (content.includes("Post-Summer Re-start")) {
                console.log("[PASS] Custom Table Content Found");
            } else {
                console.log("[FAIL] Custom Table Content NOT Found");
                console.log("DEBUG CONTENT START:");
                console.log(content);
                console.log("DEBUG CONTENT END");
            }
        } else {
            console.log("[FAIL] Navigation to Slide 6 Failed");
        }


    } catch (e) {
        console.error("Test Error:", e);
    }
    await browser.close();
})();
