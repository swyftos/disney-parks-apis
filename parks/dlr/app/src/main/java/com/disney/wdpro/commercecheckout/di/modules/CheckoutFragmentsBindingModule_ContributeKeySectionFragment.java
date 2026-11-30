package com.disney.wdpro.commercecheckout.di.modules;

import com.disney.wdpro.commercecheckout.ui.fragments.KeySectionFragment;
import dagger.android.b;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public abstract class CheckoutFragmentsBindingModule_ContributeKeySectionFragment {

    public interface KeySectionFragmentSubcomponent extends b<KeySectionFragment> {

        public interface Factory extends b.a<KeySectionFragment> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private CheckoutFragmentsBindingModule_ContributeKeySectionFragment() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(KeySectionFragmentSubcomponent.Factory factory);
}
