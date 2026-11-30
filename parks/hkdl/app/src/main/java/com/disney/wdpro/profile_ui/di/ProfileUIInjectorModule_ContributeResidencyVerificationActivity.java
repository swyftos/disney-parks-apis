package com.disney.wdpro.profile_ui.di;

import com.disney.wdpro.profile_ui.ui.activities.ResidencyVerificationActivity;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public abstract class ProfileUIInjectorModule_ContributeResidencyVerificationActivity {

    public interface ResidencyVerificationActivitySubcomponent extends cl0.b<ResidencyVerificationActivity> {

        public interface Factory extends cl0.b.a<ResidencyVerificationActivity> {
            /* synthetic */ cl0.b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private ProfileUIInjectorModule_ContributeResidencyVerificationActivity() {
    }

    abstract cl0.b.a<?> bindAndroidInjectorFactory(ResidencyVerificationActivitySubcomponent.Factory factory);
}
