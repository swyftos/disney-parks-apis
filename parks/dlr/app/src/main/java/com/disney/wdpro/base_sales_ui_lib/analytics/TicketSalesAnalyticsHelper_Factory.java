package com.disney.wdpro.base_sales_ui_lib.analytics;

import com.disney.wdpro.analytics.k;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public final class TicketSalesAnalyticsHelper_Factory implements e<TicketSalesAnalyticsHelper> {
    private final j<k> analyticsHelperProvider;

    private TicketSalesAnalyticsHelper_Factory(j<k> jVar) {
        this.analyticsHelperProvider = jVar;
    }

    public static TicketSalesAnalyticsHelper_Factory create(j<k> jVar) {
        return new TicketSalesAnalyticsHelper_Factory(jVar);
    }

    public static TicketSalesAnalyticsHelper newInstance(k kVar) {
        return new TicketSalesAnalyticsHelper(kVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public TicketSalesAnalyticsHelper m232get() {
        return newInstance((k) this.analyticsHelperProvider.get());
    }
}
