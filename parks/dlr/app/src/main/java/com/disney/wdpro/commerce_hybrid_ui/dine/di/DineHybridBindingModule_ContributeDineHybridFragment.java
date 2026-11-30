package com.disney.wdpro.commerce_hybrid_ui.dine.di;

import com.disney.wdpro.commerce_hybrid_ui.dine.fragments.DineHybridFragment;
import dagger.android.b;

/* JADX INFO: loaded from: dlr-dex\classes31.dex */
public abstract class DineHybridBindingModule_ContributeDineHybridFragment {

    public interface DineHybridFragmentSubcomponent extends b<DineHybridFragment> {

        public interface Factory extends b.a<DineHybridFragment> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private DineHybridBindingModule_ContributeDineHybridFragment() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(DineHybridFragmentSubcomponent.Factory factory);
}
