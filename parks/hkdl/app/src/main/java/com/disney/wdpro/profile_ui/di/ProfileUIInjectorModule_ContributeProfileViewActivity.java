package com.disney.wdpro.profile_ui.di;

import com.disney.wdpro.profile_ui.ui.activities.ProfileViewActivity;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public abstract class ProfileUIInjectorModule_ContributeProfileViewActivity {

    public interface ProfileViewActivitySubcomponent extends cl0.b<ProfileViewActivity> {

        public interface Factory extends cl0.b.a<ProfileViewActivity> {
            /* synthetic */ cl0.b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private ProfileUIInjectorModule_ContributeProfileViewActivity() {
    }

    abstract cl0.b.a<?> bindAndroidInjectorFactory(ProfileViewActivitySubcomponent.Factory factory);
}
