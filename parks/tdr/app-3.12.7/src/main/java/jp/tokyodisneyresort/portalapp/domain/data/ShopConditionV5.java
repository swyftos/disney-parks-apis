package jp.tokyodisneyresort.portalapp.domain.data;

import L7.D0;
import L7.E0;
import L7.EnumC1455o;
import io.realm.AbstractC3465c0;
import io.realm.V3;
import io.realm.W;
import io.realm.internal.o;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p177n6.c;

/* JADX INFO: compiled from: ShopConditionV5.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b;\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0096\b\u0018\u00002\u00020\u00012\u00020\u0002B}\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0005\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0005\u0012\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001b\u001a\u00020\f2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0002HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR\"\u0010\u0004\u001a\u00020\u00038\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\"\u0010\u0006\u001a\u00020\u00058\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010\u0017\"\u0004\b&\u0010'R$\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b(\u0010$\u001a\u0004\b)\u0010\u0017\"\u0004\b*\u0010'R$\u0010\b\u001a\u0004\u0018\u00010\u00058\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b+\u0010$\u001a\u0004\b,\u0010\u0017\"\u0004\b-\u0010'R$\u0010\n\u001a\u0004\u0018\u00010\t8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b.\u0010/\u001a\u0004\b0\u00101\"\u0004\b2\u00103R\"\u0010\u000b\u001a\u00020\u00058\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b4\u0010$\u001a\u0004\b5\u0010\u0017\"\u0004\b6\u0010'R*\u0010\r\u001a\u0004\u0018\u00010\f8\u0016@\u0016X\u0097\u000e¢\u0006\u0018\n\u0004\b7\u00108\u0012\u0004\b=\u0010>\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R$\u0010\u000e\u001a\u0004\u0018\u00010\u00058\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b?\u0010$\u001a\u0004\b@\u0010\u0017\"\u0004\bA\u0010'R(\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bB\u0010C\u001a\u0004\bD\u0010E\"\u0004\bF\u0010GR$\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bH\u0010I\u001a\u0004\bJ\u0010K\"\u0004\bL\u0010MR(\u0010T\u001a\u0004\u0018\u00010N2\b\u0010O\u001a\u0004\u0018\u00010N8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bP\u0010Q\"\u0004\bR\u0010SR(\u0010Z\u001a\u0004\u0018\u00010U2\b\u0010O\u001a\u0004\u0018\u00010U8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bV\u0010W\"\u0004\bX\u0010YR(\u0010`\u001a\u0004\u0018\u00010[2\b\u0010O\u001a\u0004\u0018\u00010[8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\\\u0010]\"\u0004\b^\u0010_¨\u0006a"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/data/ShopConditionV5;", "Lio/realm/c0;", "", "", "id", "", "facilityCode", "facilityStatusValue", "facilityStatusMessage", "", "standbyTime", "standbyTimeDisplayTypeValue", "", "isSunset", "standbyPassStatusValue", "Lio/realm/W;", "Ljp/tokyodisneyresort/portalapp/domain/data/ShopConditionOperatingV5;", "operatings", "Ljp/tokyodisneyresort/portalapp/domain/data/CameramanConditionV2;", "cameraman", "<init>", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Lio/realm/W;Ljp/tokyodisneyresort/portalapp/domain/data/CameramanConditionV2;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "J", "getId", "()J", "setId", "(J)V", "b", "Ljava/lang/String;", "a4", "setFacilityCode", "(Ljava/lang/String;)V", "c", "In", "setFacilityStatusValue", "d", "Hn", "setFacilityStatusMessage", "e", "Ljava/lang/Integer;", "Mn", "()Ljava/lang/Integer;", "setStandbyTime", "(Ljava/lang/Integer;)V", "f", "On", "setStandbyTimeDisplayTypeValue", "g", "Ljava/lang/Boolean;", "Pn", "()Ljava/lang/Boolean;", "setSunset", "(Ljava/lang/Boolean;)V", "isSunset$annotations", "()V", "h", "Ln", "setStandbyPassStatusValue", "i", "Lio/realm/W;", "Jn", "()Lio/realm/W;", "setOperatings", "(Lio/realm/W;)V", "j", "Ljp/tokyodisneyresort/portalapp/domain/data/CameramanConditionV2;", "Fn", "()Ljp/tokyodisneyresort/portalapp/domain/data/CameramanConditionV2;", "setCameraman", "(Ljp/tokyodisneyresort/portalapp/domain/data/CameramanConditionV2;)V", "LL7/o;", "value", "Gn", "()LL7/o;", "setFacilityStatus", "(LL7/o;)V", "facilityStatus", "LL7/E0;", "Nn", "()LL7/E0;", "setStandbyTimeDisplayType", "(LL7/E0;)V", "standbyTimeDisplayType", "LL7/D0;", "Kn", "()LL7/D0;", "setStandbyPassStatus", "(LL7/D0;)V", "standbyPassStatus", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class ShopConditionV5 extends AbstractC3465c0 implements V3 {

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
    @c("operatings")
    private W<ShopConditionOperatingV5> operatings;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    @c("cameraman")
    private CameramanConditionV2 cameraman;

    /* JADX WARN: Multi-variable type inference failed */
    public ShopConditionV5() {
        this(0L, null, null, null, null, null, null, null, null, null, 1023, null);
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

    public EnumC1455o Gn() {
        for (EnumC1455o enumC1455o : EnumC1455o.values()) {
            if (C4448t.a(enumC1455o.getValue(), In())) {
                return enumC1455o;
            }
        }
        return null;
    }

    public void H2(CameramanConditionV2 cameramanConditionV2) {
        this.cameraman = cameramanConditionV2;
    }

    public String Hn() {
        return getFacilityStatusMessage();
    }

    public String In() {
        return getFacilityStatusValue();
    }

    public W<ShopConditionOperatingV5> Jn() {
        return getOperatings();
    }

    public D0 Kn() {
        for (D0 d10 : D0.values()) {
            if (C4448t.a(d10.getValue(), Ln())) {
                return d10;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: L2, reason: from getter */
    public Integer getStandbyTime() {
        return this.standbyTime;
    }

    public String Ln() {
        return getStandbyPassStatusValue();
    }

    public Integer Mn() {
        return getStandbyTime();
    }

    public E0 Nn() {
        for (E0 e10 : E0.values()) {
            if (C4448t.a(e10.getValue(), On())) {
                return e10;
            }
        }
        return null;
    }

    public String On() {
        return getStandbyTimeDisplayTypeValue();
    }

    public void P1(String str) {
        this.standbyTimeDisplayTypeValue = str;
    }

    public Boolean Pn() {
        return getIsSunset();
    }

    public void Q3(String str) {
        this.standbyPassStatusValue = str;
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
        if (!(other instanceof ShopConditionV5)) {
            return false;
        }
        ShopConditionV5 shopConditionV5 = (ShopConditionV5) other;
        return getId() == shopConditionV5.getId() && C4448t.a(a4(), shopConditionV5.a4()) && C4448t.a(In(), shopConditionV5.In()) && C4448t.a(Hn(), shopConditionV5.Hn()) && C4448t.a(Mn(), shopConditionV5.Mn()) && C4448t.a(On(), shopConditionV5.On()) && C4448t.a(Pn(), shopConditionV5.Pn()) && C4448t.a(Ln(), shopConditionV5.Ln()) && C4448t.a(Jn(), shopConditionV5.Jn()) && C4448t.a(Fn(), shopConditionV5.Fn());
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

    public int hashCode() {
        return (((((((((((((((((Long.hashCode(getId()) * 31) + a4().hashCode()) * 31) + (In() == null ? 0 : In().hashCode())) * 31) + (Hn() == null ? 0 : Hn().hashCode())) * 31) + (Mn() == null ? 0 : Mn().hashCode())) * 31) + On().hashCode()) * 31) + (Pn() == null ? 0 : Pn().hashCode())) * 31) + (Ln() == null ? 0 : Ln().hashCode())) * 31) + Jn().hashCode()) * 31) + (Fn() != null ? Fn().hashCode() : 0);
    }

    public void j1(String str) {
        this.facilityStatusValue = str;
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

    public String toString() {
        return "ShopConditionV5(id=" + getId() + ", facilityCode=" + a4() + ", facilityStatusValue=" + In() + ", facilityStatusMessage=" + Hn() + ", standbyTime=" + Mn() + ", standbyTimeDisplayTypeValue=" + On() + ", isSunset=" + Pn() + ", standbyPassStatusValue=" + Ln() + ", operatings=" + Jn() + ", cameraman=" + Fn() + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ ShopConditionV5(long j10, String str, String str2, String str3, Integer num, String str4, Boolean bool, String str5, W w10, CameramanConditionV2 cameramanConditionV2, int i10, C4440k c4440k) {
        this((i10 & 1) != 0 ? 0L : j10, (i10 & 2) != 0 ? "" : str, (i10 & 4) != 0 ? null : str2, (i10 & 8) != 0 ? null : str3, (i10 & 16) != 0 ? null : num, (i10 & 32) != 0 ? "NORMAL" : str4, (i10 & 64) != 0 ? null : bool, (i10 & 128) != 0 ? null : str5, (i10 & 256) != 0 ? new W() : w10, (i10 & 512) != 0 ? null : cameramanConditionV2);
        if (this instanceof o) {
            ((o) this).jj();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ShopConditionV5(long j10, String facilityCode, String str, String str2, Integer num, String standbyTimeDisplayTypeValue, Boolean bool, String str3, W<ShopConditionOperatingV5> operatings, CameramanConditionV2 cameramanConditionV2) {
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
        m1(operatings);
        H2(cameramanConditionV2);
    }
}
