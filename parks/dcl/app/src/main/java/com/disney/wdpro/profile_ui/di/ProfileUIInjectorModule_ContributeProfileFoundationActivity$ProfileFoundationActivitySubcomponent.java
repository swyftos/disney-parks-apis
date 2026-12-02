package com.disney.wdpro.profile_ui.di;

import com.disney.wdpro.profile_ui.ui.activities.ProfileFoundationActivity;
import dagger.BindsInstance;
import dagger.Subcomponent;
import dagger.android.AndroidInjector;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes3.dex */
@Subcomponent
public interface ProfileUIInjectorModule_ContributeProfileFoundationActivity$ProfileFoundationActivitySubcomponent extends AndroidInjector<ProfileFoundationActivity> {

    @Subcomponent.Factory
    public interface Factory extends AndroidInjector.Factory<ProfileFoundationActivity> {
        @Override // dagger.android.AndroidInjector.Factory
        /* synthetic */ AndroidInjector<ProfileFoundationActivity> create(@BindsInstance ProfileFoundationActivity instance);
    }
}
