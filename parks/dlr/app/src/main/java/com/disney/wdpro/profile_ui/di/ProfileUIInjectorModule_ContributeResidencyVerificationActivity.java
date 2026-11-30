package com.disney.wdpro.profile_ui.di;

import com.disney.wdpro.profile_ui.ui.activities.ResidencyVerificationActivity;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public abstract class ProfileUIInjectorModule_ContributeResidencyVerificationActivity {

    public interface ResidencyVerificationActivitySubcomponent extends dagger.android.b<ResidencyVerificationActivity> {

        public interface Factory extends dagger.android.b.a<ResidencyVerificationActivity> {
            /* synthetic */ dagger.android.b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private ProfileUIInjectorModule_ContributeResidencyVerificationActivity() {
    }

    abstract dagger.android.b.a<?> bindAndroidInjectorFactory(ResidencyVerificationActivitySubcomponent.Factory factory);
}
