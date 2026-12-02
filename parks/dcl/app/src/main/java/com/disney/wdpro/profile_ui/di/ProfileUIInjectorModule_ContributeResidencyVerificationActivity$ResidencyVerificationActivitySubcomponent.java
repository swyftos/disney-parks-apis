package com.disney.wdpro.profile_ui.di;

import com.disney.wdpro.profile_ui.ui.activities.ResidencyVerificationActivity;
import dagger.BindsInstance;
import dagger.Subcomponent;
import dagger.android.AndroidInjector;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes3.dex */
@Subcomponent
public interface ProfileUIInjectorModule_ContributeResidencyVerificationActivity$ResidencyVerificationActivitySubcomponent extends AndroidInjector<ResidencyVerificationActivity> {

    @Subcomponent.Factory
    public interface Factory extends AndroidInjector.Factory<ResidencyVerificationActivity> {
        @Override // dagger.android.AndroidInjector.Factory
        /* synthetic */ AndroidInjector<ResidencyVerificationActivity> create(@BindsInstance ResidencyVerificationActivity instance);
    }
}
