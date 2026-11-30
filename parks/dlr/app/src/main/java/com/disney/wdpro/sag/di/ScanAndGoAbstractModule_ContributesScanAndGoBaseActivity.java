package com.disney.wdpro.sag.di;

import com.disney.wdpro.sag.base.ScanAndGoBaseActivity;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
public abstract class ScanAndGoAbstractModule_ContributesScanAndGoBaseActivity {

    public interface ScanAndGoBaseActivitySubcomponent extends dagger.android.b<ScanAndGoBaseActivity> {

        public interface Factory extends dagger.android.b.a<ScanAndGoBaseActivity> {
            /* synthetic */ dagger.android.b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private ScanAndGoAbstractModule_ContributesScanAndGoBaseActivity() {
    }

    abstract dagger.android.b.a<?> bindAndroidInjectorFactory(ScanAndGoBaseActivitySubcomponent.Factory factory);
}
