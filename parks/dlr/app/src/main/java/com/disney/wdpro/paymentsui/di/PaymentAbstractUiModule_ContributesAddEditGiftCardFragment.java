package com.disney.wdpro.paymentsui.di;

import com.disney.wdpro.paymentsui.fragments.AddEditGiftCardFragment;
import dagger.android.b;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public abstract class PaymentAbstractUiModule_ContributesAddEditGiftCardFragment {

    public interface AddEditGiftCardFragmentSubcomponent extends b<AddEditGiftCardFragment> {

        public interface Factory extends b.a<AddEditGiftCardFragment> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private PaymentAbstractUiModule_ContributesAddEditGiftCardFragment() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(AddEditGiftCardFragmentSubcomponent.Factory factory);
}
