package com.disney.wdpro.dash.couchbase.session_sync;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.disney.wdpro.dash.couchbase.session_sync.c, reason: from toString */
/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\u000bR\u001d\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0013\u001a\u0004\b\u0018\u0010\u000bR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0013\u001a\u0004\b\u0019\u0010\u000b¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/dash/couchbase/session_sync/c;", "", "", "documentId", "", "flagNames", "errorMessage", "correlationId", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "b", "Ljava/util/List;", "getFlagNames", "()Ljava/util/List;", "c", "a", "dash-android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class ReplicatedDocumentItem {

    @NotNull
    private final String correlationId;

    @NotNull
    private final String documentId;

    @Nullable
    private final String errorMessage;

    @NotNull
    private final List<String> flagNames;

    public ReplicatedDocumentItem(@NotNull String str, @NotNull List<String> list, @Nullable String str2, @NotNull String str3) {
        Intrinsics.checkNotNullParameter(str, "documentId");
        Intrinsics.checkNotNullParameter(list, "flagNames");
        Intrinsics.checkNotNullParameter(str3, "correlationId");
        this.documentId = str;
        this.flagNames = list;
        this.errorMessage = str2;
        this.correlationId = str3;
    }

    @NotNull
    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getCorrelationId() {
        return this.correlationId;
    }

    @NotNull
    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getDocumentId() {
        return this.documentId;
    }

    @Nullable
    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getErrorMessage() {
        return this.errorMessage;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ReplicatedDocumentItem)) {
            return false;
        }
        ReplicatedDocumentItem replicatedDocumentItem = (ReplicatedDocumentItem) other;
        return Intrinsics.areEqual(this.documentId, replicatedDocumentItem.documentId) && Intrinsics.areEqual(this.flagNames, replicatedDocumentItem.flagNames) && Intrinsics.areEqual(this.errorMessage, replicatedDocumentItem.errorMessage) && Intrinsics.areEqual(this.correlationId, replicatedDocumentItem.correlationId);
    }

    public int hashCode() {
        int iHashCode = ((this.documentId.hashCode() * 31) + this.flagNames.hashCode()) * 31;
        String str = this.errorMessage;
        return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.correlationId.hashCode();
    }

    @NotNull
    public String toString() {
        return "ReplicatedDocumentItem(documentId=" + this.documentId + ", flagNames=" + this.flagNames + ", errorMessage=" + this.errorMessage + ", correlationId=" + this.correlationId + ")";
    }
}
