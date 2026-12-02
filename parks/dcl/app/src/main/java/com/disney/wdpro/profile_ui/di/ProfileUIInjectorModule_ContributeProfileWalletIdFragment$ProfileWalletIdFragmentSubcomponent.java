package com.disney.wdpro.profile_ui.di;

import com.disney.wdpro.profile_ui.wallet.ProfileWalletIdFragment;
import dagger.BindsInstance;
import dagger.Subcomponent;
import dagger.android.AndroidInjector;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes3.dex */
@Subcomponent
public interface ProfileUIInjectorModule_ContributeProfileWalletIdFragment$ProfileWalletIdFragmentSubcomponent extends AndroidInjector<ProfileWalletIdFragment> {

    @Subcomponent.Factory
    public interface Factory extends AndroidInjector.Factory<ProfileWalletIdFragment> {
        @Override // dagger.android.AndroidInjector.Factory
        /* synthetic */ AndroidInjector<ProfileWalletIdFragment> create(@BindsInstance ProfileWalletIdFragment instance);
    }
}
