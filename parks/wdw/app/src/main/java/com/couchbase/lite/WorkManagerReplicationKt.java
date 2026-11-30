package com.couchbase.lite;

import com.couchbase.lite.internal.ReplicatorWorker;
import com.couchbase.lite.internal.core.C4Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001b\u0010\u0004\u001a\u0004\u0018\u00010\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Landroidx/work/f;", C4Constants.LogDomain.DEFAULT, "replId", "Lcom/couchbase/lite/ReplicatorStatus;", "toReplicatorStatus", "(Landroidx/work/f;Ljava/lang/String;)Lcom/couchbase/lite/ReplicatorStatus;", "couchbase-lite-android-ee-ktx-3.2.4-2_release"}, k = 2, mv = {1, 9, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class WorkManagerReplicationKt {
    @Nullable
    public static final ReplicatorStatus toReplicatorStatus(@NotNull androidx.work.f fVar, @NotNull String str) {
        Intrinsics.checkNotNullParameter(fVar, "<this>");
        Intrinsics.checkNotNullParameter(str, "replId");
        if (!Intrinsics.areEqual(str, fVar.g(ReplicatorWorker.KEY_REPLICATOR))) {
            return null;
        }
        ReplicatorActivityLevel replicatorActivityLevel = ReplicatorWorker.INSTANCE.getActivityLevelFromString().get(fVar.g(ReplicatorWorker.KEY_REPLICATION_ACTIVITY_LEVEL));
        Intrinsics.checkNotNull(replicatorActivityLevel);
        ReplicatorActivityLevel replicatorActivityLevel2 = replicatorActivityLevel;
        ReplicatorProgress replicatorProgress = new ReplicatorProgress(fVar.f(ReplicatorWorker.KEY_REPLICATION_COMPLETED, 0L), fVar.f(ReplicatorWorker.KEY_REPLICATION_TOTAL, 0L));
        String strG = fVar.g(ReplicatorWorker.KEY_REPLICATION_ERROR_MESSAGE);
        return new ReplicatorStatus(replicatorActivityLevel2, replicatorProgress, strG != null ? new CouchbaseLiteException(strG, CBLError.Domain.CBLITE, fVar.d(ReplicatorWorker.KEY_REPLICATION_ERROR_CODE, 0)) : null);
    }
}
