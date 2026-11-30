package com.disney.commerce.hkdlcommercelib.di;

import cl0.b;
import com.disney.commerce.hkdlcommercelib.features.base.BasePagerFragment;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public abstract class CommerceFragmentBuilderModule_ContributesBasePagerFragment {

    public interface BasePagerFragmentSubcomponent extends b<BasePagerFragment> {

        public interface Factory extends b.a<BasePagerFragment> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private CommerceFragmentBuilderModule_ContributesBasePagerFragment() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(BasePagerFragmentSubcomponent.Factory factory);
}
