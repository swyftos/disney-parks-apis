package jp.tokyodisneyresort.portalapp.domain.data;

import io.realm.AbstractC3465c0;
import io.realm.D1;
import io.realm.W;
import io.realm.internal.o;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p177n6.c;

/* JADX INFO: compiled from: CameramanConditionV2.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0017\b\u0096\b\u0018\u00002\u00020\u0001BG\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\r\"\u0004\b\u0019\u0010\u001aR$\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u0017\u001a\u0004\b\u001c\u0010\r\"\u0004\b\u001d\u0010\u001aR$\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u0017\u001a\u0004\b\u001f\u0010\r\"\u0004\b \u0010\u001aR$\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b!\u0010\u0017\u001a\u0004\b\"\u0010\r\"\u0004\b#\u0010\u001aR(\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)¨\u0006*"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/data/CameramanConditionV2;", "Lio/realm/c0;", "", "facilityStatusValue", "facilityStatusMessage", "facilityPhotoStatusValue", "facilityPhotoStatusMessage", "Lio/realm/W;", "Ljp/tokyodisneyresort/portalapp/domain/data/CameramanOperatingV2;", "operatings", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lio/realm/W;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "In", "setFacilityStatusValue", "(Ljava/lang/String;)V", "b", "Hn", "setFacilityStatusMessage", "c", "Gn", "setFacilityPhotoStatusValue", "d", "Fn", "setFacilityPhotoStatusMessage", "e", "Lio/realm/W;", "Jn", "()Lio/realm/W;", "setOperatings", "(Lio/realm/W;)V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class CameramanConditionV2 extends AbstractC3465c0 implements D1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @c("facilityStatus")
    private String facilityStatusValue;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @c("facilityStatusMessage")
    private String facilityStatusMessage;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @c("facilityPhotoStatus")
    private String facilityPhotoStatusValue;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @c("facilityPhotoStatusMessage")
    private String facilityPhotoStatusMessage;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @c("operatings")
    private W<CameramanOperatingV2> operatings;

    /* JADX WARN: Multi-variable type inference failed */
    public CameramanConditionV2() {
        this(null, null, null, null, null, 31, null);
        if (this instanceof o) {
            ((o) this).jj();
        }
    }

    public String Fn() {
        return getFacilityPhotoStatusMessage();
    }

    public String Gn() {
        return getFacilityPhotoStatusValue();
    }

    public String Hn() {
        return getFacilityStatusMessage();
    }

    public String In() {
        return getFacilityStatusValue();
    }

    public W<CameramanOperatingV2> Jn() {
        return getOperatings();
    }

    /* JADX INFO: renamed from: Z0, reason: from getter */
    public String getFacilityStatusMessage() {
        return this.facilityStatusMessage;
    }

    /* JADX INFO: renamed from: a1, reason: from getter */
    public String getFacilityStatusValue() {
        return this.facilityStatusValue;
    }

    /* JADX INFO: renamed from: al, reason: from getter */
    public String getFacilityPhotoStatusMessage() {
        return this.facilityPhotoStatusMessage;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CameramanConditionV2)) {
            return false;
        }
        CameramanConditionV2 cameramanConditionV2 = (CameramanConditionV2) other;
        return C4448t.a(In(), cameramanConditionV2.In()) && C4448t.a(Hn(), cameramanConditionV2.Hn()) && C4448t.a(Gn(), cameramanConditionV2.Gn()) && C4448t.a(Fn(), cameramanConditionV2.Fn()) && C4448t.a(Jn(), cameramanConditionV2.Jn());
    }

    public void g7(String str) {
        this.facilityPhotoStatusMessage = str;
    }

    public int hashCode() {
        return ((((((((In() == null ? 0 : In().hashCode()) * 31) + (Hn() == null ? 0 : Hn().hashCode())) * 31) + (Gn() == null ? 0 : Gn().hashCode())) * 31) + (Fn() != null ? Fn().hashCode() : 0)) * 31) + Jn().hashCode();
    }

    public void j1(String str) {
        this.facilityStatusValue = str;
    }

    /* JADX INFO: renamed from: k1, reason: from getter */
    public W getOperatings() {
        return this.operatings;
    }

    public void ki(String str) {
        this.facilityPhotoStatusValue = str;
    }

    public void m1(W w10) {
        this.operatings = w10;
    }

    public void n1(String str) {
        this.facilityStatusMessage = str;
    }

    public String toString() {
        return "CameramanConditionV2(facilityStatusValue=" + In() + ", facilityStatusMessage=" + Hn() + ", facilityPhotoStatusValue=" + Gn() + ", facilityPhotoStatusMessage=" + Fn() + ", operatings=" + Jn() + ")";
    }

    /* JADX INFO: renamed from: vc, reason: from getter */
    public String getFacilityPhotoStatusValue() {
        return this.facilityPhotoStatusValue;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ CameramanConditionV2(String str, String str2, String str3, String str4, W w10, int i10, C4440k c4440k) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3, (i10 & 8) != 0 ? null : str4, (i10 & 16) != 0 ? new W() : w10);
        if (this instanceof o) {
            ((o) this).jj();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public CameramanConditionV2(String str, String str2, String str3, String str4, W<CameramanOperatingV2> operatings) {
        C4448t.f(operatings, "operatings");
        if (this instanceof o) {
            ((o) this).jj();
        }
        j1(str);
        n1(str2);
        ki(str3);
        g7(str4);
        m1(operatings);
    }
}
