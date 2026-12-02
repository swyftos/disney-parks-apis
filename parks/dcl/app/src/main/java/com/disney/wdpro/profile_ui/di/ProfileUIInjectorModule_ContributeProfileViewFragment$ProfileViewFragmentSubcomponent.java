package com.disney.wdpro.profile_ui.di;

import com.disney.wdpro.profile_ui.ui.fragments.ProfileViewFragment;
import dagger.BindsInstance;
import dagger.Subcomponent;
import dagger.android.AndroidInjector;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes3.dex */
@Subcomponent
public interface ProfileUIInjectorModule_ContributeProfileViewFragment$ProfileViewFragmentSubcomponent extends AndroidInjector<ProfileViewFragment> {

    @Subcomponent.Factory
    public interface Factory extends AndroidInjector.Factory<ProfileViewFragment> {
        @Override // dagger.android.AndroidInjector.Factory
        /* synthetic */ AndroidInjector<ProfileViewFragment> create(@BindsInstance ProfileViewFragment instance);
    }
}
