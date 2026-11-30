package com.disney.wdpro.profile_ui.di;

import com.disney.wdpro.profile_ui.ui.activities.ProfileStackActivity;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public abstract class ProfileUIInjectorModule_ContributeProfileStackActivity {

    public interface ProfileStackActivitySubcomponent extends dagger.android.b<ProfileStackActivity> {

        public interface Factory extends dagger.android.b.a<ProfileStackActivity> {
            /* synthetic */ dagger.android.b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private ProfileUIInjectorModule_ContributeProfileStackActivity() {
    }

    abstract dagger.android.b.a<?> bindAndroidInjectorFactory(ProfileStackActivitySubcomponent.Factory factory);
}
