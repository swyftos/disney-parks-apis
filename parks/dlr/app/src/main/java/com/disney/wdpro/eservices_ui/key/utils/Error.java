package com.disney.wdpro.eservices_ui.key.utils;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0011\u0018\u00002\u00020\u0001B1\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nBG\b\u0016\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0005\u0012\b\b\u0001\u0010\f\u001a\u00020\r\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\u000fR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u0012R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0011\"\u0004\b\u0014\u0010\u0015R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R \u0010\f\u001a\u00020\r2\u0006\u0010\u001a\u001a\u00020\r8\u0006@BX\u0087\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\"\u0010\u000e\u001a\u0004\u0018\u00010\u00032\b\u0010\u001a\u001a\u0004\u0018\u00010\u0003@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0011¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/eservices_ui/key/utils/Error;", "", "code", "", "isRetryable", "", "logMessageText", "exception", "", "<init>", "(Ljava/lang/String;ZLjava/lang/String;Ljava/lang/Throwable;)V", "retryable", "message", "", "messageText", "(Ljava/lang/String;ZILjava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V", "getCode", "()Ljava/lang/String;", "()Z", "getLogMessageText", "setLogMessageText", "(Ljava/lang/String;)V", "getException", "()Ljava/lang/Throwable;", "setException", "(Ljava/lang/Throwable;)V", "value", "getMessage", "()I", "getMessageText", "resort-key_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class Error {

    @Nullable
    private final String code;

    @Nullable
    private Throwable exception;
    private final boolean isRetryable;

    @Nullable
    private String logMessageText;
    private int message;

    @Nullable
    private String messageText;

    public Error(@Nullable String str, boolean z, @Nullable String str2, @Nullable Throwable th) {
        this.code = str;
        this.isRetryable = z;
        this.logMessageText = str2;
        this.exception = th;
    }

    @Nullable
    public final String getCode() {
        return this.code;
    }

    @Nullable
    public final Throwable getException() {
        return this.exception;
    }

    @Nullable
    public final String getLogMessageText() {
        return this.logMessageText;
    }

    public final int getMessage() {
        return this.message;
    }

    @Nullable
    public final String getMessageText() {
        return this.messageText;
    }

    /* JADX INFO: renamed from: isRetryable, reason: from getter */
    public final boolean getIsRetryable() {
        return this.isRetryable;
    }

    public final void setException(@Nullable Throwable th) {
        this.exception = th;
    }

    public final void setLogMessageText(@Nullable String str) {
        this.logMessageText = str;
    }

    public /* synthetic */ Error(String str, boolean z, String str2, Throwable th, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, z, (i & 4) != 0 ? null : str2, (i & 8) != 0 ? null : th);
    }

    public /* synthetic */ Error(String str, boolean z, int i, String str2, String str3, Throwable th, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, z, i, str2, (i2 & 16) != 0 ? null : str3, (i2 & 32) != 0 ? null : th);
    }

    public Error(@Nullable String str, boolean z, int i, @Nullable String str2, @Nullable String str3, @Nullable Throwable th) {
        this(str, z, str3, th);
        this.message = i;
        this.messageText = str2;
    }
}
