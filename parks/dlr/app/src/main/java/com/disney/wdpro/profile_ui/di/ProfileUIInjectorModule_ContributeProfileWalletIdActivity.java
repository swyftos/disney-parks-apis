package com.disney.wdpro.profile_ui.di;

import com.disney.wdpro.profile_ui.wallet.ProfileWalletIdActivity;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public abstract class ProfileUIInjectorModule_ContributeProfileWalletIdActivity {

    public interface ProfileWalletIdActivitySubcomponent extends dagger.android.b<ProfileWalletIdActivity> {

        public interface Factory extends dagger.android.b.a<ProfileWalletIdActivity> {
            /* synthetic */ dagger.android.b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private ProfileUIInjectorModule_ContributeProfileWalletIdActivity() {
    }

    abstract dagger.android.b.a<?> bindAndroidInjectorFactory(ProfileWalletIdActivitySubcomponent.Factory factory);
}
