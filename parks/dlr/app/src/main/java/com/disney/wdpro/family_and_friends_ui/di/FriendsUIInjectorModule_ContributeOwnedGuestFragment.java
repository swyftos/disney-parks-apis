package com.disney.wdpro.family_and_friends_ui.di;

import com.disney.wdpro.family_and_friends_ui.ui.fragment.OwnedGuestFragment;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public abstract class FriendsUIInjectorModule_ContributeOwnedGuestFragment {

    public interface OwnedGuestFragmentSubcomponent extends dagger.android.b<OwnedGuestFragment> {

        public interface Factory extends dagger.android.b.a<OwnedGuestFragment> {
            /* synthetic */ dagger.android.b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private FriendsUIInjectorModule_ContributeOwnedGuestFragment() {
    }

    abstract dagger.android.b.a<?> bindAndroidInjectorFactory(OwnedGuestFragmentSubcomponent.Factory factory);
}
