package com.disney.wdpro.profile_ui.di;

import com.disney.wdpro.profile_ui.wallet.ProfileWalletIdFragment;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public abstract class ProfileUIInjectorModule_ContributeProfileWalletIdFragment {

    public interface ProfileWalletIdFragmentSubcomponent extends dagger.android.b<ProfileWalletIdFragment> {

        public interface Factory extends dagger.android.b.a<ProfileWalletIdFragment> {
            /* synthetic */ dagger.android.b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private ProfileUIInjectorModule_ContributeProfileWalletIdFragment() {
    }

    abstract dagger.android.b.a<?> bindAndroidInjectorFactory(ProfileWalletIdFragmentSubcomponent.Factory factory);
}
