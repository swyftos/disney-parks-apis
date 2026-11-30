package com.disney.commerce.hkdlcommercelib.constants;

import com.couchbase.lite.internal.core.C4Constants;
import kotlin.Metadata;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0007\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/constants/CommerceConstants;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", "Companion", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class CommerceConstants {
    public static final int $stable = 0;
    public static final String CHANNEL_CODE_COLLECTABLES = "collectables-APP";
    public static final String CHANNEL_CODE_HYBRID_DPA = "hybrid-DPA-APP";
    public static final String CHANNEL_CODE_MA_CARD = "ma-card-APP";
    public static final String CHANNEL_CODE_ONE_PLATFORM = "one-platform-APP";
    public static final String DEEPLINK_ORDER_HISTORY_DETAIL = "hkdl://fulfillment/orderhistory?orderId=%s";
    public static final String DEEPLINK_PARAM_FULFILLMENT_LOCATION = "fulfillmentLocation";
    public static final String DEEPLINK_PARAM_POI = "poi";
    public static final int MAX_QUANTITY_PER_TRANSACTION = 20;
    public static final String MOBILE_APP_CHANNEL = "MOBILE_APP";
    public static final String WEB_PAYMENT_STATUS_CANCELLED = "CANCELLED";
    public static final String WEB_PAYMENT_STATUS_FAILED = "PAYMENT_FAILED";
    public static final String WEB_PAYMENT_STATUS_PARTIALLY_FAILED = "PAYMENT_PARTIALLY_FAILED";
    public static final String WEB_PAYMENT_STATUS_PENDING = "PENDING";
    public static final String WEB_PAYMENT_STATUS_REFUNDED = "REFUNDED";
    public static final String WEB_PAYMENT_STATUS_SUCCESS = "SUCCESS";
    public static final String WEB_PAYMENT_STATUS_UNAVAILABLE = "PRODUCT_UNAVAILABLE";
}
