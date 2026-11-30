package com.disney.wdpro.ma.orion.ui.di;

import com.disney.wdpro.ma.orion.ui.pam.activities.OrionFlutterExperienceDetailsFragment;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public abstract class OrionFragmentBuilderModule_ContributeOrionFlutterExperienceDetailsFragment {

    public interface OrionFlutterExperienceDetailsFragmentSubcomponent extends dagger.android.b<OrionFlutterExperienceDetailsFragment> {

        public interface Factory extends dagger.android.b.a<OrionFlutterExperienceDetailsFragment> {
            /* synthetic */ dagger.android.b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private OrionFragmentBuilderModule_ContributeOrionFlutterExperienceDetailsFragment() {
    }

    abstract dagger.android.b.a<?> bindAndroidInjectorFactory(OrionFlutterExperienceDetailsFragmentSubcomponent.Factory factory);
}
