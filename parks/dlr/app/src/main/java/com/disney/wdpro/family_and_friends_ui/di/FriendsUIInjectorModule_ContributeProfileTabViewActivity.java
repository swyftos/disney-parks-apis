package com.disney.wdpro.family_and_friends_ui.di;

import com.disney.wdpro.family_and_friends_ui.profile.activity.ProfileTabViewActivity;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public abstract class FriendsUIInjectorModule_ContributeProfileTabViewActivity {

    public interface ProfileTabViewActivitySubcomponent extends dagger.android.b<ProfileTabViewActivity> {

        public interface Factory extends dagger.android.b.a<ProfileTabViewActivity> {
            /* synthetic */ dagger.android.b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private FriendsUIInjectorModule_ContributeProfileTabViewActivity() {
    }

    abstract dagger.android.b.a<?> bindAndroidInjectorFactory(ProfileTabViewActivitySubcomponent.Factory factory);
}
