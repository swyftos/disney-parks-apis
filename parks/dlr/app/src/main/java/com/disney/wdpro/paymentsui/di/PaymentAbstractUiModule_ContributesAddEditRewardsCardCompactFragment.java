package com.disney.wdpro.paymentsui.di;

import com.disney.wdpro.paymentsui.fragments.AddEditRewardsCardCompactFragment;
import dagger.android.b;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
public abstract class PaymentAbstractUiModule_ContributesAddEditRewardsCardCompactFragment {

    public interface AddEditRewardsCardCompactFragmentSubcomponent extends b<AddEditRewardsCardCompactFragment> {

        public interface Factory extends b.a<AddEditRewardsCardCompactFragment> {
            /* synthetic */ b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private PaymentAbstractUiModule_ContributesAddEditRewardsCardCompactFragment() {
    }

    abstract b.a<?> bindAndroidInjectorFactory(AddEditRewardsCardCompactFragmentSubcomponent.Factory factory);
}
