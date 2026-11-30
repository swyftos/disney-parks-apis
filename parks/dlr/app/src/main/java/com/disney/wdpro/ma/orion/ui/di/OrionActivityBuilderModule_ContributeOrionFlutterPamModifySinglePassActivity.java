package com.disney.wdpro.ma.orion.ui.di;

import com.disney.wdpro.ma.orion.ui.pam.activities.OrionFlutterPamModifySinglePassActivity;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public abstract class OrionActivityBuilderModule_ContributeOrionFlutterPamModifySinglePassActivity {

    public interface OrionFlutterPamModifySinglePassActivitySubcomponent extends dagger.android.b<OrionFlutterPamModifySinglePassActivity> {

        public interface Factory extends dagger.android.b.a<OrionFlutterPamModifySinglePassActivity> {
            /* synthetic */ dagger.android.b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private OrionActivityBuilderModule_ContributeOrionFlutterPamModifySinglePassActivity() {
    }

    abstract dagger.android.b.a<?> bindAndroidInjectorFactory(OrionFlutterPamModifySinglePassActivitySubcomponent.Factory factory);
}
