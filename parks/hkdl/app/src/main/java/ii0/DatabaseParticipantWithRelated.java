package ii0;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: ii0.q, reason: from toString */
/* JADX INFO: loaded from: hkdl-dex\classes6.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0080\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, d2 = {"Lii0/q;", "", "Lii0/o;", "participant", "<init>", "(Lii0/o;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lii0/o;", "()Lii0/o;", "database_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class DatabaseParticipantWithRelated {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    private final DatabaseParticipant participant;

    public DatabaseParticipantWithRelated(DatabaseParticipant databaseParticipant) {
        Intrinsics.checkNotNullParameter(databaseParticipant, "participant");
        this.participant = databaseParticipant;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final DatabaseParticipant getParticipant() {
        return this.participant;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof DatabaseParticipantWithRelated) && Intrinsics.areEqual(this.participant, ((DatabaseParticipantWithRelated) other).participant);
    }

    public int hashCode() {
        return this.participant.hashCode();
    }

    public String toString() {
        return "DatabaseParticipantWithRelated(participant=" + this.participant + ")";
    }
}
