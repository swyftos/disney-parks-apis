package com.disney.wdpro.profile_ui.di;

import com.disney.wdpro.profile_ui.wallet.ProfileWalletIdActivity;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public abstract class ProfileUIInjectorModule_ContributeProfileWalletIdActivity {

    public interface ProfileWalletIdActivitySubcomponent extends cl0.b<ProfileWalletIdActivity> {

        public interface Factory extends cl0.b.a<ProfileWalletIdActivity> {
            /* synthetic */ cl0.b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private ProfileUIInjectorModule_ContributeProfileWalletIdActivity() {
    }

    abstract cl0.b.a<?> bindAndroidInjectorFactory(ProfileWalletIdActivitySubcomponent.Factory factory);
}
