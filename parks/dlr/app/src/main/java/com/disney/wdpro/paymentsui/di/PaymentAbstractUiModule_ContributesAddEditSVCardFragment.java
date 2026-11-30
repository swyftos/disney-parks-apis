package com.disney.wdpro.paymentsui.di;

import com.disney.wdpro.paymentsui.fragments.AddEditSVCardFragment;
import dagger.android.b;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public abstract class PaymentAbstractUiModule_ContributesAddEditSVCardFragment {

    public interface AddEditSVCardFragmentSubcomponent extends b<AddEditSVCardFragment> {

        public interface Factory extends b.a<AddEditSVCardFragment> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private PaymentAbstractUiModule_ContributesAddEditSVCardFragment() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(AddEditSVCardFragmentSubcomponent.Factory factory);
}
