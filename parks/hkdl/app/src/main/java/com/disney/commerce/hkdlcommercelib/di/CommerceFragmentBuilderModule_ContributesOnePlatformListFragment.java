package com.disney.commerce.hkdlcommercelib.di;

import cl0.b;
import com.disney.commerce.hkdlcommercelib.features.oneplatform.list.OnePlatformListFragment;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public abstract class CommerceFragmentBuilderModule_ContributesOnePlatformListFragment {

    public interface OnePlatformListFragmentSubcomponent extends b<OnePlatformListFragment> {

        public interface Factory extends b.a<OnePlatformListFragment> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private CommerceFragmentBuilderModule_ContributesOnePlatformListFragment() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(OnePlatformListFragmentSubcomponent.Factory factory);
}
