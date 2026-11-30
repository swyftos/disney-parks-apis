package com.disney.commerce.hkdlcommercelib.models.ui;

import com.couchbase.lite.internal.core.C4Constants;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/disney/commerce/hkdlcommercelib/models/ui/DPADetailSectionType;", C4Constants.LogDomain.DEFAULT, "<init>", "(Ljava/lang/String;I)V", "PACKAGE_INCLUDE", "SHOWTIME", "IMPORTANT_DETAIL", "HOW_TO_USE", "ADDITIONAL", "TERMS_AND_CONDITION", "hkdl-commerce-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public enum DPADetailSectionType {
    PACKAGE_INCLUDE,
    SHOWTIME,
    IMPORTANT_DETAIL,
    HOW_TO_USE,
    ADDITIONAL,
    TERMS_AND_CONDITION;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    public static EnumEntries<DPADetailSectionType> getEntries() {
        return $ENTRIES;
    }
}
