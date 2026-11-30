package com.disney.wdpro.family_and_friends_ui.di;

import com.disney.wdpro.family_and_friends_ui.ui.fragment.UnownedGuestFragment;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public abstract class FriendsUIInjectorModule_ContributeUnownedGuestFragment {

    public interface UnownedGuestFragmentSubcomponent extends dagger.android.b<UnownedGuestFragment> {

        public interface Factory extends dagger.android.b.a<UnownedGuestFragment> {
            /* synthetic */ dagger.android.b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private FriendsUIInjectorModule_ContributeUnownedGuestFragment() {
    }

    abstract dagger.android.b.a<?> bindAndroidInjectorFactory(UnownedGuestFragmentSubcomponent.Factory factory);
}
