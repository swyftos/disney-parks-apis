package com.segment.analytics.kotlin.core;

import com.segment.analytics.kotlin.core.platform.plugins.logger.SegmentLogKt;
import com.urbanairship.AirshipConfigOptions;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes4.dex */
@Metadata(d1 = {"\u0000,\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010%\n\u0000\n\u0002\u0018\u0002\n\u0000\u001aP\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00072\u001e\u0010\n\u001a\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\f\u0012\u0004\u0012\u00020\u00010\u000b\u001a\u0012\u0010\r\u001a\u00020\u0001*\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005\u001a\u0012\u0010\r\u001a\u00020\u0001*\u00020\u000e2\u0006\u0010\u0004\u001a\u00020\u0007\u001a\u0012\u0010\r\u001a\u00020\u0001*\u00020\u000e2\u0006\u0010\u0004\u001a\u00020\u0005¨\u0006\u000f"}, d2 = {"reportErrorWithMetrics", "", AirshipConfigOptions.FEATURE_ANALYTICS, "Lcom/segment/analytics/kotlin/core/Analytics;", com.google.firebase.messaging.Constants.IPC_BUNDLE_KEY_SEND_ERROR, "", "message", "", "metric", "log", "buildTags", "Lkotlin/Function1;", "", "reportInternalError", "Lcom/segment/analytics/kotlin/core/Analytics$Companion;", "core"}, k = 2, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nErrors.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Errors.kt\ncom/segment/analytics/kotlin/core/ErrorsKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,59:1\n1#2:60\n*E\n"})
public final class ErrorsKt {
    public static final void reportInternalError(@NotNull Analytics analytics, @NotNull Throwable th) {
        Intrinsics.checkNotNullParameter(analytics, "<this>");
        Intrinsics.checkNotNullParameter(th, com.google.firebase.messaging.Constants.IPC_BUNDLE_KEY_SEND_ERROR);
        Function1<Throwable, Unit> errorHandler = analytics.getConfiguration().getErrorHandler();
        if (errorHandler != null) {
            errorHandler.invoke(th);
        }
        reportInternalError(Analytics.INSTANCE, th);
    }

    public static final void reportErrorWithMetrics(@Nullable Analytics analytics, @NotNull Throwable th, @NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull Function1<? super Map<String, String>, Unit> function1) {
        Configuration configuration;
        Function1<Throwable, Unit> errorHandler;
        Intrinsics.checkNotNullParameter(th, com.google.firebase.messaging.Constants.IPC_BUNDLE_KEY_SEND_ERROR);
        Intrinsics.checkNotNullParameter(str, "message");
        Intrinsics.checkNotNullParameter(str2, "metric");
        Intrinsics.checkNotNullParameter(str3, "log");
        Intrinsics.checkNotNullParameter(function1, "buildTags");
        if (analytics != null && (configuration = analytics.getConfiguration()) != null && (errorHandler = configuration.getErrorHandler()) != null) {
            errorHandler.invoke(th);
        }
        String message = th.getMessage();
        if (message != null) {
            str = str + ": " + message;
        }
        SegmentLogKt.segmentLog$default(Analytics.INSTANCE, str, null, 2, null);
        Telemetry.INSTANCE.error(str2, str3, function1);
    }

    public static final void reportInternalError(@NotNull Analytics.Companion companion, @NotNull Throwable th) {
        Intrinsics.checkNotNullParameter(companion, "<this>");
        Intrinsics.checkNotNullParameter(th, com.google.firebase.messaging.Constants.IPC_BUNDLE_KEY_SEND_ERROR);
        String message = th.getMessage();
        if (message != null) {
            SegmentLogKt.segmentLog$default(Analytics.INSTANCE, message, null, 2, null);
        }
    }

    public static final void reportInternalError(@NotNull Analytics.Companion companion, @NotNull String str) {
        Intrinsics.checkNotNullParameter(companion, "<this>");
        Intrinsics.checkNotNullParameter(str, com.google.firebase.messaging.Constants.IPC_BUNDLE_KEY_SEND_ERROR);
        SegmentLogKt.segmentLog$default(Analytics.INSTANCE, str, null, 2, null);
    }
}
