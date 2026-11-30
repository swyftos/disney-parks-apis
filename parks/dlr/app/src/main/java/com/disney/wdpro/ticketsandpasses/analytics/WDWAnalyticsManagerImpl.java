package com.disney.wdpro.ticketsandpasses.analytics;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.ticketsandpasses.TicketsAndPassesConstants;
import com.disney.wdpro.ticketsandpasses.data.entitlements.features.Entitlement;
import com.disney.wdpro.ticketsandpasses.utils.TicketsAndPassesAnalyticsUtils;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes27.dex */
public class WDWAnalyticsManagerImpl extends BaseAnalyticsManager implements AnalyticsManager {
    @Override // com.disney.wdpro.ticketsandpasses.analytics.BaseAnalyticsManager
    protected Map<String, String> getAnalyticsDataForAllEntitlements(k kVar, List<Entitlement> list, Entitlement entitlement, x xVar, Boolean bool, int i, int i2, boolean z, boolean z2) {
        Map<String, String> analyticsContextDataSingleEntitlement = getAnalyticsContextDataSingleEntitlement(kVar, entitlement, xVar, bool);
        Map<String, String> partialContextDataAllEntitlements = BaseAnalyticsManager.getPartialContextDataAllEntitlements(kVar, list);
        analyticsContextDataSingleEntitlement.put(TicketsAndPassesConstants.ANALYTICS_CONTEXT_KEY_AFFILIATIONS, partialContextDataAllEntitlements.get(TicketsAndPassesConstants.ANALYTICS_CONTEXT_KEY_AFFILIATIONS));
        analyticsContextDataSingleEntitlement.put(TicketsAndPassesConstants.ANALYTICS_CONTEXT_KEY_ENTITLEMENTS, partialContextDataAllEntitlements.get(TicketsAndPassesConstants.ANALYTICS_CONTEXT_KEY_ENTITLEMENTS));
        analyticsContextDataSingleEntitlement.put("&&products", TicketsAndPassesAnalyticsUtils.getAnalyticsProductString(entitlement));
        if (z) {
            addRenewalsAnalyticsProperties(analyticsContextDataSingleEntitlement, entitlement, i);
        }
        if (z2) {
            addUpgradesAnalyticsProperties(analyticsContextDataSingleEntitlement, entitlement, i2);
        }
        return analyticsContextDataSingleEntitlement;
    }
}
