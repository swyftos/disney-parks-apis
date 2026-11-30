package com.disney.wdpro.family_and_friends_ui.di;

import com.disney.wdpro.family_and_friends_ui.profile.activity.ProfileTabPaymentMethodFragment;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public abstract class FriendsUIInjectorModule_ContributeProfileTabPaymentMethodFragment {

    public interface ProfileTabPaymentMethodFragmentSubcomponent extends dagger.android.b<ProfileTabPaymentMethodFragment> {

        public interface Factory extends dagger.android.b.a<ProfileTabPaymentMethodFragment> {
            /* synthetic */ dagger.android.b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private FriendsUIInjectorModule_ContributeProfileTabPaymentMethodFragment() {
    }

    abstract dagger.android.b.a<?> bindAndroidInjectorFactory(ProfileTabPaymentMethodFragmentSubcomponent.Factory factory);
}
