package com.allegion.accesssdk.models;

import com.allegion.accessblecredential.communication.AlCBORMessage;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/allegion/accesssdk/models/JWTPart;", "", "value", "", "(Ljava/lang/String;II)V", "getValue", "()I", "jwtHeader", "payload", AlCBORMessage.SIGNATURE, "AccessSdk_prodRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public enum JWTPart {
    jwtHeader(1),
    payload(2),
    signature(3);

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final int value;

    @NotNull
    public static EnumEntries<JWTPart> getEntries() {
        return $ENTRIES;
    }

    JWTPart(int i) {
        this.value = i;
    }

    public final int getValue() {
        return this.value;
    }
}
