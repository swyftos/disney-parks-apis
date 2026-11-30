package i50;

import com.disney.wdpro.service.utils.Constants;
import com.disney.wdpro.virtualqueue.core.VirtualQueueConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: i50.r, reason: from toString */
/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0018\b\u0086\b\u0018\u00002\u00020\u0001Bw\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\u0006\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u0019\u001a\u00020\u00062\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u001b\u001a\u0004\b\u001c\u0010\u0013R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0007\u0010 \u001a\u0004\b\u0007\u0010!R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\b\u0010 \u001a\u0004\b\"\u0010!R\"\u0010\t\u001a\u00020\u00068\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\t\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\u001c\u0010\n\u001a\u0004\u0018\u00010\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\n\u0010\u001b\u001a\u0004\b(\u0010\u0013R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u001b\u001a\u0004\b)\u0010\u0013R\u001c\u0010\f\u001a\u0004\u0018\u00010\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\f\u0010\u001b\u001a\u0004\b*\u0010\u0013R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000e\u0010+\u001a\u0004\b,\u0010-R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u001b\u001a\u0004\b.\u0010\u0013¨\u0006/"}, d2 = {"Li50/r;", "Li50/m;", "", "guestId", "Li50/h;", VirtualQueueConstants.GUEST_NAME_PARAM, "", "isManagedGuest", "isPrimaryGuest", "selected", Constants.AGE, "avatarImageUrl", "mepSerialNumber", "Li50/m$a;", "type", "parkPassParkId", "<init>", "(Ljava/lang/String;Li50/h;Ljava/lang/Boolean;Ljava/lang/Boolean;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Li50/m$a;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getGuestId", "Li50/h;", "d", "()Li50/h;", "Ljava/lang/Boolean;", "()Ljava/lang/Boolean;", "b", "Z", "c", "()Z", "a", "(Z)V", "getAge", "getAvatarImageUrl", "getMepSerialNumber", "Li50/m$a;", "getType", "()Li50/m$a;", "getParkPassParkId", "recommender-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class LinkedGuest implements m {
    private final String age;
    private final String avatarImageUrl;
    private final String guestId;
    private final GuestName guestName;
    private final Boolean isManagedGuest;
    private final Boolean isPrimaryGuest;
    private final String mepSerialNumber;
    private final String parkPassParkId;
    private boolean selected;
    private final m.a type;

    public LinkedGuest(String str, GuestName guestName, Boolean bool, Boolean bool2, boolean z, String str2, String str3, String str4, m.a aVar, String str5) {
        Intrinsics.checkNotNullParameter(str, "guestId");
        this.guestId = str;
        this.guestName = guestName;
        this.isManagedGuest = bool;
        this.isPrimaryGuest = bool2;
        this.selected = z;
        this.age = str2;
        this.avatarImageUrl = str3;
        this.mepSerialNumber = str4;
        this.type = aVar;
        this.parkPassParkId = str5;
    }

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

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LinkedGuest)) {
            return false;
        }
        LinkedGuest linkedGuest = (LinkedGuest) other;
        return Intrinsics.areEqual(this.guestId, linkedGuest.guestId) && Intrinsics.areEqual(this.guestName, linkedGuest.guestName) && Intrinsics.areEqual(this.isManagedGuest, linkedGuest.isManagedGuest) && Intrinsics.areEqual(this.isPrimaryGuest, linkedGuest.isPrimaryGuest) && this.selected == linkedGuest.selected && Intrinsics.areEqual(this.age, linkedGuest.age) && Intrinsics.areEqual(this.avatarImageUrl, linkedGuest.avatarImageUrl) && Intrinsics.areEqual(this.mepSerialNumber, linkedGuest.mepSerialNumber) && this.type == linkedGuest.type && Intrinsics.areEqual(this.parkPassParkId, linkedGuest.parkPassParkId);
    }

    @Override // i50.m
    public String getGuestId() {
        return this.guestId;
    }

    public int hashCode() {
        int iHashCode = this.guestId.hashCode() * 31;
        GuestName guestName = this.guestName;
        int iHashCode2 = (iHashCode + (guestName == null ? 0 : guestName.hashCode())) * 31;
        Boolean bool = this.isManagedGuest;
        int iHashCode3 = (iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.isPrimaryGuest;
        int iHashCode4 = (((iHashCode3 + (bool2 == null ? 0 : bool2.hashCode())) * 31) + Boolean.hashCode(this.selected)) * 31;
        String str = this.age;
        int iHashCode5 = (iHashCode4 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.avatarImageUrl;
        int iHashCode6 = (iHashCode5 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.mepSerialNumber;
        int iHashCode7 = (iHashCode6 + (str3 == null ? 0 : str3.hashCode())) * 31;
        m.a aVar = this.type;
        int iHashCode8 = (iHashCode7 + (aVar == null ? 0 : aVar.hashCode())) * 31;
        String str4 = this.parkPassParkId;
        return iHashCode8 + (str4 != null ? str4.hashCode() : 0);
    }

    public String toString() {
        return "LinkedGuest(guestId=" + this.guestId + ", guestName=" + this.guestName + ", isManagedGuest=" + this.isManagedGuest + ", isPrimaryGuest=" + this.isPrimaryGuest + ", selected=" + this.selected + ", age=" + this.age + ", avatarImageUrl=" + this.avatarImageUrl + ", mepSerialNumber=" + this.mepSerialNumber + ", type=" + this.type + ", parkPassParkId=" + this.parkPassParkId + ")";
    }

    public /* synthetic */ LinkedGuest(String str, GuestName guestName, Boolean bool, Boolean bool2, boolean z, String str2, String str3, String str4, m.a aVar, String str5, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, guestName, (i & 4) != 0 ? null : bool, (i & 8) != 0 ? null : bool2, (i & 16) != 0 ? false : z, (i & 32) != 0 ? null : str2, (i & 64) != 0 ? null : str3, (i & 128) != 0 ? null : str4, (i & 256) != 0 ? null : aVar, (i & 512) != 0 ? null : str5);
    }
}
