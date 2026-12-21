package com.allegion.accessblecredential.exception;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\u0018\u00002\u00060\u0001j\u0002`\u0002B\u000f\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005B\u0013\b\u0016\u0012\n\u0010\u0006\u001a\u00060\u0001j\u0002`\u0002¢\u0006\u0002\u0010\u0007B\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\n\u0010\u0006\u001a\u00060\u0001j\u0002`\u0002¢\u0006\u0002\u0010\bR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\u0005R\"\u0010\f\u001a\n\u0018\u00010\u0001j\u0004\u0018\u0001`\u0002X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0007¨\u0006\u0010"}, d2 = {"Lcom/allegion/accessblecredential/exception/AlCBORMessageValidationException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "errorMessage", "", "(Ljava/lang/String;)V", "e", "(Ljava/lang/Exception;)V", "(Ljava/lang/String;Ljava/lang/Exception;)V", "getErrorMessage", "()Ljava/lang/String;", "setErrorMessage", "exception", "getException", "()Ljava/lang/Exception;", "setException", "AccessBleCredential_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class AlCBORMessageValidationException extends Exception {

    @Nullable
    private String errorMessage;

    @Nullable
    private Exception exception;

    public AlCBORMessageValidationException(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "errorMessage");
        this.errorMessage = str;
    }

    @Nullable
    public final String getErrorMessage() {
        return this.errorMessage;
    }

    @Nullable
    public final Exception getException() {
        return this.exception;
    }

    public final void setErrorMessage(@Nullable String str) {
        this.errorMessage = str;
    }

    public final void setException(@Nullable Exception exc) {
        this.exception = exc;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AlCBORMessageValidationException(@NotNull Exception exc) {
        super(exc);
        Intrinsics.checkNotNullParameter(exc, "e");
        this.errorMessage = "Error validating CBOR Message";
    }

    public AlCBORMessageValidationException(@NotNull String str, @NotNull Exception exc) {
        Intrinsics.checkNotNullParameter(str, "errorMessage");
        Intrinsics.checkNotNullParameter(exc, "e");
        this.errorMessage = str;
        this.exception = exc;
    }
}
