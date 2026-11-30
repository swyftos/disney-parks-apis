package com.disney.commerce.hkdlcommercelib.constants;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.dpep_database.util.objects.MethodChannelParams;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u0000 \u00072\u00020\u0001:\u0001\u0007B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005¨\u0006\b"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/constants/DeeplinkConstants;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", "getFindOnMapDeeplink", C4Constants.LogDomain.DEFAULT, MethodChannelParams.FACILITY_ID, "Companion", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class DeeplinkConstants {
    public static final int $stable = 0;
    private static final String FIND_ON_MAP = "hkdl://finder/findonmap?facilityId={{value}}";
    public static final String KEY_NATIVE = "NATIVE";
    public static final String KEY_PRODUCT_LISTING_ID = "productListingId";
    public static final String KEY_PRODUCT_LISTING_ID_WITH_TAB = "productListingId_tab";
    public static final String WHERE_IS_THE_VOUCHER_CODE_URI = "hkdl://hub?id=where-is-the-voucher-code";

    public final String getFindOnMapDeeplink(String facilityId) {
        Intrinsics.checkNotNullParameter(facilityId, MethodChannelParams.FACILITY_ID);
        return StringsKt.replace$default(FIND_ON_MAP, "{{value}}", facilityId, false, 4, (Object) null);
    }
}
