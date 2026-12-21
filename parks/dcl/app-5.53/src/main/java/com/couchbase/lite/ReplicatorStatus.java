package com.couchbase.lite;

import com.couchbase.lite.internal.core.C4ReplicatorStatus;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public final class ReplicatorStatus {
    private static final Map<Integer, ReplicatorActivityLevel> ACTIVITY_LEVEL_FROM_C4;
    static final ReplicatorStatus INIT;
    private final ReplicatorActivityLevel activityLevel;
    private final CouchbaseLiteException error;
    private final ReplicatorProgress progress;

    static {
        ReplicatorActivityLevel replicatorActivityLevel = ReplicatorActivityLevel.STOPPED;
        INIT = new ReplicatorStatus(replicatorActivityLevel, new ReplicatorProgress(0L, 0L), null);
        HashMap map = new HashMap();
        map.put(0, replicatorActivityLevel);
        map.put(1, ReplicatorActivityLevel.OFFLINE);
        map.put(2, ReplicatorActivityLevel.CONNECTING);
        map.put(3, ReplicatorActivityLevel.IDLE);
        map.put(4, ReplicatorActivityLevel.BUSY);
        ACTIVITY_LEVEL_FROM_C4 = Collections.unmodifiableMap(map);
    }

    private static ReplicatorActivityLevel getActivityLevelFromC4(int i) {
        ReplicatorActivityLevel replicatorActivityLevel = ACTIVITY_LEVEL_FROM_C4.get(Integer.valueOf(i));
        if (replicatorActivityLevel != null) {
            return replicatorActivityLevel;
        }
        com.couchbase.lite.internal.logging.Log.w(LogDomain.REPLICATOR, "Unrecognized replicator activity level: " + i);
        return ReplicatorActivityLevel.BUSY;
    }

    private static CouchbaseLiteException convertC4StatusError(C4ReplicatorStatus c4ReplicatorStatus) {
        int errorCode = c4ReplicatorStatus.getErrorCode();
        if (errorCode == 0) {
            return null;
        }
        return CouchbaseLiteException.toCouchbaseLiteException(c4ReplicatorStatus.getErrorDomain(), errorCode, c4ReplicatorStatus.getErrorInternalInfo());
    }

    ReplicatorStatus(C4ReplicatorStatus c4ReplicatorStatus) {
        this(getActivityLevelFromC4(c4ReplicatorStatus.getActivityLevel()), new ReplicatorProgress((int) c4ReplicatorStatus.getProgressUnitsCompleted(), (int) c4ReplicatorStatus.getProgressUnitsTotal()), convertC4StatusError(c4ReplicatorStatus));
    }

    ReplicatorStatus(ReplicatorStatus replicatorStatus) {
        this(replicatorStatus.activityLevel, replicatorStatus.progress, replicatorStatus.error);
    }

    ReplicatorStatus(ReplicatorActivityLevel replicatorActivityLevel, ReplicatorProgress replicatorProgress, CouchbaseLiteException couchbaseLiteException) {
        this.activityLevel = replicatorActivityLevel;
        this.progress = replicatorProgress;
        this.error = couchbaseLiteException;
    }

    public ReplicatorActivityLevel getActivityLevel() {
        return this.activityLevel;
    }

    public ReplicatorProgress getProgress() {
        return this.progress;
    }

    public CouchbaseLiteException getError() {
        return this.error;
    }

    public String toString() {
        return "Status{activityLevel=" + this.activityLevel + ", progress=" + this.progress + ", error=" + this.error + '}';
    }
}
