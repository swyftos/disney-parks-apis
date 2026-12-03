package jp.tokyodisneyresort.portalapp.domain.data;

import O7.D0;
import O7.E0;
import O7.EnumC0718k0;
import O7.EnumC0720l0;
import O7.EnumC0723o;
import io.realm.AbstractC1490c0;
import io.realm.InterfaceC1617v1;
import io.realm.W;
import io.realm.internal.o;
import kotlin.Metadata;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.t;
import p050r6.c;

/* JADX INFO: compiled from: AttractionConditionV7.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\bB\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0096\b\u0018\u00002\u00020\u00012\u00020\u0002B¡\u0001\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0005\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0005\u0012\u000e\b\u0002\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u001a\u0010\u001e\u001a\u00020\f2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0002HÖ\u0003¢\u0006\u0004\b\u001e\u0010\u001fR\"\u0010\u0004\u001a\u00020\u00038\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\"\u0010\u0006\u001a\u00020\u00058\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b(\u0010\u001a\"\u0004\b)\u0010*R$\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b+\u0010'\u001a\u0004\b,\u0010\u001a\"\u0004\b-\u0010*R$\u0010\b\u001a\u0004\u0018\u00010\u00058\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b.\u0010'\u001a\u0004\b/\u0010\u001a\"\u0004\b0\u0010*R$\u0010\n\u001a\u0004\u0018\u00010\t8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b1\u00102\u001a\u0004\b3\u00104\"\u0004\b5\u00106R\"\u0010\u000b\u001a\u00020\u00058\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b7\u0010'\u001a\u0004\b8\u0010\u001a\"\u0004\b9\u0010*R$\u0010\r\u001a\u0004\u0018\u00010\f8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?R$\u0010\u000e\u001a\u0004\u0018\u00010\u00058\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b@\u0010'\u001a\u0004\bA\u0010\u001a\"\u0004\bB\u0010*R$\u0010\u000f\u001a\u0004\u0018\u00010\u00058\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bC\u0010'\u001a\u0004\bD\u0010\u001a\"\u0004\bE\u0010*R$\u0010\u0010\u001a\u0004\u0018\u00010\u00058\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bF\u0010'\u001a\u0004\bG\u0010\u001a\"\u0004\bH\u0010*R$\u0010\u0011\u001a\u0004\u0018\u00010\u00058\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bI\u0010'\u001a\u0004\bJ\u0010\u001a\"\u0004\bK\u0010*R(\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00128\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bL\u0010M\u001a\u0004\bN\u0010O\"\u0004\bP\u0010QR$\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bR\u0010S\u001a\u0004\bT\u0010U\"\u0004\bV\u0010WR(\u0010^\u001a\u0004\u0018\u00010X2\b\u0010Y\u001a\u0004\u0018\u00010X8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bZ\u0010[\"\u0004\b\\\u0010]R(\u0010d\u001a\u0004\u0018\u00010_2\b\u0010Y\u001a\u0004\u0018\u00010_8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b`\u0010a\"\u0004\bb\u0010cR(\u0010j\u001a\u0004\u0018\u00010e2\b\u0010Y\u001a\u0004\u0018\u00010e8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bf\u0010g\"\u0004\bh\u0010iR(\u0010p\u001a\u0004\u0018\u00010k2\b\u0010Y\u001a\u0004\u0018\u00010k8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bl\u0010m\"\u0004\bn\u0010oR(\u0010v\u001a\u0004\u0018\u00010q2\b\u0010Y\u001a\u0004\u0018\u00010q8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\br\u0010s\"\u0004\bt\u0010u¨\u0006w"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/data/AttractionConditionV7;", "Lio/realm/c0;", "", "", "id", "", "facilityCode", "facilityStatusValue", "facilityStatusMessage", "", "standbyTime", "standbyTimeDisplayTypeValue", "", "isSunset", "standbyPassStatusValue", "priorityPassStatusValue", "entryRequestConditionStatusValue", "premierAccessStatusValue", "Lio/realm/W;", "Ljp/tokyodisneyresort/portalapp/domain/data/AttractionConditionOperatingV5;", "operatings", "Ljp/tokyodisneyresort/portalapp/domain/data/CameramanConditionV2;", "cameraman", "<init>", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lio/realm/W;Ljp/tokyodisneyresort/portalapp/domain/data/CameramanConditionV2;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "J", "getId", "()J", "setId", "(J)V", "b", "Ljava/lang/String;", "a4", "setFacilityCode", "(Ljava/lang/String;)V", "c", "dn", "setFacilityStatusValue", "d", "cn", "setFacilityStatusMessage", "e", "Ljava/lang/Integer;", "ln", "()Ljava/lang/Integer;", "setStandbyTime", "(Ljava/lang/Integer;)V", "f", "nn", "setStandbyTimeDisplayTypeValue", "g", "Ljava/lang/Boolean;", "on", "()Ljava/lang/Boolean;", "setSunset", "(Ljava/lang/Boolean;)V", "h", "kn", "setStandbyPassStatusValue", "i", "in", "setPriorityPassStatusValue", "j", "an", "setEntryRequestConditionStatusValue", "k", "gn", "setPremierAccessStatusValue", "l", "Lio/realm/W;", "en", "()Lio/realm/W;", "setOperatings", "(Lio/realm/W;)V", "m", "Ljp/tokyodisneyresort/portalapp/domain/data/CameramanConditionV2;", "Zm", "()Ljp/tokyodisneyresort/portalapp/domain/data/CameramanConditionV2;", "setCameraman", "(Ljp/tokyodisneyresort/portalapp/domain/data/CameramanConditionV2;)V", "LO7/o;", "value", "bn", "()LO7/o;", "setFacilityStatus", "(LO7/o;)V", "facilityStatus", "LO7/E0;", "mn", "()LO7/E0;", "setStandbyTimeDisplayType", "(LO7/E0;)V", "standbyTimeDisplayType", "LO7/D0;", "jn", "()LO7/D0;", "setStandbyPassStatus", "(LO7/D0;)V", "standbyPassStatus", "LO7/l0;", "hn", "()LO7/l0;", "setPriorityPassStatus", "(LO7/l0;)V", "priorityPassStatus", "LO7/k0;", "fn", "()LO7/k0;", "setPremierAccessStatus", "(LO7/k0;)V", "premierAccessStatus", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class AttractionConditionV7 extends AbstractC1490c0 implements InterfaceC1617v1 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @c("id")
    private long id;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @c("facilityCode")
    private String facilityCode;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @c("facilityStatus")
    private String facilityStatusValue;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @c("facilityStatusMessage")
    private String facilityStatusMessage;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @c("standbyTime")
    private Integer standbyTime;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @c("standbyTimeDisplayType")
    private String standbyTimeDisplayTypeValue;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @c("isSunset")
    private Boolean isSunset;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @c("standbyPassStatus")
    private String standbyPassStatusValue;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @c("priorityPassStatus")
    private String priorityPassStatusValue;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    @c("entryRequestStatus")
    private String entryRequestConditionStatusValue;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    @c("premierAccessStatus")
    private String premierAccessStatusValue;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    @c("operatings")
    private W<AttractionConditionOperatingV5> operatings;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    @c("cameraman")
    private CameramanConditionV2 cameraman;

    /* JADX WARN: Multi-variable type inference failed */
    public AttractionConditionV7() {
        this(0L, null, null, null, null, null, null, null, null, null, null, null, null, 8191, null);
        if (this instanceof o) {
            ((o) this).Ki();
        }
    }

    /* JADX INFO: renamed from: E3, reason: from getter */
    public String getStandbyPassStatusValue() {
        return this.standbyPassStatusValue;
    }

    /* JADX INFO: renamed from: F2, reason: from getter */
    public CameramanConditionV2 getCameraman() {
        return this.cameraman;
    }

    public void Fm(String str) {
        this.priorityPassStatusValue = str;
    }

    public void G2(Integer num) {
        this.standbyTime = num;
    }

    public void H2(CameramanConditionV2 cameramanConditionV2) {
        this.cameraman = cameramanConditionV2;
    }

    /* JADX INFO: renamed from: Ii, reason: from getter */
    public String getPriorityPassStatusValue() {
        return this.priorityPassStatusValue;
    }

    /* JADX INFO: renamed from: L2, reason: from getter */
    public Integer getStandbyTime() {
        return this.standbyTime;
    }

    public void N1(String str) {
        this.standbyTimeDisplayTypeValue = str;
    }

    public void Q3(String str) {
        this.standbyPassStatusValue = str;
    }

    public void T5(String str) {
        this.premierAccessStatusValue = str;
    }

    public void V5(String str) {
        this.entryRequestConditionStatusValue = str;
    }

    /* JADX INFO: renamed from: Z0, reason: from getter */
    public String getFacilityStatusMessage() {
        return this.facilityStatusMessage;
    }

    /* JADX INFO: renamed from: Z1, reason: from getter */
    public String getStandbyTimeDisplayTypeValue() {
        return this.standbyTimeDisplayTypeValue;
    }

    public CameramanConditionV2 Zm() {
        return getCameraman();
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public long getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: a1, reason: from getter */
    public String getFacilityStatusValue() {
        return this.facilityStatusValue;
    }

    public String a4() {
        return getFacilityCode();
    }

    public String an() {
        return getEntryRequestConditionStatusValue();
    }

    public EnumC0723o bn() {
        for (EnumC0723o enumC0723o : EnumC0723o.values()) {
            if (t.a(enumC0723o.getValue(), dn())) {
                return enumC0723o;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: c0, reason: from getter */
    public Boolean getIsSunset() {
        return this.isSunset;
    }

    public String cn() {
        return getFacilityStatusMessage();
    }

    public void d(long j) {
        this.id = j;
    }

    public String dn() {
        return getFacilityStatusValue();
    }

    public W<AttractionConditionOperatingV5> en() {
        return getOperatings();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AttractionConditionV7)) {
            return false;
        }
        AttractionConditionV7 attractionConditionV7 = (AttractionConditionV7) other;
        return getId() == attractionConditionV7.getId() && t.a(a4(), attractionConditionV7.a4()) && t.a(dn(), attractionConditionV7.dn()) && t.a(cn(), attractionConditionV7.cn()) && t.a(ln(), attractionConditionV7.ln()) && t.a(nn(), attractionConditionV7.nn()) && t.a(on(), attractionConditionV7.on()) && t.a(kn(), attractionConditionV7.kn()) && t.a(in(), attractionConditionV7.in()) && t.a(an(), attractionConditionV7.an()) && t.a(gn(), attractionConditionV7.gn()) && t.a(en(), attractionConditionV7.en()) && t.a(Zm(), attractionConditionV7.Zm());
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public String getFacilityCode() {
        return this.facilityCode;
    }

    public void f6(Boolean bool) {
        this.isSunset = bool;
    }

    public EnumC0718k0 fn() {
        for (EnumC0718k0 enumC0718k0 : EnumC0718k0.values()) {
            if (t.a(enumC0718k0.getValue(), gn())) {
                return enumC0718k0;
            }
        }
        return null;
    }

    public void g(String str) {
        this.facilityCode = str;
    }

    public long getId() {
        return getId();
    }

    public String gn() {
        return getPremierAccessStatusValue();
    }

    public int hashCode() {
        return (((((((((((((((((((((((Long.hashCode(getId()) * 31) + a4().hashCode()) * 31) + (dn() == null ? 0 : dn().hashCode())) * 31) + (cn() == null ? 0 : cn().hashCode())) * 31) + (ln() == null ? 0 : ln().hashCode())) * 31) + nn().hashCode()) * 31) + (on() == null ? 0 : on().hashCode())) * 31) + (kn() == null ? 0 : kn().hashCode())) * 31) + (in() == null ? 0 : in().hashCode())) * 31) + (an() == null ? 0 : an().hashCode())) * 31) + (gn() == null ? 0 : gn().hashCode())) * 31) + en().hashCode()) * 31) + (Zm() != null ? Zm().hashCode() : 0);
    }

    public EnumC0720l0 hn() {
        for (EnumC0720l0 enumC0720l0 : EnumC0720l0.values()) {
            if (t.a(enumC0720l0.getValue(), in())) {
                return enumC0720l0;
            }
        }
        return null;
    }

    public String in() {
        return getPriorityPassStatusValue();
    }

    public void j1(String str) {
        this.facilityStatusValue = str;
    }

    public D0 jn() {
        for (D0 d0 : D0.values()) {
            if (t.a(d0.getValue(), kn())) {
                return d0;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: k1, reason: from getter */
    public W getOperatings() {
        return this.operatings;
    }

    public String kn() {
        return getStandbyPassStatusValue();
    }

    public Integer ln() {
        return getStandbyTime();
    }

    public void m1(W w) {
        this.operatings = w;
    }

    public E0 mn() {
        for (E0 e0 : E0.values()) {
            if (t.a(e0.getValue(), nn())) {
                return e0;
            }
        }
        return null;
    }

    public void n1(String str) {
        this.facilityStatusMessage = str;
    }

    public String nn() {
        return getStandbyTimeDisplayTypeValue();
    }

    public Boolean on() {
        return getIsSunset();
    }

    /* JADX INFO: renamed from: p4, reason: from getter */
    public String getPremierAccessStatusValue() {
        return this.premierAccessStatusValue;
    }

    public String toString() {
        return "AttractionConditionV7(id=" + getId() + ", facilityCode=" + a4() + ", facilityStatusValue=" + dn() + ", facilityStatusMessage=" + cn() + ", standbyTime=" + ln() + ", standbyTimeDisplayTypeValue=" + nn() + ", isSunset=" + on() + ", standbyPassStatusValue=" + kn() + ", priorityPassStatusValue=" + in() + ", entryRequestConditionStatusValue=" + an() + ", premierAccessStatusValue=" + gn() + ", operatings=" + en() + ", cameraman=" + Zm() + ")";
    }

    /* JADX INFO: renamed from: x5, reason: from getter */
    public String getEntryRequestConditionStatusValue() {
        return this.entryRequestConditionStatusValue;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ AttractionConditionV7(long j, String str, String str2, String str3, Integer num, String str4, Boolean bool, String str5, String str6, String str7, String str8, W w, CameramanConditionV2 cameramanConditionV2, int i, k kVar) {
        this((i & 1) != 0 ? 0L : j, (i & 2) != 0 ? "" : str, (i & 4) != 0 ? null : str2, (i & 8) != 0 ? null : str3, (i & 16) != 0 ? null : num, (i & 32) != 0 ? "NORMAL" : str4, (i & 64) != 0 ? null : bool, (i & 128) != 0 ? null : str5, (i & 256) != 0 ? null : str6, (i & 512) != 0 ? null : str7, (i & 1024) != 0 ? null : str8, (i & 2048) != 0 ? new W() : w, (i & 4096) != 0 ? null : cameramanConditionV2);
        if (this instanceof o) {
            ((o) this).Ki();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AttractionConditionV7(long j, String str, String str2, String str3, Integer num, String str4, Boolean bool, String str5, String str6, String str7, String str8, W<AttractionConditionOperatingV5> w, CameramanConditionV2 cameramanConditionV2) {
        t.f(str, "facilityCode");
        t.f(str4, "standbyTimeDisplayTypeValue");
        t.f(w, "operatings");
        if (this instanceof o) {
            ((o) this).Ki();
        }
        d(j);
        g(str);
        j1(str2);
        n1(str3);
        G2(num);
        N1(str4);
        f6(bool);
        Q3(str5);
        Fm(str6);
        V5(str7);
        T5(str8);
        m1(w);
        H2(cameramanConditionV2);
    }
}
