package com.disney.wdpro.ticketcommerce.analytics.manager;

import com.disney.wdpro.analytics.i;
import com.disney.wdpro.analytics.k;
import com.disney.wdpro.ticketcommerce.analytics.AnalyticsContextData;
import com.disney.wdpro.ticketcommerce.analytics.TrackActions;
import com.disney.wdpro.ticketcommerce.mvp.models.AgeGroupCount;
import com.disney.wdpro.ticketcommerce.mvp.models.EligibleProduct;
import com.disney.wdpro.ticketcommerce.mvp.models.PricingPerSku;
import com.google.common.base.y;
import java.util.AbstractMap;
import java.util.List;

/* JADX INFO: loaded from: classes28.dex */
public class ModsAnalyticsManager extends BaseAnalyticsManager {
    private String linkCategory;

    public ModsAnalyticsManager(k kVar, String str, String str2) {
        super(kVar, str, str2);
        this.linkCategory = AnalyticsContextData.CATEGORY_TKT_MOD;
    }

    AbstractMap.SimpleImmutableEntry<String, String> getLinkCategory() {
        return new AbstractMap.SimpleImmutableEntry<>("link.category", this.linkCategory);
    }

    public void setLinkCategory(String str) {
        if (y.b(str)) {
            return;
        }
        this.linkCategory = str;
    }

    public void trackAction(String str, boolean z, EligibleProduct eligibleProduct, EligibleProduct eligibleProduct2, List<AgeGroupCount> list, boolean z2) {
        trackAction(str, z, eligibleProduct, eligibleProduct2, list, null, z2, false);
    }

    public void trackActionViewDetails(boolean z, EligibleProduct eligibleProduct, EligibleProduct eligibleProduct2, List<AgeGroupCount> list, boolean z2, boolean z3) {
        i iVar = new i(false);
        iVar.d(AnalyticsContextData.getHubProductString(z, eligibleProduct, eligibleProduct2, list, z2)).d(getLinkCategory()).d(AnalyticsContextData.LINK_STORE_CONSUMER).d(AnalyticsContextData.getModViewType(z3)).d(AnalyticsContextData.MOD_FLOW_NAME);
        this.analyticsHelper.b(TrackActions.VIEW_DETAILS, iVar.f());
    }

    public void trackUserAlertAction(boolean z, EligibleProduct eligibleProduct, EligibleProduct eligibleProduct2, List<AgeGroupCount> list, boolean z2, String str) {
        i iVar = new i(false);
        iVar.d(AnalyticsContextData.getHubProductString(z, eligibleProduct, eligibleProduct2, list, z2)).d(getLinkCategory()).d(AnalyticsContextData.getAlertMessageEntry(str));
        this.analyticsHelper.b(TrackActions.USER_ALERT, iVar.f());
    }

    public void trackAction(String str, boolean z, EligibleProduct eligibleProduct, EligibleProduct eligibleProduct2, List<AgeGroupCount> list, List<PricingPerSku> list2, boolean z2, boolean z3) {
        i iVar = new i(false);
        if (z3) {
            iVar.d(AnalyticsContextData.getHubProductStringFromPricingPerSku(z, eligibleProduct, eligibleProduct2, list, list2, z2));
        } else {
            iVar.d(AnalyticsContextData.getHubProductString(z, eligibleProduct, eligibleProduct2, list, z2));
        }
        iVar.d(getLinkCategory()).d(AnalyticsContextData.LINK_STORE_CONSUMER).d(AnalyticsContextData.MOD_FLOW_NAME);
        this.analyticsHelper.b(str, iVar.f());
    }
}
