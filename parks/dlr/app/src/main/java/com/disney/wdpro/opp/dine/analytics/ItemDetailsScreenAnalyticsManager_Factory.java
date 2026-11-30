package com.disney.wdpro.opp.dine.analytics;

import com.disney.wdpro.opp.dine.util.OppTimeFormatter;
import mp.c;
import mp.n;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class ItemDetailsScreenAnalyticsManager_Factory implements e<ItemDetailsScreenAnalyticsManager> {
    private final j<c> cartScreenAnalyticsProvider;
    private final j<n> itemDetailScreenAnalyticsProvider;
    private final j<OppTimeFormatter> oppTimeFormatterProvider;

    private ItemDetailsScreenAnalyticsManager_Factory(j<n> jVar, j<OppTimeFormatter> jVar2, j<c> jVar3) {
        this.itemDetailScreenAnalyticsProvider = jVar;
        this.oppTimeFormatterProvider = jVar2;
        this.cartScreenAnalyticsProvider = jVar3;
    }

    public static ItemDetailsScreenAnalyticsManager_Factory create(j<n> jVar, j<OppTimeFormatter> jVar2, j<c> jVar3) {
        return new ItemDetailsScreenAnalyticsManager_Factory(jVar, jVar2, jVar3);
    }

    public static ItemDetailsScreenAnalyticsManager newInstance(n nVar, OppTimeFormatter oppTimeFormatter, c cVar) {
        return new ItemDetailsScreenAnalyticsManager(nVar, oppTimeFormatter, cVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ItemDetailsScreenAnalyticsManager m986get() {
        return newInstance((n) this.itemDetailScreenAnalyticsProvider.get(), (OppTimeFormatter) this.oppTimeFormatterProvider.get(), (c) this.cartScreenAnalyticsProvider.get());
    }
}
