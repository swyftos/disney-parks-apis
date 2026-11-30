package sh0;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: sh0.g, reason: from toString */
/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0081\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\t¨\u0006\u0016"}, d2 = {"Lsh0/g;", "", "", "itemId", "", "parentId", "<init>", "(JLjava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "J", "()J", "b", "Ljava/lang/String;", "database_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class DatabaseItemWithInteractionsCrossRef {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    private final long itemId;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    private final String parentId;

    public DatabaseItemWithInteractionsCrossRef(long j, @NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "parentId");
        this.itemId = j;
        this.parentId = str;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final long getItemId() {
        return this.itemId;
    }

    @NotNull
    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getParentId() {
        return this.parentId;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DatabaseItemWithInteractionsCrossRef)) {
            return false;
        }
        DatabaseItemWithInteractionsCrossRef databaseItemWithInteractionsCrossRef = (DatabaseItemWithInteractionsCrossRef) other;
        return this.itemId == databaseItemWithInteractionsCrossRef.itemId && Intrinsics.areEqual(this.parentId, databaseItemWithInteractionsCrossRef.parentId);
    }

    public int hashCode() {
        return (Long.hashCode(this.itemId) * 31) + this.parentId.hashCode();
    }

    @NotNull
    public String toString() {
        return "DatabaseItemWithInteractionsCrossRef(itemId=" + this.itemId + ", parentId=" + this.parentId + ")";
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ DatabaseItemWithInteractionsCrossRef(long j, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 2) != 0) {
            str = "ItemWithInteractionsCrossRef-" + j;
        }
        this(j, str);
    }
}
