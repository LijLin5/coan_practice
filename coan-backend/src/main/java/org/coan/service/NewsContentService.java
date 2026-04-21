package org.coan.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import org.coan.mapper.CoanNewsContentMapper;
import org.coan.pojo.CoanNewsContent;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class NewsContentService {

    @Autowired
    private CoanNewsContentMapper newsContentMapper;

    public CoanNewsContent getContentByUrl(String url) {
        QueryWrapper<CoanNewsContent> qw = new QueryWrapper<>();
        qw.lambda().eq(CoanNewsContent::getUrl, url);
        return newsContentMapper.selectOne(qw);
    }

    public void addNewsContent(CoanNewsContent coanNews) {
        newsContentMapper.insert(coanNews);
    }

    public CoanNewsContent deleteNewsContent(String url) {
        CoanNewsContent coanNews = new CoanNewsContent();
        coanNews.setUrl(url);
        newsContentMapper.deleteById(coanNews);
        return coanNews;
    }


}
