package com.disney.wdpro.paymentsui.di;

import com.disney.wdpro.paymentsui.fragments.StoredValueFragment;
import dagger.android.b;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public abstract class PaymentAbstractUiModule_ContributesStoredValueFragment {

    public interface StoredValueFragmentSubcomponent extends b<StoredValueFragment> {

        public interface Factory extends b.a<StoredValueFragment> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private PaymentAbstractUiModule_ContributesStoredValueFragment() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(StoredValueFragmentSubcomponent.Factory factory);
}
