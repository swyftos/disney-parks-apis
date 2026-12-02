package jp.tokyodisneyresort.portalapp.domain.data;

import io.realm.AbstractC1490c0;
import io.realm.C1;
import io.realm.W;
import io.realm.internal.o;
import kotlin.Metadata;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.t;
import p050r6.c;

/* JADX INFO: compiled from: CameramanConditionV2.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0017\b\u0096\b\u0018\u00002\u00020\u0001BG\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\r\"\u0004\b\u0019\u0010\u001aR$\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u0017\u001a\u0004\b\u001c\u0010\r\"\u0004\b\u001d\u0010\u001aR$\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u0017\u001a\u0004\b\u001f\u0010\r\"\u0004\b \u0010\u001aR$\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b!\u0010\u0017\u001a\u0004\b\"\u0010\r\"\u0004\b#\u0010\u001aR(\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)¨\u0006*"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/data/CameramanConditionV2;", "Lio/realm/c0;", "", "facilityStatusValue", "facilityStatusMessage", "facilityPhotoStatusValue", "facilityPhotoStatusMessage", "Lio/realm/W;", "Ljp/tokyodisneyresort/portalapp/domain/data/CameramanOperatingV2;", "operatings", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lio/realm/W;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "cn", "setFacilityStatusValue", "(Ljava/lang/String;)V", "b", "bn", "setFacilityStatusMessage", "c", "an", "setFacilityPhotoStatusValue", "d", "Zm", "setFacilityPhotoStatusMessage", "e", "Lio/realm/W;", "dn", "()Lio/realm/W;", "setOperatings", "(Lio/realm/W;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class CameramanConditionV2 extends AbstractC1490c0 implements C1 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @c("facilityStatus")
    private String facilityStatusValue;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @c("facilityStatusMessage")
    private String facilityStatusMessage;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @c("facilityPhotoStatus")
    private String facilityPhotoStatusValue;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @c("facilityPhotoStatusMessage")
    private String facilityPhotoStatusMessage;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @c("operatings")
    private W<CameramanOperatingV2> operatings;

    /* JADX WARN: Multi-variable type inference failed */
    public CameramanConditionV2() {
        this(null, null, null, null, null, 31, null);
        if (this instanceof o) {
            ((o) this).Ki();
        }
    }

    public void Oh(String str) {
        this.facilityPhotoStatusValue = str;
    }

    /* JADX INFO: renamed from: Z0, reason: from getter */
    public String getFacilityStatusMessage() {
        return this.facilityStatusMessage;
    }

    public String Zm() {
        return getFacilityPhotoStatusMessage();
    }

    /* JADX INFO: renamed from: a1, reason: from getter */
    public String getFacilityStatusValue() {
        return this.facilityStatusValue;
    }

    public String an() {
        return getFacilityPhotoStatusValue();
    }

    public String bn() {
        return getFacilityStatusMessage();
    }

    public String cn() {
        return getFacilityStatusValue();
    }

    public W<CameramanOperatingV2> dn() {
        return getOperatings();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CameramanConditionV2)) {
            return false;
        }
        CameramanConditionV2 cameramanConditionV2 = (CameramanConditionV2) other;
        return t.a(cn(), cameramanConditionV2.cn()) && t.a(bn(), cameramanConditionV2.bn()) && t.a(an(), cameramanConditionV2.an()) && t.a(Zm(), cameramanConditionV2.Zm()) && t.a(dn(), cameramanConditionV2.dn());
    }

    public void f7(String str) {
        this.facilityPhotoStatusMessage = str;
    }

    public int hashCode() {
        return ((((((((cn() == null ? 0 : cn().hashCode()) * 31) + (bn() == null ? 0 : bn().hashCode())) * 31) + (an() == null ? 0 : an().hashCode())) * 31) + (Zm() != null ? Zm().hashCode() : 0)) * 31) + dn().hashCode();
    }

    public void j1(String str) {
        this.facilityStatusValue = str;
    }

    /* JADX INFO: renamed from: jc, reason: from getter */
    public String getFacilityPhotoStatusValue() {
        return this.facilityPhotoStatusValue;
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
        return "CameramanConditionV2(facilityStatusValue=" + cn() + ", facilityStatusMessage=" + bn() + ", facilityPhotoStatusValue=" + an() + ", facilityPhotoStatusMessage=" + Zm() + ", operatings=" + dn() + ")";
    }

    /* JADX INFO: renamed from: zk, reason: from getter */
    public String getFacilityPhotoStatusMessage() {
        return this.facilityPhotoStatusMessage;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ CameramanConditionV2(String str, String str2, String str3, String str4, W w, int i, k kVar) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : str4, (i & 16) != 0 ? new W() : w);
        if (this instanceof o) {
            ((o) this).Ki();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public CameramanConditionV2(String str, String str2, String str3, String str4, W<CameramanOperatingV2> w) {
        t.f(w, "operatings");
        if (this instanceof o) {
            ((o) this).Ki();
        }
        j1(str);
        n1(str2);
        Oh(str3);
        f7(str4);
        m1(w);
    }
}
