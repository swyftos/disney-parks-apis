package com.amplitude.core.utilities;

import com.amplitude.common.Logger;
import kotlin.ExceptionsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u001a \u0010\u0000\u001a\u00020\u0001*\u00060\u0002j\u0002`\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0000¨\u0006\b"}, d2 = {"logWithStackTrace", "", "Ljava/lang/Exception;", "Lkotlin/Exception;", "logger", "Lcom/amplitude/common/Logger;", "message", "", "core"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class LoggerExtensionsKt {
    public static final void logWithStackTrace(@NotNull Exception exc, @NotNull Logger logger, @NotNull String str) {
        Intrinsics.checkNotNullParameter(exc, "<this>");
        Intrinsics.checkNotNullParameter(logger, "logger");
        Intrinsics.checkNotNullParameter(str, "message");
        String message = exc.getMessage();
        if (message != null) {
            logger.error(str + ": " + message);
        }
        if (exc.getStackTrace() != null) {
            logger.error("Stack trace: " + ExceptionsKt.stackTraceToString(exc));
        }
    }
}
