package com.allegion.accesssdk.models.state;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/allegion/accesssdk/models/state/AuthenticationState;", "", "(Ljava/lang/String;I)V", "ENROLLING", "CREATING_CONNECTED_ACCOUNT", "SELECTING_CONNECTED_ACCOUNT", "COMPLETED", "AccessSdk_prodRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public enum AuthenticationState {
    ENROLLING,
    CREATING_CONNECTED_ACCOUNT,
    SELECTING_CONNECTED_ACCOUNT,
    COMPLETED;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    @NotNull
    public static EnumEntries<AuthenticationState> getEntries() {
        return $ENTRIES;
    }
}
