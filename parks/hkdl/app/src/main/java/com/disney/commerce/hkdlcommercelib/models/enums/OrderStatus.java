package com.disney.commerce.hkdlcommercelib.models.enums;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.commerce.hkdlcommercelib.constants.CommerceConstants;
import com.squareup.moshi.e;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@e(generateAdapter = true)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u000e\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u000f"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/models/enums/OrderStatus;", C4Constants.LogDomain.DEFAULT, "<init>", "(Ljava/lang/String;I)V", CommerceConstants.WEB_PAYMENT_STATUS_SUCCESS, CommerceConstants.WEB_PAYMENT_STATUS_PENDING, CommerceConstants.WEB_PAYMENT_STATUS_CANCELLED, CommerceConstants.WEB_PAYMENT_STATUS_FAILED, CommerceConstants.WEB_PAYMENT_STATUS_UNAVAILABLE, CommerceConstants.WEB_PAYMENT_STATUS_PARTIALLY_FAILED, "MANUAL_REFUND_REQUESTED", "ORDER_CANCEL_REQUESTED", "ORDER_MANUAL_CANCEL_REQUESTED", "REFUND_REQUESTED", "REFUND_MANUAL_REQUESTED", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public enum OrderStatus {
    SUCCESS,
    PENDING,
    CANCELLED,
    PAYMENT_FAILED,
    PRODUCT_UNAVAILABLE,
    PAYMENT_PARTIALLY_FAILED,
    MANUAL_REFUND_REQUESTED,
    ORDER_CANCEL_REQUESTED,
    ORDER_MANUAL_CANCEL_REQUESTED,
    REFUND_REQUESTED,
    REFUND_MANUAL_REQUESTED;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    public static EnumEntries<OrderStatus> getEntries() {
        return $ENTRIES;
    }
}
