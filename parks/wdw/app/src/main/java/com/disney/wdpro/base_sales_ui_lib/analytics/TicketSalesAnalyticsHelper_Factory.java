package com.disney.wdpro.base_sales_ui_lib.analytics;

import com.disney.wdpro.analytics.k;
import jm0.e;
import jm0.j;

/* JADX INFO: loaded from: classes34.dex */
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
    public TicketSalesAnalyticsHelper m2get() {
        return newInstance((k) this.analyticsHelperProvider.get());
    }
}
