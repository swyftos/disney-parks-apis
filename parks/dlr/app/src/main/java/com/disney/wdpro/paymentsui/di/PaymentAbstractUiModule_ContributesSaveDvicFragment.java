package com.disney.wdpro.paymentsui.di;

import com.disney.wdpro.paymentsui.fragments.SaveDvicFragment;
import dagger.android.b;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public abstract class PaymentAbstractUiModule_ContributesSaveDvicFragment {

    public interface SaveDvicFragmentSubcomponent extends b<SaveDvicFragment> {

        public interface Factory extends b.a<SaveDvicFragment> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private PaymentAbstractUiModule_ContributesSaveDvicFragment() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(SaveDvicFragmentSubcomponent.Factory factory);
}
