package com.disney.commerce.hkdlcommercelib.di;

import cl0.b;
import com.disney.commerce.hkdlcommercelib.features.base.BaseRecyclerViewFragment;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public abstract class CommerceFragmentBuilderModule_ContributesBaseRecyclerViewFragment {

    public interface BaseRecyclerViewFragmentSubcomponent extends b<BaseRecyclerViewFragment> {

        public interface Factory extends b.a<BaseRecyclerViewFragment> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private CommerceFragmentBuilderModule_ContributesBaseRecyclerViewFragment() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(BaseRecyclerViewFragmentSubcomponent.Factory factory);
}
