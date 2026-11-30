package com.disney.wdpro.shdr_binding_lib.analytics;

import kotlin.Metadata;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000f\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/shdr_binding_lib/analytics/ScanAnalyticsConstants;", "", "<init>", "()V", "SCAN_CTA_CLICK_EVENT", "", "SCAN_CTA_NAME_EVENT", "PROPERTY_KEY_ENTRY_POINT", "SCAN_NUMBER", "SCREEN_TYPE_MY_BINDING", "PAGE_NAME_MY_BINDING_SCAN", "USER_ALERT_VIEW_EVENT", "QR_CODE_IS_NOT_RECOGNIZED", "CTA_ENTER_ID", "CTA_SELECT_PHOTO", "CTA_COMPLETE_SCAN", "SCAN", "ENTER_ID", "SELECT_PHOTO", "PROPERTY_VALUE_MY_PLAN", "shdr-binding-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ScanAnalyticsConstants {
    public static final String CTA_COMPLETE_SCAN = "finish_scan";
    public static final String CTA_ENTER_ID = "bind_enter_ID";
    public static final String CTA_SELECT_PHOTO = "bind_select_photo";
    public static final String ENTER_ID = "enter_id";
    public static final ScanAnalyticsConstants INSTANCE = new ScanAnalyticsConstants();
    public static final String PAGE_NAME_MY_BINDING_SCAN = "my_binding/scan";
    public static final String PROPERTY_KEY_ENTRY_POINT = "entry_point";
    public static final String PROPERTY_VALUE_MY_PLAN = "myplan";
    public static final String QR_CODE_IS_NOT_RECOGNIZED = "qr_code_is_not_recognized";
    public static final String SCAN = "scan";
    public static final String SCAN_CTA_CLICK_EVENT = "cta_click";
    public static final String SCAN_CTA_NAME_EVENT = "cta_name";
    public static final String SCAN_NUMBER = "scan_number";
    public static final String SCREEN_TYPE_MY_BINDING = "my_binding";
    public static final String SELECT_PHOTO = "select_photo";
    public static final String USER_ALERT_VIEW_EVENT = "user_alert_view";

    private ScanAnalyticsConstants() {
    }
}
