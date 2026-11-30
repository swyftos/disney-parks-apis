package com.disney.wdpro.ap_commerce_checkout.di;

import com.disney.wdpro.ap_commerce_checkout.fragments.StringLegalCopyFragment;
import dagger.android.b;

/* JADX INFO: loaded from: classes33.dex */
public abstract class APCommerceCheckoutBindingModule_ContributeStringLegalCopyFragment {

    public interface StringLegalCopyFragmentSubcomponent extends b<StringLegalCopyFragment> {

        public interface Factory extends b.a<StringLegalCopyFragment> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private APCommerceCheckoutBindingModule_ContributeStringLegalCopyFragment() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(StringLegalCopyFragmentSubcomponent.Factory factory);
}
