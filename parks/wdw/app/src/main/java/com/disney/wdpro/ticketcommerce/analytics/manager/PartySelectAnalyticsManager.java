package com.disney.wdpro.ticketcommerce.analytics.manager;

import com.disney.wdpro.analytics.i;
import com.disney.wdpro.analytics.k;
import com.disney.wdpro.ticketcommerce.analytics.AnalyticsContextData;
import com.disney.wdpro.ticketcommerce.analytics.TrackActions;
import com.disney.wdpro.ticketcommerce.analytics.TrackStates;
import com.disney.wdpro.ticketcommerce.mvp.models.AgeGroupCount;
import com.disney.wdpro.ticketcommerce.mvp.models.EligibleProduct;
import java.util.List;

/* JADX INFO: loaded from: classes28.dex */
public class PartySelectAnalyticsManager extends ModsAnalyticsManager {
    private static final String TAG = "PartySelectAnalyticsManager";

    public PartySelectAnalyticsManager(boolean z, k kVar) {
        super(kVar, z ? TrackStates.PARTY_SELECT_UPGRADE_STEM : TrackStates.PARTY_SELECT_STEM, TAG);
    }

    public void trackActionContinue(boolean z, EligibleProduct eligibleProduct, EligibleProduct eligibleProduct2, List<AgeGroupCount> list, boolean z2) {
        i iVar = new i(false);
        iVar.d(AnalyticsContextData.MOD_START_PARTY_SELECT);
        iVar.d(AnalyticsContextData.getHubProductString(z, eligibleProduct, eligibleProduct2, list, z2));
        iVar.d(getLinkCategory());
        iVar.d(AnalyticsContextData.LINK_STORE_CONSUMER);
        this.analyticsHelper.b(TrackActions.CONTINUE_ACTION, iVar.f());
    }

    public void trackState(boolean z, EligibleProduct eligibleProduct, EligibleProduct eligibleProduct2, List<AgeGroupCount> list, boolean z2) {
        i iVar = new i(false);
        iVar.d(AnalyticsContextData.getHubProductString(z, eligibleProduct, eligibleProduct2, list, z2));
        iVar.d(AnalyticsContextData.LINK_STORE_CONSUMER);
        this.analyticsHelper.d(this.pageStem, this.callingPageName, iVar.f());
    }
}
