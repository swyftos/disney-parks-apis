package com.disney.wdpro.opp.dine.mvvm.wasabi.domain.use_case;

import android.content.Context;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.opp.dine.mvvm.wasabi.analytics.WasabiAnalyticsHelper;
import com.disney.wdpro.opp.dine.util.OppAnalyticsHelper;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
public final class WasabiFoodPodAnalyticsUseCaseImpl_Factory implements e<WasabiFoodPodAnalyticsUseCaseImpl> {
    private final j<Context> contextProvider;
    private final j<OppAnalyticsHelper> oppAnalyticsHelperProvider;
    private final j<x> timeProvider;
    private final j<WasabiAnalyticsHelper> wasabiAnalyticsHelperProvider;

    private WasabiFoodPodAnalyticsUseCaseImpl_Factory(j<OppAnalyticsHelper> jVar, j<WasabiAnalyticsHelper> jVar2, j<x> jVar3, j<Context> jVar4) {
        this.oppAnalyticsHelperProvider = jVar;
        this.wasabiAnalyticsHelperProvider = jVar2;
        this.timeProvider = jVar3;
        this.contextProvider = jVar4;
    }

    public static WasabiFoodPodAnalyticsUseCaseImpl_Factory create(j<OppAnalyticsHelper> jVar, j<WasabiAnalyticsHelper> jVar2, j<x> jVar3, j<Context> jVar4) {
        return new WasabiFoodPodAnalyticsUseCaseImpl_Factory(jVar, jVar2, jVar3, jVar4);
    }

    public static WasabiFoodPodAnalyticsUseCaseImpl newInstance(OppAnalyticsHelper oppAnalyticsHelper, WasabiAnalyticsHelper wasabiAnalyticsHelper, x xVar, Context context) {
        return new WasabiFoodPodAnalyticsUseCaseImpl(oppAnalyticsHelper, wasabiAnalyticsHelper, xVar, context);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public WasabiFoodPodAnalyticsUseCaseImpl m349get() {
        return newInstance((OppAnalyticsHelper) this.oppAnalyticsHelperProvider.get(), (WasabiAnalyticsHelper) this.wasabiAnalyticsHelperProvider.get(), (x) this.timeProvider.get(), (Context) this.contextProvider.get());
    }
}
