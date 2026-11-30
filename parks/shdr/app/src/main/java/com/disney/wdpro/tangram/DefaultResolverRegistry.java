package com.disney.wdpro.tangram;

import android.view.View;
import com.disney.wdpro.tangram.dataparser.concrete.BaseCardBinderResolver;
import com.disney.wdpro.tangram.dataparser.concrete.BaseCellBinder;
import com.disney.wdpro.tangram.dataparser.concrete.BaseCellBinderResolver;
import com.disney.wdpro.tangram.dataparser.concrete.Card;
import com.disney.wdpro.tangram.dataparser.concrete.CardResolver;
import com.disney.wdpro.tangram.structure.BaseCell;
import com.disney.wdpro.tangram.structure.viewcreator.ViewHolderCreator;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public class DefaultResolverRegistry {
    final BaseCardBinderResolver mDefaultCardBinderResolver;
    final CardResolver mDefaultCardResolver;
    final BaseCellBinderResolver mDefaultCellBinderResolver;
    MVHelper mMVHelper;
    ConcurrentHashMap<String, ViewHolderCreator> viewHolderMap;

    public DefaultResolverRegistry() {
        CardResolver cardResolver = new CardResolver();
        this.mDefaultCardResolver = cardResolver;
        this.mDefaultCellBinderResolver = new BaseCellBinderResolver();
        this.mDefaultCardBinderResolver = new BaseCardBinderResolver(cardResolver);
        this.viewHolderMap = new ConcurrentHashMap<>(64);
    }

    public MVHelper getMVHelper() {
        return this.mMVHelper;
    }

    public void registerCard(String str, Class<? extends Card> cls) {
        this.mDefaultCardResolver.register(str, cls);
    }

    public <V extends View> void registerCell(String str, Class<V> cls) {
        if (this.viewHolderMap.get(str) == null) {
            this.mDefaultCellBinderResolver.register(str, new BaseCellBinder(cls, this.mMVHelper));
        } else {
            this.mDefaultCellBinderResolver.register(str, new BaseCellBinder(this.viewHolderMap.get(str), this.mMVHelper));
        }
        this.mMVHelper.getMvResolver().register(str, cls);
    }

    public <V extends View> void registerCell(String str, Class<? extends BaseCell> cls, Class<V> cls2) {
        registerCell(str, cls2);
        this.mMVHelper.getMvResolver().registerCompatible(str, cls);
    }

    public void setMVHelper(MVHelper mVHelper) {
        this.mMVHelper = mVHelper;
    }
}
