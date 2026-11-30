package com.contentsquare.android.api.bridge.logmonitor;

import ak.ub;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J0\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\u0016\b\u0002\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0001\u0018\u00010\tJD\u0010\n\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u000b\u001a\u00020\u00062\b\b\u0002\u0010\f\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\u0016\b\u0002\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0001\u0018\u00010\tJ&\u0010\r\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0016\b\u0002\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0001\u0018\u00010\t¨\u0006\u000e"}, d2 = {"Lcom/contentsquare/android/api/bridge/logmonitor/LogMonitorInterface;", ResidentOffersDataFactory.EMPTY_STRING, "()V", "crash", ResidentOffersDataFactory.EMPTY_STRING, "description", ResidentOffersDataFactory.EMPTY_STRING, "stacktrace", "additionalContext", ResidentOffersDataFactory.EMPTY_STRING, "error", "errorType", "errorMessage", "warn", "library_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class LogMonitorInterface {
    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void crash$default(LogMonitorInterface logMonitorInterface, String str, String str2, Map map, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = ResidentOffersDataFactory.EMPTY_STRING;
        }
        if ((i & 4) != 0) {
            map = null;
        }
        logMonitorInterface.crash(str, str2, map);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void error$default(LogMonitorInterface logMonitorInterface, String str, String str2, String str3, String str4, Map map, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = ResidentOffersDataFactory.EMPTY_STRING;
        }
        if ((i & 4) != 0) {
            str3 = ResidentOffersDataFactory.EMPTY_STRING;
        }
        if ((i & 8) != 0) {
            str4 = ResidentOffersDataFactory.EMPTY_STRING;
        }
        if ((i & 16) != 0) {
            map = null;
        }
        logMonitorInterface.error(str, str2, str3, str4, map);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void warn$default(LogMonitorInterface logMonitorInterface, String str, Map map, int i, Object obj) {
        if ((i & 2) != 0) {
            map = null;
        }
        logMonitorInterface.warn(str, map);
    }

    public final void crash(@NotNull String description, @NotNull String stacktrace, @Nullable Map<String, ? extends Object> additionalContext) {
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(stacktrace, "stacktrace");
        ub.a.c(description, stacktrace, additionalContext);
    }

    public final void error(@NotNull String description, @NotNull String errorType, @NotNull String errorMessage, @NotNull String stacktrace, @Nullable Map<String, ? extends Object> additionalContext) {
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(errorType, "errorType");
        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
        Intrinsics.checkNotNullParameter(stacktrace, "stacktrace");
        ub.a.b(description, errorType, errorMessage, stacktrace, additionalContext);
    }

    public final void warn(@NotNull String description, @Nullable Map<String, ? extends Object> additionalContext) {
        Intrinsics.checkNotNullParameter(description, "description");
        ub.a.a(description, additionalContext);
    }
}
