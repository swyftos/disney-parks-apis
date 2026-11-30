package com.disney.wdpro.sag.di;

import com.disney.wdpro.sag.scanner.ScannerActivity;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
public abstract class ScanAndGoAbstractModule_ContributesScannerActivity {

    public interface ScannerActivitySubcomponent extends dagger.android.b<ScannerActivity> {

        public interface Factory extends dagger.android.b.a<ScannerActivity> {
            /* synthetic */ dagger.android.b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private ScanAndGoAbstractModule_ContributesScannerActivity() {
    }

    abstract dagger.android.b.a<?> bindAndroidInjectorFactory(ScannerActivitySubcomponent.Factory factory);
}
