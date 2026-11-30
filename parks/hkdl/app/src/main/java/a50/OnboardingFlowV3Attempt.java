package a50;

import androidx.lifecycle.m0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: a50.k, reason: from toString */
/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u001f\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\f8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001f\u0010\u0012\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00110\f8\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u000e\u001a\u0004\b\u0013\u0010\u0010R\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0004¨\u0006\u0017"}, d2 = {"La50/k;", "", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Landroidx/lifecycle/m0;", "hasOnboarded", "Landroidx/lifecycle/m0;", "getHasOnboarded", "()Landroidx/lifecycle/m0;", "Li50/i;", "primaryGuestType", "getPrimaryGuestType", "error", "Ljava/lang/String;", "a", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OnboardingFlowV3Attempt {
    private final String error;
    private final m0<Boolean> hasOnboarded;
    private final m0<i50.i> primaryGuestType;

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getError() {
        return this.error;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OnboardingFlowV3Attempt)) {
            return false;
        }
        OnboardingFlowV3Attempt onboardingFlowV3Attempt = (OnboardingFlowV3Attempt) other;
        return Intrinsics.areEqual(this.hasOnboarded, onboardingFlowV3Attempt.hasOnboarded) && Intrinsics.areEqual(this.primaryGuestType, onboardingFlowV3Attempt.primaryGuestType) && Intrinsics.areEqual(this.error, onboardingFlowV3Attempt.error);
    }

    public int hashCode() {
        int iHashCode = ((this.hasOnboarded.hashCode() * 31) + this.primaryGuestType.hashCode()) * 31;
        String str = this.error;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "OnboardingFlowV3Attempt(hasOnboarded=" + this.hasOnboarded + ", primaryGuestType=" + this.primaryGuestType + ", error=" + this.error + ")";
    }
}
