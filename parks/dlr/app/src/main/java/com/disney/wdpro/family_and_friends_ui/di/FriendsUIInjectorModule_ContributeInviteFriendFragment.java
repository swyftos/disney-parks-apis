package com.disney.wdpro.family_and_friends_ui.di;

import com.disney.wdpro.family_and_friends_ui.ui.fragment.InviteFriendFragment;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public abstract class FriendsUIInjectorModule_ContributeInviteFriendFragment {

    public interface InviteFriendFragmentSubcomponent extends dagger.android.b<InviteFriendFragment> {

        public interface Factory extends dagger.android.b.a<InviteFriendFragment> {
            /* synthetic */ dagger.android.b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private FriendsUIInjectorModule_ContributeInviteFriendFragment() {
    }

    abstract dagger.android.b.a<?> bindAndroidInjectorFactory(InviteFriendFragmentSubcomponent.Factory factory);
}
