package com.disney.wdpro.profile_ui.di;

import com.disney.wdpro.profile_ui.ui.fragments.ProfileViewFragment;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public abstract class ProfileUIInjectorModule_ContributeProfileViewFragment {

    public interface ProfileViewFragmentSubcomponent extends dagger.android.b<ProfileViewFragment> {

        public interface Factory extends dagger.android.b.a<ProfileViewFragment> {
            /* synthetic */ dagger.android.b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private ProfileUIInjectorModule_ContributeProfileViewFragment() {
    }

    abstract dagger.android.b.a<?> bindAndroidInjectorFactory(ProfileViewFragmentSubcomponent.Factory factory);
}
