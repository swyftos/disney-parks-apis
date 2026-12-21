package com.allegion.accessblecredential.enums;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, d2 = {"Lcom/allegion/accessblecredential/enums/AlReply;", "", "lockReplyValue", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getLockReplyValue", "()Ljava/lang/String;", "setLockReplyValue", "(Ljava/lang/String;)V", "DATA_SUCCESS", "DATA_FAILURE", "SUCCESS", "FAIL", "UNKNOWN", "AccessBleCredential_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public enum AlReply {
    DATA_SUCCESS("dataSuccess"),
    DATA_FAILURE("dataFailure"),
    SUCCESS("credAccepted"),
    FAIL("credDenied"),
    UNKNOWN("credStatusUnknown");

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    @NotNull
    private String lockReplyValue;

    AlReply(String str) {
        this.lockReplyValue = str;
    }

    @NotNull
    public static EnumEntries<AlReply> getEntries() {
        return $ENTRIES;
    }

    @NotNull
    public final String getLockReplyValue() {
        return this.lockReplyValue;
    }

    public final void setLockReplyValue(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.lockReplyValue = str;
    }
}
