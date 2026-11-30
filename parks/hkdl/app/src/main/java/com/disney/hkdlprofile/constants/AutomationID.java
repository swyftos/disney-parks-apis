package com.disney.hkdlprofile.constants;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/disney/hkdlprofile/constants/AutomationID;", "", "value", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "CANCEL_BTN", "LEAVE_BTN", "GENERAL_CON_HEADER_BTN_BACK", "hkdlprofile_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public enum AutomationID {
    CANCEL_BTN("cancel_btn"),
    LEAVE_BTN("leave_btn"),
    GENERAL_CON_HEADER_BTN_BACK("general_con_header_btn_back");

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final String value;

    AutomationID(String str) {
        this.value = str;
    }

    public static EnumEntries<AutomationID> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }
}
