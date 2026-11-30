package com.disney.commerce.hkdlcommercelib.di;

import cl0.b;
import com.disney.commerce.hkdlcommercelib.features.mypurchase.list.MyPurchasePagerFragment;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public abstract class CommerceFragmentBuilderModule_ContributesMyPurchasePagerFragment {

    public interface MyPurchasePagerFragmentSubcomponent extends b<MyPurchasePagerFragment> {

        public interface Factory extends b.a<MyPurchasePagerFragment> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private CommerceFragmentBuilderModule_ContributesMyPurchasePagerFragment() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(MyPurchasePagerFragmentSubcomponent.Factory factory);
}
