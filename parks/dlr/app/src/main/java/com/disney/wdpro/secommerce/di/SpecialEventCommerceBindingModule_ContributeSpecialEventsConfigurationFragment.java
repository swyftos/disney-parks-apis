package com.disney.wdpro.secommerce.di;

import com.disney.wdpro.secommerce.ui.fragments.SpecialEventsConfigurationFragment;
import dagger.android.b;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public abstract class SpecialEventCommerceBindingModule_ContributeSpecialEventsConfigurationFragment {

    public interface SpecialEventsConfigurationFragmentSubcomponent extends b<SpecialEventsConfigurationFragment> {

        public interface Factory extends b.a<SpecialEventsConfigurationFragment> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private SpecialEventCommerceBindingModule_ContributeSpecialEventsConfigurationFragment() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(SpecialEventsConfigurationFragmentSubcomponent.Factory factory);
}
