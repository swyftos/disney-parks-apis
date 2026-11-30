package com.disney.wdpro.ma.orion.ui.di;

import com.disney.wdpro.ma.orion.ui.pam.activities.OrionFlutterPamExperienceTrackerActivity;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public abstract class OrionActivityBuilderModule_ContributeOrionFlutterPamExperienceTrackerActivity {

    public interface OrionFlutterPamExperienceTrackerActivitySubcomponent extends dagger.android.b<OrionFlutterPamExperienceTrackerActivity> {

        public interface Factory extends dagger.android.b.a<OrionFlutterPamExperienceTrackerActivity> {
            /* synthetic */ dagger.android.b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private OrionActivityBuilderModule_ContributeOrionFlutterPamExperienceTrackerActivity() {
    }

    abstract dagger.android.b.a<?> bindAndroidInjectorFactory(OrionFlutterPamExperienceTrackerActivitySubcomponent.Factory factory);
}
