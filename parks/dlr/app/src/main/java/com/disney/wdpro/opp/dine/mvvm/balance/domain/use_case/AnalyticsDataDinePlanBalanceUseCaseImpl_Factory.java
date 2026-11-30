package com.disney.wdpro.opp.dine.mvvm.balance.domain.use_case;

import com.disney.wdpro.opp.dine.common.OppSession;
import com.disney.wdpro.opp.dine.util.OppAnalyticsHelper;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public final class AnalyticsDataDinePlanBalanceUseCaseImpl_Factory implements e<AnalyticsDataDinePlanBalanceUseCaseImpl> {
    private final j<OppAnalyticsHelper> oppAnalyticsHelperProvider;
    private final j<OppSession> oppSessionProvider;

    private AnalyticsDataDinePlanBalanceUseCaseImpl_Factory(j<OppSession> jVar, j<OppAnalyticsHelper> jVar2) {
        this.oppSessionProvider = jVar;
        this.oppAnalyticsHelperProvider = jVar2;
    }

    public static AnalyticsDataDinePlanBalanceUseCaseImpl_Factory create(j<OppSession> jVar, j<OppAnalyticsHelper> jVar2) {
        return new AnalyticsDataDinePlanBalanceUseCaseImpl_Factory(jVar, jVar2);
    }

    public static AnalyticsDataDinePlanBalanceUseCaseImpl newInstance(OppSession oppSession, OppAnalyticsHelper oppAnalyticsHelper) {
        return new AnalyticsDataDinePlanBalanceUseCaseImpl(oppSession, oppAnalyticsHelper);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public AnalyticsDataDinePlanBalanceUseCaseImpl m27get() {
        return newInstance((OppSession) this.oppSessionProvider.get(), (OppAnalyticsHelper) this.oppAnalyticsHelperProvider.get());
    }
}
