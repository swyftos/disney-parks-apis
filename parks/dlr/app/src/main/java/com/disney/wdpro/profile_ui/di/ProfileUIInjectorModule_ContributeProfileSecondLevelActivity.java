package com.disney.wdpro.profile_ui.di;

import com.disney.wdpro.profile_ui.ui.activities.ProfileSecondLevelActivity;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public abstract class ProfileUIInjectorModule_ContributeProfileSecondLevelActivity {

    public interface ProfileSecondLevelActivitySubcomponent extends dagger.android.b<ProfileSecondLevelActivity> {

        public interface Factory extends dagger.android.b.a<ProfileSecondLevelActivity> {
            /* synthetic */ dagger.android.b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private ProfileUIInjectorModule_ContributeProfileSecondLevelActivity() {
    }

    abstract dagger.android.b.a<?> bindAndroidInjectorFactory(ProfileSecondLevelActivitySubcomponent.Factory factory);
}
