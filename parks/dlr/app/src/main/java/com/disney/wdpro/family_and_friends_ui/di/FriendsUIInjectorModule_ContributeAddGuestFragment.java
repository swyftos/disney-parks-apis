package com.disney.wdpro.family_and_friends_ui.di;

import com.disney.wdpro.family_and_friends_ui.ui.fragment.AddGuestFragment;

/* JADX INFO: loaded from: dlr-dex\classes35.dex */
public abstract class FriendsUIInjectorModule_ContributeAddGuestFragment {

    public interface AddGuestFragmentSubcomponent extends dagger.android.b<AddGuestFragment> {

        public interface Factory extends dagger.android.b.a<AddGuestFragment> {
            /* synthetic */ dagger.android.b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private FriendsUIInjectorModule_ContributeAddGuestFragment() {
    }

    abstract dagger.android.b.a<?> bindAndroidInjectorFactory(AddGuestFragmentSubcomponent.Factory factory);
}
