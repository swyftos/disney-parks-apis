package com.disney.dpep_analytics;

import com.couchbase.lite.internal.core.C4Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005¨\u0006\u0007"}, d2 = {"Lcom/disney/dpep_analytics/DpepAnalyticUtils;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", "getTaggedLog", C4Constants.LogDomain.DEFAULT, "logMessage", "dpep_analytics_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class DpepAnalyticUtils {

    @NotNull
    public static final DpepAnalyticUtils INSTANCE = new DpepAnalyticUtils();

    private DpepAnalyticUtils() {
    }

    @NotNull
    public final String getTaggedLog(@NotNull String logMessage) {
        Intrinsics.checkNotNullParameter(logMessage, "logMessage");
        return "DpepAnalytics - " + logMessage;
    }
}
