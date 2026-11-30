package com.disney.wdpro.ma.orion.ui.di;

import com.disney.wdpro.ma.orion.ui.pam.activities.OrionFlutterPamHubFragment;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public abstract class OrionFragmentBuilderModule_ContributeOrionFlutterPamHubFragment {

    public interface OrionFlutterPamHubFragmentSubcomponent extends dagger.android.b<OrionFlutterPamHubFragment> {

        public interface Factory extends dagger.android.b.a<OrionFlutterPamHubFragment> {
            /* synthetic */ dagger.android.b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private OrionFragmentBuilderModule_ContributeOrionFlutterPamHubFragment() {
    }

    abstract dagger.android.b.a<?> bindAndroidInjectorFactory(OrionFlutterPamHubFragmentSubcomponent.Factory factory);
}
