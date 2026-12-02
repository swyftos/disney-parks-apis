package jp.tokyodisneyresort.portalapp.domain.data;

import O7.D0;
import O7.E0;
import O7.EnumC0723o;
import io.realm.AbstractC1490c0;
import io.realm.R3;
import io.realm.W;
import io.realm.internal.o;
import kotlin.Metadata;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.t;
import p050r6.c;

/* JADX INFO: compiled from: ShopConditionV5.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b;\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0096\b\u0018\u00002\u00020\u00012\u00020\u0002B}\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0005\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0005\u0012\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001b\u001a\u00020\f2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0002HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR\"\u0010\u0004\u001a\u00020\u00038\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\"\u0010\u0006\u001a\u00020\u00058\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010\u0017\"\u0004\b&\u0010'R$\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b(\u0010$\u001a\u0004\b)\u0010\u0017\"\u0004\b*\u0010'R$\u0010\b\u001a\u0004\u0018\u00010\u00058\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b+\u0010$\u001a\u0004\b,\u0010\u0017\"\u0004\b-\u0010'R$\u0010\n\u001a\u0004\u0018\u00010\t8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b.\u0010/\u001a\u0004\b0\u00101\"\u0004\b2\u00103R\"\u0010\u000b\u001a\u00020\u00058\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b4\u0010$\u001a\u0004\b5\u0010\u0017\"\u0004\b6\u0010'R*\u0010\r\u001a\u0004\u0018\u00010\f8\u0016@\u0016X\u0097\u000e¢\u0006\u0018\n\u0004\b7\u00108\u0012\u0004\b=\u0010>\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R$\u0010\u000e\u001a\u0004\u0018\u00010\u00058\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b?\u0010$\u001a\u0004\b@\u0010\u0017\"\u0004\bA\u0010'R(\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bB\u0010C\u001a\u0004\bD\u0010E\"\u0004\bF\u0010GR$\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bH\u0010I\u001a\u0004\bJ\u0010K\"\u0004\bL\u0010MR(\u0010T\u001a\u0004\u0018\u00010N2\b\u0010O\u001a\u0004\u0018\u00010N8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bP\u0010Q\"\u0004\bR\u0010SR(\u0010Z\u001a\u0004\u0018\u00010U2\b\u0010O\u001a\u0004\u0018\u00010U8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bV\u0010W\"\u0004\bX\u0010YR(\u0010`\u001a\u0004\u0018\u00010[2\b\u0010O\u001a\u0004\u0018\u00010[8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\\\u0010]\"\u0004\b^\u0010_¨\u0006a"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/data/ShopConditionV5;", "Lio/realm/c0;", "", "", "id", "", "facilityCode", "facilityStatusValue", "facilityStatusMessage", "", "standbyTime", "standbyTimeDisplayTypeValue", "", "isSunset", "standbyPassStatusValue", "Lio/realm/W;", "Ljp/tokyodisneyresort/portalapp/domain/data/ShopConditionOperatingV5;", "operatings", "Ljp/tokyodisneyresort/portalapp/domain/data/CameramanConditionV2;", "cameraman", "<init>", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Lio/realm/W;Ljp/tokyodisneyresort/portalapp/domain/data/CameramanConditionV2;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "J", "getId", "()J", "setId", "(J)V", "b", "Ljava/lang/String;", "a4", "setFacilityCode", "(Ljava/lang/String;)V", "c", "cn", "setFacilityStatusValue", "d", "bn", "setFacilityStatusMessage", "e", "Ljava/lang/Integer;", "gn", "()Ljava/lang/Integer;", "setStandbyTime", "(Ljava/lang/Integer;)V", "f", "in", "setStandbyTimeDisplayTypeValue", "g", "Ljava/lang/Boolean;", "jn", "()Ljava/lang/Boolean;", "setSunset", "(Ljava/lang/Boolean;)V", "isSunset$annotations", "()V", "h", "fn", "setStandbyPassStatusValue", "i", "Lio/realm/W;", "dn", "()Lio/realm/W;", "setOperatings", "(Lio/realm/W;)V", "j", "Ljp/tokyodisneyresort/portalapp/domain/data/CameramanConditionV2;", "Zm", "()Ljp/tokyodisneyresort/portalapp/domain/data/CameramanConditionV2;", "setCameraman", "(Ljp/tokyodisneyresort/portalapp/domain/data/CameramanConditionV2;)V", "LO7/o;", "value", "an", "()LO7/o;", "setFacilityStatus", "(LO7/o;)V", "facilityStatus", "LO7/E0;", "hn", "()LO7/E0;", "setStandbyTimeDisplayType", "(LO7/E0;)V", "standbyTimeDisplayType", "LO7/D0;", "en", "()LO7/D0;", "setStandbyPassStatus", "(LO7/D0;)V", "standbyPassStatus", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class ShopConditionV5 extends AbstractC1490c0 implements R3 {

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
    @c("operatings")
    private W<ShopConditionOperatingV5> operatings;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    @c("cameraman")
    private CameramanConditionV2 cameraman;

    /* JADX WARN: Multi-variable type inference failed */
    public ShopConditionV5() {
        this(0L, null, null, null, null, null, null, null, null, null, 1023, null);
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

    public void G2(Integer num) {
        this.standbyTime = num;
    }

    public void H2(CameramanConditionV2 cameramanConditionV2) {
        this.cameraman = cameramanConditionV2;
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

    public EnumC0723o an() {
        for (EnumC0723o enumC0723o : EnumC0723o.values()) {
            if (t.a(enumC0723o.getValue(), cn())) {
                return enumC0723o;
            }
        }
        return null;
    }

    public String bn() {
        return getFacilityStatusMessage();
    }

    /* JADX INFO: renamed from: c0, reason: from getter */
    public Boolean getIsSunset() {
        return this.isSunset;
    }

    public String cn() {
        return getFacilityStatusValue();
    }

    public void d(long j) {
        this.id = j;
    }

    public W<ShopConditionOperatingV5> dn() {
        return getOperatings();
    }

    public D0 en() {
        for (D0 d0 : D0.values()) {
            if (t.a(d0.getValue(), fn())) {
                return d0;
            }
        }
        return null;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ShopConditionV5)) {
            return false;
        }
        ShopConditionV5 shopConditionV5 = (ShopConditionV5) other;
        return getId() == shopConditionV5.getId() && t.a(a4(), shopConditionV5.a4()) && t.a(cn(), shopConditionV5.cn()) && t.a(bn(), shopConditionV5.bn()) && t.a(gn(), shopConditionV5.gn()) && t.a(in(), shopConditionV5.in()) && t.a(jn(), shopConditionV5.jn()) && t.a(fn(), shopConditionV5.fn()) && t.a(dn(), shopConditionV5.dn()) && t.a(Zm(), shopConditionV5.Zm());
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public String getFacilityCode() {
        return this.facilityCode;
    }

    public void f6(Boolean bool) {
        this.isSunset = bool;
    }

    public String fn() {
        return getStandbyPassStatusValue();
    }

    public void g(String str) {
        this.facilityCode = str;
    }

    public long getId() {
        return getId();
    }

    public Integer gn() {
        return getStandbyTime();
    }

    public int hashCode() {
        return (((((((((((((((((Long.hashCode(getId()) * 31) + a4().hashCode()) * 31) + (cn() == null ? 0 : cn().hashCode())) * 31) + (bn() == null ? 0 : bn().hashCode())) * 31) + (gn() == null ? 0 : gn().hashCode())) * 31) + in().hashCode()) * 31) + (jn() == null ? 0 : jn().hashCode())) * 31) + (fn() == null ? 0 : fn().hashCode())) * 31) + dn().hashCode()) * 31) + (Zm() != null ? Zm().hashCode() : 0);
    }

    public E0 hn() {
        for (E0 e0 : E0.values()) {
            if (t.a(e0.getValue(), in())) {
                return e0;
            }
        }
        return null;
    }

    public String in() {
        return getStandbyTimeDisplayTypeValue();
    }

    public void j1(String str) {
        this.facilityStatusValue = str;
    }

    public Boolean jn() {
        return getIsSunset();
    }

    /* JADX INFO: renamed from: k1, reason: from getter */
    public W getOperatings() {
        return this.operatings;
    }

    public void m1(W w) {
        this.operatings = w;
    }

    public void n1(String str) {
        this.facilityStatusMessage = str;
    }

    public String toString() {
        return "ShopConditionV5(id=" + getId() + ", facilityCode=" + a4() + ", facilityStatusValue=" + cn() + ", facilityStatusMessage=" + bn() + ", standbyTime=" + gn() + ", standbyTimeDisplayTypeValue=" + in() + ", isSunset=" + jn() + ", standbyPassStatusValue=" + fn() + ", operatings=" + dn() + ", cameraman=" + Zm() + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ ShopConditionV5(long j, String str, String str2, String str3, Integer num, String str4, Boolean bool, String str5, W w, CameramanConditionV2 cameramanConditionV2, int i, k kVar) {
        this((i & 1) != 0 ? 0L : j, (i & 2) != 0 ? "" : str, (i & 4) != 0 ? null : str2, (i & 8) != 0 ? null : str3, (i & 16) != 0 ? null : num, (i & 32) != 0 ? "NORMAL" : str4, (i & 64) != 0 ? null : bool, (i & 128) != 0 ? null : str5, (i & 256) != 0 ? new W() : w, (i & 512) != 0 ? null : cameramanConditionV2);
        if (this instanceof o) {
            ((o) this).Ki();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ShopConditionV5(long j, String str, String str2, String str3, Integer num, String str4, Boolean bool, String str5, W<ShopConditionOperatingV5> w, CameramanConditionV2 cameramanConditionV2) {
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
        m1(w);
        H2(cameramanConditionV2);
    }
}
