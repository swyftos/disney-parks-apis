package jp.tokyodisneyresort.portalapp.domain.data;

import io.realm.AbstractC3465c0;
import io.realm.E1;
import io.realm.internal.o;
import java.util.Date;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p177n6.c;

/* JADX INFO: compiled from: CameramanOperatingV2.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b!\b\u0096\b\u0018\u00002\u00020\u0001BU\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\u00052\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\"\u0010\u0003\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\"\u0010\u0004\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u0018\u001a\u0004\b\u001e\u0010\u001a\"\u0004\b\u001f\u0010\u001cR\"\u0010\u0006\u001a\u00020\u00058\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R$\u0010\b\u001a\u0004\u0018\u00010\u00078\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b(\u0010\u000f\"\u0004\b)\u0010*R$\u0010\t\u001a\u0004\u0018\u00010\u00078\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b+\u0010'\u001a\u0004\b,\u0010\u000f\"\u0004\b-\u0010*R$\u0010\n\u001a\u0004\u0018\u00010\u00078\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b.\u0010'\u001a\u0004\b/\u0010\u000f\"\u0004\b0\u0010*R$\u0010\u000b\u001a\u0004\u0018\u00010\u00078\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b1\u0010'\u001a\u0004\b2\u0010\u000f\"\u0004\b3\u0010*¨\u00064"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/data/CameramanOperatingV2;", "Lio/realm/c0;", "Ljava/util/Date;", "startAt", "endAt", "", "isSunset", "", "operatingStatusV2Value", "operatingStatusMessage", "operatingPhotoStatusValue", "operatingPhotoStatusMessage", "<init>", "(Ljava/util/Date;Ljava/util/Date;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/util/Date;", "Kn", "()Ljava/util/Date;", "setStartAt", "(Ljava/util/Date;)V", "b", "Fn", "setEndAt", "c", "Z", "Ln", "()Z", "setSunset", "(Z)V", "d", "Ljava/lang/String;", "Jn", "setOperatingStatusV2Value", "(Ljava/lang/String;)V", "e", "In", "setOperatingStatusMessage", "f", "Hn", "setOperatingPhotoStatusValue", "g", "Gn", "setOperatingPhotoStatusMessage", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class CameramanOperatingV2 extends AbstractC3465c0 implements E1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @c("startAt")
    private Date startAt;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @c("endAt")
    private Date endAt;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @c("isSunset")
    private boolean isSunset;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @c("operatingStatus")
    private String operatingStatusV2Value;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @c("operatingStatusMessage")
    private String operatingStatusMessage;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    @c("operatingPhotoStatus")
    private String operatingPhotoStatusValue;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    @c("operatingPhotoStatusMessage")
    private String operatingPhotoStatusMessage;

    /* JADX WARN: Multi-variable type inference failed */
    public CameramanOperatingV2() {
        this(null, null, false, null, null, null, null, 127, null);
        if (this instanceof o) {
            ((o) this).jj();
        }
    }

    public void B(Date date) {
        this.startAt = date;
    }

    public void E(Date date) {
        this.endAt = date;
    }

    /* JADX INFO: renamed from: F, reason: from getter */
    public Date getEndAt() {
        return this.endAt;
    }

    public Date Fn() {
        return getEndAt();
    }

    public String Gn() {
        return getOperatingPhotoStatusMessage();
    }

    public String Hn() {
        return getOperatingPhotoStatusValue();
    }

    public String In() {
        return getOperatingStatusMessage();
    }

    public String Jn() {
        return getOperatingStatusV2Value();
    }

    public Date Kn() {
        return getStartAt();
    }

    public boolean Ln() {
        return getIsSunset();
    }

    public void W0(boolean z10) {
        this.isSunset = z10;
    }

    public void Y0(String str) {
        this.operatingStatusV2Value = str;
    }

    /* JADX INFO: renamed from: Zc, reason: from getter */
    public String getOperatingPhotoStatusValue() {
        return this.operatingPhotoStatusValue;
    }

    public void bj(String str) {
        this.operatingPhotoStatusValue = str;
    }

    /* JADX INFO: renamed from: c0, reason: from getter */
    public boolean getIsSunset() {
        return this.isSunset;
    }

    public void e1(String str) {
        this.operatingStatusMessage = str;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CameramanOperatingV2)) {
            return false;
        }
        CameramanOperatingV2 cameramanOperatingV2 = (CameramanOperatingV2) other;
        return C4448t.a(Kn(), cameramanOperatingV2.Kn()) && C4448t.a(Fn(), cameramanOperatingV2.Fn()) && Ln() == cameramanOperatingV2.Ln() && C4448t.a(Jn(), cameramanOperatingV2.Jn()) && C4448t.a(In(), cameramanOperatingV2.In()) && C4448t.a(Hn(), cameramanOperatingV2.Hn()) && C4448t.a(Gn(), cameramanOperatingV2.Gn());
    }

    /* JADX INFO: renamed from: f1, reason: from getter */
    public String getOperatingStatusV2Value() {
        return this.operatingStatusV2Value;
    }

    /* JADX INFO: renamed from: gk, reason: from getter */
    public String getOperatingPhotoStatusMessage() {
        return this.operatingPhotoStatusMessage;
    }

    /* JADX INFO: renamed from: h1, reason: from getter */
    public String getOperatingStatusMessage() {
        return this.operatingStatusMessage;
    }

    public int hashCode() {
        return (((((((((((Kn().hashCode() * 31) + Fn().hashCode()) * 31) + Boolean.hashCode(Ln())) * 31) + (Jn() == null ? 0 : Jn().hashCode())) * 31) + (In() == null ? 0 : In().hashCode())) * 31) + (Hn() == null ? 0 : Hn().hashCode())) * 31) + (Gn() != null ? Gn().hashCode() : 0);
    }

    public void rd(String str) {
        this.operatingPhotoStatusMessage = str;
    }

    public String toString() {
        return "CameramanOperatingV2(startAt=" + Kn() + ", endAt=" + Fn() + ", isSunset=" + Ln() + ", operatingStatusV2Value=" + Jn() + ", operatingStatusMessage=" + In() + ", operatingPhotoStatusValue=" + Hn() + ", operatingPhotoStatusMessage=" + Gn() + ")";
    }

    /* JADX INFO: renamed from: w, reason: from getter */
    public Date getStartAt() {
        return this.startAt;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ CameramanOperatingV2(Date date, Date date2, boolean z10, String str, String str2, String str3, String str4, int i10, C4440k c4440k) {
        this((i10 & 1) != 0 ? new Date() : date, (i10 & 2) != 0 ? new Date() : date2, (i10 & 4) != 0 ? false : z10, (i10 & 8) != 0 ? null : str, (i10 & 16) != 0 ? null : str2, (i10 & 32) != 0 ? null : str3, (i10 & 64) != 0 ? null : str4);
        if (this instanceof o) {
            ((o) this).jj();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public CameramanOperatingV2(Date startAt, Date endAt, boolean z10, String str, String str2, String str3, String str4) {
        C4448t.f(startAt, "startAt");
        C4448t.f(endAt, "endAt");
        if (this instanceof o) {
            ((o) this).jj();
        }
        B(startAt);
        E(endAt);
        W0(z10);
        Y0(str);
        e1(str2);
        bj(str3);
        rd(str4);
    }
}
