package com.disney.wdpro.family_and_friends_ui.di;

import com.disney.wdpro.family_and_friends_ui.ui.fragment.FriendAvatarSelectorFragment;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public abstract class FriendsUIInjectorModule_ContributeFriendAvatarSelectorFragment {

    public interface FriendAvatarSelectorFragmentSubcomponent extends dagger.android.b<FriendAvatarSelectorFragment> {

        public interface Factory extends dagger.android.b.a<FriendAvatarSelectorFragment> {
            /* synthetic */ dagger.android.b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private FriendsUIInjectorModule_ContributeFriendAvatarSelectorFragment() {
    }

    abstract dagger.android.b.a<?> bindAndroidInjectorFactory(FriendAvatarSelectorFragmentSubcomponent.Factory factory);
}
