package jp.tokyodisneyresort.portalapp.domain.data;

import L7.D0;
import L7.E0;
import L7.EnumC1450k0;
import L7.EnumC1452l0;
import L7.EnumC1455o;
import io.realm.AbstractC3465c0;
import io.realm.InterfaceC3603w1;
import io.realm.W;
import io.realm.internal.o;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p177n6.c;

/* JADX INFO: compiled from: AttractionConditionV7.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\bB\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0096\b\u0018\u00002\u00020\u00012\u00020\u0002B¡\u0001\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0005\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0005\u0012\u000e\b\u0002\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u001a\u0010\u001e\u001a\u00020\f2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0002HÖ\u0003¢\u0006\u0004\b\u001e\u0010\u001fR\"\u0010\u0004\u001a\u00020\u00038\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\"\u0010\u0006\u001a\u00020\u00058\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b(\u0010\u001a\"\u0004\b)\u0010*R$\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b+\u0010'\u001a\u0004\b,\u0010\u001a\"\u0004\b-\u0010*R$\u0010\b\u001a\u0004\u0018\u00010\u00058\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b.\u0010'\u001a\u0004\b/\u0010\u001a\"\u0004\b0\u0010*R$\u0010\n\u001a\u0004\u0018\u00010\t8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b1\u00102\u001a\u0004\b3\u00104\"\u0004\b5\u00106R\"\u0010\u000b\u001a\u00020\u00058\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b7\u0010'\u001a\u0004\b8\u0010\u001a\"\u0004\b9\u0010*R$\u0010\r\u001a\u0004\u0018\u00010\f8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?R$\u0010\u000e\u001a\u0004\u0018\u00010\u00058\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b@\u0010'\u001a\u0004\bA\u0010\u001a\"\u0004\bB\u0010*R$\u0010\u000f\u001a\u0004\u0018\u00010\u00058\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bC\u0010'\u001a\u0004\bD\u0010\u001a\"\u0004\bE\u0010*R$\u0010\u0010\u001a\u0004\u0018\u00010\u00058\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bF\u0010'\u001a\u0004\bG\u0010\u001a\"\u0004\bH\u0010*R$\u0010\u0011\u001a\u0004\u0018\u00010\u00058\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bI\u0010'\u001a\u0004\bJ\u0010\u001a\"\u0004\bK\u0010*R(\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00128\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bL\u0010M\u001a\u0004\bN\u0010O\"\u0004\bP\u0010QR$\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bR\u0010S\u001a\u0004\bT\u0010U\"\u0004\bV\u0010WR(\u0010^\u001a\u0004\u0018\u00010X2\b\u0010Y\u001a\u0004\u0018\u00010X8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bZ\u0010[\"\u0004\b\\\u0010]R(\u0010d\u001a\u0004\u0018\u00010_2\b\u0010Y\u001a\u0004\u0018\u00010_8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b`\u0010a\"\u0004\bb\u0010cR(\u0010j\u001a\u0004\u0018\u00010e2\b\u0010Y\u001a\u0004\u0018\u00010e8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bf\u0010g\"\u0004\bh\u0010iR(\u0010p\u001a\u0004\u0018\u00010k2\b\u0010Y\u001a\u0004\u0018\u00010k8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bl\u0010m\"\u0004\bn\u0010oR(\u0010v\u001a\u0004\u0018\u00010q2\b\u0010Y\u001a\u0004\u0018\u00010q8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\br\u0010s\"\u0004\bt\u0010u¨\u0006w"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/data/AttractionConditionV7;", "Lio/realm/c0;", "", "", "id", "", "facilityCode", "facilityStatusValue", "facilityStatusMessage", "", "standbyTime", "standbyTimeDisplayTypeValue", "", "isSunset", "standbyPassStatusValue", "priorityPassStatusValue", "entryRequestConditionStatusValue", "premierAccessStatusValue", "Lio/realm/W;", "Ljp/tokyodisneyresort/portalapp/domain/data/AttractionConditionOperatingV5;", "operatings", "Ljp/tokyodisneyresort/portalapp/domain/data/CameramanConditionV2;", "cameraman", "<init>", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lio/realm/W;Ljp/tokyodisneyresort/portalapp/domain/data/CameramanConditionV2;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "J", "getId", "()J", "setId", "(J)V", "b", "Ljava/lang/String;", "a4", "setFacilityCode", "(Ljava/lang/String;)V", "c", "Jn", "setFacilityStatusValue", "d", "In", "setFacilityStatusMessage", "e", "Ljava/lang/Integer;", "Rn", "()Ljava/lang/Integer;", "setStandbyTime", "(Ljava/lang/Integer;)V", "f", "Tn", "setStandbyTimeDisplayTypeValue", "g", "Ljava/lang/Boolean;", "Un", "()Ljava/lang/Boolean;", "setSunset", "(Ljava/lang/Boolean;)V", "h", "Qn", "setStandbyPassStatusValue", "i", "On", "setPriorityPassStatusValue", "j", "Gn", "setEntryRequestConditionStatusValue", "k", "Mn", "setPremierAccessStatusValue", "l", "Lio/realm/W;", "Kn", "()Lio/realm/W;", "setOperatings", "(Lio/realm/W;)V", "m", "Ljp/tokyodisneyresort/portalapp/domain/data/CameramanConditionV2;", "Fn", "()Ljp/tokyodisneyresort/portalapp/domain/data/CameramanConditionV2;", "setCameraman", "(Ljp/tokyodisneyresort/portalapp/domain/data/CameramanConditionV2;)V", "LL7/o;", "value", "Hn", "()LL7/o;", "setFacilityStatus", "(LL7/o;)V", "facilityStatus", "LL7/E0;", "Sn", "()LL7/E0;", "setStandbyTimeDisplayType", "(LL7/E0;)V", "standbyTimeDisplayType", "LL7/D0;", "Pn", "()LL7/D0;", "setStandbyPassStatus", "(LL7/D0;)V", "standbyPassStatus", "LL7/l0;", "Nn", "()LL7/l0;", "setPriorityPassStatus", "(LL7/l0;)V", "priorityPassStatus", "LL7/k0;", "Ln", "()LL7/k0;", "setPremierAccessStatus", "(LL7/k0;)V", "premierAccessStatus", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class AttractionConditionV7 extends AbstractC3465c0 implements InterfaceC3603w1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @c("id")
    private long id;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @c("facilityCode")
    private String facilityCode;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @c("facilityStatus")
    private String facilityStatusValue;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @c("facilityStatusMessage")
    private String facilityStatusMessage;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @c("standbyTime")
    private Integer standbyTime;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    @c("standbyTimeDisplayType")
    private String standbyTimeDisplayTypeValue;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    @c("isSunset")
    private Boolean isSunset;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    @c("standbyPassStatus")
    private String standbyPassStatusValue;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    @c("priorityPassStatus")
    private String priorityPassStatusValue;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    @c("entryRequestStatus")
    private String entryRequestConditionStatusValue;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    @c("premierAccessStatus")
    private String premierAccessStatusValue;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    @c("operatings")
    private W<AttractionConditionOperatingV5> operatings;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    @c("cameraman")
    private CameramanConditionV2 cameraman;

    /* JADX WARN: Multi-variable type inference failed */
    public AttractionConditionV7() {
        this(0L, null, null, null, null, null, null, null, null, null, null, null, null, 8191, null);
        if (this instanceof o) {
            ((o) this).jj();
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

    public CameramanConditionV2 Fn() {
        return getCameraman();
    }

    public void G2(Integer num) {
        this.standbyTime = num;
    }

    public String Gn() {
        return getEntryRequestConditionStatusValue();
    }

    public void H2(CameramanConditionV2 cameramanConditionV2) {
        this.cameraman = cameramanConditionV2;
    }

    public EnumC1455o Hn() {
        for (EnumC1455o enumC1455o : EnumC1455o.values()) {
            if (C4448t.a(enumC1455o.getValue(), Jn())) {
                return enumC1455o;
            }
        }
        return null;
    }

    public String In() {
        return getFacilityStatusMessage();
    }

    public String Jn() {
        return getFacilityStatusValue();
    }

    public W<AttractionConditionOperatingV5> Kn() {
        return getOperatings();
    }

    /* JADX INFO: renamed from: L2, reason: from getter */
    public Integer getStandbyTime() {
        return this.standbyTime;
    }

    public EnumC1450k0 Ln() {
        for (EnumC1450k0 enumC1450k0 : EnumC1450k0.values()) {
            if (C4448t.a(enumC1450k0.getValue(), Mn())) {
                return enumC1450k0;
            }
        }
        return null;
    }

    public String Mn() {
        return getPremierAccessStatusValue();
    }

    public EnumC1452l0 Nn() {
        for (EnumC1452l0 enumC1452l0 : EnumC1452l0.values()) {
            if (C4448t.a(enumC1452l0.getValue(), On())) {
                return enumC1452l0;
            }
        }
        return null;
    }

    public String On() {
        return getPriorityPassStatusValue();
    }

    public void P1(String str) {
        this.standbyTimeDisplayTypeValue = str;
    }

    public D0 Pn() {
        for (D0 d10 : D0.values()) {
            if (C4448t.a(d10.getValue(), Qn())) {
                return d10;
            }
        }
        return null;
    }

    public void Q3(String str) {
        this.standbyPassStatusValue = str;
    }

    public String Qn() {
        return getStandbyPassStatusValue();
    }

    public Integer Rn() {
        return getStandbyTime();
    }

    public E0 Sn() {
        for (E0 e10 : E0.values()) {
            if (C4448t.a(e10.getValue(), Tn())) {
                return e10;
            }
        }
        return null;
    }

    public void T5(String str) {
        this.premierAccessStatusValue = str;
    }

    public String Tn() {
        return getStandbyTimeDisplayTypeValue();
    }

    public Boolean Un() {
        return getIsSunset();
    }

    public void V5(String str) {
        this.entryRequestConditionStatusValue = str;
    }

    /* JADX INFO: renamed from: Z0, reason: from getter */
    public String getFacilityStatusMessage() {
        return this.facilityStatusMessage;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public long getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: a1, reason: from getter */
    public String getFacilityStatusValue() {
        return this.facilityStatusValue;
    }

    /* JADX INFO: renamed from: a2, reason: from getter */
    public String getStandbyTimeDisplayTypeValue() {
        return this.standbyTimeDisplayTypeValue;
    }

    public String a4() {
        return getFacilityCode();
    }

    /* JADX INFO: renamed from: c0, reason: from getter */
    public Boolean getIsSunset() {
        return this.isSunset;
    }

    public void d(long j10) {
        this.id = j10;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AttractionConditionV7)) {
            return false;
        }
        AttractionConditionV7 attractionConditionV7 = (AttractionConditionV7) other;
        return getId() == attractionConditionV7.getId() && C4448t.a(a4(), attractionConditionV7.a4()) && C4448t.a(Jn(), attractionConditionV7.Jn()) && C4448t.a(In(), attractionConditionV7.In()) && C4448t.a(Rn(), attractionConditionV7.Rn()) && C4448t.a(Tn(), attractionConditionV7.Tn()) && C4448t.a(Un(), attractionConditionV7.Un()) && C4448t.a(Qn(), attractionConditionV7.Qn()) && C4448t.a(On(), attractionConditionV7.On()) && C4448t.a(Gn(), attractionConditionV7.Gn()) && C4448t.a(Mn(), attractionConditionV7.Mn()) && C4448t.a(Kn(), attractionConditionV7.Kn()) && C4448t.a(Fn(), attractionConditionV7.Fn());
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public String getFacilityCode() {
        return this.facilityCode;
    }

    public void f6(Boolean bool) {
        this.isSunset = bool;
    }

    public void g(String str) {
        this.facilityCode = str;
    }

    public long getId() {
        return getId();
    }

    /* JADX INFO: renamed from: gj, reason: from getter */
    public String getPriorityPassStatusValue() {
        return this.priorityPassStatusValue;
    }

    public int hashCode() {
        return (((((((((((((((((((((((Long.hashCode(getId()) * 31) + a4().hashCode()) * 31) + (Jn() == null ? 0 : Jn().hashCode())) * 31) + (In() == null ? 0 : In().hashCode())) * 31) + (Rn() == null ? 0 : Rn().hashCode())) * 31) + Tn().hashCode()) * 31) + (Un() == null ? 0 : Un().hashCode())) * 31) + (Qn() == null ? 0 : Qn().hashCode())) * 31) + (On() == null ? 0 : On().hashCode())) * 31) + (Gn() == null ? 0 : Gn().hashCode())) * 31) + (Mn() == null ? 0 : Mn().hashCode())) * 31) + Kn().hashCode()) * 31) + (Fn() != null ? Fn().hashCode() : 0);
    }

    public void j1(String str) {
        this.facilityStatusValue = str;
    }

    public void jn(String str) {
        this.priorityPassStatusValue = str;
    }

    /* JADX INFO: renamed from: k1, reason: from getter */
    public W getOperatings() {
        return this.operatings;
    }

    public void m1(W w10) {
        this.operatings = w10;
    }

    public void n1(String str) {
        this.facilityStatusMessage = str;
    }

    /* JADX INFO: renamed from: p4, reason: from getter */
    public String getPremierAccessStatusValue() {
        return this.premierAccessStatusValue;
    }

    public String toString() {
        return "AttractionConditionV7(id=" + getId() + ", facilityCode=" + a4() + ", facilityStatusValue=" + Jn() + ", facilityStatusMessage=" + In() + ", standbyTime=" + Rn() + ", standbyTimeDisplayTypeValue=" + Tn() + ", isSunset=" + Un() + ", standbyPassStatusValue=" + Qn() + ", priorityPassStatusValue=" + On() + ", entryRequestConditionStatusValue=" + Gn() + ", premierAccessStatusValue=" + Mn() + ", operatings=" + Kn() + ", cameraman=" + Fn() + ")";
    }

    /* JADX INFO: renamed from: x5, reason: from getter */
    public String getEntryRequestConditionStatusValue() {
        return this.entryRequestConditionStatusValue;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ AttractionConditionV7(long j10, String str, String str2, String str3, Integer num, String str4, Boolean bool, String str5, String str6, String str7, String str8, W w10, CameramanConditionV2 cameramanConditionV2, int i10, C4440k c4440k) {
        this((i10 & 1) != 0 ? 0L : j10, (i10 & 2) != 0 ? "" : str, (i10 & 4) != 0 ? null : str2, (i10 & 8) != 0 ? null : str3, (i10 & 16) != 0 ? null : num, (i10 & 32) != 0 ? "NORMAL" : str4, (i10 & 64) != 0 ? null : bool, (i10 & 128) != 0 ? null : str5, (i10 & 256) != 0 ? null : str6, (i10 & 512) != 0 ? null : str7, (i10 & 1024) != 0 ? null : str8, (i10 & 2048) != 0 ? new W() : w10, (i10 & 4096) != 0 ? null : cameramanConditionV2);
        if (this instanceof o) {
            ((o) this).jj();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AttractionConditionV7(long j10, String facilityCode, String str, String str2, Integer num, String standbyTimeDisplayTypeValue, Boolean bool, String str3, String str4, String str5, String str6, W<AttractionConditionOperatingV5> operatings, CameramanConditionV2 cameramanConditionV2) {
        C4448t.f(facilityCode, "facilityCode");
        C4448t.f(standbyTimeDisplayTypeValue, "standbyTimeDisplayTypeValue");
        C4448t.f(operatings, "operatings");
        if (this instanceof o) {
            ((o) this).jj();
        }
        d(j10);
        g(facilityCode);
        j1(str);
        n1(str2);
        G2(num);
        P1(standbyTimeDisplayTypeValue);
        f6(bool);
        Q3(str3);
        jn(str4);
        V5(str5);
        T5(str6);
        m1(operatings);
        H2(cameramanConditionV2);
    }
}
