package com.disney.wdpro.ma.orion.ui.di;

import com.disney.wdpro.ma.orion.ui.pam.activities.OrionFlutterPremierPassPurchaseActivity;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public abstract class OrionActivityBuilderModule_ContributeOrionFlutterPremierPassPurchaseActivity {

    public interface OrionFlutterPremierPassPurchaseActivitySubcomponent extends dagger.android.b<OrionFlutterPremierPassPurchaseActivity> {

        public interface Factory extends dagger.android.b.a<OrionFlutterPremierPassPurchaseActivity> {
            /* synthetic */ dagger.android.b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private OrionActivityBuilderModule_ContributeOrionFlutterPremierPassPurchaseActivity() {
    }

    abstract dagger.android.b.a<?> bindAndroidInjectorFactory(OrionFlutterPremierPassPurchaseActivitySubcomponent.Factory factory);
}
