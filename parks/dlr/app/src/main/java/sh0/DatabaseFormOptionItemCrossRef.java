package sh0;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: sh0.e, reason: from toString */
/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0081\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0015\u001a\u0004\b\u0011\u0010\t¨\u0006\u0016"}, d2 = {"Lsh0/e;", "", "", "parentSectionId", "", "parentId", "<init>", "(JLjava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "J", "b", "()J", "Ljava/lang/String;", "database_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class DatabaseFormOptionItemCrossRef {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    private final long parentSectionId;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    private final String parentId;

    public DatabaseFormOptionItemCrossRef(long j, @NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "parentId");
        this.parentSectionId = j;
        this.parentId = str;
    }

    @NotNull
    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getParentId() {
        return this.parentId;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final long getParentSectionId() {
        return this.parentSectionId;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DatabaseFormOptionItemCrossRef)) {
            return false;
        }
        DatabaseFormOptionItemCrossRef databaseFormOptionItemCrossRef = (DatabaseFormOptionItemCrossRef) other;
        return this.parentSectionId == databaseFormOptionItemCrossRef.parentSectionId && Intrinsics.areEqual(this.parentId, databaseFormOptionItemCrossRef.parentId);
    }

    public int hashCode() {
        return (Long.hashCode(this.parentSectionId) * 31) + this.parentId.hashCode();
    }

    @NotNull
    public String toString() {
        return "DatabaseFormOptionItemCrossRef(parentSectionId=" + this.parentSectionId + ", parentId=" + this.parentId + ")";
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ DatabaseFormOptionItemCrossRef(long j, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 2) != 0) {
            str = "FormOptionItemCrossRef" + j;
        }
        this(j, str);
    }
}
