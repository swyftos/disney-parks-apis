package com.couchbase.lite;

import androidx.work.Data;
import com.couchbase.lite.internal.ReplicatorWorker;
import com.couchbase.lite.internal.core.C4Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WorkManagerReplication.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u001a\u0014\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004¨\u0006\u0005"}, d2 = {"toReplicatorStatus", "Lcom/couchbase/lite/ReplicatorStatus;", "Landroidx/work/Data;", "replId", "", "couchbase-lite-android-ee-ktx-3.2.4-2_release"}, k = 2, mv = {1, 9, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class WorkManagerReplicationKt {
    public static final ReplicatorStatus toReplicatorStatus(Data data, String str) {
        Intrinsics.checkNotNullParameter(data, "<this>");
        Intrinsics.checkNotNullParameter(str, "replId");
        if (!Intrinsics.areEqual(str, data.getString(ReplicatorWorker.KEY_REPLICATOR))) {
            return null;
        }
        ReplicatorActivityLevel replicatorActivityLevel = ReplicatorWorker.INSTANCE.getActivityLevelFromString().get(data.getString(ReplicatorWorker.KEY_REPLICATION_ACTIVITY_LEVEL));
        Intrinsics.checkNotNull(replicatorActivityLevel);
        ReplicatorActivityLevel replicatorActivityLevel2 = replicatorActivityLevel;
        ReplicatorProgress replicatorProgress = new ReplicatorProgress(data.getLong(ReplicatorWorker.KEY_REPLICATION_COMPLETED, 0L), data.getLong(ReplicatorWorker.KEY_REPLICATION_TOTAL, 0L));
        String string = data.getString(ReplicatorWorker.KEY_REPLICATION_ERROR_MESSAGE);
        return new ReplicatorStatus(replicatorActivityLevel2, replicatorProgress, string != null ? new CouchbaseLiteException(string, CBLError.Domain.CBLITE, data.getInt(ReplicatorWorker.KEY_REPLICATION_ERROR_CODE, 0)) : null);
    }
}
