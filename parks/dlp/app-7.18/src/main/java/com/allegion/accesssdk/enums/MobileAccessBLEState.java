package com.allegion.accesssdk.enums;

import com.allegion.accesssdk.interfaces.MobileAccessStateRepresentation;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u00012\u00020\u0002B\u000f\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010¨\u0006\u0011"}, d2 = {"Lcom/allegion/accesssdk/enums/MobileAccessBLEState;", "", "Lcom/allegion/accesssdk/interfaces/MobileAccessStateRepresentation;", "debugDescription", "", "(Ljava/lang/String;ILjava/lang/String;)V", "AUTHENTICATING", "UPDATING_CONNECTED_ACCOUNT_ACCESS_TOKEN", "RETRIEVING_ACCESS_RIGHTS", "SEARCHING_FOR_DEVICES", "RETRIEVING_ACCESS_PAYLOADS", "SENDING_DEVICE_PAYLOAD", "INITIALIZING", "IDLE", "UNINITIALIZING", "CONNECTING_DEVICE", "CLEARING_DEVICE_CACHE", "AccessSdk_prodRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public enum MobileAccessBLEState implements MobileAccessStateRepresentation {
    AUTHENTICATING("authenticating"),
    UPDATING_CONNECTED_ACCOUNT_ACCESS_TOKEN("updatingConnectedAccountAccessToken"),
    RETRIEVING_ACCESS_RIGHTS("retrievingAccessRights"),
    SEARCHING_FOR_DEVICES("searchingForDevices"),
    RETRIEVING_ACCESS_PAYLOADS("retrievingAccessPayloads"),
    SENDING_DEVICE_PAYLOAD("sendingDevicePayload"),
    INITIALIZING("initializing"),
    IDLE("idle"),
    UNINITIALIZING("uninitializing"),
    CONNECTING_DEVICE("connectingDevice"),
    CLEARING_DEVICE_CACHE("clearingDeviceCache");

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    @NotNull
    public static EnumEntries<MobileAccessBLEState> getEntries() {
        return $ENTRIES;
    }

    MobileAccessBLEState(String str) {
    }
}
