package com.contentsquare.android.sdk;

import com.contentsquare.android.core.features.logging.Logger;
import com.contentsquare.android.core.utils.ExtensionsKt;
import com.contentsquare.android.internal.core.logmonitor.LogMonitor;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
public final class Q2 {
    public static final void a(@NotNull Logger logger, @NotNull String str, @Nullable Throwable th) {
        Intrinsics.checkNotNullParameter(logger, "<this>");
        Intrinsics.checkNotNullParameter(str, "description");
        logger.e(th, str);
        LogMonitor logMonitor = LogMonitor.INSTANCE;
        String name = th != null ? th.getClass().getName() : null;
        String str2 = name == null ? "" : name;
        String message = th != null ? th.getMessage() : null;
        String str3 = message == null ? "" : message;
        String strConvertStackTraceToString$default = th != null ? ExtensionsKt.convertStackTraceToString$default(th, 0, 1, null) : null;
        LogMonitor.error$default(logMonitor, str, str2, str3, strConvertStackTraceToString$default == null ? "" : strConvertStackTraceToString$default, null, 16, null);
    }
}
