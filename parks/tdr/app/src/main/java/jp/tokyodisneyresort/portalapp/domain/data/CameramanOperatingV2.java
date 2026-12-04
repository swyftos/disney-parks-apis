package jp.tokyodisneyresort.portalapp.domain.data;

import io.realm.AbstractC1490c0;
import io.realm.D1;
import io.realm.internal.o;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.t;
import p050r6.c;

/* JADX INFO: compiled from: CameramanOperatingV2.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b!\b\u0096\b\u0018\u00002\u00020\u0001BU\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\u00052\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\"\u0010\u0003\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\"\u0010\u0004\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u0018\u001a\u0004\b\u001e\u0010\u001a\"\u0004\b\u001f\u0010\u001cR\"\u0010\u0006\u001a\u00020\u00058\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R$\u0010\b\u001a\u0004\u0018\u00010\u00078\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b(\u0010\u000f\"\u0004\b)\u0010*R$\u0010\t\u001a\u0004\u0018\u00010\u00078\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b+\u0010'\u001a\u0004\b,\u0010\u000f\"\u0004\b-\u0010*R$\u0010\n\u001a\u0004\u0018\u00010\u00078\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b.\u0010'\u001a\u0004\b/\u0010\u000f\"\u0004\b0\u0010*R$\u0010\u000b\u001a\u0004\u0018\u00010\u00078\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b1\u0010'\u001a\u0004\b2\u0010\u000f\"\u0004\b3\u0010*¨\u00064"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/data/CameramanOperatingV2;", "Lio/realm/c0;", "Ljava/util/Date;", "startAt", "endAt", "", "isSunset", "", "operatingStatusV2Value", "operatingStatusMessage", "operatingPhotoStatusValue", "operatingPhotoStatusMessage", "<init>", "(Ljava/util/Date;Ljava/util/Date;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/util/Date;", "en", "()Ljava/util/Date;", "setStartAt", "(Ljava/util/Date;)V", "b", "Zm", "setEndAt", "c", "Z", "fn", "()Z", "setSunset", "(Z)V", "d", "Ljava/lang/String;", "dn", "setOperatingStatusV2Value", "(Ljava/lang/String;)V", "e", "cn", "setOperatingStatusMessage", "f", "bn", "setOperatingPhotoStatusValue", "g", "an", "setOperatingPhotoStatusMessage", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class CameramanOperatingV2 extends AbstractC1490c0 implements D1 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @c("startAt")
    private Date startAt;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @c("endAt")
    private Date endAt;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @c("isSunset")
    private boolean isSunset;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @c("operatingStatus")
    private String operatingStatusV2Value;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @c("operatingStatusMessage")
    private String operatingStatusMessage;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @c("operatingPhotoStatus")
    private String operatingPhotoStatusValue;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @c("operatingPhotoStatusMessage")
    private String operatingPhotoStatusMessage;

    /* JADX WARN: Multi-variable type inference failed */
    public CameramanOperatingV2() {
        this(null, null, false, null, null, null, null, 127, null);
        if (this instanceof o) {
            ((o) this).Ki();
        }
    }

    public void B(Date date) {
        this.startAt = date;
    }

    public void Di(String str) {
        this.operatingPhotoStatusValue = str;
    }

    public void E(Date date) {
        this.endAt = date;
    }

    /* JADX INFO: renamed from: F, reason: from getter */
    public Date getEndAt() {
        return this.endAt;
    }

    /* JADX INFO: renamed from: Gj, reason: from getter */
    public String getOperatingPhotoStatusMessage() {
        return this.operatingPhotoStatusMessage;
    }

    /* JADX INFO: renamed from: Mc, reason: from getter */
    public String getOperatingPhotoStatusValue() {
        return this.operatingPhotoStatusValue;
    }

    public void W0(boolean z) {
        this.isSunset = z;
    }

    public void Y0(String str) {
        this.operatingStatusV2Value = str;
    }

    public Date Zm() {
        return getEndAt();
    }

    public String an() {
        return getOperatingPhotoStatusMessage();
    }

    public String bn() {
        return getOperatingPhotoStatusValue();
    }

    /* JADX INFO: renamed from: c0, reason: from getter */
    public boolean getIsSunset() {
        return this.isSunset;
    }

    public String cn() {
        return getOperatingStatusMessage();
    }

    public void dd(String str) {
        this.operatingPhotoStatusMessage = str;
    }

    public String dn() {
        return getOperatingStatusV2Value();
    }

    public void e1(String str) {
        this.operatingStatusMessage = str;
    }

    public Date en() {
        return getStartAt();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CameramanOperatingV2)) {
            return false;
        }
        CameramanOperatingV2 cameramanOperatingV2 = (CameramanOperatingV2) other;
        return t.a(en(), cameramanOperatingV2.en()) && t.a(Zm(), cameramanOperatingV2.Zm()) && fn() == cameramanOperatingV2.fn() && t.a(dn(), cameramanOperatingV2.dn()) && t.a(cn(), cameramanOperatingV2.cn()) && t.a(bn(), cameramanOperatingV2.bn()) && t.a(an(), cameramanOperatingV2.an());
    }

    /* JADX INFO: renamed from: f1, reason: from getter */
    public String getOperatingStatusV2Value() {
        return this.operatingStatusV2Value;
    }

    public boolean fn() {
        return getIsSunset();
    }

    /* JADX INFO: renamed from: h1, reason: from getter */
    public String getOperatingStatusMessage() {
        return this.operatingStatusMessage;
    }

    public int hashCode() {
        return (((((((((((en().hashCode() * 31) + Zm().hashCode()) * 31) + Boolean.hashCode(fn())) * 31) + (dn() == null ? 0 : dn().hashCode())) * 31) + (cn() == null ? 0 : cn().hashCode())) * 31) + (bn() == null ? 0 : bn().hashCode())) * 31) + (an() != null ? an().hashCode() : 0);
    }

    public String toString() {
        return "CameramanOperatingV2(startAt=" + en() + ", endAt=" + Zm() + ", isSunset=" + fn() + ", operatingStatusV2Value=" + dn() + ", operatingStatusMessage=" + cn() + ", operatingPhotoStatusValue=" + bn() + ", operatingPhotoStatusMessage=" + an() + ")";
    }

    /* JADX INFO: renamed from: w, reason: from getter */
    public Date getStartAt() {
        return this.startAt;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ CameramanOperatingV2(Date date, Date date2, boolean z, String str, String str2, String str3, String str4, int i, k kVar) {
        this((i & 1) != 0 ? new Date() : date, (i & 2) != 0 ? new Date() : date2, (i & 4) != 0 ? false : z, (i & 8) != 0 ? null : str, (i & 16) != 0 ? null : str2, (i & 32) != 0 ? null : str3, (i & 64) != 0 ? null : str4);
        if (this instanceof o) {
            ((o) this).Ki();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public CameramanOperatingV2(Date date, Date date2, boolean z, String str, String str2, String str3, String str4) {
        t.f(date, "startAt");
        t.f(date2, "endAt");
        if (this instanceof o) {
            ((o) this).Ki();
        }
        B(date);
        E(date2);
        W0(z);
        Y0(str);
        e1(str2);
        Di(str3);
        dd(str4);
    }
}
