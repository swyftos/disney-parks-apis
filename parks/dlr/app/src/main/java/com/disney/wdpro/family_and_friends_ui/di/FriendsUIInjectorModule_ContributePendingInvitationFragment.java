package com.disney.wdpro.family_and_friends_ui.di;

import com.disney.wdpro.family_and_friends_ui.ui.fragment.PendingInvitationFragment;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public abstract class FriendsUIInjectorModule_ContributePendingInvitationFragment {

    public interface PendingInvitationFragmentSubcomponent extends dagger.android.b<PendingInvitationFragment> {

        public interface Factory extends dagger.android.b.a<PendingInvitationFragment> {
            /* synthetic */ dagger.android.b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private FriendsUIInjectorModule_ContributePendingInvitationFragment() {
    }

    abstract dagger.android.b.a<?> bindAndroidInjectorFactory(PendingInvitationFragmentSubcomponent.Factory factory);
}
