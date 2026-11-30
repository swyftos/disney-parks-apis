package com.disney.commerce.hkdlcommercelib.constants;

import com.couchbase.lite.internal.core.C4Constants;
import kotlin.Metadata;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\n\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/constants/ErrorPageName;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", "PRODUCT_LISTING", C4Constants.LogDomain.DEFAULT, "PRODUCT_DETAIL", "CHECKOUT_PAGE", "APPLE_PAY_PAYMENT_PAGE", "ORDER_STATUS", "ORDER_HISTORY_LISTING", "ORDER_HISTORY_DETAIL", "TNC_PAGE", "VOUCHER_INPUT_PAGE", "VOUCHER_SELECTION_PAGE", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class ErrorPageName {
    public static final int $stable = 0;
    public static final String APPLE_PAY_PAYMENT_PAGE = "apple_pay";
    public static final String CHECKOUT_PAGE = "checkout";
    public static final ErrorPageName INSTANCE = new ErrorPageName();
    public static final String ORDER_HISTORY_DETAIL = "order_detail";
    public static final String ORDER_HISTORY_LISTING = "order_listing";
    public static final String ORDER_STATUS = "order_status";
    public static final String PRODUCT_DETAIL = "detail";
    public static final String PRODUCT_LISTING = "listing";
    public static final String TNC_PAGE = "tnc";
    public static final String VOUCHER_INPUT_PAGE = "voucher_input";
    public static final String VOUCHER_SELECTION_PAGE = "voucher_select";

    private ErrorPageName() {
    }
}
