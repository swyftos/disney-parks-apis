package com.disney.wdpro.photopasslib.di;

import com.disney.wdpro.photopasslib.activation.ui.EntitlementActivationActivity;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
public abstract class PhotoPassInjectorModule_ContributeEntitlementActionActivity {

    public interface EntitlementActivationActivitySubcomponent extends dagger.android.b<EntitlementActivationActivity> {

        public interface Factory extends dagger.android.b.a<EntitlementActivationActivity> {
            /* synthetic */ dagger.android.b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private PhotoPassInjectorModule_ContributeEntitlementActionActivity() {
    }

    abstract dagger.android.b.a<?> bindAndroidInjectorFactory(EntitlementActivationActivitySubcomponent.Factory factory);
}
