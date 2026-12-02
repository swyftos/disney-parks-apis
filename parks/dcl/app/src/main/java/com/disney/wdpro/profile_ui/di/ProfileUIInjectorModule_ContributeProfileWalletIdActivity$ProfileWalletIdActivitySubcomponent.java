package com.disney.wdpro.profile_ui.di;

import com.disney.wdpro.profile_ui.wallet.ProfileWalletIdActivity;
import dagger.BindsInstance;
import dagger.Subcomponent;
import dagger.android.AndroidInjector;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes3.dex */
@Subcomponent
public interface ProfileUIInjectorModule_ContributeProfileWalletIdActivity$ProfileWalletIdActivitySubcomponent extends AndroidInjector<ProfileWalletIdActivity> {

    @Subcomponent.Factory
    public interface Factory extends AndroidInjector.Factory<ProfileWalletIdActivity> {
        @Override // dagger.android.AndroidInjector.Factory
        /* synthetic */ AndroidInjector<ProfileWalletIdActivity> create(@BindsInstance ProfileWalletIdActivity instance);
    }
}
