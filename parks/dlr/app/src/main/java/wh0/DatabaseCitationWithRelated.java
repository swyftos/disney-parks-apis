package wh0;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: wh0.c, reason: from toString */
/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\r\b\u0080\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u001aR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u0014\u0010\u001d¨\u0006\u001e"}, d2 = {"Lwh0/c;", "", "Lwh0/a;", "entity", "Lwh0/i;", "citedReference", "Lwh0/f;", "citedDetails", "<init>", "(Lwh0/a;Lwh0/i;Lwh0/f;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lwh0/a;", "getEntity", "()Lwh0/a;", "b", "Lwh0/i;", "()Lwh0/i;", "c", "Lwh0/f;", "()Lwh0/f;", "database_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class DatabaseCitationWithRelated {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    private final DatabaseCitation entity;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    private final DatabaseCitedReference citedReference;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    @Nullable
    private final DatabaseCitedDetailsWithRelated citedDetails;

    public DatabaseCitationWithRelated(@NotNull DatabaseCitation databaseCitation, @NotNull DatabaseCitedReference databaseCitedReference, @Nullable DatabaseCitedDetailsWithRelated databaseCitedDetailsWithRelated) {
        Intrinsics.checkNotNullParameter(databaseCitation, "entity");
        Intrinsics.checkNotNullParameter(databaseCitedReference, "citedReference");
        this.entity = databaseCitation;
        this.citedReference = databaseCitedReference;
        this.citedDetails = databaseCitedDetailsWithRelated;
    }

    @Nullable
    /* JADX INFO: renamed from: a, reason: from getter */
    public final DatabaseCitedDetailsWithRelated getCitedDetails() {
        return this.citedDetails;
    }

    @NotNull
    /* JADX INFO: renamed from: b, reason: from getter */
    public final DatabaseCitedReference getCitedReference() {
        return this.citedReference;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DatabaseCitationWithRelated)) {
            return false;
        }
        DatabaseCitationWithRelated databaseCitationWithRelated = (DatabaseCitationWithRelated) other;
        return Intrinsics.areEqual(this.entity, databaseCitationWithRelated.entity) && Intrinsics.areEqual(this.citedReference, databaseCitationWithRelated.citedReference) && Intrinsics.areEqual(this.citedDetails, databaseCitationWithRelated.citedDetails);
    }

    public int hashCode() {
        int iHashCode = ((this.entity.hashCode() * 31) + this.citedReference.hashCode()) * 31;
        DatabaseCitedDetailsWithRelated databaseCitedDetailsWithRelated = this.citedDetails;
        return iHashCode + (databaseCitedDetailsWithRelated == null ? 0 : databaseCitedDetailsWithRelated.hashCode());
    }

    @NotNull
    public String toString() {
        return "DatabaseCitationWithRelated(entity=" + this.entity + ", citedReference=" + this.citedReference + ", citedDetails=" + this.citedDetails + ")";
    }
}
