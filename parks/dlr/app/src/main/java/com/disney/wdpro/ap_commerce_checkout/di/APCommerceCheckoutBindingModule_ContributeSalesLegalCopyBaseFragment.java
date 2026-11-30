package com.disney.wdpro.ap_commerce_checkout.di;

import com.disney.wdpro.ap_commerce_checkout.fragments.SalesLegalCopyBaseFragment;
import dagger.android.b;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public abstract class APCommerceCheckoutBindingModule_ContributeSalesLegalCopyBaseFragment {

    public interface SalesLegalCopyBaseFragmentSubcomponent extends b<SalesLegalCopyBaseFragment> {

        public interface Factory extends b.a<SalesLegalCopyBaseFragment> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private APCommerceCheckoutBindingModule_ContributeSalesLegalCopyBaseFragment() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(SalesLegalCopyBaseFragmentSubcomponent.Factory factory);
}
