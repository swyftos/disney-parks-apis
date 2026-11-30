package com.disney.wdpro.profile_ui.di;

import com.disney.wdpro.profile_ui.ui.fragments.ProfileViewFragment;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public abstract class ProfileUIInjectorModule_ContributeProfileViewFragment {

    public interface ProfileViewFragmentSubcomponent extends cl0.b<ProfileViewFragment> {

        public interface Factory extends cl0.b.a<ProfileViewFragment> {
            /* synthetic */ cl0.b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private ProfileUIInjectorModule_ContributeProfileViewFragment() {
    }

    abstract cl0.b.a<?> bindAndroidInjectorFactory(ProfileViewFragmentSubcomponent.Factory factory);
}
