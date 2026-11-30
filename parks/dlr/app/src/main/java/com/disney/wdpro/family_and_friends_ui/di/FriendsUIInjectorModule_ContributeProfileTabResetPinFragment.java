package com.disney.wdpro.family_and_friends_ui.di;

import com.disney.wdpro.family_and_friends_ui.profile.activity.ProfileTabResetPinFragment;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public abstract class FriendsUIInjectorModule_ContributeProfileTabResetPinFragment {

    public interface ProfileTabResetPinFragmentSubcomponent extends dagger.android.b<ProfileTabResetPinFragment> {

        public interface Factory extends dagger.android.b.a<ProfileTabResetPinFragment> {
            /* synthetic */ dagger.android.b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private FriendsUIInjectorModule_ContributeProfileTabResetPinFragment() {
    }

    abstract dagger.android.b.a<?> bindAndroidInjectorFactory(ProfileTabResetPinFragmentSubcomponent.Factory factory);
}
