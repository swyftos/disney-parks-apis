package th0;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import rh0.DatabaseParticipant;

/* JADX INFO: renamed from: th0.e, reason: from toString */
/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0080\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017R\u001a\u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u001aR \u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001b\u0010\u001d¨\u0006\u001e"}, d2 = {"Lth0/e;", "", "Lth0/c;", "base", "Lrh0/o;", "updatedBy", "", "Lth0/a;", "updates", "<init>", "(Lth0/c;Lrh0/o;Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lth0/c;", "()Lth0/c;", "b", "Lrh0/o;", "()Lrh0/o;", "c", "Ljava/util/List;", "()Ljava/util/List;", "database_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class DatabaseConversationUpdatedWithRelated {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    private final DatabaseConversationUpdated base;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    private final DatabaseParticipant updatedBy;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    private final List<DatabaseConversationUpdateOperation> updates;

    public DatabaseConversationUpdatedWithRelated(@NotNull DatabaseConversationUpdated databaseConversationUpdated, @NotNull DatabaseParticipant databaseParticipant, @NotNull List<DatabaseConversationUpdateOperation> list) {
        Intrinsics.checkNotNullParameter(databaseConversationUpdated, "base");
        Intrinsics.checkNotNullParameter(databaseParticipant, "updatedBy");
        Intrinsics.checkNotNullParameter(list, "updates");
        this.base = databaseConversationUpdated;
        this.updatedBy = databaseParticipant;
        this.updates = list;
    }

    @NotNull
    /* JADX INFO: renamed from: a, reason: from getter */
    public final DatabaseConversationUpdated getBase() {
        return this.base;
    }

    @NotNull
    /* JADX INFO: renamed from: b, reason: from getter */
    public final DatabaseParticipant getUpdatedBy() {
        return this.updatedBy;
    }

    @NotNull
    public final List<DatabaseConversationUpdateOperation> c() {
        return this.updates;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DatabaseConversationUpdatedWithRelated)) {
            return false;
        }
        DatabaseConversationUpdatedWithRelated databaseConversationUpdatedWithRelated = (DatabaseConversationUpdatedWithRelated) other;
        return Intrinsics.areEqual(this.base, databaseConversationUpdatedWithRelated.base) && Intrinsics.areEqual(this.updatedBy, databaseConversationUpdatedWithRelated.updatedBy) && Intrinsics.areEqual(this.updates, databaseConversationUpdatedWithRelated.updates);
    }

    public int hashCode() {
        return (((this.base.hashCode() * 31) + this.updatedBy.hashCode()) * 31) + this.updates.hashCode();
    }

    @NotNull
    public String toString() {
        return "DatabaseConversationUpdatedWithRelated(base=" + this.base + ", updatedBy=" + this.updatedBy + ", updates=" + this.updates + ")";
    }
}
