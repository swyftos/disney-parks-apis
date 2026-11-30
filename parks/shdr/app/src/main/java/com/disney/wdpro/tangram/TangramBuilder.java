package com.disney.wdpro.tangram;

import android.app.Application;
import android.content.Context;
import android.view.View;
import com.disney.wdpro.tangram.core.service.CoroutinesManager;
import com.disney.wdpro.tangram.core.service.PageDataManager;
import com.disney.wdpro.tangram.core.service.SourceDataManager;
import com.disney.wdpro.tangram.core.service.StyleDataManager;
import com.disney.wdpro.tangram.core.service.TabDataManager;
import com.disney.wdpro.tangram.core.service.imp.CoroutinesManagerImp;
import com.disney.wdpro.tangram.core.service.imp.DefaultPageManager;
import com.disney.wdpro.tangram.core.service.imp.DefaultSourceDataManager;
import com.disney.wdpro.tangram.core.service.imp.DefaultStyleDataManager;
import com.disney.wdpro.tangram.core.service.imp.DefaultTabManager;
import com.disney.wdpro.tangram.dataparser.DataParser;
import com.disney.wdpro.tangram.dataparser.IAdapterBuilder;
import com.disney.wdpro.tangram.dataparser.concrete.BaseCardBinderResolver;
import com.disney.wdpro.tangram.dataparser.concrete.BaseCellBinderResolver;
import com.disney.wdpro.tangram.dataparser.concrete.Card;
import com.disney.wdpro.tangram.dataparser.concrete.CardResolver;
import com.disney.wdpro.tangram.dataparser.concrete.PojoAdapterBuilder;
import com.disney.wdpro.tangram.dataparser.concrete.PojoDataParser;
import com.disney.wdpro.tangram.structure.BaseCell;
import com.disney.wdpro.tangram.util.TangramUtils;
import com.disney.wdpro.tangram.util.TangramViewMetrics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public class TangramBuilder {
    private static boolean printLog;

    public static final class InnerBuilder {
        private final Context mContext;
        private DataParser mDataParser;
        private final DefaultResolverRegistry mDefaultResolverRegistry;
        private final MVHelper mMVHelper;
        private final MVResolver mMVResolver;
        private IAdapterBuilder<Card, BaseCell> mPojoAdapterBuilder;

        public InnerBuilder(Context context, DefaultResolverRegistry defaultResolverRegistry) {
            this.mContext = context;
            this.mDefaultResolverRegistry = defaultResolverRegistry;
            MVHelper mVHelper = defaultResolverRegistry.getMVHelper();
            this.mMVHelper = mVHelper;
            this.mMVResolver = mVHelper.getMvResolver();
            this.mPojoAdapterBuilder = new PojoAdapterBuilder();
            this.mDataParser = new PojoDataParser();
        }

        public TangramEngine build() {
            TangramEngine tangramEngine = new TangramEngine(this.mContext, this.mDataParser, this.mPojoAdapterBuilder);
            tangramEngine.register(MVHelper.class, this.mMVHelper);
            tangramEngine.register(CardResolver.class, this.mDefaultResolverRegistry.mDefaultCardResolver);
            tangramEngine.register(BaseCellBinderResolver.class, this.mDefaultResolverRegistry.mDefaultCellBinderResolver);
            tangramEngine.register(BaseCardBinderResolver.class, this.mDefaultResolverRegistry.mDefaultCardBinderResolver);
            tangramEngine.register(SourceDataManager.class, DefaultSourceDataManager.INSTANCE);
            tangramEngine.register(StyleDataManager.class, DefaultStyleDataManager.INSTANCE);
            tangramEngine.register(PageDataManager.class, DefaultPageManager.INSTANCE);
            tangramEngine.register(TabDataManager.class, DefaultTabManager.INSTANCE);
            tangramEngine.register(CoroutinesManager.class, new CoroutinesManagerImp());
            this.mMVResolver.setServiceManager(tangramEngine);
            return tangramEngine;
        }

        public void registerCard(String str, Class<? extends Card> cls) {
            this.mDefaultResolverRegistry.registerCard(str, cls);
        }

        public <V extends View> void registerCell(String str, Class<? extends BaseCell<?>> cls, Class<V> cls2) {
            this.mDefaultResolverRegistry.registerCell(str, cls, cls2);
        }
    }

    public static void init(Application application) {
        if (application != null) {
            TangramViewMetrics.initWith(application.getApplicationContext());
            TangramUtils.init(application);
        }
    }

    public static void installDefaultRegistry(DefaultResolverRegistry defaultResolverRegistry) {
        defaultResolverRegistry.setMVHelper(new MVHelper(new MVResolver()));
    }

    public static boolean isPrintLog() {
        return printLog;
    }

    public static InnerBuilder newInnerBuilder(Context context) {
        DefaultResolverRegistry defaultResolverRegistry = new DefaultResolverRegistry();
        installDefaultRegistry(defaultResolverRegistry);
        return new InnerBuilder(context, defaultResolverRegistry);
    }
}
