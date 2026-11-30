package uh0;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: uh0.a, reason: from toString */
/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0081\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\fR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0014\u001a\u0004\b\u0013\u0010\fR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u000eR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u001a¨\u0006\u001b"}, d2 = {"Luh0/a;", "", "", "messageId", "inReplyToMessageId", "", "sequenceId", "", "timestamp", "<init>", "(Ljava/lang/String;Ljava/lang/String;IJ)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "b", "c", "I", "d", "J", "()J", "database_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class DatabaseCancelAction {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    private final String messageId;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    private final String inReplyToMessageId;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    private final int sequenceId;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    private final long timestamp;

    public DatabaseCancelAction(@NotNull String str, @NotNull String str2, int i, long j) {
        Intrinsics.checkNotNullParameter(str, "messageId");
        Intrinsics.checkNotNullParameter(str2, "inReplyToMessageId");
        this.messageId = str;
        this.inReplyToMessageId = str2;
        this.sequenceId = i;
        this.timestamp = j;
    }

    @NotNull
    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getInReplyToMessageId() {
        return this.inReplyToMessageId;
    }

    @NotNull
    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getMessageId() {
        return this.messageId;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final int getSequenceId() {
        return this.sequenceId;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final long getTimestamp() {
        return this.timestamp;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DatabaseCancelAction)) {
            return false;
        }
        DatabaseCancelAction databaseCancelAction = (DatabaseCancelAction) other;
        return Intrinsics.areEqual(this.messageId, databaseCancelAction.messageId) && Intrinsics.areEqual(this.inReplyToMessageId, databaseCancelAction.inReplyToMessageId) && this.sequenceId == databaseCancelAction.sequenceId && this.timestamp == databaseCancelAction.timestamp;
    }

    public int hashCode() {
        return (((((this.messageId.hashCode() * 31) + this.inReplyToMessageId.hashCode()) * 31) + Integer.hashCode(this.sequenceId)) * 31) + Long.hashCode(this.timestamp);
    }

    @NotNull
    public String toString() {
        return "DatabaseCancelAction(messageId=" + this.messageId + ", inReplyToMessageId=" + this.inReplyToMessageId + ", sequenceId=" + this.sequenceId + ", timestamp=" + this.timestamp + ")";
    }

    public /* synthetic */ DatabaseCancelAction(String str, String str2, int i, long j, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i2 & 2) != 0 ? "" : str2, i, j);
    }
}
