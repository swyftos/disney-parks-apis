package com.couchbase.lite.internal.core;

import com.couchbase.lite.LogDomain;
import com.couchbase.lite.internal.logging.Log;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public final class C4ReplicatorStatus {
    private final int activityLevel;
    private final int errorCode;
    private final int errorDomain;
    private final int errorInternalInfo;
    private final long progressDocumentCount;
    private final long progressUnitsCompleted;
    private final long progressUnitsTotal;

    public static final class ActivityLevel {
        public static final int BUSY = 4;
        public static final int CONNECTING = 2;
        public static final int IDLE = 3;
        public static final int OFFLINE = 1;
        public static final int STOPPED = 0;

        private ActivityLevel() {
        }
    }

    public C4ReplicatorStatus(int i, int i2, int i3) {
        this(i, 0L, 0L, 0L, i2, i3, 0);
    }

    public C4ReplicatorStatus(int i, long j, long j2, long j3, int i2, int i3, int i4) {
        this.activityLevel = i;
        this.progressUnitsCompleted = j;
        this.progressUnitsTotal = j2;
        this.progressDocumentCount = j3;
        this.errorDomain = i2;
        this.errorCode = i3;
        this.errorInternalInfo = i4;
        if (i < 0 || i > 4) {
            Log.w(LogDomain.REPLICATOR, "Unrecognized activity level: " + i, new Exception());
        }
    }

    public C4ReplicatorStatus(C4ReplicatorStatus c4ReplicatorStatus) {
        this(c4ReplicatorStatus.activityLevel, c4ReplicatorStatus.progressUnitsCompleted, c4ReplicatorStatus.progressUnitsTotal, c4ReplicatorStatus.progressDocumentCount, c4ReplicatorStatus.errorDomain, c4ReplicatorStatus.errorCode, c4ReplicatorStatus.errorInternalInfo);
    }

    public int getActivityLevel() {
        return this.activityLevel;
    }

    public long getProgressUnitsCompleted() {
        return this.progressUnitsCompleted;
    }

    public long getProgressUnitsTotal() {
        return this.progressUnitsTotal;
    }

    public long getProgressDocumentCount() {
        return this.progressDocumentCount;
    }

    public int getErrorDomain() {
        return this.errorDomain;
    }

    public int getErrorCode() {
        return this.errorCode;
    }

    public int getErrorInternalInfo() {
        return this.errorInternalInfo;
    }

    public String toString() {
        return "C4ReplicatorStatus{level=" + this.activityLevel + ",completed=" + this.progressUnitsCompleted + ",total=" + this.progressUnitsTotal + ",#docs=" + this.progressDocumentCount + ",domain=" + this.errorDomain + ",code=" + this.errorCode + ",info=" + this.errorInternalInfo + '}';
    }
}
