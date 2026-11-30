package com.disney.wdpro.commercecheckout.analytics.managers;

import com.disney.wdpro.analytics.i;
import com.disney.wdpro.analytics.k;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.bookingservices.model.AnalyticsData;
import com.disney.wdpro.bookingservices.model.CheckoutBody;
import com.disney.wdpro.commercecheckout.analytics.AnalyticsContextData;
import com.disney.wdpro.commercecheckout.analytics.TrackActions;
import com.disney.wdpro.commercecheckout.ui.fragments.AnalyticsConfiguration;
import com.google.common.base.d;
import com.google.common.base.y;
import com.google.common.collect.q1;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public class SignContractAnalyticsManager {
    private AnalyticsConfiguration analyticsConfiguration;
    private AnalyticsData analyticsData;
    private final k analyticsHelper;
    private final String callingPageName;
    private final o crashHelper;
    private final String pageStem;

    public SignContractAnalyticsManager(k kVar, String str, AnalyticsConfiguration analyticsConfiguration, CheckoutBody checkoutBody, String str2, o oVar) {
        this.analyticsConfiguration = analyticsConfiguration;
        this.analyticsHelper = kVar;
        this.pageStem = str2;
        this.callingPageName = str;
        this.crashHelper = oVar;
        if (checkoutBody instanceof AnalyticsData) {
            this.analyticsData = (AnalyticsData) checkoutBody;
            return;
        }
        throw new ClassCastException(CheckoutBody.class.getSimpleName() + " should implement " + AnalyticsData.class.getSimpleName());
    }

    private Map<String, Object> buildNewRelicMap(Map.Entry<String, Object>[] entryArr, String str, String str2, String str3) {
        HashMap mapT = q1.t();
        if (!y.b(str)) {
            mapT.put("callingPageName", str);
        }
        if (y.b(str2)) {
            mapT.put("state", str3);
            mapT.put("eventName", "TrackState");
        } else {
            mapT.put("action", str2);
            mapT.put("eventName", "TrackAction");
        }
        for (Map.Entry<String, Object> entry : entryArr) {
            mapT.put(entry.getKey(), String.valueOf(entry.getValue()));
        }
        return mapT;
    }

    private void trackAction(String str) {
        i iVar = new i(false);
        iVar.c(AnalyticsContextData.LINK_CATEGORY, this.analyticsConfiguration.getLinkCategory());
        this.analyticsHelper.b(str, iVar.f());
        if (this.analyticsConfiguration.isEnableNewRelicTracker()) {
            this.crashHelper.recordCustomEvent("AnalyticsCommerce", (String) null, buildNewRelicMap(iVar.e(), null, str, null));
        }
    }

    public void trackActionSaveAsPdf() {
        trackAction(TrackActions.ACTION_SAVE_AS_PDF);
    }

    public void trackActionSectionKeyPressed(String str) {
        trackAction(d.LOWER_HYPHEN.to(d.UPPER_CAMEL, str));
    }

    public void trackSignButtonAction() {
        trackAction(TrackActions.ACTION_SIGN_AGREEMENT);
    }

    public void trackState(String str, int i) {
        i iVar = new i(false);
        iVar.d(AnalyticsContextData.getProductString(this.analyticsData.getProductString()));
        iVar.d(AnalyticsContextData.getPartySize(this.analyticsData.getPartySize()));
        this.analyticsHelper.d(this.pageStem, this.callingPageName, iVar.f());
        if (this.analyticsConfiguration.isEnableNewRelicTracker()) {
            this.crashHelper.recordCustomEvent("AnalyticsCommerce", (String) null, buildNewRelicMap(iVar.e(), this.callingPageName, null, this.pageStem));
        }
    }
}
