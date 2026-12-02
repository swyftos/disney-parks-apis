package com.disney.wdpro.profile_ui.di;

import com.disney.wdpro.profile_ui.ui.activities.ProfileViewActivity;
import dagger.BindsInstance;
import dagger.Subcomponent;
import dagger.android.AndroidInjector;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes3.dex */
@Subcomponent
public interface ProfileUIInjectorModule_ContributeProfileViewActivity$ProfileViewActivitySubcomponent extends AndroidInjector<ProfileViewActivity> {

    @Subcomponent.Factory
    public interface Factory extends AndroidInjector.Factory<ProfileViewActivity> {
        @Override // dagger.android.AndroidInjector.Factory
        /* synthetic */ AndroidInjector<ProfileViewActivity> create(@BindsInstance ProfileViewActivity instance);
    }
}
