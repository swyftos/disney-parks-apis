package com.disney.wdpro.profile_ui.di;

import com.disney.wdpro.profile_ui.ui.fragments.MembershipsAndPassesFragment;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public abstract class ProfileUIInjectorModule_ContributeMembershipsAndPassesFragment {

    public interface MembershipsAndPassesFragmentSubcomponent extends cl0.b<MembershipsAndPassesFragment> {

        public interface Factory extends cl0.b.a<MembershipsAndPassesFragment> {
            /* synthetic */ cl0.b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private ProfileUIInjectorModule_ContributeMembershipsAndPassesFragment() {
    }

    abstract cl0.b.a<?> bindAndroidInjectorFactory(MembershipsAndPassesFragmentSubcomponent.Factory factory);
}
