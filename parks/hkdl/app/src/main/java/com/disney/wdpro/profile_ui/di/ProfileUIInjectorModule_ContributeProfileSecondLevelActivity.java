package com.disney.wdpro.profile_ui.di;

import com.disney.wdpro.profile_ui.ui.activities.ProfileSecondLevelActivity;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public abstract class ProfileUIInjectorModule_ContributeProfileSecondLevelActivity {

    public interface ProfileSecondLevelActivitySubcomponent extends cl0.b<ProfileSecondLevelActivity> {

        public interface Factory extends cl0.b.a<ProfileSecondLevelActivity> {
            /* synthetic */ cl0.b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private ProfileUIInjectorModule_ContributeProfileSecondLevelActivity() {
    }

    abstract cl0.b.a<?> bindAndroidInjectorFactory(ProfileSecondLevelActivitySubcomponent.Factory factory);
}
