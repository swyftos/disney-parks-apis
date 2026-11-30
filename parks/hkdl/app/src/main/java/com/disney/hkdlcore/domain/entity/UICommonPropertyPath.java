package com.disney.hkdlcore.domain.entity;

import com.couchbase.lite.internal.core.C4Constants;
import com.google.android.gms.stats.CodePackage;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010¨\u0006\u0011"}, d2 = {"Lcom/disney/hkdlcore/domain/entity/UICommonPropertyPath;", C4Constants.LogDomain.DEFAULT, "path", C4Constants.LogDomain.DEFAULT, "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getPath", "()Ljava/lang/String;", CodePackage.COMMON, "DETAIL", "LISTING", "CHECKOUT", "SUBMITTED", "TERM_AND_CONDITION", "PROFILE_ORDERS", "VOUCHER", "MOBILE_ORDER", "hkdl-core-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public enum UICommonPropertyPath {
    COMMON("/property/ui-common/common/property"),
    DETAIL("/property/ui-common/detail/property"),
    LISTING("/property/ui-common/listing/property"),
    CHECKOUT("/property/ui-common/checkout/property"),
    SUBMITTED("/property/ui-common/submitted/property"),
    TERM_AND_CONDITION("/property/ui-common/tnc/property"),
    PROFILE_ORDERS("/property/ui-common/profile_orders/property"),
    VOUCHER("/property/ui-common/voucher/property"),
    MOBILE_ORDER("/property/ui-mobile-order/general/property");

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final String path;

    UICommonPropertyPath(String str) {
        this.path = str;
    }

    public static EnumEntries<UICommonPropertyPath> getEntries() {
        return $ENTRIES;
    }

    public final String getPath() {
        return this.path;
    }
}
