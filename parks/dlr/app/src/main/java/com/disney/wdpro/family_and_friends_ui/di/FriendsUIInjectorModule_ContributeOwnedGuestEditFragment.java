package com.disney.wdpro.family_and_friends_ui.di;

import com.disney.wdpro.family_and_friends_ui.ui.fragment.OwnedGuestEditFragment;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public abstract class FriendsUIInjectorModule_ContributeOwnedGuestEditFragment {

    public interface OwnedGuestEditFragmentSubcomponent extends dagger.android.b<OwnedGuestEditFragment> {

        public interface Factory extends dagger.android.b.a<OwnedGuestEditFragment> {
            /* synthetic */ dagger.android.b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private FriendsUIInjectorModule_ContributeOwnedGuestEditFragment() {
    }

    abstract dagger.android.b.a<?> bindAndroidInjectorFactory(OwnedGuestEditFragmentSubcomponent.Factory factory);
}
