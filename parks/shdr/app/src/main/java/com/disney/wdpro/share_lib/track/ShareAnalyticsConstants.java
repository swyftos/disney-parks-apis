package com.disney.wdpro.share_lib.track;

import kotlin.Metadata;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\t\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/share_lib/track/ShareAnalyticsConstants;", "", "<init>", "()V", "CTA_CLICK_EVENT", "", "EXTERNAL_SHARE_VIEW_EVENT", "EXTERNAL_SHARE_CLICK_EVENT", "CTA_NAME_ACTION_KEY", "SHARE_POPUP_VIEW_EVENT", "SHARE_POPUP_CLICK_EVENT", "POPUP_NAME_KEY", "SHARE_POPUP_NAME", "SHARE_REMINDER_POPUP_NAME", "share-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ShareAnalyticsConstants {
    public static final String CTA_CLICK_EVENT = "cta_click";
    public static final String CTA_NAME_ACTION_KEY = "cta_name";
    public static final String EXTERNAL_SHARE_CLICK_EVENT = "external_share_click";
    public static final String EXTERNAL_SHARE_VIEW_EVENT = "external_share_view";
    public static final ShareAnalyticsConstants INSTANCE = new ShareAnalyticsConstants();
    public static final String POPUP_NAME_KEY = "popup_name";
    public static final String SHARE_POPUP_CLICK_EVENT = "popup_click";
    public static final String SHARE_POPUP_NAME = "share";
    public static final String SHARE_POPUP_VIEW_EVENT = "popup_view";
    public static final String SHARE_REMINDER_POPUP_NAME = "share_reminder";

    private ShareAnalyticsConstants() {
    }
}
