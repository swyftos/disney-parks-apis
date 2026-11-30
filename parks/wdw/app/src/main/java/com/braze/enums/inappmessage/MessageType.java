package com.braze.enums.inappmessage;

import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/braze/enums/inappmessage/MessageType;", ResidentOffersDataFactory.EMPTY_STRING, "<init>", "(Ljava/lang/String;I)V", "SLIDEUP", "MODAL", "FULL", "HTML_FULL", "HTML", "CONTROL", "android-sdk-base_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public enum MessageType {
    SLIDEUP,
    MODAL,
    FULL,
    HTML_FULL,
    HTML,
    CONTROL;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    public static EnumEntries<MessageType> getEntries() {
        return $ENTRIES;
    }
}
