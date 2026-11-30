package a50;

import androidx.lifecycle.m0;
import i50.ItineraryItem;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: a50.f, reason: from toString */
/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR#\u0010\u000f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r0\f8\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\t0\f8\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0010\u001a\u0004\b\u0014\u0010\u0012¨\u0006\u0015"}, d2 = {"La50/f;", "", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Landroidx/lifecycle/m0;", "", "Li50/p;", "options", "Landroidx/lifecycle/m0;", "a", "()Landroidx/lifecycle/m0;", "success", "b", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class GetAlternateItineraryItemsAttempt {
    private final m0<ItineraryItem[]> options;
    private final m0<Boolean> success;

    public final m0<ItineraryItem[]> a() {
        return this.options;
    }

    public final m0<Boolean> b() {
        return this.success;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GetAlternateItineraryItemsAttempt)) {
            return false;
        }
        GetAlternateItineraryItemsAttempt getAlternateItineraryItemsAttempt = (GetAlternateItineraryItemsAttempt) other;
        return Intrinsics.areEqual(this.options, getAlternateItineraryItemsAttempt.options) && Intrinsics.areEqual(this.success, getAlternateItineraryItemsAttempt.success);
    }

    public int hashCode() {
        return (this.options.hashCode() * 31) + this.success.hashCode();
    }

    public String toString() {
        return "GetAlternateItineraryItemsAttempt(options=" + this.options + ", success=" + this.success + ")";
    }
}
