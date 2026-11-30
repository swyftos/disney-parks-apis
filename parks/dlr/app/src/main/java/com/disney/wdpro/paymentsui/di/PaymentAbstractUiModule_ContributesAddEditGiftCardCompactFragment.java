package com.disney.wdpro.paymentsui.di;

import com.disney.wdpro.paymentsui.fragments.AddEditGiftCardCompactFragment;
import dagger.android.b;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public abstract class PaymentAbstractUiModule_ContributesAddEditGiftCardCompactFragment {

    public interface AddEditGiftCardCompactFragmentSubcomponent extends b<AddEditGiftCardCompactFragment> {

        public interface Factory extends b.a<AddEditGiftCardCompactFragment> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private PaymentAbstractUiModule_ContributesAddEditGiftCardCompactFragment() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(AddEditGiftCardCompactFragmentSubcomponent.Factory factory);
}
