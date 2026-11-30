package com.disney.wdpro.shdr.deeplink.analytics;

import kotlin.Metadata;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/shdr/deeplink/analytics/AppLinkAnalyticsConstants;", "", "<init>", "()V", "EVENT_APP_DEEPLINK_LAUNCH", "", "PROPERTY_SHORT_LINK", "PROPERTY_DEEPLINK_NAME", "PROPERTY_DEEPLINK_PREFIX", "PROPERTY_DEEPLINK_ROUTER", "PROPERTY_DEEPLINK_CHANNEL", "deeplink_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AppLinkAnalyticsConstants {
    public static final String EVENT_APP_DEEPLINK_LAUNCH = "app_deeplink_launch";
    public static final AppLinkAnalyticsConstants INSTANCE = new AppLinkAnalyticsConstants();
    public static final String PROPERTY_DEEPLINK_CHANNEL = "deeplink_channel";
    public static final String PROPERTY_DEEPLINK_NAME = "deeplink_name";
    public static final String PROPERTY_DEEPLINK_PREFIX = "deeplink_prefix";
    public static final String PROPERTY_DEEPLINK_ROUTER = "deeplink_router";
    public static final String PROPERTY_SHORT_LINK = "short_link";

    private AppLinkAnalyticsConstants() {
    }
}
