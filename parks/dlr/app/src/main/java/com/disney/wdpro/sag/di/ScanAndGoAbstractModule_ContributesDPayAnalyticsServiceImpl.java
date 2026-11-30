package com.disney.wdpro.sag.di;

import com.disney.wdpro.sag.analytics.payments.DPayAnalyticsServiceImpl;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
public abstract class ScanAndGoAbstractModule_ContributesDPayAnalyticsServiceImpl {

    public interface DPayAnalyticsServiceImplSubcomponent extends dagger.android.b<DPayAnalyticsServiceImpl> {

        public interface Factory extends dagger.android.b.a<DPayAnalyticsServiceImpl> {
            /* synthetic */ dagger.android.b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private ScanAndGoAbstractModule_ContributesDPayAnalyticsServiceImpl() {
    }

    abstract dagger.android.b.a<?> bindAndroidInjectorFactory(DPayAnalyticsServiceImplSubcomponent.Factory factory);
}
