package com.disney.wdpro.paymentsui.di;

import com.disney.wdpro.paymentsui.fragments.AddEditRewardsCardFragment;
import dagger.android.b;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public abstract class PaymentAbstractUiModule_ContributesAddEditRewardsCardFragment {

    public interface AddEditRewardsCardFragmentSubcomponent extends b<AddEditRewardsCardFragment> {

        public interface Factory extends b.a<AddEditRewardsCardFragment> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private PaymentAbstractUiModule_ContributesAddEditRewardsCardFragment() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(AddEditRewardsCardFragmentSubcomponent.Factory factory);
}
