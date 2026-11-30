package xh0;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: xh0.a, reason: from toString */
/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0081\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\nR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0013\u001a\u0004\b\u0012\u0010\nR\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017¨\u0006\u0018"}, d2 = {"Lxh0/a;", "", "", "parentErrorMessageId", "errorMessage", "", "id", "<init>", "(Ljava/lang/String;Ljava/lang/String;J)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "c", "b", "J", "()J", "database_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class DatabaseErrorDetail {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    private final String parentErrorMessageId;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    private final String errorMessage;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    private final long id;

    public DatabaseErrorDetail(@NotNull String str, @NotNull String str2, long j) {
        Intrinsics.checkNotNullParameter(str, "parentErrorMessageId");
        Intrinsics.checkNotNullParameter(str2, "errorMessage");
        this.parentErrorMessageId = str;
        this.errorMessage = str2;
        this.id = j;
    }

    @NotNull
    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getErrorMessage() {
        return this.errorMessage;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final long getId() {
        return this.id;
    }

    @NotNull
    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getParentErrorMessageId() {
        return this.parentErrorMessageId;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DatabaseErrorDetail)) {
            return false;
        }
        DatabaseErrorDetail databaseErrorDetail = (DatabaseErrorDetail) other;
        return Intrinsics.areEqual(this.parentErrorMessageId, databaseErrorDetail.parentErrorMessageId) && Intrinsics.areEqual(this.errorMessage, databaseErrorDetail.errorMessage) && this.id == databaseErrorDetail.id;
    }

    public int hashCode() {
        return (((this.parentErrorMessageId.hashCode() * 31) + this.errorMessage.hashCode()) * 31) + Long.hashCode(this.id);
    }

    @NotNull
    public String toString() {
        return "DatabaseErrorDetail(parentErrorMessageId=" + this.parentErrorMessageId + ", errorMessage=" + this.errorMessage + ", id=" + this.id + ")";
    }

    public /* synthetic */ DatabaseErrorDetail(String str, String str2, long j, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i & 4) != 0 ? 0L : j);
    }
}
