package i50;

import com.disney.wdpro.service.analytics.new_relic.NewRelicUtils;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: i50.e0, reason: from toString */
/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0014\b\u0086\b\u0018\u00002\u00020\u0001B]\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0018\u001a\u00020\u00042\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u001a\u001a\u0004\b\u001b\u0010\u0012R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\"\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\b\u0010\u001f\u001a\u0004\b \u0010!R\u001c\u0010\t\u001a\u0004\u0018\u00010\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\t\u0010\u001a\u001a\u0004\b\"\u0010\u0012R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000b\u0010#\u001a\u0004\b$\u0010%R\u001c\u0010\r\u001a\u0004\u0018\u00010\f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\r\u0010&\u001a\u0004\b'\u0010(R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u001c\u001a\u0004\b)\u0010\u001e¨\u0006*"}, d2 = {"Li50/e0;", "Li50/k;", "", NewRelicUtils.ATTRIBUTE_FACILITY_ID, "", "isMustDo", "", "Li50/a;", "conflicts", "productId", "Li50/e;", "nextAvailableReturnTime", "", "pricePerPerson", "hideEABookingTime", "<init>", "(Ljava/lang/String;Ljava/lang/Boolean;[Li50/a;Ljava/lang/String;Li50/e;Ljava/lang/Float;Ljava/lang/Boolean;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getFacilityId", "Ljava/lang/Boolean;", "a", "()Ljava/lang/Boolean;", "[Li50/a;", "getConflicts", "()[Li50/a;", "getProductId", "Li50/e;", "getNextAvailableReturnTime", "()Li50/e;", "Ljava/lang/Float;", "getPricePerPerson", "()Ljava/lang/Float;", "getHideEABookingTime", "recommender-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class V3EAExperience implements k {
    private final a[] conflicts;
    private final String facilityId;
    private final Boolean hideEABookingTime;
    private final Boolean isMustDo;
    private final e nextAvailableReturnTime;
    private final Float pricePerPerson;
    private final String productId;

    public V3EAExperience(String str, Boolean bool, a[] aVarArr, String str2, e eVar, Float f, Boolean bool2) {
        Intrinsics.checkNotNullParameter(str, NewRelicUtils.ATTRIBUTE_FACILITY_ID);
        this.facilityId = str;
        this.isMustDo = bool;
        this.conflicts = aVarArr;
        this.productId = str2;
        this.nextAvailableReturnTime = eVar;
        this.pricePerPerson = f;
        this.hideEABookingTime = bool2;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final Boolean getIsMustDo() {
        return this.isMustDo;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof V3EAExperience)) {
            return false;
        }
        V3EAExperience v3EAExperience = (V3EAExperience) other;
        return Intrinsics.areEqual(this.facilityId, v3EAExperience.facilityId) && Intrinsics.areEqual(this.isMustDo, v3EAExperience.isMustDo) && Intrinsics.areEqual(this.conflicts, v3EAExperience.conflicts) && Intrinsics.areEqual(this.productId, v3EAExperience.productId) && Intrinsics.areEqual(this.nextAvailableReturnTime, v3EAExperience.nextAvailableReturnTime) && Intrinsics.areEqual(this.pricePerPerson, v3EAExperience.pricePerPerson) && Intrinsics.areEqual(this.hideEABookingTime, v3EAExperience.hideEABookingTime);
    }

    @Override // i50.k
    public String getFacilityId() {
        return this.facilityId;
    }

    public int hashCode() {
        int iHashCode = this.facilityId.hashCode() * 31;
        Boolean bool = this.isMustDo;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        a[] aVarArr = this.conflicts;
        int iHashCode3 = (iHashCode2 + (aVarArr == null ? 0 : Arrays.hashCode(aVarArr))) * 31;
        String str = this.productId;
        int iHashCode4 = (((iHashCode3 + (str == null ? 0 : str.hashCode())) * 31) + 0) * 31;
        Float f = this.pricePerPerson;
        int iHashCode5 = (iHashCode4 + (f == null ? 0 : f.hashCode())) * 31;
        Boolean bool2 = this.hideEABookingTime;
        return iHashCode5 + (bool2 != null ? bool2.hashCode() : 0);
    }

    public String toString() {
        return "V3EAExperience(facilityId=" + this.facilityId + ", isMustDo=" + this.isMustDo + ", conflicts=" + Arrays.toString(this.conflicts) + ", productId=" + this.productId + ", nextAvailableReturnTime=" + this.nextAvailableReturnTime + ", pricePerPerson=" + this.pricePerPerson + ", hideEABookingTime=" + this.hideEABookingTime + ")";
    }

    public /* synthetic */ V3EAExperience(String str, Boolean bool, a[] aVarArr, String str2, e eVar, Float f, Boolean bool2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? null : bool, (i & 4) != 0 ? null : aVarArr, (i & 8) != 0 ? null : str2, (i & 16) != 0 ? null : eVar, (i & 32) != 0 ? null : f, (i & 64) != 0 ? null : bool2);
    }
}
