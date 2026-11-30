package com.disney.commerce.hkdlcommercelib.di;

import cl0.b;
import com.disney.commerce.hkdlcommercelib.features.mypurchase.list.MyPurchaseListFragment;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public abstract class CommerceFragmentBuilderModule_ContributesMyPurchaseListFragment {

    public interface MyPurchaseListFragmentSubcomponent extends b<MyPurchaseListFragment> {

        public interface Factory extends b.a<MyPurchaseListFragment> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private CommerceFragmentBuilderModule_ContributesMyPurchaseListFragment() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(MyPurchaseListFragmentSubcomponent.Factory factory);
}
