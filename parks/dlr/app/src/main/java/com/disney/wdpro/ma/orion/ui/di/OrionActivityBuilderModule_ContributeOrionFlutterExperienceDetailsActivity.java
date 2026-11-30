package com.disney.wdpro.ma.orion.ui.di;

import com.disney.wdpro.ma.orion.ui.pam.activities.OrionFlutterExperienceDetailsActivity;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public abstract class OrionActivityBuilderModule_ContributeOrionFlutterExperienceDetailsActivity {

    public interface OrionFlutterExperienceDetailsActivitySubcomponent extends dagger.android.b<OrionFlutterExperienceDetailsActivity> {

        public interface Factory extends dagger.android.b.a<OrionFlutterExperienceDetailsActivity> {
            /* synthetic */ dagger.android.b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private OrionActivityBuilderModule_ContributeOrionFlutterExperienceDetailsActivity() {
    }

    abstract dagger.android.b.a<?> bindAndroidInjectorFactory(OrionFlutterExperienceDetailsActivitySubcomponent.Factory factory);
}
