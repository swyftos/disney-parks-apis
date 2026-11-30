package com.disney.wdpro.zootopia_ui_lib.analytics;

import kotlin.Metadata;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u001c\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006!"}, d2 = {"Lcom/disney/wdpro/zootopia_ui_lib/analytics/ZootopiaUIAnalyticsConstants;", "", "<init>", "()V", "EVENT_ZOOTOPIA_SHARE_CTA_CLICK", "", "EVENT_ZOOTOPIA_BINDING_LIST_BINDING_TICKET_AP_CLICK", "EVENT_ZOOTOPIA_BINDING_LIST_CONFIRMATION_CLICK", "EVENT_ZOOTOPIA_VIEW_MSG_CLICK", "EVENT_ZOOTOPIA_VIEW_COUPON_CLICK", "PROPERTY_KEY_ENTRY_POINT", "PROPERTY_KEY_ZOOTOPIA_ID", "PROPERTY_KEY_CTA_NAME", "PROPERTY_KEY_PRODUCT_CATEGORY", "PROPERTY_KEY_PRODUCT_TYPE", "PROPERTY_KEY_PRODUCT_NAME", "PROPERTY_KEY_PRODUCT_CODE", "PROPERTY_KEY_CONTENT_NAME", "PROPERTY_KEY_COUPON_NAME", "PROPERTY_KEY_COUPON_ID", "PROPERTY_KEY_COUPON_PRODUCT_CODE", "PROPERTY_KEY_COUPON_TYPE", "PROPERTY_KEY_REDEMPTION_TYPE", "PROPERTY_KEY_REDEMPTION_METHOD", "PROPERTY_VALUE_ZOOTOPIA_HUB", "PROPERTY_VALUE_WECHAT_FRIEND", "PROPERTY_VALUE_WECHAT_PYQ", "PROPERTY_VALUE_SAVE_TO_ALBUM", "PROPERTY_VALUE_TOOLS_ZOOTOPIA_HUB_SHARE", "PROPERTY_VALUE_TOOLS_ZOOTOPIA_HUB_ZID_BINDING_LIST", "PROPERTY_VALUE_PARK_TICKET", "PROPERTY_VALUE_ANNUAL_PASS", "PROPERTY_VALUE_TOOLS_ZOOTOPIA_HUB_MAILBOX", "zootopia-ui-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ZootopiaUIAnalyticsConstants {
    public static final String EVENT_ZOOTOPIA_BINDING_LIST_BINDING_TICKET_AP_CLICK = "zootopia_binding_list_binding_ticket_ap_click";
    public static final String EVENT_ZOOTOPIA_BINDING_LIST_CONFIRMATION_CLICK = "zootopia_binding_list_confirmation_click";
    public static final String EVENT_ZOOTOPIA_SHARE_CTA_CLICK = "zootopia_share_cta_click";
    public static final String EVENT_ZOOTOPIA_VIEW_COUPON_CLICK = "zootopia_view_coupon_click";
    public static final String EVENT_ZOOTOPIA_VIEW_MSG_CLICK = "zootopia_view_msg_click";
    public static final ZootopiaUIAnalyticsConstants INSTANCE = new ZootopiaUIAnalyticsConstants();
    public static final String PROPERTY_KEY_CONTENT_NAME = "content_name";
    public static final String PROPERTY_KEY_COUPON_ID = "coupon_id";
    public static final String PROPERTY_KEY_COUPON_NAME = "coupon_name";
    public static final String PROPERTY_KEY_COUPON_PRODUCT_CODE = "coupon_product_code";
    public static final String PROPERTY_KEY_COUPON_TYPE = "coupon_type";
    public static final String PROPERTY_KEY_CTA_NAME = "cta_name";
    public static final String PROPERTY_KEY_ENTRY_POINT = "entry_point";
    public static final String PROPERTY_KEY_PRODUCT_CATEGORY = "product_category";
    public static final String PROPERTY_KEY_PRODUCT_CODE = "product_code";
    public static final String PROPERTY_KEY_PRODUCT_NAME = "product_name";
    public static final String PROPERTY_KEY_PRODUCT_TYPE = "product_type";
    public static final String PROPERTY_KEY_REDEMPTION_METHOD = "redemption_method";
    public static final String PROPERTY_KEY_REDEMPTION_TYPE = "redemption_type";
    public static final String PROPERTY_KEY_ZOOTOPIA_ID = "zootopia_id";
    public static final String PROPERTY_VALUE_ANNUAL_PASS = "annual_pass";
    public static final String PROPERTY_VALUE_PARK_TICKET = "park_ticket";
    public static final String PROPERTY_VALUE_SAVE_TO_ALBUM = "save_to_album";
    public static final String PROPERTY_VALUE_TOOLS_ZOOTOPIA_HUB_MAILBOX = "tools/zootopia_hub/mailbox";
    public static final String PROPERTY_VALUE_TOOLS_ZOOTOPIA_HUB_SHARE = "tools/zootopia_hub/%s/share";
    public static final String PROPERTY_VALUE_TOOLS_ZOOTOPIA_HUB_ZID_BINDING_LIST = "tools/zootopia_hub/zid/binding/list";
    public static final String PROPERTY_VALUE_WECHAT_FRIEND = "wechat_friend";
    public static final String PROPERTY_VALUE_WECHAT_PYQ = "wechat_pyq";
    public static final String PROPERTY_VALUE_ZOOTOPIA_HUB = "zootopia_hub";

    private ZootopiaUIAnalyticsConstants() {
    }
}
