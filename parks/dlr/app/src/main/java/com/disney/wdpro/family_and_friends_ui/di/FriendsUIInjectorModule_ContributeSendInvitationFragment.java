package com.disney.wdpro.family_and_friends_ui.di;

import com.disney.wdpro.family_and_friends_ui.ui.fragment.SendInvitationFragment;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public abstract class FriendsUIInjectorModule_ContributeSendInvitationFragment {

    public interface SendInvitationFragmentSubcomponent extends dagger.android.b<SendInvitationFragment> {

        public interface Factory extends dagger.android.b.a<SendInvitationFragment> {
            /* synthetic */ dagger.android.b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private FriendsUIInjectorModule_ContributeSendInvitationFragment() {
    }

    abstract dagger.android.b.a<?> bindAndroidInjectorFactory(SendInvitationFragmentSubcomponent.Factory factory);
}
