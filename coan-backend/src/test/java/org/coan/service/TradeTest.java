package org.coan.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.coan.pojo.CoanTrade;
import org.coan.pojo.CoanUser;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class TradeTest {
    @Autowired
    private TradeService tradeService;

    @Test
    public void testGetAll() {
        CoanUser coanUser = new CoanUser();
        coanUser.setId(55L);
        short b = 0;
        //Page<CoanTrade> a = tradeService.getTradePageByUserAndState(coanUser, b, 0, 1);
        //System.out.println(a.getRecords());
    }

}
