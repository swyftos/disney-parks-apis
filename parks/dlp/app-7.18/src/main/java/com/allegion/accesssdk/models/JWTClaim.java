package com.allegion.accesssdk.models;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0019\u0010\u0002\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\bj\u0002\b\tj\u0002\b\n\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u000b"}, d2 = {"Lcom/allegion/accesssdk/models/JWTClaim;", "", "value", "Lkotlin/UShort;", "(Ljava/lang/String;IS)V", "getValue-Mh2AYeg", "()S", "S", "subjectClaim", "emailClaim", "integrationIdClaim", "AccessSdk_prodRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public enum JWTClaim {
    subjectClaim(1),
    emailClaim(2),
    integrationIdClaim(4);

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final short value;

    @NotNull
    public static EnumEntries<JWTClaim> getEntries() {
        return $ENTRIES;
    }

    JWTClaim(short s) {
        this.value = s;
    }

    /* JADX INFO: renamed from: getValue-Mh2AYeg, reason: not valid java name and from getter */
    public final short getValue() {
        return this.value;
    }
}
