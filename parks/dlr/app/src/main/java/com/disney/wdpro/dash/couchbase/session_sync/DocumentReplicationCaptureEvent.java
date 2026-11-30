package com.disney.wdpro.dash.couchbase.session_sync;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.disney.wdpro.dash.couchbase.session_sync.b, reason: from toString */
/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0010\t\u001a\u00020\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00042\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\rR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b\b\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u001a\u0010\t\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\t\u0010\u0015\u001a\u0004\b\u001d\u0010\r¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/dash/couchbase/session_sync/b;", "Lcom/disney/wdpro/dash/couchbase/session_sync/a;", "", "dbName", "", "push", "", "Lcom/disney/wdpro/dash/couchbase/session_sync/c;", "documents", "timestampIso8601", "<init>", "(Ljava/lang/String;ZLjava/util/List;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "a", "Z", "c", "()Z", "Ljava/util/List;", "b", "()Ljava/util/List;", "d", "dash-android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class DocumentReplicationCaptureEvent implements a {

    @NotNull
    private final String dbName;

    @NotNull
    private final List<ReplicatedDocumentItem> documents;
    private final boolean push;

    @NotNull
    private final String timestampIso8601;

    public DocumentReplicationCaptureEvent(@NotNull String str, boolean z, @NotNull List<ReplicatedDocumentItem> list, @NotNull String str2) {
        Intrinsics.checkNotNullParameter(str, "dbName");
        Intrinsics.checkNotNullParameter(list, "documents");
        Intrinsics.checkNotNullParameter(str2, "timestampIso8601");
        this.dbName = str;
        this.push = z;
        this.documents = list;
        this.timestampIso8601 = str2;
    }

    @Override // com.disney.wdpro.dash.couchbase.session_sync.a
    @NotNull
    /* JADX INFO: renamed from: a, reason: from getter */
    public String getDbName() {
        return this.dbName;
    }

    @NotNull
    public final List<ReplicatedDocumentItem> b() {
        return this.documents;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final boolean getPush() {
        return this.push;
    }

    @NotNull
    /* JADX INFO: renamed from: d, reason: from getter */
    public String getTimestampIso8601() {
        return this.timestampIso8601;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DocumentReplicationCaptureEvent)) {
            return false;
        }
        DocumentReplicationCaptureEvent documentReplicationCaptureEvent = (DocumentReplicationCaptureEvent) other;
        return Intrinsics.areEqual(this.dbName, documentReplicationCaptureEvent.dbName) && this.push == documentReplicationCaptureEvent.push && Intrinsics.areEqual(this.documents, documentReplicationCaptureEvent.documents) && Intrinsics.areEqual(this.timestampIso8601, documentReplicationCaptureEvent.timestampIso8601);
    }

    public int hashCode() {
        return (((((this.dbName.hashCode() * 31) + Boolean.hashCode(this.push)) * 31) + this.documents.hashCode()) * 31) + this.timestampIso8601.hashCode();
    }

    @NotNull
    public String toString() {
        return "DocumentReplicationCaptureEvent(dbName=" + this.dbName + ", push=" + this.push + ", documents=" + this.documents + ", timestampIso8601=" + this.timestampIso8601 + ")";
    }
}
