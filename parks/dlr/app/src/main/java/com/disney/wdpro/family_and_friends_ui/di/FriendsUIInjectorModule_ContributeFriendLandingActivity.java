package com.disney.wdpro.family_and_friends_ui.di;

import com.disney.wdpro.family_and_friends_ui.ui.activity.FriendLandingActivity;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public abstract class FriendsUIInjectorModule_ContributeFriendLandingActivity {

    public interface FriendLandingActivitySubcomponent extends dagger.android.b<FriendLandingActivity> {

        public interface Factory extends dagger.android.b.a<FriendLandingActivity> {
            /* synthetic */ dagger.android.b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private FriendsUIInjectorModule_ContributeFriendLandingActivity() {
    }

    abstract dagger.android.b.a<?> bindAndroidInjectorFactory(FriendLandingActivitySubcomponent.Factory factory);
}
