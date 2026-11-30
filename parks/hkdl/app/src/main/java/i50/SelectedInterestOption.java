package i50;

import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: i50.b0, reason: from toString */
/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0004\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0012\u001a\u0004\b\u0013\u0010\u0011R\u001f\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001f\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0014\u001a\u0004\b\u0017\u0010\u0016¨\u0006\u0018"}, d2 = {"Li50/b0;", "", "", "preferenceId", "", "optionIds", "facetIds", "<init>", "(Ljava/lang/String;[Ljava/lang/String;[Ljava/lang/String;)V", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "Ljava/lang/String;", "getPreferenceId", "[Ljava/lang/String;", "getOptionIds", "()[Ljava/lang/String;", "getFacetIds", "recommender-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class SelectedInterestOption {
    private final String[] facetIds;
    private final String[] optionIds;
    private final String preferenceId;

    public SelectedInterestOption(String str, String[] strArr, String[] strArr2) {
        Intrinsics.checkNotNullParameter(str, "preferenceId");
        this.preferenceId = str;
        this.optionIds = strArr;
        this.facetIds = strArr2;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.areEqual(SelectedInterestOption.class, other != null ? other.getClass() : null)) {
            return false;
        }
        Intrinsics.checkNotNull(other, "null cannot be cast to non-null type com.disney.wdpro.recommender.services.model.SelectedInterestOption");
        SelectedInterestOption selectedInterestOption = (SelectedInterestOption) other;
        return Intrinsics.areEqual(this.preferenceId, selectedInterestOption.preferenceId) && Arrays.equals(this.optionIds, selectedInterestOption.optionIds) && Arrays.equals(this.facetIds, selectedInterestOption.facetIds);
    }

    public int hashCode() {
        int iHashCode = this.preferenceId.hashCode() * 31;
        String[] strArr = this.optionIds;
        int iHashCode2 = (iHashCode + (strArr != null ? Arrays.hashCode(strArr) : 0)) * 31;
        String[] strArr2 = this.facetIds;
        return iHashCode2 + (strArr2 != null ? Arrays.hashCode(strArr2) : 0);
    }

    public String toString() {
        return "SelectedInterestOption(preferenceId=" + this.preferenceId + ", optionIds=" + Arrays.toString(this.optionIds) + ", facetIds=" + Arrays.toString(this.facetIds) + ")";
    }
}
