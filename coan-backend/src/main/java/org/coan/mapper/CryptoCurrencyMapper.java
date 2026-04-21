package org.coan.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import org.coan.pojo.CryptoCurrency;

import java.util.List;

@Mapper
public interface CryptoCurrencyMapper extends BaseMapper<CryptoCurrency> {
    @Select("select * from tb_wallet where userId = #{id}")
    List<CryptoCurrency> findCryptoByUserId(long id);

    @Select("select * from tb_wallet where userId = #{id} and currency = #{name}")
    CryptoCurrency findCryptoByKey(long id, String name);

}
