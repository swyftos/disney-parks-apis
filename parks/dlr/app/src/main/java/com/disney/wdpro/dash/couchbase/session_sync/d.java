package com.disney.wdpro.dash.couchbase.session_sync;

import com.couchbase.lite.CouchbaseLiteException;
import com.couchbase.lite.DocumentFlag;
import com.couchbase.lite.DocumentReplication;
import com.couchbase.lite.ReplicatedDocument;
import com.couchbase.lite.Replicator;
import com.couchbase.lite.ReplicatorActivityLevel;
import com.couchbase.lite.ReplicatorChange;
import com.couchbase.lite.ReplicatorProgress;
import com.couchbase.lite.ReplicatorStatus;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B+\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0015R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0016R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0017R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0018¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/dash/couchbase/session_sync/d;", "", "Lcom/disney/wdpro/dash/couchbase/session_sync/h;", "db", "Lcom/disney/wdpro/dash/couchbase/session_sync/f;", "captureSink", "Lcom/disney/wdpro/dash/couchbase/session_sync/k;", "syncFilter", "", "reportReplicatorStatus", "<init>", "(Lcom/disney/wdpro/dash/couchbase/session_sync/h;Lcom/disney/wdpro/dash/couchbase/session_sync/f;Lcom/disney/wdpro/dash/couchbase/session_sync/k;Z)V", "Lcom/couchbase/lite/DocumentReplication;", "replication", "", "a", "(Lcom/couchbase/lite/DocumentReplication;)V", "Lcom/couchbase/lite/ReplicatorChange;", "change", "b", "(Lcom/couchbase/lite/ReplicatorChange;)V", "Lcom/disney/wdpro/dash/couchbase/session_sync/h;", "Lcom/disney/wdpro/dash/couchbase/session_sync/f;", "Lcom/disney/wdpro/dash/couchbase/session_sync/k;", "Z", "dash-android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nReplicationCapture.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ReplicationCapture.kt\ncom/disney/wdpro/dash/couchbase/session_sync/ReplicationCapture\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,115:1\n1#2:116\n*E\n"})
public final class d {

    @NotNull
    private final f captureSink;

    @NotNull
    private final h db;
    private final boolean reportReplicatorStatus;

    @NotNull
    private final k syncFilter;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public d(@NotNull h hVar, @NotNull f fVar, @NotNull k kVar) {
        this(hVar, fVar, kVar, false, 8, null);
        Intrinsics.checkNotNullParameter(hVar, "db");
        Intrinsics.checkNotNullParameter(fVar, "captureSink");
        Intrinsics.checkNotNullParameter(kVar, "syncFilter");
    }

    public final void a(@NotNull DocumentReplication replication) {
        Intrinsics.checkNotNullParameter(replication, "replication");
        ArrayList arrayList = new ArrayList();
        for (ReplicatedDocument replicatedDocument : replication.getDocuments()) {
            ArrayList arrayList2 = new ArrayList();
            Iterator it = replicatedDocument.getFlags().iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            while (it.hasNext()) {
                arrayList2.add(((DocumentFlag) it.next()).name());
            }
            CouchbaseLiteException error = replicatedDocument.getError();
            String strValueOf = null;
            if (error != null) {
                if (error.getCode() == 0) {
                    error = null;
                }
                if (error != null) {
                    strValueOf = String.valueOf(error.getCode());
                }
            }
            String id = replicatedDocument.getID();
            Intrinsics.checkNotNullExpressionValue(id, "getID(...)");
            if (replication.isPush() && id.length() > 0) {
                this.db.c();
                Thread.currentThread().getName();
                this.captureSink.c(id, strValueOf);
            }
            if (this.syncFilter.a(id)) {
                String strA = this.db.a(id);
                Intrinsics.checkNotNullExpressionValue(strA, "correlationIdFromLocalDocument(...)");
                arrayList.add(new ReplicatedDocumentItem(id, arrayList2, strValueOf, strA));
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        f fVar = this.captureSink;
        String strC = this.db.c();
        Intrinsics.checkNotNullExpressionValue(strC, "sessionSyncDbName(...)");
        fVar.a(new DocumentReplicationCaptureEvent(strC, replication.isPush(), arrayList, this.captureSink.b()));
    }

    public final void b(@NotNull ReplicatorChange change) {
        String hexString;
        Intrinsics.checkNotNullParameter(change, "change");
        ReplicatorStatus status = change.getStatus();
        Intrinsics.checkNotNullExpressionValue(status, "getStatus(...)");
        ReplicatorProgress progress = status.getProgress();
        CouchbaseLiteException error = status.getError();
        String strValueOf = null;
        if (error != null && error.getCode() != 0) {
            strValueOf = String.valueOf(error.getCode());
        }
        String str = strValueOf;
        long completed = progress != null ? progress.getCompleted() : 0L;
        long total = progress != null ? progress.getTotal() : 0L;
        Replicator replicator = change.getReplicator();
        if (replicator == null || (hexString = Integer.toHexString(System.identityHashCode(replicator))) == null) {
            hexString = AbstractJsonLexerKt.NULL;
        }
        String str2 = hexString;
        if (this.reportReplicatorStatus) {
            f fVar = this.captureSink;
            String strC = this.db.c();
            Intrinsics.checkNotNullExpressionValue(strC, "sessionSyncDbName(...)");
            ReplicatorActivityLevel activityLevel = status.getActivityLevel();
            Intrinsics.checkNotNullExpressionValue(activityLevel, "getActivityLevel(...)");
            fVar.a(new ReplicatorCaptureEvent(strC, e.a(activityLevel), completed, total, str, this.captureSink.b(), str2));
        }
    }

    @JvmOverloads
    public d(@NotNull h hVar, @NotNull f fVar, @NotNull k kVar, boolean z) {
        Intrinsics.checkNotNullParameter(hVar, "db");
        Intrinsics.checkNotNullParameter(fVar, "captureSink");
        Intrinsics.checkNotNullParameter(kVar, "syncFilter");
        this.db = hVar;
        this.captureSink = fVar;
        this.syncFilter = kVar;
        this.reportReplicatorStatus = z;
    }

    public /* synthetic */ d(h hVar, f fVar, k kVar, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(hVar, fVar, kVar, (i & 8) != 0 ? false : z);
    }
}
