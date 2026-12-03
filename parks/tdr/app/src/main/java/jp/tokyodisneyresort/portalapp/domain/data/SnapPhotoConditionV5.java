package jp.tokyodisneyresort.portalapp.domain.data;

import O7.E0;
import O7.EnumC0723o;
import io.realm.AbstractC1490c0;
import io.realm.W;
import io.realm.W3;
import io.realm.internal.o;
import kotlin.Metadata;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.t;
import p050r6.c;

/* JADX INFO: compiled from: SnapPhotoConditionV5.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b(\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0096\b\u0018\u00002\u00020\u00012\u00020\u0002Be\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0005\u0012\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0002HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\"\u0010\u0004\u001a\u00020\u00038\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\"\u0010\u0006\u001a\u00020\u00058\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010\u0014\"\u0004\b$\u0010%R$\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b&\u0010\"\u001a\u0004\b'\u0010\u0014\"\u0004\b(\u0010%R$\u0010\b\u001a\u0004\u0018\u00010\u00058\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b)\u0010\"\u001a\u0004\b*\u0010\u0014\"\u0004\b+\u0010%R$\u0010\n\u001a\u0004\u0018\u00010\t8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R\"\u0010\u000b\u001a\u00020\u00058\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b2\u0010\"\u001a\u0004\b3\u0010\u0014\"\u0004\b4\u0010%R(\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b5\u00106\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R$\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@R(\u0010G\u001a\u0004\u0018\u00010A2\b\u0010B\u001a\u0004\u0018\u00010A8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bC\u0010D\"\u0004\bE\u0010FR(\u0010M\u001a\u0004\u0018\u00010H2\b\u0010B\u001a\u0004\u0018\u00010H8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bI\u0010J\"\u0004\bK\u0010L¨\u0006N"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/data/SnapPhotoConditionV5;", "Lio/realm/c0;", "", "", "id", "", "facilityCode", "facilityStatusValue", "facilityStatusMessage", "", "standbyTime", "standbyTimeDisplayTypeValue", "Lio/realm/W;", "Ljp/tokyodisneyresort/portalapp/domain/data/SnapPhotoOperatingV5;", "operatings", "Ljp/tokyodisneyresort/portalapp/domain/data/CameramanConditionV2;", "cameraman", "<init>", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Lio/realm/W;Ljp/tokyodisneyresort/portalapp/domain/data/CameramanConditionV2;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "J", "getId", "()J", "setId", "(J)V", "b", "Ljava/lang/String;", "a4", "setFacilityCode", "(Ljava/lang/String;)V", "c", "cn", "setFacilityStatusValue", "d", "bn", "setFacilityStatusMessage", "e", "Ljava/lang/Integer;", "en", "()Ljava/lang/Integer;", "setStandbyTime", "(Ljava/lang/Integer;)V", "f", "gn", "setStandbyTimeDisplayTypeValue", "g", "Lio/realm/W;", "dn", "()Lio/realm/W;", "setOperatings", "(Lio/realm/W;)V", "h", "Ljp/tokyodisneyresort/portalapp/domain/data/CameramanConditionV2;", "Zm", "()Ljp/tokyodisneyresort/portalapp/domain/data/CameramanConditionV2;", "setCameraman", "(Ljp/tokyodisneyresort/portalapp/domain/data/CameramanConditionV2;)V", "LO7/o;", "value", "an", "()LO7/o;", "setFacilityStatus", "(LO7/o;)V", "facilityStatus", "LO7/E0;", "fn", "()LO7/E0;", "setStandbyTimeDisplayType", "(LO7/E0;)V", "standbyTimeDisplayType", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class SnapPhotoConditionV5 extends AbstractC1490c0 implements W3 {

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
    @c("operatings")
    private W<SnapPhotoOperatingV5> operatings;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @c("cameraman")
    private CameramanConditionV2 cameraman;

    /* JADX WARN: Multi-variable type inference failed */
    public SnapPhotoConditionV5() {
        this(0L, null, null, null, null, null, null, null, 255, null);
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

    public String cn() {
        return getFacilityStatusValue();
    }

    public void d(long j) {
        this.id = j;
    }

    public W<SnapPhotoOperatingV5> dn() {
        return getOperatings();
    }

    public Integer en() {
        return getStandbyTime();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SnapPhotoConditionV5)) {
            return false;
        }
        SnapPhotoConditionV5 snapPhotoConditionV5 = (SnapPhotoConditionV5) other;
        return getId() == snapPhotoConditionV5.getId() && t.a(a4(), snapPhotoConditionV5.a4()) && t.a(cn(), snapPhotoConditionV5.cn()) && t.a(bn(), snapPhotoConditionV5.bn()) && t.a(en(), snapPhotoConditionV5.en()) && t.a(gn(), snapPhotoConditionV5.gn()) && t.a(dn(), snapPhotoConditionV5.dn()) && t.a(Zm(), snapPhotoConditionV5.Zm());
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public String getFacilityCode() {
        return this.facilityCode;
    }

    public E0 fn() {
        for (E0 e0 : E0.values()) {
            if (t.a(e0.getValue(), gn())) {
                return e0;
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
        return getStandbyTimeDisplayTypeValue();
    }

    public int hashCode() {
        return (((((((((((((Long.hashCode(getId()) * 31) + a4().hashCode()) * 31) + (cn() == null ? 0 : cn().hashCode())) * 31) + (bn() == null ? 0 : bn().hashCode())) * 31) + (en() == null ? 0 : en().hashCode())) * 31) + gn().hashCode()) * 31) + dn().hashCode()) * 31) + (Zm() != null ? Zm().hashCode() : 0);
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
        return "SnapPhotoConditionV5(id=" + getId() + ", facilityCode=" + a4() + ", facilityStatusValue=" + cn() + ", facilityStatusMessage=" + bn() + ", standbyTime=" + en() + ", standbyTimeDisplayTypeValue=" + gn() + ", operatings=" + dn() + ", cameraman=" + Zm() + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ SnapPhotoConditionV5(long j, String str, String str2, String str3, Integer num, String str4, W w, CameramanConditionV2 cameramanConditionV2, int i, k kVar) {
        this((i & 1) != 0 ? 0L : j, (i & 2) != 0 ? "" : str, (i & 4) != 0 ? null : str2, (i & 8) != 0 ? null : str3, (i & 16) != 0 ? null : num, (i & 32) != 0 ? "NORMAL" : str4, (i & 64) != 0 ? new W() : w, (i & 128) != 0 ? null : cameramanConditionV2);
        if (this instanceof o) {
            ((o) this).Ki();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SnapPhotoConditionV5(long j, String str, String str2, String str3, Integer num, String str4, W<SnapPhotoOperatingV5> w, CameramanConditionV2 cameramanConditionV2) {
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
        m1(w);
        H2(cameramanConditionV2);
    }
}
