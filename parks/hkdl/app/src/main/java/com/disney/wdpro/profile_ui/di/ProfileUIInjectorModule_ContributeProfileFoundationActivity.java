package com.disney.wdpro.profile_ui.di;

import com.disney.wdpro.profile_ui.ui.activities.ProfileFoundationActivity;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public abstract class ProfileUIInjectorModule_ContributeProfileFoundationActivity {

    public interface ProfileFoundationActivitySubcomponent extends cl0.b<ProfileFoundationActivity> {

        public interface Factory extends cl0.b.a<ProfileFoundationActivity> {
            /* synthetic */ cl0.b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private ProfileUIInjectorModule_ContributeProfileFoundationActivity() {
    }

    abstract cl0.b.a<?> bindAndroidInjectorFactory(ProfileFoundationActivitySubcomponent.Factory factory);
}
