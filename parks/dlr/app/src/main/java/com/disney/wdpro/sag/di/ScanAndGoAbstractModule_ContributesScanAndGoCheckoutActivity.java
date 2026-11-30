package com.disney.wdpro.sag.di;

import com.disney.wdpro.sag.ScanAndGoCheckoutActivity;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
public abstract class ScanAndGoAbstractModule_ContributesScanAndGoCheckoutActivity {

    public interface ScanAndGoCheckoutActivitySubcomponent extends dagger.android.b<ScanAndGoCheckoutActivity> {

        public interface Factory extends dagger.android.b.a<ScanAndGoCheckoutActivity> {
            /* synthetic */ dagger.android.b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private ScanAndGoAbstractModule_ContributesScanAndGoCheckoutActivity() {
    }

    abstract dagger.android.b.a<?> bindAndroidInjectorFactory(ScanAndGoCheckoutActivitySubcomponent.Factory factory);
}
