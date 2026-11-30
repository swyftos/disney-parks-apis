package com.disney.wdpro.family_and_friends_ui.di;

import com.disney.wdpro.family_and_friends_ui.ui.fragment.FriendAvatarTaxonomySelectorFragment;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public abstract class FriendsUIInjectorModule_ContributeFriendAvatarTaxonomySelectorFragment {

    public interface FriendAvatarTaxonomySelectorFragmentSubcomponent extends dagger.android.b<FriendAvatarTaxonomySelectorFragment> {

        public interface Factory extends dagger.android.b.a<FriendAvatarTaxonomySelectorFragment> {
            /* synthetic */ dagger.android.b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private FriendsUIInjectorModule_ContributeFriendAvatarTaxonomySelectorFragment() {
    }

    abstract dagger.android.b.a<?> bindAndroidInjectorFactory(FriendAvatarTaxonomySelectorFragmentSubcomponent.Factory factory);
}
