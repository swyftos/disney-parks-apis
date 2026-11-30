package com.disney.wdpro.opp.dine.mvvm.restaurant.domain.use_case;

import com.disney.wdpro.opp.dine.util.OppAnalyticsHelper;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public final class MobileOrderFinderDetailsAnalyticsUseCaseImpl_Factory implements e<MobileOrderFinderDetailsAnalyticsUseCaseImpl> {
    private final j<OppAnalyticsHelper> oppAnalyticsHelperProvider;

    private MobileOrderFinderDetailsAnalyticsUseCaseImpl_Factory(j<OppAnalyticsHelper> jVar) {
        this.oppAnalyticsHelperProvider = jVar;
    }

    public static MobileOrderFinderDetailsAnalyticsUseCaseImpl_Factory create(j<OppAnalyticsHelper> jVar) {
        return new MobileOrderFinderDetailsAnalyticsUseCaseImpl_Factory(jVar);
    }

    public static MobileOrderFinderDetailsAnalyticsUseCaseImpl newInstance(OppAnalyticsHelper oppAnalyticsHelper) {
        return new MobileOrderFinderDetailsAnalyticsUseCaseImpl(oppAnalyticsHelper);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public MobileOrderFinderDetailsAnalyticsUseCaseImpl m305get() {
        return newInstance((OppAnalyticsHelper) this.oppAnalyticsHelperProvider.get());
    }
}
