package com.disney.wdpro.commercecheckout.di.modules;

import com.disney.wdpro.commercecheckout.ui.fragments.ViewAndSignAgreementFragment;
import dagger.android.b;

/* JADX INFO: loaded from: classes35.dex */
public abstract class CheckoutFragmentsBindingModule_ContributeViewAndSignAgreementFragment {

    public interface ViewAndSignAgreementFragmentSubcomponent extends b<ViewAndSignAgreementFragment> {

        public interface Factory extends b.a<ViewAndSignAgreementFragment> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private CheckoutFragmentsBindingModule_ContributeViewAndSignAgreementFragment() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(ViewAndSignAgreementFragmentSubcomponent.Factory factory);
}
