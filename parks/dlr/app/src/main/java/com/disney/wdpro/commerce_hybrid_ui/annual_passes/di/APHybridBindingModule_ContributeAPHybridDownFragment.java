package com.disney.wdpro.commerce_hybrid_ui.annual_passes.di;

import com.disney.wdpro.commerce_hybrid_ui.annual_passes.fragments.APHybridDownFragment;
import dagger.android.b;

/* JADX INFO: loaded from: dlr-dex\classes31.dex */
public abstract class APHybridBindingModule_ContributeAPHybridDownFragment {

    public interface APHybridDownFragmentSubcomponent extends b<APHybridDownFragment> {

        public interface Factory extends b.a<APHybridDownFragment> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private APHybridBindingModule_ContributeAPHybridDownFragment() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(APHybridDownFragmentSubcomponent.Factory factory);
}
