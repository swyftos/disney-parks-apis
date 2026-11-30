package a50;

import androidx.lifecycle.m0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: a50.d, reason: from toString */
/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR!\u0010\u000e\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\r\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u001f\u0010\u0012\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\f8\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u000f\u001a\u0004\b\u0012\u0010\u0011R\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0004¨\u0006\u0016"}, d2 = {"La50/d;", "", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Landroidx/lifecycle/m0;", "Li50/l;", "itinerary", "Landroidx/lifecycle/m0;", "getItinerary", "()Landroidx/lifecycle/m0;", "isParkHopEligible", "error", "Ljava/lang/String;", "a", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class BuildRecommendationsV3Attempt {
    private final String error;
    private final m0<Boolean> isParkHopEligible;
    private final m0<i50.l> itinerary;

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getError() {
        return this.error;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BuildRecommendationsV3Attempt)) {
            return false;
        }
        BuildRecommendationsV3Attempt buildRecommendationsV3Attempt = (BuildRecommendationsV3Attempt) other;
        return Intrinsics.areEqual(this.itinerary, buildRecommendationsV3Attempt.itinerary) && Intrinsics.areEqual(this.isParkHopEligible, buildRecommendationsV3Attempt.isParkHopEligible) && Intrinsics.areEqual(this.error, buildRecommendationsV3Attempt.error);
    }

    public int hashCode() {
        m0<i50.l> m0Var = this.itinerary;
        int iHashCode = (((m0Var == null ? 0 : m0Var.hashCode()) * 31) + this.isParkHopEligible.hashCode()) * 31;
        String str = this.error;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        return "BuildRecommendationsV3Attempt(itinerary=" + this.itinerary + ", isParkHopEligible=" + this.isParkHopEligible + ", error=" + this.error + ")";
    }
}
