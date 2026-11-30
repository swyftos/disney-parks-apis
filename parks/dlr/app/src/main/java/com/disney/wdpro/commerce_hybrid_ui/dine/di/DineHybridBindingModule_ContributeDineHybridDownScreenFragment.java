package com.disney.wdpro.commerce_hybrid_ui.dine.di;

import com.disney.wdpro.commerce_hybrid_ui.dine.fragments.DineHybridDownScreenFragment;
import dagger.android.b;

/* JADX INFO: loaded from: dlr-dex\classes31.dex */
public abstract class DineHybridBindingModule_ContributeDineHybridDownScreenFragment {

    public interface DineHybridDownScreenFragmentSubcomponent extends b<DineHybridDownScreenFragment> {

        public interface Factory extends b.a<DineHybridDownScreenFragment> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private DineHybridBindingModule_ContributeDineHybridDownScreenFragment() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(DineHybridDownScreenFragmentSubcomponent.Factory factory);
}
