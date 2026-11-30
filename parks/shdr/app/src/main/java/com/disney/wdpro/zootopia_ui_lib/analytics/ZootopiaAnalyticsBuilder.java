package com.disney.wdpro.zootopia_ui_lib.analytics;

import com.disney.wdpro.analytics.AnalyticsHelper;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010%\n\u0002\b\u0011\n\u0002\u0010\u0002\n\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\r\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\nH\u0016J\b\u0010\u000e\u001a\u00020\u0000H\u0016J\u001a\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\n2\b\u0010\u0011\u001a\u0004\u0018\u00010\nH\u0016J\u0010\u0010\u0012\u001a\u00020\u00002\u0006\u0010\u0013\u001a\u00020\nH\u0016J\b\u0010\u0014\u001a\u00020\u0000H\u0016J\u0010\u0010\u0015\u001a\u00020\u00002\u0006\u0010\u0016\u001a\u00020\nH\u0016J\u0010\u0010\u0017\u001a\u00020\u00002\u0006\u0010\u0018\u001a\u00020\nH\u0016J\u0010\u0010\u0019\u001a\u00020\u00002\u0006\u0010\u001a\u001a\u00020\nH\u0016J\u0010\u0010\u001b\u001a\u00020\u00002\u0006\u0010\u001c\u001a\u00020\nH\u0016J\b\u0010\u001d\u001a\u00020\u001eH\u0016R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\u0005R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001f"}, d2 = {"Lcom/disney/wdpro/zootopia_ui_lib/analytics/ZootopiaAnalyticsBuilder;", "Lcom/disney/wdpro/zootopia_ui_lib/analytics/ZootopiaAnalyticsApi;", "analyticsHelper", "Lcom/disney/wdpro/analytics/AnalyticsHelper;", "<init>", "(Lcom/disney/wdpro/analytics/AnalyticsHelper;)V", "getAnalyticsHelper", "()Lcom/disney/wdpro/analytics/AnalyticsHelper;", "setAnalyticsHelper", "eventName", "", "propertyMap", "", "setEventName", "setPageViewEvent", "addProperty", "propertyName", "propertyValue", "addScreenTypeProperty", "screenType", "addZootopiaHubScreenTypeProperty", "addPageNameProperty", "pageName", "addZootopiaIDProperty", "zootopiaID", "addCtaNameProperty", "ctaName", "addEntryPointProperty", "entryPoint", "track", "", "zootopia-ui-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ZootopiaAnalyticsBuilder implements ZootopiaAnalyticsApi {
    private AnalyticsHelper analyticsHelper;
    private String eventName;
    private final Map<String, String> propertyMap;

    public ZootopiaAnalyticsBuilder(AnalyticsHelper analyticsHelper) {
        Intrinsics.checkNotNullParameter(analyticsHelper, "analyticsHelper");
        this.analyticsHelper = analyticsHelper;
        this.eventName = "";
        this.propertyMap = new LinkedHashMap();
    }

    @Override // com.disney.wdpro.zootopia_ui_lib.analytics.ZootopiaAnalyticsApi
    public ZootopiaAnalyticsBuilder addCtaNameProperty(String ctaName) {
        Intrinsics.checkNotNullParameter(ctaName, "ctaName");
        this.propertyMap.put("cta_name", ctaName);
        return this;
    }

    @Override // com.disney.wdpro.zootopia_ui_lib.analytics.ZootopiaAnalyticsApi
    public ZootopiaAnalyticsBuilder addEntryPointProperty(String entryPoint) {
        Intrinsics.checkNotNullParameter(entryPoint, "entryPoint");
        this.propertyMap.put("entry_point", entryPoint);
        return this;
    }

    @Override // com.disney.wdpro.zootopia_ui_lib.analytics.ZootopiaAnalyticsApi
    public ZootopiaAnalyticsBuilder addPageNameProperty(String pageName) {
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        this.propertyMap.put("page_name", pageName);
        return this;
    }

    @Override // com.disney.wdpro.zootopia_ui_lib.analytics.ZootopiaAnalyticsApi
    public ZootopiaAnalyticsBuilder addProperty(String propertyName, String propertyValue) {
        Intrinsics.checkNotNullParameter(propertyName, "propertyName");
        Map<String, String> map = this.propertyMap;
        if (propertyValue == null || propertyValue.length() == 0) {
            propertyValue = "";
        }
        map.put(propertyName, propertyValue);
        return this;
    }

    @Override // com.disney.wdpro.zootopia_ui_lib.analytics.ZootopiaAnalyticsApi
    public ZootopiaAnalyticsBuilder addScreenTypeProperty(String screenType) {
        Intrinsics.checkNotNullParameter(screenType, "screenType");
        this.propertyMap.put("screen_type", screenType);
        return this;
    }

    @Override // com.disney.wdpro.zootopia_ui_lib.analytics.ZootopiaAnalyticsApi
    public ZootopiaAnalyticsBuilder addZootopiaHubScreenTypeProperty() {
        return addScreenTypeProperty(ZootopiaUIAnalyticsConstants.PROPERTY_VALUE_ZOOTOPIA_HUB);
    }

    @Override // com.disney.wdpro.zootopia_ui_lib.analytics.ZootopiaAnalyticsApi
    public ZootopiaAnalyticsBuilder addZootopiaIDProperty(String zootopiaID) {
        Intrinsics.checkNotNullParameter(zootopiaID, "zootopiaID");
        this.propertyMap.put(ZootopiaUIAnalyticsConstants.PROPERTY_KEY_ZOOTOPIA_ID, zootopiaID);
        return this;
    }

    public final AnalyticsHelper getAnalyticsHelper() {
        return this.analyticsHelper;
    }

    public final void setAnalyticsHelper(AnalyticsHelper analyticsHelper) {
        Intrinsics.checkNotNullParameter(analyticsHelper, "<set-?>");
        this.analyticsHelper = analyticsHelper;
    }

    @Override // com.disney.wdpro.zootopia_ui_lib.analytics.ZootopiaAnalyticsApi
    public ZootopiaAnalyticsBuilder setEventName(String eventName) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        this.eventName = eventName;
        return this;
    }

    @Override // com.disney.wdpro.zootopia_ui_lib.analytics.ZootopiaAnalyticsApi
    public ZootopiaAnalyticsBuilder setPageViewEvent() {
        this.eventName = "page_view";
        return this;
    }

    @Override // com.disney.wdpro.zootopia_ui_lib.analytics.ZootopiaAnalyticsApi
    public void track() {
        this.analyticsHelper.trackEvent(this.eventName, this.propertyMap);
    }
}
