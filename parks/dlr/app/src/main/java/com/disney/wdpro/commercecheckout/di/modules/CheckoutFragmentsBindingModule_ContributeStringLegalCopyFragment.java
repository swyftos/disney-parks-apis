package com.disney.wdpro.commercecheckout.di.modules;

import com.disney.wdpro.commercecheckout.ui.fragments.StringLegalCopyFragment;
import dagger.android.b;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public abstract class CheckoutFragmentsBindingModule_ContributeStringLegalCopyFragment {

    public interface StringLegalCopyFragmentSubcomponent extends b<StringLegalCopyFragment> {

        public interface Factory extends b.a<StringLegalCopyFragment> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private CheckoutFragmentsBindingModule_ContributeStringLegalCopyFragment() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(StringLegalCopyFragmentSubcomponent.Factory factory);
}
