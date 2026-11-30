package com.disney.wdpro.ma.orion.cms.dynamicdata.purchased_entitlement_modal;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.apache.tika.mime.MimeTypesReaderMetKeys;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/purchased_entitlement_modal/BookingKey;", "", MimeTypesReaderMetKeys.MATCH_VALUE_ATTR, "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "BOOK_LL_NOW", "BOOK_LL_AFTER_REDEEMING", "NOT_AVAILABLE", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public enum BookingKey {
    BOOK_LL_NOW("BOOK_LL_NOW"),
    BOOK_LL_AFTER_REDEEMING("BOOK_LL_AFTER_REDEEMING"),
    NOT_AVAILABLE("NOT_AVAILABLE");

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    BookingKey(String str) {
    }

    @NotNull
    public static EnumEntries<BookingKey> getEntries() {
        return $ENTRIES;
    }
}
