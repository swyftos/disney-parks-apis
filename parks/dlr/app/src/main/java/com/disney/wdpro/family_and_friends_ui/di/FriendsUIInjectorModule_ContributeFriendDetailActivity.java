package com.disney.wdpro.family_and_friends_ui.di;

import com.disney.wdpro.family_and_friends_ui.ui.activity.FriendDetailActivity;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public abstract class FriendsUIInjectorModule_ContributeFriendDetailActivity {

    public interface FriendDetailActivitySubcomponent extends dagger.android.b<FriendDetailActivity> {

        public interface Factory extends dagger.android.b.a<FriendDetailActivity> {
            /* synthetic */ dagger.android.b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private FriendsUIInjectorModule_ContributeFriendDetailActivity() {
    }

    abstract dagger.android.b.a<?> bindAndroidInjectorFactory(FriendDetailActivitySubcomponent.Factory factory);
}
