package com.disney.commerce.hkdlcommercelib.features.checkout;

import com.couchbase.lite.internal.core.C4Constants;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/features/checkout/CheckoutItemType;", C4Constants.LogDomain.DEFAULT, "<init>", "(Ljava/lang/String;I)V", "UPDATED", "AVAILABLE", "UNAVAILABLE", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public enum CheckoutItemType {
    UPDATED,
    AVAILABLE,
    UNAVAILABLE;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    public static EnumEntries<CheckoutItemType> getEntries() {
        return $ENTRIES;
    }
}
