package com.disney.commerce.hkdlcommercelib.di.manager;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.commerce.hkdlcommercelib.constants.CommerceConstants;
import com.disney.commerce.hkdlcommercelib.features.voucher.VoucherFragmentV2;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fj\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\r"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/di/manager/ProductListResourceStatus;", C4Constants.LogDomain.DEFAULT, "<init>", "(Ljava/lang/String;I)V", "LOADING", CommerceConstants.WEB_PAYMENT_STATUS_SUCCESS, "FAILURE", VoucherFragmentV2.BUNDLE_KEY_ENTRY_POINT, "Lcom/disney/commerce/hkdlcommercelib/di/manager/EntryPoint;", "getEntryPoint", "()Lcom/disney/commerce/hkdlcommercelib/di/manager/EntryPoint;", "setEntryPoint", "(Lcom/disney/commerce/hkdlcommercelib/di/manager/EntryPoint;)V", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public enum ProductListResourceStatus {
    LOADING,
    SUCCESS,
    FAILURE;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private EntryPoint entryPoint;

    public static EnumEntries<ProductListResourceStatus> getEntries() {
        return $ENTRIES;
    }

    public final EntryPoint getEntryPoint() {
        return this.entryPoint;
    }

    public final void setEntryPoint(EntryPoint entryPoint) {
        this.entryPoint = entryPoint;
    }
}
