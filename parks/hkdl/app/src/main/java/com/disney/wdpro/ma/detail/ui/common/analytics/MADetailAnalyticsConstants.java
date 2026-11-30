package com.disney.wdpro.ma.detail.ui.common.analytics;

import kotlin.Metadata;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0010\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/ma/detail/ui/common/analytics/MADetailAnalyticsConstants;", "", "<init>", "()V", "KEY_LINK_CATEGORY", "", "KEY_FASTPASS_PARTY_SIZE", "KEY_FASTPASS_DATE", "KEY_FASTPASS_WINDOW", "KEY_FASTPASS_PARK", "KEY_PAGE_DETAIL_NAME", "KEY_STORE", "KEY_PRODUCTS", "EVAR42", "VALUE_LINK_CATEGORY_FASTPASS_MOD", "VALUE_LINK_CATEGORY_FASTPASS_PLUS", "VALUE_FASTPASS_STORE", "VALUE_FASTPASS_PRODUCT_CATEGORY_MOD", "ACTION_CANCEL_KEY", "ACTION_GET_DIRECTIONS", "ACTION_FP_DETAIL_MORE_INFO", "ma-detail-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MADetailAnalyticsConstants {
    public static final String ACTION_CANCEL_KEY = "DetailView_Cancel";
    public static final String ACTION_FP_DETAIL_MORE_INFO = "FPDetail_MoreInfo";
    public static final String ACTION_GET_DIRECTIONS = "DetailView_GetDirections";
    public static final String EVAR42 = "eVar42=";
    public static final MADetailAnalyticsConstants INSTANCE = new MADetailAnalyticsConstants();
    public static final String KEY_FASTPASS_DATE = "fastpass.date";
    public static final String KEY_FASTPASS_PARK = "fastpass.park";
    public static final String KEY_FASTPASS_PARTY_SIZE = "fastpass.partysize";
    public static final String KEY_FASTPASS_WINDOW = "fastpass.window";
    public static final String KEY_LINK_CATEGORY = "link.category";
    public static final String KEY_PAGE_DETAIL_NAME = "page.detailname";
    public static final String KEY_PRODUCTS = "products";
    public static final String KEY_STORE = "store";
    public static final String VALUE_FASTPASS_PRODUCT_CATEGORY_MOD = "FastPassMod";
    public static final String VALUE_FASTPASS_STORE = "FastPass+";
    public static final String VALUE_LINK_CATEGORY_FASTPASS_MOD = "FastPassMod";
    public static final String VALUE_LINK_CATEGORY_FASTPASS_PLUS = "FastPass+";

    private MADetailAnalyticsConstants() {
    }
}
