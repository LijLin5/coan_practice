package org.coan.service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.coan.mapper.CoinMapper;
import org.coan.mapper.CryptoCurrencyMapper;
import org.coan.mapper.GamePropertyMapper;
import org.coan.mapper.NFTMapper;
import org.coan.pojo.CoanTrade;
import org.coan.pojo.CryptoCurrency;
import org.coan.pojo.GameProperty;
import org.coan.pojo.NFT;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;

import static org.coan.enumeration.ItemTypeEnum.CRYPTO;
import static org.coan.enumeration.ItemTypeEnum.GAME;

@Service
public class WalletService {

    @Autowired
    private CryptoCurrencyMapper currencyMapper;

    @Autowired
    private NFTMapper nftMapper;

    @Autowired
    private GamePropertyMapper gamePropertyMapper;

    @Autowired
    private CoinMapper coinMapper;

    public double getWalletValueById(long id) {
        LambdaQueryWrapper<CryptoCurrency> lqw = new LambdaQueryWrapper<>();
        lqw.eq(CryptoCurrency::getUserId, id);
        List<CryptoCurrency> list = currencyMapper.selectList(lqw);
        double val = 0.0;
        for (CryptoCurrency currency : list) {
            double curVal = coinMapper.findProjectValue(currency.getCurrency());
            val += curVal * currency.getAmount();
        }
        return val;
    }

    public Page<CryptoCurrency> getCryptoPage(long id, int page, int size) {
        LambdaQueryWrapper<CryptoCurrency> lqw = new LambdaQueryWrapper<>();
        lqw.eq(CryptoCurrency::getUserId, id);
        return currencyMapper.selectPage(new Page<>(page, size), lqw);
    }

    public Page<NFT> getNFTPage(long id, int page, int size) {
        LambdaQueryWrapper<NFT> lqw = new LambdaQueryWrapper<>();
        lqw.eq(NFT::getOwner, id);
        return nftMapper.selectPage(new Page<>(page, size), lqw);
    }

    public Page<GameProperty> getGamePropertyPage(long id, int page, int size) {
        LambdaQueryWrapper<GameProperty> lqw = new LambdaQueryWrapper<>();
        lqw.eq(GameProperty::getOwner, id);
        return gamePropertyMapper.selectPage(new Page<>(page, size), lqw);
    }

    public boolean completeTrade(CoanTrade trade) {
        boolean flag = true;
        if (trade.getTgtType() == CRYPTO.getType()) {
            consumCrypto(trade.getBuyer(), trade.getTarget(), trade.getTgtAmount());
            earnCrypto(trade.getSeller(), trade.getTarget(), trade.getTgtAmount());
        } else if (trade.getTgtType() == GAME.getType()) {
            consumGame(trade.getBuyer(), trade.getTarget(), trade.getTgtAmount());
            earnGame(trade.getSeller(), trade.getTarget(), trade.getTgtAmount());
        } else {
            consumNFT(trade.getBuyer(), trade.getTarget(), trade.getTgtAmount());
            earnNFT(trade.getBuyer(), trade.getTarget(), trade.getSrcAmount());
        }
        if (trade.getSrcType() == GAME.getType()) {
            consumGame(trade.getSeller(), trade.getSource(), trade.getSrcAmount());
            earnGame(trade.getBuyer(), trade.getSource(), trade.getSrcAmount());
        } else if (trade.getSrcType() == CRYPTO.getType()) {
            consumCrypto(trade.getSeller(), trade.getSource(), trade.getSrcAmount());
            earnCrypto(trade.getBuyer(), trade.getSource(), trade.getSrcAmount());
        } else {
            consumNFT(trade.getSeller(), trade.getSource(), trade.getSrcAmount());
            earnNFT(trade.getBuyer(), trade.getSource(), trade.getSrcAmount());
        }
        return flag;
    }

    private boolean consumGame(long user, String item, double amount) {
        boolean flag = true;
        GameProperty gameProperty = gamePropertyMapper.findGamePropertyByKey(user, item);
        if (gameProperty.getAmount() == amount) {
            flag = gamePropertyMapper.deleteById(gameProperty) > 0;
        } else {
            gameProperty.setAmount(gameProperty.getAmount() - amount);
            flag = gamePropertyMapper.updateById(gameProperty) > 0;
        }
        return flag;
    }

    private boolean consumCrypto(long user, String item, double amount) {
        boolean flag = true;
        CryptoCurrency currency = currencyMapper.findCryptoByKey(user, item);
        if (currency.getAmount() == amount) {
            flag = currencyMapper.deleteById(currency) > 0;
        } else {
            currency.setAmount(currency.getAmount() - amount);
            flag = currencyMapper.updateById(currency) > 0;
        }
        return flag;
    }

    private boolean consumNFT(long user, String item, double amount) {

        boolean flag = true;
        NFT nft = nftMapper.findNFTByKey(user, item);
        if (nft.getAmount() == amount) {
            flag = nftMapper.deleteById(nft) > 0;
        } else {
            nft.setAmount(nft.getAmount() - amount);
            flag = nftMapper.updateById(nft) > 0;
        }
        return flag;
    }

    private boolean earnGame(long user, String item, double amount) {
        boolean flag = true;
        GameProperty gameProperty = gamePropertyMapper.findGamePropertyByKey(user, item);
        if (Objects.isNull(gameProperty)) {
            gameProperty = new GameProperty();
            gameProperty.setName(item);
            gameProperty.setOwner(user);
            gameProperty.setAmount(amount);
            flag = gamePropertyMapper.insert(gameProperty) > 0;
        } else {
            gameProperty.setAmount(gameProperty.getAmount() + amount);
            flag = gamePropertyMapper.updateById(gameProperty) > 0;
        }
        return flag;

    }

    private boolean earnNFT(long user, String item, double amount) {
        boolean flag = true;
        NFT nft = nftMapper.findNFTByKey(user, item);
        if (Objects.isNull(nft)) {
            nft = new NFT();
            nft.setNft(item);
            nft.setOwner(user);
            nft.setAmount(amount);
            flag = nftMapper.insert(nft) > 0;
        } else {
            nft.setAmount(nft.getAmount() + amount);
            flag = nftMapper.updateById(nft) > 0;
        }
        return flag;
    }

    private boolean earnCrypto(long user, String item, double amount) {
        boolean flag = true;
        CryptoCurrency currency = currencyMapper.findCryptoByKey(user, item);
        if (Objects.isNull(currency)) {
            currency = new CryptoCurrency();
            currency.setAmount(amount);
            currency.setUserId(user);
            currency.setCurrency(item);
            flag = currencyMapper.insert(currency) > 0;
        } else {
            currency.setAmount(currency.getAmount() + amount);
            flag = currencyMapper.updateById(currency) > 0;
        }
        return flag;
    }

}
