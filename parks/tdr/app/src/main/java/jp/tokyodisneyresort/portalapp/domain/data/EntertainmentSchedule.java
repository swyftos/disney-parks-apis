package jp.tokyodisneyresort.portalapp.domain.data;

import io.realm.AbstractC1490c0;
import io.realm.L1;
import io.realm.W;
import io.realm.internal.o;
import kotlin.Metadata;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.t;
import p050r6.c;

/* JADX INFO: compiled from: EntertainmentSchedule.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b2\b\u0096\b\u0018\u00002\u00020\u00012\u00020\u0002B\u0083\u0001\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0005\u0012\u000e\b\u0002\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u000b\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0005¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0019\u001a\u00020\u0018HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u001a\u0010\u001c\u001a\u00020\u000e2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0002HÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dR$\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R$\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010\u0017\"\u0004\b'\u0010(R$\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b)\u0010%\u001a\u0004\b*\u0010\u0017\"\u0004\b+\u0010(R$\u0010\b\u001a\u0004\u0018\u00010\u00058\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b,\u0010%\u001a\u0004\b-\u0010\u0017\"\u0004\b.\u0010(R$\u0010\n\u001a\u0004\u0018\u00010\t8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b/\u00100\u001a\u0004\b1\u00102\"\u0004\b3\u00104R(\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b5\u00106\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R\"\u0010\u000f\u001a\u00020\u000e8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@R$\u0010\u0010\u001a\u0004\u0018\u00010\u00058\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bA\u0010%\u001a\u0004\bB\u0010\u0017\"\u0004\bC\u0010(R(\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u000b8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bD\u00106\u001a\u0004\bE\u00108\"\u0004\bF\u0010:R\"\u0010\u0013\u001a\u00020\u00058\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bG\u0010%\u001a\u0004\bH\u0010\u0017\"\u0004\bI\u0010(¨\u0006J"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/data/EntertainmentSchedule;", "Lio/realm/c0;", "", "", "id", "", "facilityCode", "parkTypeValue", "name", "Ljp/tokyodisneyresort/portalapp/domain/data/Area;", "area", "Lio/realm/W;", "Ljp/tokyodisneyresort/portalapp/domain/data/FacilityScheduleAnnotaion;", "annotations", "", "isShowRestaurant", "showRestaurantMessage", "Ljp/tokyodisneyresort/portalapp/domain/data/EntertainmentOperatingHour;", "operatingHours", "entryRequestStatusValue", "<init>", "(Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljp/tokyodisneyresort/portalapp/domain/data/Area;Lio/realm/W;ZLjava/lang/String;Lio/realm/W;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/Long;", "bn", "()Ljava/lang/Long;", "setId", "(Ljava/lang/Long;)V", "b", "Ljava/lang/String;", "a4", "setFacilityCode", "(Ljava/lang/String;)V", "c", "dn", "setParkTypeValue", "d", "getName", "setName", "e", "Ljp/tokyodisneyresort/portalapp/domain/data/Area;", "wm", "()Ljp/tokyodisneyresort/portalapp/domain/data/Area;", "setArea", "(Ljp/tokyodisneyresort/portalapp/domain/data/Area;)V", "f", "Lio/realm/W;", "Zm", "()Lio/realm/W;", "setAnnotations", "(Lio/realm/W;)V", "g", "Z", "fn", "()Z", "setShowRestaurant", "(Z)V", "h", "en", "setShowRestaurantMessage", "i", "cn", "setOperatingHours", "j", "an", "setEntryRequestStatusValue", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class EntertainmentSchedule extends AbstractC1490c0 implements L1 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @c("id")
    private Long id;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @c("facilityCode")
    private String facilityCode;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @c("parkType")
    private String parkTypeValue;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @c("name")
    private String name;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @c("area")
    private Area area;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @c("annotations")
    private W<FacilityScheduleAnnotaion> annotations;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @c("isShowRestaurant")
    private boolean isShowRestaurant;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @c("showRestaurantMessage")
    private String showRestaurantMessage;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @c("operatingHours")
    private W<EntertainmentOperatingHour> operatingHours;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    @c("entryRequestStatus")
    private String entryRequestStatusValue;

    /* JADX WARN: Multi-variable type inference failed */
    public EntertainmentSchedule() {
        this(null, null, null, null, null, null, false, null, null, null, 1023, null);
        if (this instanceof o) {
            ((o) this).Ki();
        }
    }

    public void C6(W w) {
        this.operatingHours = w;
    }

    /* JADX INFO: renamed from: G5, reason: from getter */
    public W getOperatingHours() {
        return this.operatingHours;
    }

    /* JADX INFO: renamed from: M, reason: from getter */
    public Area getArea() {
        return this.area;
    }

    public void P(Area area) {
        this.area = area;
    }

    /* JADX INFO: renamed from: Xk, reason: from getter */
    public String getEntryRequestStatusValue() {
        return this.entryRequestStatusValue;
    }

    public void Yi(String str) {
        this.entryRequestStatusValue = str;
    }

    /* JADX INFO: renamed from: Z3, reason: from getter */
    public W getAnnotations() {
        return this.annotations;
    }

    public W<FacilityScheduleAnnotaion> Zm() {
        return getAnnotations();
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public Long getId() {
        return this.id;
    }

    public String a4() {
        return getFacilityCode();
    }

    public String an() {
        return getEntryRequestStatusValue();
    }

    public void b(String str) {
        this.name = str;
    }

    public Long bn() {
        return getId();
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public String getName() {
        return this.name;
    }

    public W<EntertainmentOperatingHour> cn() {
        return getOperatingHours();
    }

    public String dn() {
        return getParkTypeValue();
    }

    public String en() {
        return getShowRestaurantMessage();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EntertainmentSchedule)) {
            return false;
        }
        EntertainmentSchedule entertainmentSchedule = (EntertainmentSchedule) other;
        return t.a(bn(), entertainmentSchedule.bn()) && t.a(a4(), entertainmentSchedule.a4()) && t.a(dn(), entertainmentSchedule.dn()) && t.a(getName(), entertainmentSchedule.getName()) && t.a(wm(), entertainmentSchedule.wm()) && t.a(Zm(), entertainmentSchedule.Zm()) && fn() == entertainmentSchedule.fn() && t.a(en(), entertainmentSchedule.en()) && t.a(cn(), entertainmentSchedule.cn()) && t.a(an(), entertainmentSchedule.an());
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public String getFacilityCode() {
        return this.facilityCode;
    }

    public boolean fn() {
        return getIsShowRestaurant();
    }

    public void g(String str) {
        this.facilityCode = str;
    }

    public String getName() {
        return getName();
    }

    public void h3(W w) {
        this.annotations = w;
    }

    public int hashCode() {
        return ((((((((((((((((((bn() == null ? 0 : bn().hashCode()) * 31) + (a4() == null ? 0 : a4().hashCode())) * 31) + (dn() == null ? 0 : dn().hashCode())) * 31) + (getName() == null ? 0 : getName().hashCode())) * 31) + (wm() == null ? 0 : wm().hashCode())) * 31) + Zm().hashCode()) * 31) + Boolean.hashCode(fn())) * 31) + (en() != null ? en().hashCode() : 0)) * 31) + cn().hashCode()) * 31) + an().hashCode();
    }

    /* JADX INFO: renamed from: jb, reason: from getter */
    public String getShowRestaurantMessage() {
        return this.showRestaurantMessage;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public String getParkTypeValue() {
        return this.parkTypeValue;
    }

    public void l(String str) {
        this.parkTypeValue = str;
    }

    public void ma(boolean z) {
        this.isShowRestaurant = z;
    }

    public void n5(Long l) {
        this.id = l;
    }

    /* JADX INFO: renamed from: p7, reason: from getter */
    public boolean getIsShowRestaurant() {
        return this.isShowRestaurant;
    }

    public void ql(String str) {
        this.showRestaurantMessage = str;
    }

    public String toString() {
        return "EntertainmentSchedule(id=" + bn() + ", facilityCode=" + a4() + ", parkTypeValue=" + dn() + ", name=" + getName() + ", area=" + wm() + ", annotations=" + Zm() + ", isShowRestaurant=" + fn() + ", showRestaurantMessage=" + en() + ", operatingHours=" + cn() + ", entryRequestStatusValue=" + an() + ")";
    }

    public Area wm() {
        return getArea();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ EntertainmentSchedule(Long l, String str, String str2, String str3, Area area, W w, boolean z, String str4, W w2, String str5, int i, k kVar) {
        this((i & 1) != 0 ? null : l, (i & 2) != 0 ? null : str, (i & 4) != 0 ? null : str2, (i & 8) != 0 ? null : str3, (i & 16) != 0 ? null : area, (i & 32) != 0 ? new W() : w, (i & 64) != 0 ? false : z, (i & 128) != 0 ? null : str4, (i & 256) != 0 ? new W() : w2, (i & 512) != 0 ? "PENDING" : str5);
        if (this instanceof o) {
            ((o) this).Ki();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public EntertainmentSchedule(Long l, String str, String str2, String str3, Area area, W<FacilityScheduleAnnotaion> w, boolean z, String str4, W<EntertainmentOperatingHour> w2, String str5) {
        t.f(w, "annotations");
        t.f(w2, "operatingHours");
        t.f(str5, "entryRequestStatusValue");
        if (this instanceof o) {
            ((o) this).Ki();
        }
        n5(l);
        g(str);
        l(str2);
        b(str3);
        P(area);
        h3(w);
        ma(z);
        ql(str4);
        C6(w2);
        Yi(str5);
    }
}
