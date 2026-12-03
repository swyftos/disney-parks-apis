package jp.tokyodisneyresort.portalapp.domain.data;

import O7.L;
import io.realm.AbstractC1490c0;
import io.realm.X3;
import io.realm.internal.o;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.t;
import p050r6.c;

/* JADX INFO: compiled from: SnapPhotoOperatingV5.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0096\b\u0018\u00002\u00020\u0001B=\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00052\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\"\u0010\u0003\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\"\u0010\u0004\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u0016\u001a\u0004\b\u001c\u0010\u0018\"\u0004\b\u001d\u0010\u001aR\"\u0010\u0006\u001a\u00020\u00058\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R$\u0010\b\u001a\u0004\u0018\u00010\u00078\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010\r\"\u0004\b'\u0010(R$\u0010\t\u001a\u0004\u0018\u00010\u00078\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b)\u0010%\u001a\u0004\b*\u0010\r\"\u0004\b+\u0010(R(\u00102\u001a\u0004\u0018\u00010,2\b\u0010-\u001a\u0004\u0018\u00010,8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b.\u0010/\"\u0004\b0\u00101¨\u00063"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/data/SnapPhotoOperatingV5;", "Lio/realm/c0;", "Ljava/util/Date;", "startAt", "endAt", "", "isSunset", "", "operatingStatusV2Value", "operatingStatusMessage", "<init>", "(Ljava/util/Date;Ljava/util/Date;ZLjava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/util/Date;", "dn", "()Ljava/util/Date;", "setStartAt", "(Ljava/util/Date;)V", "b", "Zm", "setEndAt", "c", "Z", "en", "()Z", "setSunset", "(Z)V", "d", "Ljava/lang/String;", "cn", "setOperatingStatusV2Value", "(Ljava/lang/String;)V", "e", "bn", "setOperatingStatusMessage", "LO7/L;", "value", "an", "()LO7/L;", "setOperatingStatus", "(LO7/L;)V", "operatingStatus", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class SnapPhotoOperatingV5 extends AbstractC1490c0 implements X3 {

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

    /* JADX WARN: Multi-variable type inference failed */
    public SnapPhotoOperatingV5() {
        this(null, null, false, null, null, 31, null);
        if (this instanceof o) {
            ((o) this).Ki();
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

    public void W0(boolean z) {
        this.isSunset = z;
    }

    public void Y0(String str) {
        this.operatingStatusV2Value = str;
    }

    public Date Zm() {
        return getEndAt();
    }

    public L an() {
        for (L l : L.values()) {
            if (t.a(l.getValue(), cn())) {
                return l;
            }
        }
        return null;
    }

    public String bn() {
        return getOperatingStatusMessage();
    }

    /* JADX INFO: renamed from: c0, reason: from getter */
    public boolean getIsSunset() {
        return this.isSunset;
    }

    public String cn() {
        return getOperatingStatusV2Value();
    }

    public Date dn() {
        return getStartAt();
    }

    public void e1(String str) {
        this.operatingStatusMessage = str;
    }

    public boolean en() {
        return getIsSunset();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SnapPhotoOperatingV5)) {
            return false;
        }
        SnapPhotoOperatingV5 snapPhotoOperatingV5 = (SnapPhotoOperatingV5) other;
        return t.a(dn(), snapPhotoOperatingV5.dn()) && t.a(Zm(), snapPhotoOperatingV5.Zm()) && en() == snapPhotoOperatingV5.en() && t.a(cn(), snapPhotoOperatingV5.cn()) && t.a(bn(), snapPhotoOperatingV5.bn());
    }

    /* JADX INFO: renamed from: f1, reason: from getter */
    public String getOperatingStatusV2Value() {
        return this.operatingStatusV2Value;
    }

    /* JADX INFO: renamed from: h1, reason: from getter */
    public String getOperatingStatusMessage() {
        return this.operatingStatusMessage;
    }

    public int hashCode() {
        return (((((((dn().hashCode() * 31) + Zm().hashCode()) * 31) + Boolean.hashCode(en())) * 31) + (cn() == null ? 0 : cn().hashCode())) * 31) + (bn() != null ? bn().hashCode() : 0);
    }

    public String toString() {
        return "SnapPhotoOperatingV5(startAt=" + dn() + ", endAt=" + Zm() + ", isSunset=" + en() + ", operatingStatusV2Value=" + cn() + ", operatingStatusMessage=" + bn() + ")";
    }

    /* JADX INFO: renamed from: w, reason: from getter */
    public Date getStartAt() {
        return this.startAt;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ SnapPhotoOperatingV5(Date date, Date date2, boolean z, String str, String str2, int i, k kVar) {
        this((i & 1) != 0 ? new Date() : date, (i & 2) != 0 ? new Date() : date2, (i & 4) != 0 ? false : z, (i & 8) != 0 ? null : str, (i & 16) != 0 ? null : str2);
        if (this instanceof o) {
            ((o) this).Ki();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SnapPhotoOperatingV5(Date date, Date date2, boolean z, String str, String str2) {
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
    }
}
