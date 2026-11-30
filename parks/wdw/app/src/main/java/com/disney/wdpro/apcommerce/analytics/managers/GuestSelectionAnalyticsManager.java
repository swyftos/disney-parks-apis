package com.disney.wdpro.apcommerce.analytics.managers;

import com.disney.wdpro.analytics.i;
import com.disney.wdpro.analytics.k;
import com.disney.wdpro.apcommerce.analytics.AnalyticsContextDataConstants;
import com.disney.wdpro.apcommerce.analytics.TrackActions;
import com.disney.wdpro.apcommerce.ui.managers.accessors.SalesGuestSelectionDataAccessor;
import com.google.common.base.s;
import java.util.AbstractMap;
import java.util.Map;

/* JADX INFO: loaded from: classes33.dex */
public class GuestSelectionAnalyticsManager extends AnalyticsManager {
    private AbstractMap.SimpleImmutableEntry<String, String> category;
    private SalesGuestSelectionDataAccessor salesGuestSelectionDataAccessor;

    public GuestSelectionAnalyticsManager(k kVar, String str, String str2, AbstractMap.SimpleImmutableEntry<String, String> simpleImmutableEntry, SalesGuestSelectionDataAccessor salesGuestSelectionDataAccessor) {
        super(kVar, str, str2);
        s.t(salesGuestSelectionDataAccessor, "salesGuestSelectionDataAccessor cannot be null.");
        this.salesGuestSelectionDataAccessor = salesGuestSelectionDataAccessor;
        this.category = simpleImmutableEntry;
    }

    public void trackActionAddGuest() {
        this.analyticsHelper.e("AddAGuest", new Map.Entry[]{this.category});
    }

    public void trackActionContinue() {
        this.analyticsHelper.e("Continue", new Map.Entry[]{this.category});
    }

    public void trackActionSelectGuest(boolean z) {
        this.analyticsHelper.e(z ? TrackActions.GUEST_SELECT_GUEST_SELECTED : TrackActions.GUEST_SELECT_GUEST_DESELECTED, new Map.Entry[]{this.category});
    }

    public void trackActionUpdateAge() {
        this.analyticsHelper.e("UpdateAge", new Map.Entry[]{this.category});
    }

    public void trackState(int i, boolean z) {
        i iVar = new i(false);
        iVar.b(AnalyticsContextDataConstants.PARTY_SIZE, i);
        iVar.c(AnalyticsContextDataConstants.PRODUCT_STRING_KEY, this.salesGuestSelectionDataAccessor.buildAnalyticsProductString());
        if (z) {
            iVar.d(AnalyticsContextDataConstants.AP_CHAT_OPTION);
        }
        iVar.a(this.analyticsHelper.r());
        this.analyticsHelper.d(this.pageStem, this.callingPageName, iVar.f());
    }
}
