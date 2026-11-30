package i50;

import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001J\u001a\u0010\u0004\u001a\u00020\u00032\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\t0\u00118\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Li50/a;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Li50/c;", "conflictType", "Li50/c;", "b", "()Li50/c;", "", "guestIds", "[Ljava/lang/String;", "c", "()[Ljava/lang/String;", "Li50/b;", "conflictBehavior", "Li50/b;", "a", "()Li50/b;", "recommender-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class a {
    private final b conflictBehavior;
    private final c conflictType;
    private final String[] guestIds;

    /* JADX INFO: renamed from: a, reason: from getter */
    public final b getConflictBehavior() {
        return this.conflictBehavior;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final c getConflictType() {
        return this.conflictType;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String[] getGuestIds() {
        return this.guestIds;
    }

    public boolean equals(Object other) {
        if (Intrinsics.areEqual(other, Boolean.valueOf(this == other))) {
            return true;
        }
        if (Intrinsics.areEqual(other, Boolean.valueOf(other instanceof a))) {
            Intrinsics.checkNotNull(other, "null cannot be cast to non-null type com.disney.wdpro.recommender.services.model.Conflict");
            a aVar = (a) other;
            if (this.conflictType == aVar.conflictType && Arrays.equals(this.guestIds, aVar.guestIds) && this.conflictBehavior == aVar.conflictBehavior) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return com.google.common.base.l.b(new Object[]{this.conflictType, this.guestIds, this.conflictBehavior});
    }

    public String toString() {
        String strName = this.conflictType.name();
        String[] strArr = this.guestIds;
        b bVar = this.conflictBehavior;
        return "{conflictType: " + strName + ", guestIds: " + strArr + ", conflictBehavior: " + (bVar != null ? bVar.name() : null) + "}";
    }
}
