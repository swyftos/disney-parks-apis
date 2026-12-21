package com.allegion.logging.entry;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\r\b\u0000\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\u0016\u0010\n\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\f0\u000b\"\u0004\u0018\u00010\f¢\u0006\u0002\u0010\rR\u0014\u0010\u0006\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR \u0010\n\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\f0\u000bX\u0096\u0004¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000fR\u0016\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0014\u0010\t\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u000f¨\u0006\u0019"}, d2 = {"Lcom/allegion/logging/entry/AlExceptionLogEntry;", "Lcom/allegion/logging/entry/IAlExceptionLogEntry;", "level", "Lcom/allegion/logging/entry/AlLoggingLevel;", "category", "", "action", "exception", "", "message", "args", "", "", "(Lcom/allegion/logging/entry/AlLoggingLevel;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;Ljava/lang/String;[Ljava/lang/Object;)V", "getAction", "()Ljava/lang/String;", "getArgs", "()[Ljava/lang/Object;", "[Ljava/lang/Object;", "getCategory", "getException", "()Ljava/lang/Throwable;", "getLevel", "()Lcom/allegion/logging/entry/AlLoggingLevel;", "getMessage", "AlLogging_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class AlExceptionLogEntry implements IAlExceptionLogEntry {

    @NotNull
    private final String action;

    @NotNull
    private final Object[] args;

    @NotNull
    private final String category;

    @Nullable
    private final Throwable exception;

    @NotNull
    private final AlLoggingLevel level;

    @NotNull
    private final String message;

    public AlExceptionLogEntry(@NotNull AlLoggingLevel alLoggingLevel, @NotNull String str, @NotNull String str2, @Nullable Throwable th, @NotNull String str3, @NotNull Object... objArr) {
        Intrinsics.checkNotNullParameter(alLoggingLevel, "level");
        Intrinsics.checkNotNullParameter(str, "category");
        Intrinsics.checkNotNullParameter(str2, "action");
        Intrinsics.checkNotNullParameter(str3, "message");
        Intrinsics.checkNotNullParameter(objArr, "args");
        this.level = alLoggingLevel;
        this.category = str;
        this.action = str2;
        this.exception = th;
        this.message = str3;
        this.args = objArr;
    }

    @Override // com.allegion.logging.entry.IAlExceptionEntry
    @NotNull
    public AlLoggingLevel getLevel() {
        return this.level;
    }

    @Override // com.allegion.logging.entry.IAlEntry
    @NotNull
    public String getCategory() {
        return this.category;
    }

    @Override // com.allegion.logging.entry.IAlEntry
    @NotNull
    public String getAction() {
        return this.action;
    }

    @Override // com.allegion.logging.entry.IAlExceptionEntry
    @Nullable
    public Throwable getException() {
        return this.exception;
    }

    @Override // com.allegion.logging.entry.IAlExceptionLogEntry
    @NotNull
    public String getMessage() {
        return this.message;
    }

    @Override // com.allegion.logging.entry.IAlExceptionLogEntry
    @NotNull
    public Object[] getArgs() {
        return this.args;
    }
}
