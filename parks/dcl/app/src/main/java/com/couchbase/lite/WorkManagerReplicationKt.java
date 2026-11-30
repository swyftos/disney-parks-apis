package com.couchbase.lite;

import androidx.work.Data;
import com.couchbase.lite.internal.ReplicatorWorker;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WorkManagerReplication.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u001a\u0014\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004¨\u0006\u0005"}, d2 = {"toReplicatorStatus", "Lcom/couchbase/lite/ReplicatorStatus;", "Landroidx/work/Data;", "replId", "", "couchbase-lite-android-ee-ktx-3.2.4-2_release"}, k = 2, mv = {1, 9, 0}, xi = 48)
public final class WorkManagerReplicationKt {
    public static final ReplicatorStatus toReplicatorStatus(Data data, String replId) {
        Intrinsics.checkNotNullParameter(data, "<this>");
        Intrinsics.checkNotNullParameter(replId, "replId");
        if (!Intrinsics.areEqual(replId, data.getString(ReplicatorWorker.KEY_REPLICATOR))) {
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
