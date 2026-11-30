package com.disney.wdpro.secommerce.di;

import com.disney.wdpro.secommerce.ui.fragments.LearnMoreFragment;
import dagger.android.b;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public abstract class SpecialEventCommerceBindingModule_ContributeLearnMoreFragment {

    public interface LearnMoreFragmentSubcomponent extends b<LearnMoreFragment> {

        public interface Factory extends b.a<LearnMoreFragment> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private SpecialEventCommerceBindingModule_ContributeLearnMoreFragment() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(LearnMoreFragmentSubcomponent.Factory factory);
}
