package org.coan.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import org.coan.pojo.NFT;

import java.util.List;

@Mapper
public interface NFTMapper extends BaseMapper<NFT> {
    @Select("select * from tb_nft where owner = #{id}")
    List<NFT> findNFTByUserId(long id);

    @Select("select * from tb_nft where owner = #{id} and nft = #{name}")
    NFT findNFTByKey(long id, String name);
}
