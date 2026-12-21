package jp.tokyodisneyresort.portalapp.domain.data;

import io.realm.AbstractC3465c0;
import io.realm.M1;
import io.realm.W;
import io.realm.internal.o;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p177n6.c;

/* JADX INFO: compiled from: EntertainmentSchedule.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b2\b\u0096\b\u0018\u00002\u00020\u00012\u00020\u0002B\u0083\u0001\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0005\u0012\u000e\b\u0002\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u000b\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0005¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0019\u001a\u00020\u0018HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u001a\u0010\u001c\u001a\u00020\u000e2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0002HÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dR$\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R$\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010\u0017\"\u0004\b'\u0010(R$\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b)\u0010%\u001a\u0004\b*\u0010\u0017\"\u0004\b+\u0010(R$\u0010\b\u001a\u0004\u0018\u00010\u00058\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b,\u0010%\u001a\u0004\b-\u0010\u0017\"\u0004\b.\u0010(R$\u0010\n\u001a\u0004\u0018\u00010\t8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b/\u00100\u001a\u0004\b1\u00102\"\u0004\b3\u00104R(\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b5\u00106\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R\"\u0010\u000f\u001a\u00020\u000e8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@R$\u0010\u0010\u001a\u0004\u0018\u00010\u00058\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bA\u0010%\u001a\u0004\bB\u0010\u0017\"\u0004\bC\u0010(R(\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u000b8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bD\u00106\u001a\u0004\bE\u00108\"\u0004\bF\u0010:R\"\u0010\u0013\u001a\u00020\u00058\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bG\u0010%\u001a\u0004\bH\u0010\u0017\"\u0004\bI\u0010(¨\u0006J"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/data/EntertainmentSchedule;", "Lio/realm/c0;", "", "", "id", "", "facilityCode", "parkTypeValue", "name", "Ljp/tokyodisneyresort/portalapp/domain/data/Area;", "area", "Lio/realm/W;", "Ljp/tokyodisneyresort/portalapp/domain/data/FacilityScheduleAnnotaion;", "annotations", "", "isShowRestaurant", "showRestaurantMessage", "Ljp/tokyodisneyresort/portalapp/domain/data/EntertainmentOperatingHour;", "operatingHours", "entryRequestStatusValue", "<init>", "(Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljp/tokyodisneyresort/portalapp/domain/data/Area;Lio/realm/W;ZLjava/lang/String;Lio/realm/W;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/Long;", "Hn", "()Ljava/lang/Long;", "setId", "(Ljava/lang/Long;)V", "b", "Ljava/lang/String;", "a4", "setFacilityCode", "(Ljava/lang/String;)V", "c", "Jn", "setParkTypeValue", "d", "getName", "setName", "e", "Ljp/tokyodisneyresort/portalapp/domain/data/Area;", "an", "()Ljp/tokyodisneyresort/portalapp/domain/data/Area;", "setArea", "(Ljp/tokyodisneyresort/portalapp/domain/data/Area;)V", "f", "Lio/realm/W;", "Fn", "()Lio/realm/W;", "setAnnotations", "(Lio/realm/W;)V", "g", "Z", "Ln", "()Z", "setShowRestaurant", "(Z)V", "h", "Kn", "setShowRestaurantMessage", "i", "In", "setOperatingHours", "j", "Gn", "setEntryRequestStatusValue", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class EntertainmentSchedule extends AbstractC3465c0 implements M1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @c("id")
    private Long id;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @c("facilityCode")
    private String facilityCode;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @c("parkType")
    private String parkTypeValue;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @c("name")
    private String name;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @c("area")
    private Area area;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    @c("annotations")
    private W<FacilityScheduleAnnotaion> annotations;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    @c("isShowRestaurant")
    private boolean isShowRestaurant;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    @c("showRestaurantMessage")
    private String showRestaurantMessage;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    @c("operatingHours")
    private W<EntertainmentOperatingHour> operatingHours;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    @c("entryRequestStatus")
    private String entryRequestStatusValue;

    /* JADX WARN: Multi-variable type inference failed */
    public EntertainmentSchedule() {
        this(null, null, null, null, null, null, false, null, null, null, 1023, null);
        if (this instanceof o) {
            ((o) this).jj();
        }
    }

    public void C6(W w10) {
        this.operatingHours = w10;
    }

    public W<FacilityScheduleAnnotaion> Fn() {
        return getAnnotations();
    }

    /* JADX INFO: renamed from: G5, reason: from getter */
    public W getOperatingHours() {
        return this.operatingHours;
    }

    public String Gn() {
        return getEntryRequestStatusValue();
    }

    public Long Hn() {
        return getId();
    }

    public W<EntertainmentOperatingHour> In() {
        return getOperatingHours();
    }

    public String Jn() {
        return getParkTypeValue();
    }

    public String Kn() {
        return getShowRestaurantMessage();
    }

    public boolean Ln() {
        return getIsShowRestaurant();
    }

    /* JADX INFO: renamed from: M, reason: from getter */
    public Area getArea() {
        return this.area;
    }

    public void P(Area area) {
        this.area = area;
    }

    public void Sl(String str) {
        this.showRestaurantMessage = str;
    }

    /* JADX INFO: renamed from: Z3, reason: from getter */
    public W getAnnotations() {
        return this.annotations;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public Long getId() {
        return this.id;
    }

    public String a4() {
        return getFacilityCode();
    }

    public Area an() {
        return getArea();
    }

    public void b(String str) {
        this.name = str;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public String getName() {
        return this.name;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EntertainmentSchedule)) {
            return false;
        }
        EntertainmentSchedule entertainmentSchedule = (EntertainmentSchedule) other;
        return C4448t.a(Hn(), entertainmentSchedule.Hn()) && C4448t.a(a4(), entertainmentSchedule.a4()) && C4448t.a(Jn(), entertainmentSchedule.Jn()) && C4448t.a(getName(), entertainmentSchedule.getName()) && C4448t.a(an(), entertainmentSchedule.an()) && C4448t.a(Fn(), entertainmentSchedule.Fn()) && Ln() == entertainmentSchedule.Ln() && C4448t.a(Kn(), entertainmentSchedule.Kn()) && C4448t.a(In(), entertainmentSchedule.In()) && C4448t.a(Gn(), entertainmentSchedule.Gn());
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public String getFacilityCode() {
        return this.facilityCode;
    }

    public void g(String str) {
        this.facilityCode = str;
    }

    public String getName() {
        return getName();
    }

    public void h3(W w10) {
        this.annotations = w10;
    }

    public int hashCode() {
        return ((((((((((((((((((Hn() == null ? 0 : Hn().hashCode()) * 31) + (a4() == null ? 0 : a4().hashCode())) * 31) + (Jn() == null ? 0 : Jn().hashCode())) * 31) + (getName() == null ? 0 : getName().hashCode())) * 31) + (an() == null ? 0 : an().hashCode())) * 31) + Fn().hashCode()) * 31) + Boolean.hashCode(Ln())) * 31) + (Kn() != null ? Kn().hashCode() : 0)) * 31) + In().hashCode()) * 31) + Gn().hashCode();
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public String getParkTypeValue() {
        return this.parkTypeValue;
    }

    public void l(String str) {
        this.parkTypeValue = str;
    }

    public void n5(Long l10) {
        this.id = l10;
    }

    /* JADX INFO: renamed from: q7, reason: from getter */
    public boolean getIsShowRestaurant() {
        return this.isShowRestaurant;
    }

    public void ta(boolean z10) {
        this.isShowRestaurant = z10;
    }

    /* JADX INFO: renamed from: tb, reason: from getter */
    public String getShowRestaurantMessage() {
        return this.showRestaurantMessage;
    }

    public String toString() {
        return "EntertainmentSchedule(id=" + Hn() + ", facilityCode=" + a4() + ", parkTypeValue=" + Jn() + ", name=" + getName() + ", area=" + an() + ", annotations=" + Fn() + ", isShowRestaurant=" + Ln() + ", showRestaurantMessage=" + Kn() + ", operatingHours=" + In() + ", entryRequestStatusValue=" + Gn() + ")";
    }

    public void yj(String str) {
        this.entryRequestStatusValue = str;
    }

    /* JADX INFO: renamed from: zl, reason: from getter */
    public String getEntryRequestStatusValue() {
        return this.entryRequestStatusValue;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ EntertainmentSchedule(Long l10, String str, String str2, String str3, Area area, W w10, boolean z10, String str4, W w11, String str5, int i10, C4440k c4440k) {
        this((i10 & 1) != 0 ? null : l10, (i10 & 2) != 0 ? null : str, (i10 & 4) != 0 ? null : str2, (i10 & 8) != 0 ? null : str3, (i10 & 16) != 0 ? null : area, (i10 & 32) != 0 ? new W() : w10, (i10 & 64) != 0 ? false : z10, (i10 & 128) != 0 ? null : str4, (i10 & 256) != 0 ? new W() : w11, (i10 & 512) != 0 ? "PENDING" : str5);
        if (this instanceof o) {
            ((o) this).jj();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public EntertainmentSchedule(Long l10, String str, String str2, String str3, Area area, W<FacilityScheduleAnnotaion> annotations, boolean z10, String str4, W<EntertainmentOperatingHour> operatingHours, String entryRequestStatusValue) {
        C4448t.f(annotations, "annotations");
        C4448t.f(operatingHours, "operatingHours");
        C4448t.f(entryRequestStatusValue, "entryRequestStatusValue");
        if (this instanceof o) {
            ((o) this).jj();
        }
        n5(l10);
        g(str);
        l(str2);
        b(str3);
        P(area);
        h3(annotations);
        ta(z10);
        Sl(str4);
        C6(operatingHours);
        yj(entryRequestStatusValue);
    }
}
