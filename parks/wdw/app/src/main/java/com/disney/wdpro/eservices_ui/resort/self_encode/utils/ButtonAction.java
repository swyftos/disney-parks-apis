package com.disney.wdpro.eservices_ui.resort.self_encode.utils;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/self_encode/utils/ButtonAction;", "", "action", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getAction", "()Ljava/lang/String;", "OPEN_SCANNER", "CANCEL_SCANNER", "GO_BACK", "CALL_ROOM_ENTRY", "CALL_ROOM_ENTRY_ALERT", "CLOSE", "SCAN_MAGIC_BAND_TO_UNLOCK_DOOR", "ASSIGN_MAGIC_BAND_TO_A_GUEST", "ROOM_ACCESS_MAGIC_BAND", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public enum ButtonAction {
    OPEN_SCANNER("OpenScanner"),
    CANCEL_SCANNER("CancelScanner"),
    GO_BACK("GoBack"),
    CALL_ROOM_ENTRY("CallRoomEntry"),
    CALL_ROOM_ENTRY_ALERT("CallRoomEntryUserAlert"),
    CLOSE("Close"),
    SCAN_MAGIC_BAND_TO_UNLOCK_DOOR("ScanMagicBandToUnlockDoor"),
    ASSIGN_MAGIC_BAND_TO_A_GUEST("AssignMagicBandToAGuest"),
    ROOM_ACCESS_MAGIC_BAND("RoomAccessMagicBands");

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    @NotNull
    private final String action;

    ButtonAction(String str) {
        this.action = str;
    }

    @NotNull
    public static EnumEntries<ButtonAction> getEntries() {
        return $ENTRIES;
    }

    @NotNull
    public final String getAction() {
        return this.action;
    }
}
