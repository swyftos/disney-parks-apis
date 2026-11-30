package com.disney.wdpro.family_and_friends_ui.di;

import com.disney.wdpro.family_and_friends_ui.ui.fragment.FriendLandingFragment;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public abstract class FriendsUIInjectorModule_ContributeFriendLandingFragment {

    public interface FriendLandingFragmentSubcomponent extends dagger.android.b<FriendLandingFragment> {

        public interface Factory extends dagger.android.b.a<FriendLandingFragment> {
            /* synthetic */ dagger.android.b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private FriendsUIInjectorModule_ContributeFriendLandingFragment() {
    }

    abstract dagger.android.b.a<?> bindAndroidInjectorFactory(FriendLandingFragmentSubcomponent.Factory factory);
}
