package L7;

import java.util.Date;
import jp.tokyodisneyresort.portalapp.domain.data.OnlineCheckinGuide;
import jp.tokyodisneyresort.portalapp.domain.data.OnlineCheckinNotice;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: renamed from: L7.F, reason: from toString */
/* JADX INFO: compiled from: OnlineCheckinKeyStatus.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b*\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u009b\u0001\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\b\b\u0002\u0010\r\u001a\u00020\u000b\u0012\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e\u0012\u000e\b\u0002\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u000e\u0012\u000e\b\u0002\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u000e¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u001a\u001a\u00020\u0019HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u001a\u0010\u001d\u001a\u00020\u000b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001d\u0010\u001eR\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\u0018\"\u0004\b\"\u0010#R$\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b$\u0010 \u001a\u0004\b%\u0010\u0018\"\u0004\b&\u0010#R$\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b'\u0010 \u001a\u0004\b'\u0010\u0018\"\u0004\b(\u0010#R\"\u0010\u0006\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b)\u0010 \u001a\u0004\b*\u0010\u0018\"\u0004\b+\u0010#R$\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b)\u0010.\"\u0004\b/\u00100R$\u0010\t\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b1\u0010-\u001a\u0004\b,\u0010.\"\u0004\b2\u00100R$\u0010\n\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b3\u0010-\u001a\u0004\b1\u0010.\"\u0004\b4\u00100R\"\u0010\f\u001a\u00020\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b5\u00106\u001a\u0004\b\u001f\u00107\"\u0004\b8\u00109R\"\u0010\r\u001a\u00020\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b%\u00106\u001a\u0004\b:\u00107\"\u0004\b;\u00109R(\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b<\u0010=\u001a\u0004\b<\u0010>\"\u0004\b?\u0010@R(\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u000e8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bA\u0010=\u001a\u0004\b3\u0010>\"\u0004\bB\u0010@R(\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u000e8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b*\u0010=\u001a\u0004\bA\u0010>\"\u0004\bC\u0010@R(\u0010I\u001a\u0004\u0018\u00010D2\b\u0010E\u001a\u0004\u0018\u00010D8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b5\u0010F\"\u0004\bG\u0010HR(\u0010N\u001a\u0004\u0018\u00010J2\b\u0010E\u001a\u0004\u0018\u00010J8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b$\u0010K\"\u0004\bL\u0010MR(\u0010T\u001a\u0004\u0018\u00010O2\b\u0010E\u001a\u0004\u0018\u00010O8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bP\u0010Q\"\u0004\bR\u0010S¨\u0006U"}, d2 = {"LL7/F;", "", "", "reservationNumber", "hotelCodeValue", "buildingCodeValue", "onlineCheckinStatusTypeValue", "Ljava/util/Date;", "checkInDate", "checkOutDate", "downloadableNoticeDateTime", "", "assign", "owner", "Lio/realm/W;", "LL7/D;", "hotelStays", "Ljp/tokyodisneyresort/portalapp/domain/data/OnlineCheckinGuide;", "guides", "Ljp/tokyodisneyresort/portalapp/domain/data/OnlineCheckinNotice;", "notices", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Date;Ljava/util/Date;Ljava/util/Date;ZZLio/realm/W;Lio/realm/W;Lio/realm/W;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "n", "setReservationNumber", "(Ljava/lang/String;)V", "b", "i", "setHotelCodeValue", "c", "setBuildingCodeValue", "d", "l", "setOnlineCheckinStatusTypeValue", "e", "Ljava/util/Date;", "()Ljava/util/Date;", "setCheckInDate", "(Ljava/util/Date;)V", "f", "setCheckOutDate", "g", "setDownloadableNoticeDateTime", "h", "Z", "()Z", "setAssign", "(Z)V", "m", "setOwner", "j", "Lio/realm/W;", "()Lio/realm/W;", "setHotelStays", "(Lio/realm/W;)V", "k", "setGuides", "setNotices", "LL7/v;", "value", "()LL7/v;", "setHotelCode", "(LL7/v;)V", "hotelCode", "LL7/f;", "()LL7/f;", "setBuildingCode", "(LL7/f;)V", "buildingCode", "LL7/G;", "o", "()LL7/G;", "setStatus", "(LL7/G;)V", "status", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class OnlineCheckinKeyStatus {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    @p177n6.c("reservationNumber")
    private String reservationNumber;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    @p177n6.c("hotelCode")
    private String hotelCodeValue;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    @p177n6.c("buildingCode")
    private String buildingCodeValue;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    @p177n6.c("status")
    private String onlineCheckinStatusTypeValue;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata and from toString */
    @p177n6.c("checkInDate")
    private Date checkInDate;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata and from toString */
    @p177n6.c("checkOutDate")
    private Date checkOutDate;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata and from toString */
    @p177n6.c("downloadableNoticeDateTime")
    private Date downloadableNoticeDateTime;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata and from toString */
    @p177n6.c("assign")
    private boolean assign;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata and from toString */
    @p177n6.c("owner")
    private boolean owner;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata and from toString */
    @p177n6.c("hotelStays")
    private io.realm.W<OnlineCheckinHotelStay> hotelStays;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata and from toString */
    @p177n6.c("guides")
    private io.realm.W<OnlineCheckinGuide> guides;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata and from toString */
    @p177n6.c("notices")
    private io.realm.W<OnlineCheckinNotice> notices;

    public OnlineCheckinKeyStatus() {
        this(null, null, null, null, null, null, null, false, false, null, null, null, 4095, null);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final boolean getAssign() {
        return this.assign;
    }

    public final EnumC1439f b() {
        for (EnumC1439f enumC1439f : EnumC1439f.values()) {
            if (C4448t.a(enumC1439f.getValue(), this.buildingCodeValue)) {
                return enumC1439f;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getBuildingCodeValue() {
        return this.buildingCodeValue;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final Date getCheckInDate() {
        return this.checkInDate;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final Date getCheckOutDate() {
        return this.checkOutDate;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OnlineCheckinKeyStatus)) {
            return false;
        }
        OnlineCheckinKeyStatus onlineCheckinKeyStatus = (OnlineCheckinKeyStatus) other;
        return C4448t.a(this.reservationNumber, onlineCheckinKeyStatus.reservationNumber) && C4448t.a(this.hotelCodeValue, onlineCheckinKeyStatus.hotelCodeValue) && C4448t.a(this.buildingCodeValue, onlineCheckinKeyStatus.buildingCodeValue) && C4448t.a(this.onlineCheckinStatusTypeValue, onlineCheckinKeyStatus.onlineCheckinStatusTypeValue) && C4448t.a(this.checkInDate, onlineCheckinKeyStatus.checkInDate) && C4448t.a(this.checkOutDate, onlineCheckinKeyStatus.checkOutDate) && C4448t.a(this.downloadableNoticeDateTime, onlineCheckinKeyStatus.downloadableNoticeDateTime) && this.assign == onlineCheckinKeyStatus.assign && this.owner == onlineCheckinKeyStatus.owner && C4448t.a(this.hotelStays, onlineCheckinKeyStatus.hotelStays) && C4448t.a(this.guides, onlineCheckinKeyStatus.guides) && C4448t.a(this.notices, onlineCheckinKeyStatus.notices);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final Date getDownloadableNoticeDateTime() {
        return this.downloadableNoticeDateTime;
    }

    public final io.realm.W<OnlineCheckinGuide> g() {
        return this.guides;
    }

    public final EnumC1461v h() {
        for (EnumC1461v enumC1461v : EnumC1461v.values()) {
            if (C4448t.a(enumC1461v.getValue(), this.hotelCodeValue)) {
                return enumC1461v;
            }
        }
        return null;
    }

    public int hashCode() {
        int iHashCode = this.reservationNumber.hashCode() * 31;
        String str = this.hotelCodeValue;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.buildingCodeValue;
        int iHashCode3 = (((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.onlineCheckinStatusTypeValue.hashCode()) * 31;
        Date date = this.checkInDate;
        int iHashCode4 = (iHashCode3 + (date == null ? 0 : date.hashCode())) * 31;
        Date date2 = this.checkOutDate;
        int iHashCode5 = (iHashCode4 + (date2 == null ? 0 : date2.hashCode())) * 31;
        Date date3 = this.downloadableNoticeDateTime;
        return ((((((((((iHashCode5 + (date3 != null ? date3.hashCode() : 0)) * 31) + Boolean.hashCode(this.assign)) * 31) + Boolean.hashCode(this.owner)) * 31) + this.hotelStays.hashCode()) * 31) + this.guides.hashCode()) * 31) + this.notices.hashCode();
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final String getHotelCodeValue() {
        return this.hotelCodeValue;
    }

    public final io.realm.W<OnlineCheckinHotelStay> j() {
        return this.hotelStays;
    }

    public final io.realm.W<OnlineCheckinNotice> k() {
        return this.notices;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final String getOnlineCheckinStatusTypeValue() {
        return this.onlineCheckinStatusTypeValue;
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public final boolean getOwner() {
        return this.owner;
    }

    /* JADX INFO: renamed from: n, reason: from getter */
    public final String getReservationNumber() {
        return this.reservationNumber;
    }

    public final G o() {
        for (G g10 : G.values()) {
            if (C4448t.a(g10.getValue(), this.onlineCheckinStatusTypeValue)) {
                return g10;
            }
        }
        return null;
    }

    public String toString() {
        return "OnlineCheckinKeyStatus(reservationNumber=" + this.reservationNumber + ", hotelCodeValue=" + this.hotelCodeValue + ", buildingCodeValue=" + this.buildingCodeValue + ", onlineCheckinStatusTypeValue=" + this.onlineCheckinStatusTypeValue + ", checkInDate=" + this.checkInDate + ", checkOutDate=" + this.checkOutDate + ", downloadableNoticeDateTime=" + this.downloadableNoticeDateTime + ", assign=" + this.assign + ", owner=" + this.owner + ", hotelStays=" + this.hotelStays + ", guides=" + this.guides + ", notices=" + this.notices + ")";
    }

    public OnlineCheckinKeyStatus(String reservationNumber, String str, String str2, String onlineCheckinStatusTypeValue, Date date, Date date2, Date date3, boolean z10, boolean z11, io.realm.W<OnlineCheckinHotelStay> hotelStays, io.realm.W<OnlineCheckinGuide> guides, io.realm.W<OnlineCheckinNotice> notices) {
        C4448t.f(reservationNumber, "reservationNumber");
        C4448t.f(onlineCheckinStatusTypeValue, "onlineCheckinStatusTypeValue");
        C4448t.f(hotelStays, "hotelStays");
        C4448t.f(guides, "guides");
        C4448t.f(notices, "notices");
        this.reservationNumber = reservationNumber;
        this.hotelCodeValue = str;
        this.buildingCodeValue = str2;
        this.onlineCheckinStatusTypeValue = onlineCheckinStatusTypeValue;
        this.checkInDate = date;
        this.checkOutDate = date2;
        this.downloadableNoticeDateTime = date3;
        this.assign = z10;
        this.owner = z11;
        this.hotelStays = hotelStays;
        this.guides = guides;
        this.notices = notices;
    }

    public /* synthetic */ OnlineCheckinKeyStatus(String str, String str2, String str3, String str4, Date date, Date date2, Date date3, boolean z10, boolean z11, io.realm.W w10, io.realm.W w11, io.realm.W w12, int i10, C4440k c4440k) {
        this((i10 & 1) != 0 ? "" : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3, (i10 & 8) != 0 ? "NONE" : str4, (i10 & 16) != 0 ? null : date, (i10 & 32) != 0 ? null : date2, (i10 & 64) != 0 ? null : date3, (i10 & 128) != 0 ? false : z10, (i10 & 256) != 0 ? false : z11, (i10 & 512) != 0 ? new io.realm.W() : w10, (i10 & 1024) != 0 ? new io.realm.W() : w11, (i10 & 2048) != 0 ? new io.realm.W() : w12);
    }
}
