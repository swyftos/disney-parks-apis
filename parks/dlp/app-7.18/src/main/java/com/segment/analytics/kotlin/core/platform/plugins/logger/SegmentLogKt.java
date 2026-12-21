package com.segment.analytics.kotlin.core.platform.plugins.logger;

import com.segment.analytics.kotlin.core.Analytics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes4.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u001c\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, d2 = {"segmentLog", "", "Lcom/segment/analytics/kotlin/core/Analytics$Companion;", "message", "", "kind", "Lcom/segment/analytics/kotlin/core/platform/plugins/logger/LogKind;", "core"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class SegmentLogKt {

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[LogKind.values().length];
            try {
                iArr[LogKind.DEBUG.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static /* synthetic */ void segmentLog$default(Analytics.Companion companion, String str, LogKind logKind, int i, Object obj) {
        if ((i & 2) != 0) {
            logKind = LogKind.ERROR;
        }
        segmentLog(companion, str, logKind);
    }

    public static final void segmentLog(@NotNull Analytics.Companion companion, @NotNull String str, @NotNull LogKind logKind) {
        Intrinsics.checkNotNullParameter(companion, "<this>");
        Intrinsics.checkNotNullParameter(str, "message");
        Intrinsics.checkNotNullParameter(logKind, "kind");
        Logger logger$core = companion.getLogger$core();
        LogMessage logMessage = new LogMessage(logKind, str, null, 4, null);
        if (WhenMappings.$EnumSwitchMapping$0[logKind.ordinal()] == 1) {
            if (companion.getDebugLogsEnabled()) {
                logger$core.parseLog(logMessage);
                return;
            }
            return;
        }
        logger$core.parseLog(logMessage);
    }
}
