package i50;

import com.disney.wdpro.service.utils.Constants;
import com.disney.wdpro.virtualqueue.core.VirtualQueueConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: i50.g0, reason: from toString */
/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0014\b\u0086\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bHÖ\u0003¢\u0006\u0004\b\u000b\u0010\fR\u001a\u0010\r\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0004R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\"\u0010\u0015\u001a\u00020\n8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001c\u0010\u001b\u001a\u0004\u0018\u00010\n8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001b\u0010\u001dR\u001c\u0010\u001e\u001a\u0004\u0018\u00010\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001e\u0010\u000e\u001a\u0004\b\u001f\u0010\u0004R\u001c\u0010 \u001a\u0004\u0018\u00010\n8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b \u0010\u001c\u001a\u0004\b!\u0010\u001dR\u001c\u0010\"\u001a\u0004\u0018\u00010\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\"\u0010\u000e\u001a\u0004\b#\u0010\u0004R\u001c\u0010$\u001a\u0004\u0018\u00010\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b$\u0010\u000e\u001a\u0004\b%\u0010\u0004R\u001c\u0010'\u001a\u0004\u0018\u00010&8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R\u001c\u0010+\u001a\u0004\u0018\u00010\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b+\u0010\u000e\u001a\u0004\b,\u0010\u0004R\u0019\u0010.\u001a\u0004\u0018\u00010-8\u0006¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u00101R\u0019\u00102\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b2\u0010\u000e\u001a\u0004\b3\u0010\u0004R$\u00105\u001a\u0004\u0018\u0001048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b5\u00106\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R$\u0010;\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b;\u0010\u000e\u001a\u0004\b<\u0010\u0004\"\u0004\b=\u0010>R$\u0010?\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b?\u0010@\u001a\u0004\bA\u0010B\"\u0004\bC\u0010DR$\u0010E\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bE\u0010@\u001a\u0004\bF\u0010B\"\u0004\bG\u0010D¨\u0006H"}, d2 = {"Li50/g0;", "Li50/m;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "guestId", "Ljava/lang/String;", "getGuestId", "Li50/h;", VirtualQueueConstants.GUEST_NAME_PARAM, "Li50/h;", "d", "()Li50/h;", "selected", "Z", "c", "()Z", "a", "(Z)V", "isManagedGuest", "Ljava/lang/Boolean;", "()Ljava/lang/Boolean;", Constants.AGE, "getAge", "isPrimaryGuest", "b", "avatarImageUrl", "getAvatarImageUrl", "mepSerialNumber", "getMepSerialNumber", "Li50/m$a;", "type", "Li50/m$a;", "getType", "()Li50/m$a;", "parkPassParkId", "getParkPassParkId", "Li50/y;", "profileType", "Li50/y;", "getProfileType", "()Li50/y;", "packageReservationNumber", "g", "Li50/o;", "missingEntitlement", "Li50/o;", "e", "()Li50/o;", "setMissingEntitlement", "(Li50/o;)V", "packageGuestName", "getPackageGuestName", "setPackageGuestName", "(Ljava/lang/String;)V", "packageIndexCount", "Ljava/lang/Integer;", "f", "()Ljava/lang/Integer;", "setPackageIndexCount", "(Ljava/lang/Integer;)V", "totalPackageCount", "getTotalPackageCount", "setTotalPackageCount", "recommender-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class V3LinkedGuest implements m {
    private final String age;
    private final String avatarImageUrl;
    private final String guestId;
    private final GuestName guestName;
    private final Boolean isManagedGuest;
    private final Boolean isPrimaryGuest;
    private final String mepSerialNumber;
    private o missingEntitlement;
    private String packageGuestName;
    private Integer packageIndexCount;
    private final String packageReservationNumber;
    private final String parkPassParkId;
    private final y profileType;
    private boolean selected;
    private Integer totalPackageCount;
    private final m.a type;

    @Override // i50.m
    public void a(boolean z) {
        this.selected = z;
    }

    @Override // i50.m
    /* JADX INFO: renamed from: b, reason: from getter */
    public Boolean getIsPrimaryGuest() {
        return this.isPrimaryGuest;
    }

    @Override // i50.m
    /* JADX INFO: renamed from: c, reason: from getter */
    public boolean getSelected() {
        return this.selected;
    }

    @Override // i50.m
    /* JADX INFO: renamed from: d, reason: from getter */
    public GuestName getGuestName() {
        return this.guestName;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final o getMissingEntitlement() {
        return this.missingEntitlement;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof V3LinkedGuest)) {
            return false;
        }
        V3LinkedGuest v3LinkedGuest = (V3LinkedGuest) other;
        return Intrinsics.areEqual(this.guestId, v3LinkedGuest.guestId) && Intrinsics.areEqual(this.guestName, v3LinkedGuest.guestName) && this.selected == v3LinkedGuest.selected && Intrinsics.areEqual(this.isManagedGuest, v3LinkedGuest.isManagedGuest) && Intrinsics.areEqual(this.age, v3LinkedGuest.age) && Intrinsics.areEqual(this.isPrimaryGuest, v3LinkedGuest.isPrimaryGuest) && Intrinsics.areEqual(this.avatarImageUrl, v3LinkedGuest.avatarImageUrl) && Intrinsics.areEqual(this.mepSerialNumber, v3LinkedGuest.mepSerialNumber) && this.type == v3LinkedGuest.type && Intrinsics.areEqual(this.parkPassParkId, v3LinkedGuest.parkPassParkId) && this.profileType == v3LinkedGuest.profileType && Intrinsics.areEqual(this.packageReservationNumber, v3LinkedGuest.packageReservationNumber) && this.missingEntitlement == v3LinkedGuest.missingEntitlement && Intrinsics.areEqual(this.packageGuestName, v3LinkedGuest.packageGuestName) && Intrinsics.areEqual(this.packageIndexCount, v3LinkedGuest.packageIndexCount) && Intrinsics.areEqual(this.totalPackageCount, v3LinkedGuest.totalPackageCount);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final Integer getPackageIndexCount() {
        return this.packageIndexCount;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final String getPackageReservationNumber() {
        return this.packageReservationNumber;
    }

    @Override // i50.m
    public String getGuestId() {
        return this.guestId;
    }

    public int hashCode() {
        int iHashCode = this.guestId.hashCode() * 31;
        GuestName guestName = this.guestName;
        int iHashCode2 = (((iHashCode + (guestName == null ? 0 : guestName.hashCode())) * 31) + Boolean.hashCode(this.selected)) * 31;
        Boolean bool = this.isManagedGuest;
        int iHashCode3 = (iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str = this.age;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        Boolean bool2 = this.isPrimaryGuest;
        int iHashCode5 = (iHashCode4 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        String str2 = this.avatarImageUrl;
        int iHashCode6 = (iHashCode5 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.mepSerialNumber;
        int iHashCode7 = (iHashCode6 + (str3 == null ? 0 : str3.hashCode())) * 31;
        m.a aVar = this.type;
        int iHashCode8 = (iHashCode7 + (aVar == null ? 0 : aVar.hashCode())) * 31;
        String str4 = this.parkPassParkId;
        int iHashCode9 = (iHashCode8 + (str4 == null ? 0 : str4.hashCode())) * 31;
        y yVar = this.profileType;
        int iHashCode10 = (iHashCode9 + (yVar == null ? 0 : yVar.hashCode())) * 31;
        String str5 = this.packageReservationNumber;
        int iHashCode11 = (iHashCode10 + (str5 == null ? 0 : str5.hashCode())) * 31;
        o oVar = this.missingEntitlement;
        int iHashCode12 = (iHashCode11 + (oVar == null ? 0 : oVar.hashCode())) * 31;
        String str6 = this.packageGuestName;
        int iHashCode13 = (iHashCode12 + (str6 == null ? 0 : str6.hashCode())) * 31;
        Integer num = this.packageIndexCount;
        int iHashCode14 = (iHashCode13 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.totalPackageCount;
        return iHashCode14 + (num2 != null ? num2.hashCode() : 0);
    }

    public String toString() {
        return "V3LinkedGuest(guestId=" + this.guestId + ", guestName=" + this.guestName + ", selected=" + this.selected + ", isManagedGuest=" + this.isManagedGuest + ", age=" + this.age + ", isPrimaryGuest=" + this.isPrimaryGuest + ", avatarImageUrl=" + this.avatarImageUrl + ", mepSerialNumber=" + this.mepSerialNumber + ", type=" + this.type + ", parkPassParkId=" + this.parkPassParkId + ", profileType=" + this.profileType + ", packageReservationNumber=" + this.packageReservationNumber + ", missingEntitlement=" + this.missingEntitlement + ", packageGuestName=" + this.packageGuestName + ", packageIndexCount=" + this.packageIndexCount + ", totalPackageCount=" + this.totalPackageCount + ")";
    }
}
