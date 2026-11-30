package com.disney.wdpro.ma.orion.ui.di;

import com.disney.wdpro.ma.orion.ui.pam.activities.OrionFlutterPamHubActivity;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public abstract class OrionActivityBuilderModule_ContributeOrionFlutterPamHubActivity {

    public interface OrionFlutterPamHubActivitySubcomponent extends dagger.android.b<OrionFlutterPamHubActivity> {

        public interface Factory extends dagger.android.b.a<OrionFlutterPamHubActivity> {
            /* synthetic */ dagger.android.b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private OrionActivityBuilderModule_ContributeOrionFlutterPamHubActivity() {
    }

    abstract dagger.android.b.a<?> bindAndroidInjectorFactory(OrionFlutterPamHubActivitySubcomponent.Factory factory);
}
