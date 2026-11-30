package com.disney.wdpro.ma.orion.cms.dynamicdata.booked_experience;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.apache.tika.mime.MimeTypesReaderMetKeys;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/ma/orion/cms/dynamicdata/booked_experience/ContentKey;", "", MimeTypesReaderMetKeys.MATCH_VALUE_ATTR, "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "DETAILS", "MODIFY", "CANCEL", "BOOK_ANOTHER_AVAILABLE", "BOOK_ANOTHER_UNAVAILABLE", "VIEW_MY_DAY", "REDEEM", "LEAVE_QUEUE", "orion-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public enum ContentKey {
    DETAILS("DETAILS"),
    MODIFY("MODIFY"),
    CANCEL("CANCEL"),
    BOOK_ANOTHER_AVAILABLE("BOOK_ANOTHER_AVAILABLE"),
    BOOK_ANOTHER_UNAVAILABLE("BOOK_ANOTHER_UNAVAILABLE"),
    VIEW_MY_DAY("VIEW_MY_DAY"),
    REDEEM("REDEEM"),
    LEAVE_QUEUE("LEAVE_QUEUE");

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    ContentKey(String str) {
    }

    @NotNull
    public static EnumEntries<ContentKey> getEntries() {
        return $ENTRIES;
    }
}
