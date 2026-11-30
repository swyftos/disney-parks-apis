package com.disney.wdpro.family_and_friends_ui.di;

import com.disney.wdpro.family_and_friends_ui.profile.activity.ProfileTabPaymentMethodActivity;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public abstract class FriendsUIInjectorModule_ContributeProfileTabPaymentMethodActivity {

    public interface ProfileTabPaymentMethodActivitySubcomponent extends dagger.android.b<ProfileTabPaymentMethodActivity> {

        public interface Factory extends dagger.android.b.a<ProfileTabPaymentMethodActivity> {
            /* synthetic */ dagger.android.b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private FriendsUIInjectorModule_ContributeProfileTabPaymentMethodActivity() {
    }

    abstract dagger.android.b.a<?> bindAndroidInjectorFactory(ProfileTabPaymentMethodActivitySubcomponent.Factory factory);
}
