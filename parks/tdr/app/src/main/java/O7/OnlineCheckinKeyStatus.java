package O7;

import java.util.Date;
import jp.tokyodisneyresort.portalapp.domain.data.OnlineCheckinGuide;
import jp.tokyodisneyresort.portalapp.domain.data.OnlineCheckinNotice;
import kotlin.Metadata;

/* JADX INFO: renamed from: O7.F, reason: from toString */
/* JADX INFO: compiled from: OnlineCheckinKeyStatus.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b*\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u009b\u0001\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\b\b\u0002\u0010\r\u001a\u00020\u000b\u0012\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e\u0012\u000e\b\u0002\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u000e\u0012\u000e\b\u0002\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u000e¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u001a\u001a\u00020\u0019HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u001a\u0010\u001d\u001a\u00020\u000b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001d\u0010\u001eR\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\u0018\"\u0004\b\"\u0010#R$\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b$\u0010 \u001a\u0004\b%\u0010\u0018\"\u0004\b&\u0010#R$\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b'\u0010 \u001a\u0004\b'\u0010\u0018\"\u0004\b(\u0010#R\"\u0010\u0006\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b)\u0010 \u001a\u0004\b*\u0010\u0018\"\u0004\b+\u0010#R$\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b)\u0010.\"\u0004\b/\u00100R$\u0010\t\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b1\u0010-\u001a\u0004\b,\u0010.\"\u0004\b2\u00100R$\u0010\n\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b3\u0010-\u001a\u0004\b1\u0010.\"\u0004\b4\u00100R\"\u0010\f\u001a\u00020\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b5\u00106\u001a\u0004\b\u001f\u00107\"\u0004\b8\u00109R\"\u0010\r\u001a\u00020\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b%\u00106\u001a\u0004\b:\u00107\"\u0004\b;\u00109R(\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b<\u0010=\u001a\u0004\b<\u0010>\"\u0004\b?\u0010@R(\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u000e8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bA\u0010=\u001a\u0004\b3\u0010>\"\u0004\bB\u0010@R(\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u000e8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b*\u0010=\u001a\u0004\bA\u0010>\"\u0004\bC\u0010@R(\u0010I\u001a\u0004\u0018\u00010D2\b\u0010E\u001a\u0004\u0018\u00010D8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b5\u0010F\"\u0004\bG\u0010HR(\u0010N\u001a\u0004\u0018\u00010J2\b\u0010E\u001a\u0004\u0018\u00010J8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b$\u0010K\"\u0004\bL\u0010MR(\u0010T\u001a\u0004\u0018\u00010O2\b\u0010E\u001a\u0004\u0018\u00010O8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bP\u0010Q\"\u0004\bR\u0010S¨\u0006U"}, d2 = {"LO7/F;", "", "", "reservationNumber", "hotelCodeValue", "buildingCodeValue", "onlineCheckinStatusTypeValue", "Ljava/util/Date;", "checkInDate", "checkOutDate", "downloadableNoticeDateTime", "", "assign", "owner", "Lio/realm/W;", "LO7/D;", "hotelStays", "Ljp/tokyodisneyresort/portalapp/domain/data/OnlineCheckinGuide;", "guides", "Ljp/tokyodisneyresort/portalapp/domain/data/OnlineCheckinNotice;", "notices", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Date;Ljava/util/Date;Ljava/util/Date;ZZLio/realm/W;Lio/realm/W;Lio/realm/W;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "n", "setReservationNumber", "(Ljava/lang/String;)V", "b", "i", "setHotelCodeValue", "c", "setBuildingCodeValue", "d", "l", "setOnlineCheckinStatusTypeValue", "e", "Ljava/util/Date;", "()Ljava/util/Date;", "setCheckInDate", "(Ljava/util/Date;)V", "f", "setCheckOutDate", "g", "setDownloadableNoticeDateTime", "h", "Z", "()Z", "setAssign", "(Z)V", "m", "setOwner", "j", "Lio/realm/W;", "()Lio/realm/W;", "setHotelStays", "(Lio/realm/W;)V", "k", "setGuides", "setNotices", "LO7/v;", "value", "()LO7/v;", "setHotelCode", "(LO7/v;)V", "hotelCode", "LO7/f;", "()LO7/f;", "setBuildingCode", "(LO7/f;)V", "buildingCode", "LO7/G;", "o", "()LO7/G;", "setStatus", "(LO7/G;)V", "status", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class OnlineCheckinKeyStatus {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    @p050r6.c("reservationNumber")
    private String reservationNumber;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    @p050r6.c("hotelCode")
    private String hotelCodeValue;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    @p050r6.c("buildingCode")
    private String buildingCodeValue;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    @p050r6.c("status")
    private String onlineCheckinStatusTypeValue;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    @p050r6.c("checkInDate")
    private Date checkInDate;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
    @p050r6.c("checkOutDate")
    private Date checkOutDate;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
    @p050r6.c("downloadableNoticeDateTime")
    private Date downloadableNoticeDateTime;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata and from toString */
    @p050r6.c("assign")
    private boolean assign;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
    @p050r6.c("owner")
    private boolean owner;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata and from toString */
    @p050r6.c("hotelStays")
    private io.realm.W<OnlineCheckinHotelStay> hotelStays;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata and from toString */
    @p050r6.c("guides")
    private io.realm.W<OnlineCheckinGuide> guides;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata and from toString */
    @p050r6.c("notices")
    private io.realm.W<OnlineCheckinNotice> notices;

    public OnlineCheckinKeyStatus() {
        this(null, null, null, null, null, null, null, false, false, null, null, null, 4095, null);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final boolean getAssign() {
        return this.assign;
    }

    public final EnumC0707f b() {
        for (EnumC0707f enumC0707f : EnumC0707f.values()) {
            if (kotlin.jvm.internal.t.a(enumC0707f.getValue(), this.buildingCodeValue)) {
                return enumC0707f;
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
        return kotlin.jvm.internal.t.a(this.reservationNumber, onlineCheckinKeyStatus.reservationNumber) && kotlin.jvm.internal.t.a(this.hotelCodeValue, onlineCheckinKeyStatus.hotelCodeValue) && kotlin.jvm.internal.t.a(this.buildingCodeValue, onlineCheckinKeyStatus.buildingCodeValue) && kotlin.jvm.internal.t.a(this.onlineCheckinStatusTypeValue, onlineCheckinKeyStatus.onlineCheckinStatusTypeValue) && kotlin.jvm.internal.t.a(this.checkInDate, onlineCheckinKeyStatus.checkInDate) && kotlin.jvm.internal.t.a(this.checkOutDate, onlineCheckinKeyStatus.checkOutDate) && kotlin.jvm.internal.t.a(this.downloadableNoticeDateTime, onlineCheckinKeyStatus.downloadableNoticeDateTime) && this.assign == onlineCheckinKeyStatus.assign && this.owner == onlineCheckinKeyStatus.owner && kotlin.jvm.internal.t.a(this.hotelStays, onlineCheckinKeyStatus.hotelStays) && kotlin.jvm.internal.t.a(this.guides, onlineCheckinKeyStatus.guides) && kotlin.jvm.internal.t.a(this.notices, onlineCheckinKeyStatus.notices);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final Date getDownloadableNoticeDateTime() {
        return this.downloadableNoticeDateTime;
    }

    public final io.realm.W<OnlineCheckinGuide> g() {
        return this.guides;
    }

    public final EnumC0729v h() {
        for (EnumC0729v enumC0729v : EnumC0729v.values()) {
            if (kotlin.jvm.internal.t.a(enumC0729v.getValue(), this.hotelCodeValue)) {
                return enumC0729v;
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
        for (G g : G.values()) {
            if (kotlin.jvm.internal.t.a(g.getValue(), this.onlineCheckinStatusTypeValue)) {
                return g;
            }
        }
        return null;
    }

    public String toString() {
        return "OnlineCheckinKeyStatus(reservationNumber=" + this.reservationNumber + ", hotelCodeValue=" + this.hotelCodeValue + ", buildingCodeValue=" + this.buildingCodeValue + ", onlineCheckinStatusTypeValue=" + this.onlineCheckinStatusTypeValue + ", checkInDate=" + this.checkInDate + ", checkOutDate=" + this.checkOutDate + ", downloadableNoticeDateTime=" + this.downloadableNoticeDateTime + ", assign=" + this.assign + ", owner=" + this.owner + ", hotelStays=" + this.hotelStays + ", guides=" + this.guides + ", notices=" + this.notices + ")";
    }

    public OnlineCheckinKeyStatus(String str, String str2, String str3, String str4, Date date, Date date2, Date date3, boolean z, boolean z2, io.realm.W<OnlineCheckinHotelStay> w, io.realm.W<OnlineCheckinGuide> w2, io.realm.W<OnlineCheckinNotice> w3) {
        kotlin.jvm.internal.t.f(str, "reservationNumber");
        kotlin.jvm.internal.t.f(str4, "onlineCheckinStatusTypeValue");
        kotlin.jvm.internal.t.f(w, "hotelStays");
        kotlin.jvm.internal.t.f(w2, "guides");
        kotlin.jvm.internal.t.f(w3, "notices");
        this.reservationNumber = str;
        this.hotelCodeValue = str2;
        this.buildingCodeValue = str3;
        this.onlineCheckinStatusTypeValue = str4;
        this.checkInDate = date;
        this.checkOutDate = date2;
        this.downloadableNoticeDateTime = date3;
        this.assign = z;
        this.owner = z2;
        this.hotelStays = w;
        this.guides = w2;
        this.notices = w3;
    }

    public /* synthetic */ OnlineCheckinKeyStatus(String str, String str2, String str3, String str4, Date date, Date date2, Date date3, boolean z, boolean z2, io.realm.W w, io.realm.W w2, io.realm.W w3, int i, kotlin.jvm.internal.k kVar) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? "NONE" : str4, (i & 16) != 0 ? null : date, (i & 32) != 0 ? null : date2, (i & 64) != 0 ? null : date3, (i & 128) != 0 ? false : z, (i & 256) != 0 ? false : z2, (i & 512) != 0 ? new io.realm.W() : w, (i & 1024) != 0 ? new io.realm.W() : w2, (i & 2048) != 0 ? new io.realm.W() : w3);
    }
}
