package com.disney.wdpro.ma.orion.ui.di;

import com.disney.wdpro.ma.orion.ui.pam.activities.OrionFlutterPremierModifyActivity;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public abstract class OrionActivityBuilderModule_ContributeOrionFlutterPremierModifyActivity {

    public interface OrionFlutterPremierModifyActivitySubcomponent extends dagger.android.b<OrionFlutterPremierModifyActivity> {

        public interface Factory extends dagger.android.b.a<OrionFlutterPremierModifyActivity> {
            /* synthetic */ dagger.android.b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private OrionActivityBuilderModule_ContributeOrionFlutterPremierModifyActivity() {
    }

    abstract dagger.android.b.a<?> bindAndroidInjectorFactory(OrionFlutterPremierModifyActivitySubcomponent.Factory factory);
}
