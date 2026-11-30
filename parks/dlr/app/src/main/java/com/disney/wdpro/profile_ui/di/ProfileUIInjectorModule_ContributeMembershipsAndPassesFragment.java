package com.disney.wdpro.profile_ui.di;

import com.disney.wdpro.profile_ui.ui.fragments.MembershipsAndPassesFragment;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public abstract class ProfileUIInjectorModule_ContributeMembershipsAndPassesFragment {

    public interface MembershipsAndPassesFragmentSubcomponent extends dagger.android.b<MembershipsAndPassesFragment> {

        public interface Factory extends dagger.android.b.a<MembershipsAndPassesFragment> {
            /* synthetic */ dagger.android.b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private ProfileUIInjectorModule_ContributeMembershipsAndPassesFragment() {
    }

    abstract dagger.android.b.a<?> bindAndroidInjectorFactory(MembershipsAndPassesFragmentSubcomponent.Factory factory);
}
