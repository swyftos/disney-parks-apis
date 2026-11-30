package wh0;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: wh0.f, reason: from toString */
/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0080\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015R \u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018¨\u0006\u0019"}, d2 = {"Lwh0/f;", "", "Lwh0/d;", "entity", "", "Lwh0/g;", "inlineMetadata", "<init>", "(Lwh0/d;Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lwh0/d;", "()Lwh0/d;", "b", "Ljava/util/List;", "()Ljava/util/List;", "database_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class DatabaseCitedDetailsWithRelated {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    private final DatabaseCitedDetails entity;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    private final List<DatabaseCitedInlineMetadata> inlineMetadata;

    public DatabaseCitedDetailsWithRelated(@NotNull DatabaseCitedDetails databaseCitedDetails, @NotNull List<DatabaseCitedInlineMetadata> list) {
        Intrinsics.checkNotNullParameter(databaseCitedDetails, "entity");
        Intrinsics.checkNotNullParameter(list, "inlineMetadata");
        this.entity = databaseCitedDetails;
        this.inlineMetadata = list;
    }

    @NotNull
    /* JADX INFO: renamed from: a, reason: from getter */
    public final DatabaseCitedDetails getEntity() {
        return this.entity;
    }

    @NotNull
    public final List<DatabaseCitedInlineMetadata> b() {
        return this.inlineMetadata;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DatabaseCitedDetailsWithRelated)) {
            return false;
        }
        DatabaseCitedDetailsWithRelated databaseCitedDetailsWithRelated = (DatabaseCitedDetailsWithRelated) other;
        return Intrinsics.areEqual(this.entity, databaseCitedDetailsWithRelated.entity) && Intrinsics.areEqual(this.inlineMetadata, databaseCitedDetailsWithRelated.inlineMetadata);
    }

    public int hashCode() {
        return (this.entity.hashCode() * 31) + this.inlineMetadata.hashCode();
    }

    @NotNull
    public String toString() {
        return "DatabaseCitedDetailsWithRelated(entity=" + this.entity + ", inlineMetadata=" + this.inlineMetadata + ")";
    }
}
