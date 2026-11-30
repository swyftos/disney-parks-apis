package com.disney.wdpro.commercecheckout.di.modules;

import com.disney.wdpro.commercecheckout.ui.fragments.SalesLegalCopyBaseFragment;
import dagger.android.b;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public abstract class CheckoutFragmentsBindingModule_ContributeSalesLegalCopyBaseFragment {

    public interface SalesLegalCopyBaseFragmentSubcomponent extends b<SalesLegalCopyBaseFragment> {

        public interface Factory extends b.a<SalesLegalCopyBaseFragment> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private CheckoutFragmentsBindingModule_ContributeSalesLegalCopyBaseFragment() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(SalesLegalCopyBaseFragmentSubcomponent.Factory factory);
}
