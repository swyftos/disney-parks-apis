package com.disney.wdpro.profile_ui.di;

import com.disney.wdpro.profile_ui.ui.activities.ProfileFoundationActivity;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public abstract class ProfileUIInjectorModule_ContributeProfileFoundationActivity {

    public interface ProfileFoundationActivitySubcomponent extends dagger.android.b<ProfileFoundationActivity> {

        public interface Factory extends dagger.android.b.a<ProfileFoundationActivity> {
            /* synthetic */ dagger.android.b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private ProfileUIInjectorModule_ContributeProfileFoundationActivity() {
    }

    abstract dagger.android.b.a<?> bindAndroidInjectorFactory(ProfileFoundationActivitySubcomponent.Factory factory);
}
