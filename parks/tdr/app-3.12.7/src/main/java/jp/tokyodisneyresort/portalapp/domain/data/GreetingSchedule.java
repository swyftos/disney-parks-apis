package jp.tokyodisneyresort.portalapp.domain.data;

import io.realm.AbstractC3465c0;
import io.realm.InterfaceC3604w2;
import io.realm.W;
import io.realm.internal.o;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p177n6.c;

/* JADX INFO: compiled from: GreetingSchedule.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b#\b\u0096\b\u0018\u00002\u00020\u00012\u00020\u0002Bc\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b\u0012\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\u000b¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0002HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR$\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R$\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010\u0013\"\u0004\b$\u0010%R$\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b&\u0010\"\u001a\u0004\b'\u0010\u0013\"\u0004\b(\u0010%R$\u0010\b\u001a\u0004\u0018\u00010\u00058\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b)\u0010\"\u001a\u0004\b*\u0010\u0013\"\u0004\b+\u0010%R$\u0010\n\u001a\u0004\u0018\u00010\t8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R(\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b2\u00103\u001a\u0004\b4\u00105\"\u0004\b6\u00107R(\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\u000b8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b8\u00103\u001a\u0004\b9\u00105\"\u0004\b:\u00107¨\u0006;"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/data/GreetingSchedule;", "Lio/realm/c0;", "", "", "id", "", "facilityCode", "parkTypeValue", "name", "Ljp/tokyodisneyresort/portalapp/domain/data/Area;", "area", "Lio/realm/W;", "Ljp/tokyodisneyresort/portalapp/domain/data/FacilityScheduleAnnotaion;", "annotations", "Ljp/tokyodisneyresort/portalapp/domain/data/GreetingOperatingHour;", "operatingHours", "<init>", "(Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljp/tokyodisneyresort/portalapp/domain/data/Area;Lio/realm/W;Lio/realm/W;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/Long;", "Gn", "()Ljava/lang/Long;", "setId", "(Ljava/lang/Long;)V", "b", "Ljava/lang/String;", "a4", "setFacilityCode", "(Ljava/lang/String;)V", "c", "In", "setParkTypeValue", "d", "getName", "setName", "e", "Ljp/tokyodisneyresort/portalapp/domain/data/Area;", "an", "()Ljp/tokyodisneyresort/portalapp/domain/data/Area;", "setArea", "(Ljp/tokyodisneyresort/portalapp/domain/data/Area;)V", "f", "Lio/realm/W;", "Fn", "()Lio/realm/W;", "setAnnotations", "(Lio/realm/W;)V", "g", "Hn", "setOperatingHours", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class GreetingSchedule extends AbstractC3465c0 implements InterfaceC3604w2 {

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
    @c("operatingHours")
    private W<GreetingOperatingHour> operatingHours;

    /* JADX WARN: Multi-variable type inference failed */
    public GreetingSchedule() {
        this(null, null, null, null, null, null, null, 127, null);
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

    public Long Gn() {
        return getId();
    }

    public W<GreetingOperatingHour> Hn() {
        return getOperatingHours();
    }

    public String In() {
        return getParkTypeValue();
    }

    /* JADX INFO: renamed from: M, reason: from getter */
    public Area getArea() {
        return this.area;
    }

    public void P(Area area) {
        this.area = area;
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
        if (!(other instanceof GreetingSchedule)) {
            return false;
        }
        GreetingSchedule greetingSchedule = (GreetingSchedule) other;
        return C4448t.a(Gn(), greetingSchedule.Gn()) && C4448t.a(a4(), greetingSchedule.a4()) && C4448t.a(In(), greetingSchedule.In()) && C4448t.a(getName(), greetingSchedule.getName()) && C4448t.a(an(), greetingSchedule.an()) && C4448t.a(Fn(), greetingSchedule.Fn()) && C4448t.a(Hn(), greetingSchedule.Hn());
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
        return ((((((((((((Gn() == null ? 0 : Gn().hashCode()) * 31) + (a4() == null ? 0 : a4().hashCode())) * 31) + (In() == null ? 0 : In().hashCode())) * 31) + (getName() == null ? 0 : getName().hashCode())) * 31) + (an() != null ? an().hashCode() : 0)) * 31) + Fn().hashCode()) * 31) + Hn().hashCode();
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

    public String toString() {
        return "GreetingSchedule(id=" + Gn() + ", facilityCode=" + a4() + ", parkTypeValue=" + In() + ", name=" + getName() + ", area=" + an() + ", annotations=" + Fn() + ", operatingHours=" + Hn() + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ GreetingSchedule(Long l10, String str, String str2, String str3, Area area, W w10, W w11, int i10, C4440k c4440k) {
        this((i10 & 1) != 0 ? null : l10, (i10 & 2) != 0 ? null : str, (i10 & 4) != 0 ? null : str2, (i10 & 8) != 0 ? null : str3, (i10 & 16) != 0 ? null : area, (i10 & 32) != 0 ? new W() : w10, (i10 & 64) != 0 ? new W() : w11);
        if (this instanceof o) {
            ((o) this).jj();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public GreetingSchedule(Long l10, String str, String str2, String str3, Area area, W<FacilityScheduleAnnotaion> annotations, W<GreetingOperatingHour> operatingHours) {
        C4448t.f(annotations, "annotations");
        C4448t.f(operatingHours, "operatingHours");
        if (this instanceof o) {
            ((o) this).jj();
        }
        n5(l10);
        g(str);
        l(str2);
        b(str3);
        P(area);
        h3(annotations);
        C6(operatingHours);
    }
}
