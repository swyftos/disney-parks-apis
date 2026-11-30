package a50;

import androidx.lifecycle.m0;
import i50.DateParkEntitlement;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: a50.g, reason: from toString */
/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR%\u0010\u000f\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r0\f8\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R%\u0010\u0015\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u00130\f8\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0010\u001a\u0004\b\u0016\u0010\u0012¨\u0006\u0017"}, d2 = {"La50/g;", "", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Landroidx/lifecycle/m0;", "", "Li50/a;", "conflicts", "Landroidx/lifecycle/m0;", "a", "()Landroidx/lifecycle/m0;", "", "Li50/d;", "dateParkEntitlements", "getDateParkEntitlements", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class GetDateAndParkAttempt {
    private final m0<i50.a[]> conflicts;
    private final m0<List<DateParkEntitlement>> dateParkEntitlements;

    public final m0<i50.a[]> a() {
        return this.conflicts;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GetDateAndParkAttempt)) {
            return false;
        }
        GetDateAndParkAttempt getDateAndParkAttempt = (GetDateAndParkAttempt) other;
        return Intrinsics.areEqual(this.conflicts, getDateAndParkAttempt.conflicts) && Intrinsics.areEqual(this.dateParkEntitlements, getDateAndParkAttempt.dateParkEntitlements);
    }

    public int hashCode() {
        return (this.conflicts.hashCode() * 31) + this.dateParkEntitlements.hashCode();
    }

    public String toString() {
        return "GetDateAndParkAttempt(conflicts=" + this.conflicts + ", dateParkEntitlements=" + this.dateParkEntitlements + ")";
    }
}
