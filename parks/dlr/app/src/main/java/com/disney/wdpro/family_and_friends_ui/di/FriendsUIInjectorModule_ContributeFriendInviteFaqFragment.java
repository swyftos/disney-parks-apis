package com.disney.wdpro.family_and_friends_ui.di;

import com.disney.wdpro.family_and_friends_ui.ui.fragment.FriendInviteFaqFragment;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public abstract class FriendsUIInjectorModule_ContributeFriendInviteFaqFragment {

    public interface FriendInviteFaqFragmentSubcomponent extends dagger.android.b<FriendInviteFaqFragment> {

        public interface Factory extends dagger.android.b.a<FriendInviteFaqFragment> {
            /* synthetic */ dagger.android.b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private FriendsUIInjectorModule_ContributeFriendInviteFaqFragment() {
    }

    abstract dagger.android.b.a<?> bindAndroidInjectorFactory(FriendInviteFaqFragmentSubcomponent.Factory factory);
}
