package org.coan.service;

import org.coan.crawler.Crawler;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

//@SpringBootTest
public class CrawlerTest {
//    @Autowired
    private Crawler crawler;

//    @Test
    public void testCrawl() {
        crawler.crawlCoin();
    }

//    @Test
    public void testCrawlSectors() {
        crawler.crawlSectorList();
    }

//    @Test
//    public void testCrawlNews() {
//        crawler.crawlNews();
//    }
//
//    @Test
//    public void testCrawlNewsContent() {
//        crawler.crawlNewsContent();
//    }
}
