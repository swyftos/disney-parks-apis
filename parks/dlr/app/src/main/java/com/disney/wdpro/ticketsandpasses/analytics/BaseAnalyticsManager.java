package com.disney.wdpro.ticketsandpasses.analytics;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.ticketsandpasses.TicketsAndPassesConstants;
import com.disney.wdpro.ticketsandpasses.data.entitlements.AnnualPassEntitlement;
import com.disney.wdpro.ticketsandpasses.data.entitlements.MainEntrancePassEntitlement;
import com.disney.wdpro.ticketsandpasses.data.entitlements.TicketEntitlement;
import com.disney.wdpro.ticketsandpasses.data.entitlements.features.Entitlement;
import com.disney.wdpro.ticketsandpasses.utils.TicketsAndPassesAnalyticsUtils;
import com.google.common.base.y;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes27.dex */
public abstract class BaseAnalyticsManager implements AnalyticsManager {
    protected static Map<String, String> getPartialContextDataAllEntitlements(k kVar, List<Entitlement> list) {
        HashMap map = new HashMap();
        Iterator<Entitlement> it = list.iterator();
        StringBuilder sb = null;
        StringBuilder sb2 = null;
        while (true) {
            boolean zHasNext = it.hasNext();
            String str = TicketsAndPassesConstants.ANALYTICS_CONTEXT_VALUE_NONE;
            if (!zHasNext) {
                break;
            }
            Entitlement next = it.next();
            if (sb2 == null) {
                sb2 = new StringBuilder();
            } else {
                sb2.append("|");
            }
            if (next.getType() == Entitlement.Type.ANNUAL_PASS) {
                AnnualPassEntitlement annualPassEntitlement = (AnnualPassEntitlement) AnnualPassEntitlement.class.cast(next);
                sb2.append(annualPassEntitlement.getPassType());
                String affiliationType = annualPassEntitlement.getAffiliationType();
                if (!y.b(affiliationType)) {
                    str = affiliationType;
                }
                Integer num = (Integer) map.get(str);
                if (num == null) {
                    num = 0;
                }
                map.put(str, Integer.valueOf(num.intValue() + 1));
            } else if (next.getType() == Entitlement.Type.TICKET) {
                sb2.append(((TicketEntitlement) TicketEntitlement.class.cast(next)).getDetailedName());
            } else if (next.getType() == Entitlement.Type.MAIN_ENTRANCE_PASS) {
                sb2.append(((MainEntrancePassEntitlement) MainEntrancePassEntitlement.class.cast(next)).getDetailedName());
            }
        }
        for (Map.Entry entry : map.entrySet()) {
            if (sb == null) {
                sb = new StringBuilder();
            } else {
                sb.append("|");
            }
            sb.append((String) entry.getKey());
            sb.append(":");
            sb.append(entry.getValue());
        }
        if (sb == null) {
            sb = new StringBuilder(TicketsAndPassesConstants.ANALYTICS_CONTEXT_VALUE_NONE);
        }
        if (sb2 == null) {
            sb2 = new StringBuilder(TicketsAndPassesConstants.ANALYTICS_CONTEXT_VALUE_NONE);
        }
        Map<String, String> mapR = kVar.r();
        mapR.put(TicketsAndPassesConstants.ANALYTICS_CONTEXT_KEY_AFFILIATIONS, sb.toString());
        mapR.put(TicketsAndPassesConstants.ANALYTICS_CONTEXT_KEY_ENTITLEMENTS, sb2.toString());
        return mapR;
    }

    protected void addRenewalsAnalyticsProperties(Map<String, String> map, Entitlement entitlement, int i) {
        map.put(TicketsAndPassesConstants.ANALYTICS_CONTEXT_KEY_RENEWABLE, String.valueOf(i));
        if (entitlement instanceof AnnualPassEntitlement) {
            TicketsAndPassesAnalyticsUtils.addRenewableAnalyticData(map, (AnnualPassEntitlement) entitlement);
        }
    }

    protected void addUpgradesAnalyticsProperties(Map<String, String> map, Entitlement entitlement, int i) {
        map.put(TicketsAndPassesConstants.ANALYTICS_ACTION_UPGRADEABLE, String.valueOf(i));
        if (entitlement instanceof TicketEntitlement) {
            TicketsAndPassesAnalyticsUtils.addUpgradeableAnalyticsData(map, (TicketEntitlement) entitlement);
        }
    }

    @Override // com.disney.wdpro.ticketsandpasses.analytics.AnalyticsManager
    public void feedAnalytics(k kVar, Entitlement entitlement, x xVar, Boolean bool) {
        kVar.d(TicketsAndPassesConstants.ANALYTICS_ACTION_LANDING_TICKET_AND_PASS_VIEW, getClass().getSimpleName(), getAnalyticsContextDataSingleEntitlement(kVar, entitlement, xVar, bool));
    }

    protected Map<String, String> getAnalyticsContextDataSingleEntitlement(k kVar, Entitlement entitlement, x xVar, Boolean bool) {
        return TicketsAndPassesAnalyticsUtils.getAnalyticsContextData(kVar, entitlement, xVar, bool);
    }

    protected abstract Map<String, String> getAnalyticsDataForAllEntitlements(k kVar, List<Entitlement> list, Entitlement entitlement, x xVar, Boolean bool, int i, int i2, boolean z, boolean z2);

    @Override // com.disney.wdpro.ticketsandpasses.analytics.AnalyticsManager
    public void feedAnalytics(k kVar, List<Entitlement> list, Entitlement entitlement, x xVar, Boolean bool, int i, int i2, boolean z, boolean z2) {
        kVar.d(TicketsAndPassesConstants.ANALYTICS_ACTION_LANDING_TICKET_AND_PASS_VIEW, getClass().getSimpleName(), getAnalyticsDataForAllEntitlements(kVar, list, entitlement, xVar, bool, i, i2, z, z2));
    }
}
