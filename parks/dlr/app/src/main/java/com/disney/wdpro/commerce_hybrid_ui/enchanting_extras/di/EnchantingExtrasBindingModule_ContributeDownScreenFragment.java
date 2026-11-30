package com.disney.wdpro.commerce_hybrid_ui.enchanting_extras.di;

import com.disney.wdpro.commerce_hybrid_ui.enchanting_extras.fragment.EnchantingExtrasDownScreenFragment;
import dagger.android.b;

/* JADX INFO: loaded from: dlr-dex\classes31.dex */
public abstract class EnchantingExtrasBindingModule_ContributeDownScreenFragment {

    public interface EnchantingExtrasDownScreenFragmentSubcomponent extends b<EnchantingExtrasDownScreenFragment> {

        public interface Factory extends b.a<EnchantingExtrasDownScreenFragment> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private EnchantingExtrasBindingModule_ContributeDownScreenFragment() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(EnchantingExtrasDownScreenFragmentSubcomponent.Factory factory);
}
