package com.disney.commerce.hkdlcommercelib.di;

import cl0.b;
import com.disney.commerce.hkdlcommercelib.features.mypurchase.MyPurchaseActivity;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public abstract class CommerceActivityBuilderModule_ContributesMyPurchaseActivity {

    public interface MyPurchaseActivitySubcomponent extends b<MyPurchaseActivity> {

        public interface Factory extends b.a<MyPurchaseActivity> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private CommerceActivityBuilderModule_ContributesMyPurchaseActivity() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(MyPurchaseActivitySubcomponent.Factory factory);
}
