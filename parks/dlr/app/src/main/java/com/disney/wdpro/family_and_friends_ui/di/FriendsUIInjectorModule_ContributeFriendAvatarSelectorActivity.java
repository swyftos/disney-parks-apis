package com.disney.wdpro.family_and_friends_ui.di;

import com.disney.wdpro.family_and_friends_ui.ui.activity.FriendAvatarSelectorActivity;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public abstract class FriendsUIInjectorModule_ContributeFriendAvatarSelectorActivity {

    public interface FriendAvatarSelectorActivitySubcomponent extends dagger.android.b<FriendAvatarSelectorActivity> {

        public interface Factory extends dagger.android.b.a<FriendAvatarSelectorActivity> {
            /* synthetic */ dagger.android.b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private FriendsUIInjectorModule_ContributeFriendAvatarSelectorActivity() {
    }

    abstract dagger.android.b.a<?> bindAndroidInjectorFactory(FriendAvatarSelectorActivitySubcomponent.Factory factory);
}
