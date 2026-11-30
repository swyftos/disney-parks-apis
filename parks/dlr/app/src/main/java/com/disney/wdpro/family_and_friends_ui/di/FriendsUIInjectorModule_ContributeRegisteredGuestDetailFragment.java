package com.disney.wdpro.family_and_friends_ui.di;

import com.disney.wdpro.family_and_friends_ui.ui.fragment.RegisteredGuestDetailFragment;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public abstract class FriendsUIInjectorModule_ContributeRegisteredGuestDetailFragment {

    public interface RegisteredGuestDetailFragmentSubcomponent extends dagger.android.b<RegisteredGuestDetailFragment> {

        public interface Factory extends dagger.android.b.a<RegisteredGuestDetailFragment> {
            /* synthetic */ dagger.android.b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private FriendsUIInjectorModule_ContributeRegisteredGuestDetailFragment() {
    }

    abstract dagger.android.b.a<?> bindAndroidInjectorFactory(RegisteredGuestDetailFragmentSubcomponent.Factory factory);
}
