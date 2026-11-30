package com.disney.wdpro.commerce_hybrid_ui.enchanting_extras.di;

import com.disney.wdpro.commerce_hybrid_ui.enchanting_extras.fragment.EnchantingExtrasFragment;
import dagger.android.b;

/* JADX INFO: loaded from: classes35.dex */
public abstract class EnchantingExtrasBindingModule_ContributeEnchantingExtrasFragment {

    public interface EnchantingExtrasFragmentSubcomponent extends b<EnchantingExtrasFragment> {

        public interface Factory extends b.a<EnchantingExtrasFragment> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private EnchantingExtrasBindingModule_ContributeEnchantingExtrasFragment() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(EnchantingExtrasFragmentSubcomponent.Factory factory);
}
