package com.disney.wdpro.apcommerce.analytics.managers;

import com.disney.wdpro.analytics.i;
import com.disney.wdpro.analytics.k;
import com.disney.wdpro.apcommerce.analytics.AnalyticsContextDataConstants;
import com.disney.wdpro.apcommerce.analytics.TrackActions;
import com.disney.wdpro.apcommerce.ui.managers.accessors.SelectPaymentOptionDataAccessor;
import java.util.AbstractMap;

/* JADX INFO: loaded from: classes33.dex */
public class SelectPaymentAnalyticsManager extends AnalyticsManager {
    private AbstractMap.SimpleImmutableEntry<String, String> category;

    public SelectPaymentAnalyticsManager(k kVar, String str, String str2, AbstractMap.SimpleImmutableEntry<String, String> simpleImmutableEntry) {
        super(kVar, str, str2);
        this.category = simpleImmutableEntry;
    }

    public void trackActionReviewAndPurchase(boolean z) {
        i iVar = new i(false);
        iVar.d(this.category);
        if (z) {
            iVar.d(AnalyticsContextDataConstants.MONTHLY_PAYMENT);
        }
        iVar.a(this.analyticsHelper.r());
        this.analyticsHelper.b(TrackActions.REVIEW_AND_PURCHASE_ACTION, iVar.f());
    }

    public void trackState(SelectPaymentOptionDataAccessor selectPaymentOptionDataAccessor, boolean z) {
        i iVar = new i(false);
        if (selectPaymentOptionDataAccessor != null) {
            iVar.b(AnalyticsContextDataConstants.PARTY_SIZE, selectPaymentOptionDataAccessor.getSelectedItems() != null ? selectPaymentOptionDataAccessor.getSelectedItems().size() : 0);
        }
        if (z) {
            iVar.d(AnalyticsContextDataConstants.AP_CHAT_OPTION);
        }
        iVar.a(this.analyticsHelper.r());
        this.analyticsHelper.d(this.pageStem, this.callingPageName, iVar.f());
    }
}
