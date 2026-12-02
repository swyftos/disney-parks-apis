package com.disney.wdpro.profile_ui.di;

import com.disney.wdpro.profile_ui.ui.fragments.MembershipsAndPassesFragment;
import dagger.BindsInstance;
import dagger.Subcomponent;
import dagger.android.AndroidInjector;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes3.dex */
@Subcomponent
public interface ProfileUIInjectorModule_ContributeMembershipsAndPassesFragment$MembershipsAndPassesFragmentSubcomponent extends AndroidInjector<MembershipsAndPassesFragment> {

    @Subcomponent.Factory
    public interface Factory extends AndroidInjector.Factory<MembershipsAndPassesFragment> {
        @Override // dagger.android.AndroidInjector.Factory
        /* synthetic */ AndroidInjector<MembershipsAndPassesFragment> create(@BindsInstance MembershipsAndPassesFragment instance);
    }
}
