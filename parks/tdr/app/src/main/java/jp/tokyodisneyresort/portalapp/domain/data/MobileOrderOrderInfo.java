package jp.tokyodisneyresort.portalapp.domain.data;

import io.realm.AbstractC1490c0;
import io.realm.G2;
import io.realm.internal.o;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.t;
import p050r6.c;

/* JADX INFO: compiled from: MobileOrderOrderInfo.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b!\b\u0096\b\u0018\u00002\u00020\u0001BM\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0002\u0012\b\b\u0002\u0010\n\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0002¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\u00072\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\"\u0010\u0003\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u000f\"\u0004\b\u001a\u0010\u001bR\"\u0010\u0005\u001a\u00020\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\"\u0010\u0006\u001a\u00020\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\"\u0010\u001d\u001a\u0004\b#\u0010\u001f\"\u0004\b$\u0010!R\"\u0010\b\u001a\u00020\u00078\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\"\u0010\t\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b+\u0010\u0018\u001a\u0004\b,\u0010\u000f\"\u0004\b-\u0010\u001bR\"\u0010\n\u001a\u00020\u00078\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b.\u0010&\u001a\u0004\b/\u0010(\"\u0004\b0\u0010*R\"\u0010\u000b\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b1\u0010\u0018\u001a\u0004\b2\u0010\u000f\"\u0004\b3\u0010\u001b¨\u00064"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/data/MobileOrderOrderInfo;", "Lio/realm/c0;", "", "orderId", "Ljava/util/Date;", "startAt", "endAt", "", "isEnded", "facilityCode", "owner", "url", "<init>", "(Ljava/lang/String;Ljava/util/Date;Ljava/util/Date;ZLjava/lang/String;ZLjava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "an", "setOrderId", "(Ljava/lang/String;)V", "b", "Ljava/util/Date;", "bn", "()Ljava/util/Date;", "setStartAt", "(Ljava/util/Date;)V", "c", "Zm", "setEndAt", "d", "Z", "cn", "()Z", "setEnded", "(Z)V", "e", "a4", "setFacilityCode", "f", "getOwner", "setOwner", "g", "e9", "setUrl", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class MobileOrderOrderInfo extends AbstractC1490c0 implements G2 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @c("orderId")
    private String orderId;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @c("startAt")
    private Date startAt;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @c("endAt")
    private Date endAt;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @c("isEnded")
    private boolean isEnded;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @c("facilityCode")
    private String facilityCode;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @c("owner")
    private boolean owner;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @c("url")
    private String url;

    /* JADX WARN: Multi-variable type inference failed */
    public MobileOrderOrderInfo() {
        this(null, null, null, false, null, false, null, 127, null);
        if (this instanceof o) {
            ((o) this).Ki();
        }
    }

    /* JADX INFO: renamed from: A, reason: from getter */
    public String getUrl() {
        return this.url;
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

    public void I(boolean z) {
        this.owner = z;
    }

    /* JADX INFO: renamed from: L, reason: from getter */
    public boolean getOwner() {
        return this.owner;
    }

    /* JADX INFO: renamed from: O6, reason: from getter */
    public boolean getIsEnded() {
        return this.isEnded;
    }

    /* JADX INFO: renamed from: Te, reason: from getter */
    public String getOrderId() {
        return this.orderId;
    }

    public Date Zm() {
        return getEndAt();
    }

    public String a4() {
        return getFacilityCode();
    }

    public String an() {
        return getOrderId();
    }

    public Date bn() {
        return getStartAt();
    }

    public boolean cn() {
        return getIsEnded();
    }

    public String e9() {
        return getUrl();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MobileOrderOrderInfo)) {
            return false;
        }
        MobileOrderOrderInfo mobileOrderOrderInfo = (MobileOrderOrderInfo) other;
        return t.a(an(), mobileOrderOrderInfo.an()) && t.a(bn(), mobileOrderOrderInfo.bn()) && t.a(Zm(), mobileOrderOrderInfo.Zm()) && cn() == mobileOrderOrderInfo.cn() && t.a(a4(), mobileOrderOrderInfo.a4()) && getOwner() == mobileOrderOrderInfo.getOwner() && t.a(e9(), mobileOrderOrderInfo.e9());
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public String getFacilityCode() {
        return this.facilityCode;
    }

    public void g(String str) {
        this.facilityCode = str;
    }

    public boolean getOwner() {
        return getOwner();
    }

    public int hashCode() {
        return (((((((((((an().hashCode() * 31) + bn().hashCode()) * 31) + Zm().hashCode()) * 31) + Boolean.hashCode(cn())) * 31) + a4().hashCode()) * 31) + Boolean.hashCode(getOwner())) * 31) + e9().hashCode();
    }

    public void ij(String str) {
        this.orderId = str;
    }

    public String toString() {
        return "MobileOrderOrderInfo(orderId=" + an() + ", startAt=" + bn() + ", endAt=" + Zm() + ", isEnded=" + cn() + ", facilityCode=" + a4() + ", owner=" + getOwner() + ", url=" + e9() + ")";
    }

    public void u(String str) {
        this.url = str;
    }

    /* JADX INFO: renamed from: w, reason: from getter */
    public Date getStartAt() {
        return this.startAt;
    }

    public void zj(boolean z) {
        this.isEnded = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ MobileOrderOrderInfo(String str, Date date, Date date2, boolean z, String str2, boolean z2, String str3, int i, k kVar) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? new Date() : date, (i & 4) != 0 ? new Date() : date2, (i & 8) != 0 ? false : z, (i & 16) != 0 ? "" : str2, (i & 32) != 0 ? false : z2, (i & 64) != 0 ? "" : str3);
        if (this instanceof o) {
            ((o) this).Ki();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public MobileOrderOrderInfo(String str, Date date, Date date2, boolean z, String str2, boolean z2, String str3) {
        t.f(str, "orderId");
        t.f(date, "startAt");
        t.f(date2, "endAt");
        t.f(str2, "facilityCode");
        t.f(str3, "url");
        if (this instanceof o) {
            ((o) this).Ki();
        }
        ij(str);
        B(date);
        E(date2);
        zj(z);
        g(str2);
        I(z2);
        u(str3);
    }
}
