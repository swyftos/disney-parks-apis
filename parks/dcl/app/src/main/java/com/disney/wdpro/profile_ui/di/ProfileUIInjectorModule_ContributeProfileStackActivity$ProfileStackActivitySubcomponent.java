package com.disney.wdpro.profile_ui.di;

import com.disney.wdpro.profile_ui.ui.activities.ProfileStackActivity;
import dagger.BindsInstance;
import dagger.Subcomponent;
import dagger.android.AndroidInjector;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes3.dex */
@Subcomponent
public interface ProfileUIInjectorModule_ContributeProfileStackActivity$ProfileStackActivitySubcomponent extends AndroidInjector<ProfileStackActivity> {

    @Subcomponent.Factory
    public interface Factory extends AndroidInjector.Factory<ProfileStackActivity> {
        @Override // dagger.android.AndroidInjector.Factory
        /* synthetic */ AndroidInjector<ProfileStackActivity> create(@BindsInstance ProfileStackActivity instance);
    }
}
