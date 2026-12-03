package jp.tokyodisneyresort.portalapp.domain.data;

import O7.E0;
import O7.EnumC0717k;
import O7.EnumC0723o;
import io.realm.AbstractC1490c0;
import io.realm.InterfaceC1583o2;
import io.realm.W;
import io.realm.internal.o;
import kotlin.Metadata;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.t;
import p050r6.c;

/* JADX INFO: compiled from: GreetingConditionV5.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b+\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0096\b\u0018\u00002\u00020\u00012\u00020\u0002Bq\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0005\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0005\u0012\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0002HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\"\u0010\u0004\u001a\u00020\u00038\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\"\u0010\u0006\u001a\u00020\u00058\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010\u0015\"\u0004\b%\u0010&R$\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b'\u0010#\u001a\u0004\b(\u0010\u0015\"\u0004\b)\u0010&R$\u0010\b\u001a\u0004\u0018\u00010\u00058\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b*\u0010#\u001a\u0004\b+\u0010\u0015\"\u0004\b,\u0010&R$\u0010\n\u001a\u0004\u0018\u00010\t8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b-\u0010.\u001a\u0004\b/\u00100\"\u0004\b1\u00102R\"\u0010\u000b\u001a\u00020\u00058\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b3\u0010#\u001a\u0004\b4\u0010\u0015\"\u0004\b5\u0010&R$\u0010\f\u001a\u0004\u0018\u00010\u00058\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b6\u0010#\u001a\u0004\b7\u0010\u0015\"\u0004\b8\u0010&R(\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>R$\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b?\u0010@\u001a\u0004\bA\u0010B\"\u0004\bC\u0010DR(\u0010K\u001a\u0004\u0018\u00010E2\b\u0010F\u001a\u0004\u0018\u00010E8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bG\u0010H\"\u0004\bI\u0010JR(\u0010Q\u001a\u0004\u0018\u00010L2\b\u0010F\u001a\u0004\u0018\u00010L8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bM\u0010N\"\u0004\bO\u0010PR(\u0010W\u001a\u0004\u0018\u00010R2\b\u0010F\u001a\u0004\u0018\u00010R8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bS\u0010T\"\u0004\bU\u0010V¨\u0006X"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/data/GreetingConditionV5;", "Lio/realm/c0;", "", "", "id", "", "facilityCode", "facilityStatusValue", "facilityStatusMessage", "", "standbyTime", "standbyTimeDisplayTypeValue", "entryRequestConditionStatusValue", "Lio/realm/W;", "Ljp/tokyodisneyresort/portalapp/domain/data/GreetingOperatingV5;", "operatings", "Ljp/tokyodisneyresort/portalapp/domain/data/CameramanConditionV2;", "cameraman", "<init>", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Lio/realm/W;Ljp/tokyodisneyresort/portalapp/domain/data/CameramanConditionV2;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "J", "getId", "()J", "setId", "(J)V", "b", "Ljava/lang/String;", "a4", "setFacilityCode", "(Ljava/lang/String;)V", "c", "en", "setFacilityStatusValue", "d", "dn", "setFacilityStatusMessage", "e", "Ljava/lang/Integer;", "gn", "()Ljava/lang/Integer;", "setStandbyTime", "(Ljava/lang/Integer;)V", "f", "in", "setStandbyTimeDisplayTypeValue", "g", "an", "setEntryRequestConditionStatusValue", "h", "Lio/realm/W;", "fn", "()Lio/realm/W;", "setOperatings", "(Lio/realm/W;)V", "i", "Ljp/tokyodisneyresort/portalapp/domain/data/CameramanConditionV2;", "Zm", "()Ljp/tokyodisneyresort/portalapp/domain/data/CameramanConditionV2;", "setCameraman", "(Ljp/tokyodisneyresort/portalapp/domain/data/CameramanConditionV2;)V", "LO7/o;", "value", "cn", "()LO7/o;", "setFacilityStatus", "(LO7/o;)V", "facilityStatus", "LO7/E0;", "hn", "()LO7/E0;", "setStandbyTimeDisplayType", "(LO7/E0;)V", "standbyTimeDisplayType", "LO7/k;", "bn", "()LO7/k;", "setEntryRequestStatus", "(LO7/k;)V", "entryRequestStatus", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class GreetingConditionV5 extends AbstractC1490c0 implements InterfaceC1583o2 {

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
    @c("entryRequestStatus")
    private String entryRequestConditionStatusValue;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @c("operatings")
    private W<GreetingOperatingV5> operatings;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @c("cameraman")
    private CameramanConditionV2 cameraman;

    /* JADX WARN: Multi-variable type inference failed */
    public GreetingConditionV5() {
        this(0L, null, null, null, null, null, null, null, null, 511, null);
        if (this instanceof o) {
            ((o) this).Ki();
        }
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

    public EnumC0717k bn() {
        for (EnumC0717k enumC0717k : EnumC0717k.values()) {
            if (t.a(enumC0717k.getValue(), an())) {
                return enumC0717k;
            }
        }
        return null;
    }

    public EnumC0723o cn() {
        for (EnumC0723o enumC0723o : EnumC0723o.values()) {
            if (t.a(enumC0723o.getValue(), en())) {
                return enumC0723o;
            }
        }
        return null;
    }

    public void d(long j) {
        this.id = j;
    }

    public String dn() {
        return getFacilityStatusMessage();
    }

    public String en() {
        return getFacilityStatusValue();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GreetingConditionV5)) {
            return false;
        }
        GreetingConditionV5 greetingConditionV5 = (GreetingConditionV5) other;
        return getId() == greetingConditionV5.getId() && t.a(a4(), greetingConditionV5.a4()) && t.a(en(), greetingConditionV5.en()) && t.a(dn(), greetingConditionV5.dn()) && t.a(gn(), greetingConditionV5.gn()) && t.a(in(), greetingConditionV5.in()) && t.a(an(), greetingConditionV5.an()) && t.a(fn(), greetingConditionV5.fn()) && t.a(Zm(), greetingConditionV5.Zm());
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public String getFacilityCode() {
        return this.facilityCode;
    }

    public W<GreetingOperatingV5> fn() {
        return getOperatings();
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
        return (((((((((((((((Long.hashCode(getId()) * 31) + a4().hashCode()) * 31) + (en() == null ? 0 : en().hashCode())) * 31) + (dn() == null ? 0 : dn().hashCode())) * 31) + (gn() == null ? 0 : gn().hashCode())) * 31) + in().hashCode()) * 31) + (an() == null ? 0 : an().hashCode())) * 31) + fn().hashCode()) * 31) + (Zm() != null ? Zm().hashCode() : 0);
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
        return "GreetingConditionV5(id=" + getId() + ", facilityCode=" + a4() + ", facilityStatusValue=" + en() + ", facilityStatusMessage=" + dn() + ", standbyTime=" + gn() + ", standbyTimeDisplayTypeValue=" + in() + ", entryRequestConditionStatusValue=" + an() + ", operatings=" + fn() + ", cameraman=" + Zm() + ")";
    }

    /* JADX INFO: renamed from: x5, reason: from getter */
    public String getEntryRequestConditionStatusValue() {
        return this.entryRequestConditionStatusValue;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ GreetingConditionV5(long j, String str, String str2, String str3, Integer num, String str4, String str5, W w, CameramanConditionV2 cameramanConditionV2, int i, k kVar) {
        this((i & 1) != 0 ? 0L : j, (i & 2) != 0 ? "" : str, (i & 4) != 0 ? null : str2, (i & 8) != 0 ? null : str3, (i & 16) != 0 ? null : num, (i & 32) != 0 ? "NORMAL" : str4, (i & 64) != 0 ? null : str5, (i & 128) != 0 ? new W() : w, (i & 256) != 0 ? null : cameramanConditionV2);
        if (this instanceof o) {
            ((o) this).Ki();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public GreetingConditionV5(long j, String str, String str2, String str3, Integer num, String str4, String str5, W<GreetingOperatingV5> w, CameramanConditionV2 cameramanConditionV2) {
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
        V5(str5);
        m1(w);
        H2(cameramanConditionV2);
    }
}
