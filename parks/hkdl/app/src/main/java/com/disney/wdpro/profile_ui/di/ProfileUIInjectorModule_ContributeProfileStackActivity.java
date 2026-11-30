package com.disney.wdpro.profile_ui.di;

import com.disney.wdpro.profile_ui.ui.activities.ProfileStackActivity;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public abstract class ProfileUIInjectorModule_ContributeProfileStackActivity {

    public interface ProfileStackActivitySubcomponent extends cl0.b<ProfileStackActivity> {

        public interface Factory extends cl0.b.a<ProfileStackActivity> {
            /* synthetic */ cl0.b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private ProfileUIInjectorModule_ContributeProfileStackActivity() {
    }

    abstract cl0.b.a<?> bindAndroidInjectorFactory(ProfileStackActivitySubcomponent.Factory factory);
}
