package com.disney.wdpro.sag.deeplink;

import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0003\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0004\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0005\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0006\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0007\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\b\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\t\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\n\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"DEEP_LINK_STORE_LIST", "", "DEEP_LINK_CART", "DEEP_LINK_PURCHASE_HISTORY", "DEEP_LINK_FIND_MERCHANDISE_SEARCH", "DEEP_LINK_FIND_MERCHANDISE_PRODUCT", "DEEP_LINK_PRICE_CHECKER", "DEEP_LINK_FACILITY_ID_PARAM_KEY", "DEEP_LINK_QR_CODE_PARAM_KEY", "DEEP_LINK_SEARCH_QUERY_PARAM_KEY", "DEEP_LINK_SKU_PARAM_KEY", "scan-and-go-lib_release"}, k = ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
@JvmName(name = "ScanAndGoDeepLinks")
public final class ScanAndGoDeepLinks {

    @NotNull
    public static final String DEEP_LINK_CART = "mobile-checkout/cart";

    @NotNull
    public static final String DEEP_LINK_FACILITY_ID_PARAM_KEY = "facilityId";

    @NotNull
    public static final String DEEP_LINK_FIND_MERCHANDISE_PRODUCT = "find-merchandise/product";

    @NotNull
    public static final String DEEP_LINK_FIND_MERCHANDISE_SEARCH = "find-merchandise/search";

    @NotNull
    public static final String DEEP_LINK_PRICE_CHECKER = "price-checker/scanner";

    @NotNull
    public static final String DEEP_LINK_PURCHASE_HISTORY = "mobile-checkout/purchasehistory";

    @NotNull
    public static final String DEEP_LINK_QR_CODE_PARAM_KEY = "isQRCode";

    @NotNull
    public static final String DEEP_LINK_SEARCH_QUERY_PARAM_KEY = "query";

    @NotNull
    public static final String DEEP_LINK_SKU_PARAM_KEY = "sku";

    @NotNull
    public static final String DEEP_LINK_STORE_LIST = "mobile-checkout/stores";
}
