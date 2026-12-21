package jp.tokyodisneyresort.portalapp.domain.data;

import L7.E0;
import L7.EnumC1449k;
import L7.EnumC1455o;
import io.realm.AbstractC3465c0;
import io.realm.InterfaceC3575r2;
import io.realm.W;
import io.realm.internal.o;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p177n6.c;

/* JADX INFO: compiled from: GreetingConditionV5.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b+\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0096\b\u0018\u00002\u00020\u00012\u00020\u0002Bq\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0005\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0005\u0012\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0002HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\"\u0010\u0004\u001a\u00020\u00038\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\"\u0010\u0006\u001a\u00020\u00058\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010\u0015\"\u0004\b%\u0010&R$\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b'\u0010#\u001a\u0004\b(\u0010\u0015\"\u0004\b)\u0010&R$\u0010\b\u001a\u0004\u0018\u00010\u00058\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b*\u0010#\u001a\u0004\b+\u0010\u0015\"\u0004\b,\u0010&R$\u0010\n\u001a\u0004\u0018\u00010\t8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b-\u0010.\u001a\u0004\b/\u00100\"\u0004\b1\u00102R\"\u0010\u000b\u001a\u00020\u00058\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b3\u0010#\u001a\u0004\b4\u0010\u0015\"\u0004\b5\u0010&R$\u0010\f\u001a\u0004\u0018\u00010\u00058\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b6\u0010#\u001a\u0004\b7\u0010\u0015\"\u0004\b8\u0010&R(\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>R$\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b?\u0010@\u001a\u0004\bA\u0010B\"\u0004\bC\u0010DR(\u0010K\u001a\u0004\u0018\u00010E2\b\u0010F\u001a\u0004\u0018\u00010E8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bG\u0010H\"\u0004\bI\u0010JR(\u0010Q\u001a\u0004\u0018\u00010L2\b\u0010F\u001a\u0004\u0018\u00010L8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bM\u0010N\"\u0004\bO\u0010PR(\u0010W\u001a\u0004\u0018\u00010R2\b\u0010F\u001a\u0004\u0018\u00010R8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bS\u0010T\"\u0004\bU\u0010V¨\u0006X"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/data/GreetingConditionV5;", "Lio/realm/c0;", "", "", "id", "", "facilityCode", "facilityStatusValue", "facilityStatusMessage", "", "standbyTime", "standbyTimeDisplayTypeValue", "entryRequestConditionStatusValue", "Lio/realm/W;", "Ljp/tokyodisneyresort/portalapp/domain/data/GreetingOperatingV5;", "operatings", "Ljp/tokyodisneyresort/portalapp/domain/data/CameramanConditionV2;", "cameraman", "<init>", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Lio/realm/W;Ljp/tokyodisneyresort/portalapp/domain/data/CameramanConditionV2;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "J", "getId", "()J", "setId", "(J)V", "b", "Ljava/lang/String;", "a4", "setFacilityCode", "(Ljava/lang/String;)V", "c", "Kn", "setFacilityStatusValue", "d", "Jn", "setFacilityStatusMessage", "e", "Ljava/lang/Integer;", "Mn", "()Ljava/lang/Integer;", "setStandbyTime", "(Ljava/lang/Integer;)V", "f", "On", "setStandbyTimeDisplayTypeValue", "g", "Gn", "setEntryRequestConditionStatusValue", "h", "Lio/realm/W;", "Ln", "()Lio/realm/W;", "setOperatings", "(Lio/realm/W;)V", "i", "Ljp/tokyodisneyresort/portalapp/domain/data/CameramanConditionV2;", "Fn", "()Ljp/tokyodisneyresort/portalapp/domain/data/CameramanConditionV2;", "setCameraman", "(Ljp/tokyodisneyresort/portalapp/domain/data/CameramanConditionV2;)V", "LL7/o;", "value", "In", "()LL7/o;", "setFacilityStatus", "(LL7/o;)V", "facilityStatus", "LL7/E0;", "Nn", "()LL7/E0;", "setStandbyTimeDisplayType", "(LL7/E0;)V", "standbyTimeDisplayType", "LL7/k;", "Hn", "()LL7/k;", "setEntryRequestStatus", "(LL7/k;)V", "entryRequestStatus", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class GreetingConditionV5 extends AbstractC3465c0 implements InterfaceC3575r2 {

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
    @c("entryRequestStatus")
    private String entryRequestConditionStatusValue;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    @c("operatings")
    private W<GreetingOperatingV5> operatings;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    @c("cameraman")
    private CameramanConditionV2 cameraman;

    /* JADX WARN: Multi-variable type inference failed */
    public GreetingConditionV5() {
        this(0L, null, null, null, null, null, null, null, null, 511, null);
        if (this instanceof o) {
            ((o) this).jj();
        }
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

    public EnumC1449k Hn() {
        for (EnumC1449k enumC1449k : EnumC1449k.values()) {
            if (C4448t.a(enumC1449k.getValue(), Gn())) {
                return enumC1449k;
            }
        }
        return null;
    }

    public EnumC1455o In() {
        for (EnumC1455o enumC1455o : EnumC1455o.values()) {
            if (C4448t.a(enumC1455o.getValue(), Kn())) {
                return enumC1455o;
            }
        }
        return null;
    }

    public String Jn() {
        return getFacilityStatusMessage();
    }

    public String Kn() {
        return getFacilityStatusValue();
    }

    /* JADX INFO: renamed from: L2, reason: from getter */
    public Integer getStandbyTime() {
        return this.standbyTime;
    }

    public W<GreetingOperatingV5> Ln() {
        return getOperatings();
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

    public void d(long j10) {
        this.id = j10;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GreetingConditionV5)) {
            return false;
        }
        GreetingConditionV5 greetingConditionV5 = (GreetingConditionV5) other;
        return getId() == greetingConditionV5.getId() && C4448t.a(a4(), greetingConditionV5.a4()) && C4448t.a(Kn(), greetingConditionV5.Kn()) && C4448t.a(Jn(), greetingConditionV5.Jn()) && C4448t.a(Mn(), greetingConditionV5.Mn()) && C4448t.a(On(), greetingConditionV5.On()) && C4448t.a(Gn(), greetingConditionV5.Gn()) && C4448t.a(Ln(), greetingConditionV5.Ln()) && C4448t.a(Fn(), greetingConditionV5.Fn());
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public String getFacilityCode() {
        return this.facilityCode;
    }

    public void g(String str) {
        this.facilityCode = str;
    }

    public long getId() {
        return getId();
    }

    public int hashCode() {
        return (((((((((((((((Long.hashCode(getId()) * 31) + a4().hashCode()) * 31) + (Kn() == null ? 0 : Kn().hashCode())) * 31) + (Jn() == null ? 0 : Jn().hashCode())) * 31) + (Mn() == null ? 0 : Mn().hashCode())) * 31) + On().hashCode()) * 31) + (Gn() == null ? 0 : Gn().hashCode())) * 31) + Ln().hashCode()) * 31) + (Fn() != null ? Fn().hashCode() : 0);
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
        return "GreetingConditionV5(id=" + getId() + ", facilityCode=" + a4() + ", facilityStatusValue=" + Kn() + ", facilityStatusMessage=" + Jn() + ", standbyTime=" + Mn() + ", standbyTimeDisplayTypeValue=" + On() + ", entryRequestConditionStatusValue=" + Gn() + ", operatings=" + Ln() + ", cameraman=" + Fn() + ")";
    }

    /* JADX INFO: renamed from: x5, reason: from getter */
    public String getEntryRequestConditionStatusValue() {
        return this.entryRequestConditionStatusValue;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ GreetingConditionV5(long j10, String str, String str2, String str3, Integer num, String str4, String str5, W w10, CameramanConditionV2 cameramanConditionV2, int i10, C4440k c4440k) {
        this((i10 & 1) != 0 ? 0L : j10, (i10 & 2) != 0 ? "" : str, (i10 & 4) != 0 ? null : str2, (i10 & 8) != 0 ? null : str3, (i10 & 16) != 0 ? null : num, (i10 & 32) != 0 ? "NORMAL" : str4, (i10 & 64) != 0 ? null : str5, (i10 & 128) != 0 ? new W() : w10, (i10 & 256) != 0 ? null : cameramanConditionV2);
        if (this instanceof o) {
            ((o) this).jj();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public GreetingConditionV5(long j10, String facilityCode, String str, String str2, Integer num, String standbyTimeDisplayTypeValue, String str3, W<GreetingOperatingV5> operatings, CameramanConditionV2 cameramanConditionV2) {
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
        V5(str3);
        m1(operatings);
        H2(cameramanConditionV2);
    }
}
