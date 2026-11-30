package zh0;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: zh0.c, reason: from toString */
/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0080\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015R \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018¨\u0006\u0019"}, d2 = {"Lzh0/c;", "", "Lzh0/a;", "base", "", "Lzh0/k;", "sections", "<init>", "(Lzh0/a;Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lzh0/a;", "()Lzh0/a;", "b", "Ljava/util/List;", "()Ljava/util/List;", "database_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class DatabaseFormInputsWithRelated {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    private final a base;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    private final List<DatabaseSingleInputSectionWithRelated> sections;

    public DatabaseFormInputsWithRelated(@NotNull a aVar, @NotNull List<DatabaseSingleInputSectionWithRelated> list) {
        Intrinsics.checkNotNullParameter(aVar, "base");
        Intrinsics.checkNotNullParameter(list, "sections");
        this.base = aVar;
        this.sections = list;
    }

    @NotNull
    /* JADX INFO: renamed from: a, reason: from getter */
    public final a getBase() {
        return this.base;
    }

    @NotNull
    public final List<DatabaseSingleInputSectionWithRelated> b() {
        return this.sections;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DatabaseFormInputsWithRelated)) {
            return false;
        }
        DatabaseFormInputsWithRelated databaseFormInputsWithRelated = (DatabaseFormInputsWithRelated) other;
        return Intrinsics.areEqual(this.base, databaseFormInputsWithRelated.base) && Intrinsics.areEqual(this.sections, databaseFormInputsWithRelated.sections);
    }

    public int hashCode() {
        return (this.base.hashCode() * 31) + this.sections.hashCode();
    }

    @NotNull
    public String toString() {
        return "DatabaseFormInputsWithRelated(base=" + this.base + ", sections=" + this.sections + ")";
    }
}
