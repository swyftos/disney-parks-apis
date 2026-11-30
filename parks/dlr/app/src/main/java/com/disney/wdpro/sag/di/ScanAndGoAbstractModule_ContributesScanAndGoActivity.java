package com.disney.wdpro.sag.di;

import com.disney.wdpro.sag.ScanAndGoActivity;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
public abstract class ScanAndGoAbstractModule_ContributesScanAndGoActivity {

    public interface ScanAndGoActivitySubcomponent extends dagger.android.b<ScanAndGoActivity> {

        public interface Factory extends dagger.android.b.a<ScanAndGoActivity> {
            /* synthetic */ dagger.android.b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private ScanAndGoAbstractModule_ContributesScanAndGoActivity() {
    }

    abstract dagger.android.b.a<?> bindAndroidInjectorFactory(ScanAndGoActivitySubcomponent.Factory factory);
}
