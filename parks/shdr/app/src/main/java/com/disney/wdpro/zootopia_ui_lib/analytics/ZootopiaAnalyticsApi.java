package com.disney.wdpro.zootopia_ui_lib.analytics;

import kotlin.Metadata;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0006\u001a\u00020\u0003H&J\u001a\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u00052\b\u0010\t\u001a\u0004\u0018\u00010\u0005H&J\u0010\u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\u0005H&J\b\u0010\f\u001a\u00020\u0003H&J\u0010\u0010\r\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u0005H&J\u0010\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u0005H&J\u0010\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u0005H&J\u0010\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u0005H&J\b\u0010\u0015\u001a\u00020\u0016H&¨\u0006\u0017À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/zootopia_ui_lib/analytics/ZootopiaAnalyticsApi;", "", "setEventName", "Lcom/disney/wdpro/zootopia_ui_lib/analytics/ZootopiaAnalyticsBuilder;", "eventName", "", "setPageViewEvent", "addProperty", "propertyName", "propertyValue", "addScreenTypeProperty", "screenType", "addZootopiaHubScreenTypeProperty", "addPageNameProperty", "pageName", "addZootopiaIDProperty", "zootopiaID", "addCtaNameProperty", "ctaName", "addEntryPointProperty", "entryPoint", "track", "", "zootopia-ui-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface ZootopiaAnalyticsApi {
    ZootopiaAnalyticsBuilder addCtaNameProperty(String ctaName);

    ZootopiaAnalyticsBuilder addEntryPointProperty(String entryPoint);

    ZootopiaAnalyticsBuilder addPageNameProperty(String pageName);

    ZootopiaAnalyticsBuilder addProperty(String propertyName, String propertyValue);

    ZootopiaAnalyticsBuilder addScreenTypeProperty(String screenType);

    ZootopiaAnalyticsBuilder addZootopiaHubScreenTypeProperty();

    ZootopiaAnalyticsBuilder addZootopiaIDProperty(String zootopiaID);

    ZootopiaAnalyticsBuilder setEventName(String eventName);

    ZootopiaAnalyticsBuilder setPageViewEvent();

    void track();
}
