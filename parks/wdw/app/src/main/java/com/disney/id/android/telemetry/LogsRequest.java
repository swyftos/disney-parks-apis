package com.disney.id.android.telemetry;

import com.couchbase.lite.internal.core.C4Constants;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\n\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u001c\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0012"}, d2 = {"Lcom/disney/id/android/telemetry/LogsRequest;", C4Constants.LogDomain.DEFAULT, "logs", C4Constants.LogDomain.DEFAULT, "Lcom/disney/id/android/telemetry/TelemetryEventMap;", "<init>", "(Ljava/util/List;)V", "getLogs", "()Ljava/util/List;", "component1", "copy", "equals", C4Constants.LogDomain.DEFAULT, "other", "hashCode", C4Constants.LogDomain.DEFAULT, "toString", C4Constants.LogDomain.DEFAULT, "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class LogsRequest {
    public static final int $stable = 8;

    @SerializedName("logs")
    @NotNull
    private final List<TelemetryEventMap> logs;

    public LogsRequest(@NotNull List<TelemetryEventMap> list) {
        Intrinsics.checkNotNullParameter(list, "logs");
        this.logs = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ LogsRequest copy$default(LogsRequest logsRequest, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = logsRequest.logs;
        }
        return logsRequest.copy(list);
    }

    @NotNull
    public final List<TelemetryEventMap> component1() {
        return this.logs;
    }

    @NotNull
    public final LogsRequest copy(@NotNull List<TelemetryEventMap> logs) {
        Intrinsics.checkNotNullParameter(logs, "logs");
        return new LogsRequest(logs);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof LogsRequest) && Intrinsics.areEqual(this.logs, ((LogsRequest) other).logs);
    }

    @NotNull
    public final List<TelemetryEventMap> getLogs() {
        return this.logs;
    }

    public int hashCode() {
        return this.logs.hashCode();
    }

    @NotNull
    public String toString() {
        return "LogsRequest(logs=" + this.logs + ")";
    }
}
