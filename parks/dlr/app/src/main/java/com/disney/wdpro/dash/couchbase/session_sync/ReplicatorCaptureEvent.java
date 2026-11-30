package com.disney.wdpro.dash.couchbase.session_sync;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.disney.wdpro.dash.couchbase.session_sync.g, reason: from toString */
/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u0001BA\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\u000eR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0017\u001a\u0004\b\u0019\u0010\u000eR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0007\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u001a\u001a\u0004\b\u001d\u0010\u001cR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u0017\u001a\u0004\b\u001e\u0010\u000eR\u001a\u0010\t\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\t\u0010\u0017\u001a\u0004\b\u001f\u0010\u000eR\u0017\u0010\n\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u0017\u001a\u0004\b \u0010\u000e¨\u0006!"}, d2 = {"Lcom/disney/wdpro/dash/couchbase/session_sync/g;", "Lcom/disney/wdpro/dash/couchbase/session_sync/a;", "", "dbName", "activityLevelName", "", "progressCompleted", "progressTotal", "errorMessage", "timestampIso8601", "replicatorInstanceHex", "<init>", "(Ljava/lang/String;Ljava/lang/String;JJLjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "a", "b", "J", "d", "()J", "e", "c", "f", "getReplicatorInstanceHex", "dash-android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class ReplicatorCaptureEvent implements a {

    @NotNull
    private final String activityLevelName;

    @NotNull
    private final String dbName;

    @Nullable
    private final String errorMessage;
    private final long progressCompleted;
    private final long progressTotal;

    @NotNull
    private final String replicatorInstanceHex;

    @NotNull
    private final String timestampIso8601;

    public ReplicatorCaptureEvent(@NotNull String str, @NotNull String str2, long j, long j2, @Nullable String str3, @NotNull String str4, @NotNull String str5) {
        Intrinsics.checkNotNullParameter(str, "dbName");
        Intrinsics.checkNotNullParameter(str2, "activityLevelName");
        Intrinsics.checkNotNullParameter(str4, "timestampIso8601");
        Intrinsics.checkNotNullParameter(str5, "replicatorInstanceHex");
        this.dbName = str;
        this.activityLevelName = str2;
        this.progressCompleted = j;
        this.progressTotal = j2;
        this.errorMessage = str3;
        this.timestampIso8601 = str4;
        this.replicatorInstanceHex = str5;
    }

    @Override // com.disney.wdpro.dash.couchbase.session_sync.a
    @NotNull
    /* JADX INFO: renamed from: a, reason: from getter */
    public String getDbName() {
        return this.dbName;
    }

    @NotNull
    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getActivityLevelName() {
        return this.activityLevelName;
    }

    @Nullable
    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getErrorMessage() {
        return this.errorMessage;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final long getProgressCompleted() {
        return this.progressCompleted;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final long getProgressTotal() {
        return this.progressTotal;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ReplicatorCaptureEvent)) {
            return false;
        }
        ReplicatorCaptureEvent replicatorCaptureEvent = (ReplicatorCaptureEvent) other;
        return Intrinsics.areEqual(this.dbName, replicatorCaptureEvent.dbName) && Intrinsics.areEqual(this.activityLevelName, replicatorCaptureEvent.activityLevelName) && this.progressCompleted == replicatorCaptureEvent.progressCompleted && this.progressTotal == replicatorCaptureEvent.progressTotal && Intrinsics.areEqual(this.errorMessage, replicatorCaptureEvent.errorMessage) && Intrinsics.areEqual(this.timestampIso8601, replicatorCaptureEvent.timestampIso8601) && Intrinsics.areEqual(this.replicatorInstanceHex, replicatorCaptureEvent.replicatorInstanceHex);
    }

    @NotNull
    /* JADX INFO: renamed from: f, reason: from getter */
    public String getTimestampIso8601() {
        return this.timestampIso8601;
    }

    public int hashCode() {
        int iHashCode = ((((((this.dbName.hashCode() * 31) + this.activityLevelName.hashCode()) * 31) + Long.hashCode(this.progressCompleted)) * 31) + Long.hashCode(this.progressTotal)) * 31;
        String str = this.errorMessage;
        return ((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.timestampIso8601.hashCode()) * 31) + this.replicatorInstanceHex.hashCode();
    }

    @NotNull
    public String toString() {
        return "ReplicatorCaptureEvent(dbName=" + this.dbName + ", activityLevelName=" + this.activityLevelName + ", progressCompleted=" + this.progressCompleted + ", progressTotal=" + this.progressTotal + ", errorMessage=" + this.errorMessage + ", timestampIso8601=" + this.timestampIso8601 + ", replicatorInstanceHex=" + this.replicatorInstanceHex + ")";
    }
}
