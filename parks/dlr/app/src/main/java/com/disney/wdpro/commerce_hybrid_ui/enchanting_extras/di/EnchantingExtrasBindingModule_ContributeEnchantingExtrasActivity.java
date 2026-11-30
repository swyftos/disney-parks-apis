package com.disney.wdpro.commerce_hybrid_ui.enchanting_extras.di;

import com.disney.wdpro.commerce_hybrid_ui.enchanting_extras.activities.EnchantingExtrasActivity;
import dagger.android.b;

/* JADX INFO: loaded from: dlr-dex\classes31.dex */
public abstract class EnchantingExtrasBindingModule_ContributeEnchantingExtrasActivity {

    public interface EnchantingExtrasActivitySubcomponent extends b<EnchantingExtrasActivity> {

        public interface Factory extends b.a<EnchantingExtrasActivity> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private EnchantingExtrasBindingModule_ContributeEnchantingExtrasActivity() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(EnchantingExtrasActivitySubcomponent.Factory factory);
}
