package com.disney.commerce.hkdlcommercelib.di;

import cl0.b;
import com.disney.commerce.hkdlcommercelib.features.dpa.detail.DPASectionDetailFragment;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public abstract class CommerceFragmentBuilderModule_ContributesDpaSectionDetailFragment {

    public interface DPASectionDetailFragmentSubcomponent extends b<DPASectionDetailFragment> {

        public interface Factory extends b.a<DPASectionDetailFragment> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private CommerceFragmentBuilderModule_ContributesDpaSectionDetailFragment() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(DPASectionDetailFragmentSubcomponent.Factory factory);
}
