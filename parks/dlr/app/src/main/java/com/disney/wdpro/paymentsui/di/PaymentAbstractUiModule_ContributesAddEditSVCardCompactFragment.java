package com.disney.wdpro.paymentsui.di;

import com.disney.wdpro.paymentsui.fragments.AddEditSVCardCompactFragment;
import dagger.android.b;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public abstract class PaymentAbstractUiModule_ContributesAddEditSVCardCompactFragment {

    public interface AddEditSVCardCompactFragmentSubcomponent extends b<AddEditSVCardCompactFragment> {

        public interface Factory extends b.a<AddEditSVCardCompactFragment> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private PaymentAbstractUiModule_ContributesAddEditSVCardCompactFragment() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(AddEditSVCardCompactFragmentSubcomponent.Factory factory);
}
