package com.disney.wdpro.profile_ui.di;

import com.disney.wdpro.profile_ui.ui.activities.ProfileViewActivity;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public abstract class ProfileUIInjectorModule_ContributeProfileViewActivity {

    public interface ProfileViewActivitySubcomponent extends dagger.android.b<ProfileViewActivity> {

        public interface Factory extends dagger.android.b.a<ProfileViewActivity> {
            /* synthetic */ dagger.android.b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private ProfileUIInjectorModule_ContributeProfileViewActivity() {
    }

    abstract dagger.android.b.a<?> bindAndroidInjectorFactory(ProfileViewActivitySubcomponent.Factory factory);
}
