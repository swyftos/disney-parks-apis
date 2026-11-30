package th0;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import rh0.DatabaseParticipant;

/* JADX INFO: renamed from: th0.h, reason: from toString */
/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0080\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016R\u001a\u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u001b\u001a\u0004\b\u0017\u0010\u001c¨\u0006\u001d"}, d2 = {"Lth0/h;", "", "Lth0/f;", "base", "Lrh0/o;", "participant", "Lth0/k;", "clientMenu", "<init>", "(Lth0/f;Lrh0/o;Lth0/k;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lth0/f;", "()Lth0/f;", "b", "Lrh0/o;", "c", "()Lrh0/o;", "Lth0/k;", "()Lth0/k;", "database_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class DatabaseEntriesWithRelated {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    private final f base;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    private final DatabaseParticipant participant;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    @Nullable
    private final DatabaseParticipantMenuWithRelated clientMenu;

    public DatabaseEntriesWithRelated(@NotNull f fVar, @NotNull DatabaseParticipant databaseParticipant, @Nullable DatabaseParticipantMenuWithRelated databaseParticipantMenuWithRelated) {
        Intrinsics.checkNotNullParameter(fVar, "base");
        Intrinsics.checkNotNullParameter(databaseParticipant, "participant");
        this.base = fVar;
        this.participant = databaseParticipant;
        this.clientMenu = databaseParticipantMenuWithRelated;
    }

    @NotNull
    /* JADX INFO: renamed from: a, reason: from getter */
    public final f getBase() {
        return this.base;
    }

    @Nullable
    /* JADX INFO: renamed from: b, reason: from getter */
    public final DatabaseParticipantMenuWithRelated getClientMenu() {
        return this.clientMenu;
    }

    @NotNull
    /* JADX INFO: renamed from: c, reason: from getter */
    public final DatabaseParticipant getParticipant() {
        return this.participant;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DatabaseEntriesWithRelated)) {
            return false;
        }
        DatabaseEntriesWithRelated databaseEntriesWithRelated = (DatabaseEntriesWithRelated) other;
        return Intrinsics.areEqual(this.base, databaseEntriesWithRelated.base) && Intrinsics.areEqual(this.participant, databaseEntriesWithRelated.participant) && Intrinsics.areEqual(this.clientMenu, databaseEntriesWithRelated.clientMenu);
    }

    public int hashCode() {
        int iHashCode = ((this.base.hashCode() * 31) + this.participant.hashCode()) * 31;
        DatabaseParticipantMenuWithRelated databaseParticipantMenuWithRelated = this.clientMenu;
        return iHashCode + (databaseParticipantMenuWithRelated == null ? 0 : databaseParticipantMenuWithRelated.hashCode());
    }

    @NotNull
    public String toString() {
        return "DatabaseEntriesWithRelated(base=" + this.base + ", participant=" + this.participant + ", clientMenu=" + this.clientMenu + ")";
    }
}
