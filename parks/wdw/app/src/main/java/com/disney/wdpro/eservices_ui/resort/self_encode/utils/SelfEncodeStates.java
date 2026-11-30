package com.disney.wdpro.eservices_ui.resort.self_encode.utils;

import com.disney.wdpro.facility.model.LinkTabModule;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\u000f\u001a\u00020\u0003R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/self_encode/utils/SelfEncodeStates;", "", "state", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getState", "()Ljava/lang/String;", "SCREEN_LANDING", "MB_LINKING_LANDING", "MB_UNSUCCESS_UNLINKED", "SCANNER", "SUCCESS_SCAN", "UNSUCCESSFUL_SCAN", "SUCCESS_LINKING", "getContent", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public enum SelfEncodeStates {
    SCREEN_LANDING("landing"),
    MB_LINKING_LANDING("magicbandlinking/landing"),
    MB_UNSUCCESS_UNLINKED("magicbandlinking/unsuccess"),
    SCANNER(LinkTabModule.SCAN_TAB_KEY),
    SUCCESS_SCAN("scan/success"),
    UNSUCCESSFUL_SCAN("scan/unsuccess"),
    SUCCESS_LINKING("magicbandlinking/success");

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    @NotNull
    private final String state;

    SelfEncodeStates(String str) {
        this.state = str;
    }

    @NotNull
    public static EnumEntries<SelfEncodeStates> getEntries() {
        return $ENTRIES;
    }

    @NotNull
    public final String getContent() {
        return "content/myplans/detail/resort/magicband/roomentry/" + this.state;
    }

    @NotNull
    public final String getState() {
        return this.state;
    }
}
