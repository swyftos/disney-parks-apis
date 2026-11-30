package com.disney.wdpro.ticketsandpasses.analytics;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.ticketsandpasses.data.entitlements.features.Entitlement;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes27.dex */
public class ShanghaiAnalyticsManagerImpl extends BaseAnalyticsManager implements AnalyticsManager {
    @Override // com.disney.wdpro.ticketsandpasses.analytics.BaseAnalyticsManager
    public Map<String, String> getAnalyticsDataForAllEntitlements(k kVar, List<Entitlement> list, Entitlement entitlement, x xVar, Boolean bool, int i, int i2, boolean z, boolean z2) {
        return getAnalyticsContextDataSingleEntitlement(kVar, entitlement, xVar, bool);
    }
}
