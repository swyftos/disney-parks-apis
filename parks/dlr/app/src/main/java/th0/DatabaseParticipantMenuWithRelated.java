package th0;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import vh0.DatabaseOptionItem;

/* JADX INFO: renamed from: th0.k, reason: from toString */
/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0080\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0013\u0010\u0019¨\u0006\u001a"}, d2 = {"Lth0/k;", "", "Lth0/i;", "base", "", "Lvh0/i;", "optionItems", "<init>", "(Lth0/i;Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lth0/i;", "getBase", "()Lth0/i;", "b", "Ljava/util/List;", "()Ljava/util/List;", "database_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class DatabaseParticipantMenuWithRelated {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    private final i base;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    private final List<DatabaseOptionItem> optionItems;

    public DatabaseParticipantMenuWithRelated(@NotNull i iVar, @NotNull List<DatabaseOptionItem> list) {
        Intrinsics.checkNotNullParameter(iVar, "base");
        Intrinsics.checkNotNullParameter(list, "optionItems");
        this.base = iVar;
        this.optionItems = list;
    }

    @NotNull
    public final List<DatabaseOptionItem> a() {
        return this.optionItems;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DatabaseParticipantMenuWithRelated)) {
            return false;
        }
        DatabaseParticipantMenuWithRelated databaseParticipantMenuWithRelated = (DatabaseParticipantMenuWithRelated) other;
        return Intrinsics.areEqual(this.base, databaseParticipantMenuWithRelated.base) && Intrinsics.areEqual(this.optionItems, databaseParticipantMenuWithRelated.optionItems);
    }

    public int hashCode() {
        return (this.base.hashCode() * 31) + this.optionItems.hashCode();
    }

    @NotNull
    public String toString() {
        return "DatabaseParticipantMenuWithRelated(base=" + this.base + ", optionItems=" + this.optionItems + ")";
    }
}
