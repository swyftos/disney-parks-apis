package com.disney.wdpro.ticketsandpasses.analytics;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.ticketsandpasses.data.entitlements.features.Entitlement;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes27.dex */
public interface AnalyticsManager {
    void feedAnalytics(k kVar, Entitlement entitlement, x xVar, Boolean bool);

    void feedAnalytics(k kVar, List<Entitlement> list, Entitlement entitlement, x xVar, Boolean bool, int i, int i2, boolean z, boolean z2);
}
