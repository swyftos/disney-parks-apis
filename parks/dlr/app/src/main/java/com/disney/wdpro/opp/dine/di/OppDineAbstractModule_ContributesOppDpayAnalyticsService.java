package com.disney.wdpro.opp.dine.di;

import com.disney.wdpro.opp.dine.review.OppDpayAnalyticsService;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public abstract class OppDineAbstractModule_ContributesOppDpayAnalyticsService {

    public interface OppDpayAnalyticsServiceSubcomponent extends dagger.android.b<OppDpayAnalyticsService> {

        public interface Factory extends dagger.android.b.a<OppDpayAnalyticsService> {
            /* synthetic */ dagger.android.b create(Object obj);
        }

        /* synthetic */ void inject(Object obj);
    }

    private OppDineAbstractModule_ContributesOppDpayAnalyticsService() {
    }

    abstract dagger.android.b.a<?> bindAndroidInjectorFactory(OppDpayAnalyticsServiceSubcomponent.Factory factory);
}
