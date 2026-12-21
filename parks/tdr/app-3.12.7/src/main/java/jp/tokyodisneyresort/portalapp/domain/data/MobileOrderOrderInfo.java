package jp.tokyodisneyresort.portalapp.domain.data;

import io.realm.AbstractC3465c0;
import io.realm.K2;
import io.realm.internal.o;
import java.util.Date;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p177n6.c;

/* JADX INFO: compiled from: MobileOrderOrderInfo.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b!\b\u0096\b\u0018\u00002\u00020\u0001BM\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0002\u0012\b\b\u0002\u0010\n\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0002¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\u00072\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\"\u0010\u0003\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u000f\"\u0004\b\u001a\u0010\u001bR\"\u0010\u0005\u001a\u00020\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\"\u0010\u0006\u001a\u00020\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\"\u0010\u001d\u001a\u0004\b#\u0010\u001f\"\u0004\b$\u0010!R\"\u0010\b\u001a\u00020\u00078\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\"\u0010\t\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b+\u0010\u0018\u001a\u0004\b,\u0010\u000f\"\u0004\b-\u0010\u001bR\"\u0010\n\u001a\u00020\u00078\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b.\u0010&\u001a\u0004\b/\u0010(\"\u0004\b0\u0010*R\"\u0010\u000b\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b1\u0010\u0018\u001a\u0004\b2\u0010\u000f\"\u0004\b3\u0010\u001b¨\u00064"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/data/MobileOrderOrderInfo;", "Lio/realm/c0;", "", "orderId", "Ljava/util/Date;", "startAt", "endAt", "", "isEnded", "facilityCode", "owner", "url", "<init>", "(Ljava/lang/String;Ljava/util/Date;Ljava/util/Date;ZLjava/lang/String;ZLjava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "Gn", "setOrderId", "(Ljava/lang/String;)V", "b", "Ljava/util/Date;", "Hn", "()Ljava/util/Date;", "setStartAt", "(Ljava/util/Date;)V", "c", "Fn", "setEndAt", "d", "Z", "In", "()Z", "setEnded", "(Z)V", "e", "a4", "setFacilityCode", "f", "getOwner", "setOwner", "g", "i9", "setUrl", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class MobileOrderOrderInfo extends AbstractC3465c0 implements K2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @c("orderId")
    private String orderId;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @c("startAt")
    private Date startAt;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @c("endAt")
    private Date endAt;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @c("isEnded")
    private boolean isEnded;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @c("facilityCode")
    private String facilityCode;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    @c("owner")
    private boolean owner;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    @c("url")
    private String url;

    /* JADX WARN: Multi-variable type inference failed */
    public MobileOrderOrderInfo() {
        this(null, null, null, false, null, false, null, 127, null);
        if (this instanceof o) {
            ((o) this).jj();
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

    public Date Fn() {
        return getEndAt();
    }

    public String Gn() {
        return getOrderId();
    }

    public Date Hn() {
        return getStartAt();
    }

    public void I(boolean z10) {
        this.owner = z10;
    }

    public void Ij(String str) {
        this.orderId = str;
    }

    public boolean In() {
        return getIsEnded();
    }

    /* JADX INFO: renamed from: L, reason: from getter */
    public boolean getOwner() {
        return this.owner;
    }

    /* JADX INFO: renamed from: O6, reason: from getter */
    public boolean getIsEnded() {
        return this.isEnded;
    }

    public void Zj(boolean z10) {
        this.isEnded = z10;
    }

    public String a4() {
        return getFacilityCode();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MobileOrderOrderInfo)) {
            return false;
        }
        MobileOrderOrderInfo mobileOrderOrderInfo = (MobileOrderOrderInfo) other;
        return C4448t.a(Gn(), mobileOrderOrderInfo.Gn()) && C4448t.a(Hn(), mobileOrderOrderInfo.Hn()) && C4448t.a(Fn(), mobileOrderOrderInfo.Fn()) && In() == mobileOrderOrderInfo.In() && C4448t.a(a4(), mobileOrderOrderInfo.a4()) && getOwner() == mobileOrderOrderInfo.getOwner() && C4448t.a(i9(), mobileOrderOrderInfo.i9());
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
        return (((((((((((Gn().hashCode() * 31) + Hn().hashCode()) * 31) + Fn().hashCode()) * 31) + Boolean.hashCode(In())) * 31) + a4().hashCode()) * 31) + Boolean.hashCode(getOwner())) * 31) + i9().hashCode();
    }

    public String i9() {
        return getUrl();
    }

    /* JADX INFO: renamed from: jf, reason: from getter */
    public String getOrderId() {
        return this.orderId;
    }

    public String toString() {
        return "MobileOrderOrderInfo(orderId=" + Gn() + ", startAt=" + Hn() + ", endAt=" + Fn() + ", isEnded=" + In() + ", facilityCode=" + a4() + ", owner=" + getOwner() + ", url=" + i9() + ")";
    }

    public void u(String str) {
        this.url = str;
    }

    /* JADX INFO: renamed from: w, reason: from getter */
    public Date getStartAt() {
        return this.startAt;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ MobileOrderOrderInfo(String str, Date date, Date date2, boolean z10, String str2, boolean z11, String str3, int i10, C4440k c4440k) {
        this((i10 & 1) != 0 ? "" : str, (i10 & 2) != 0 ? new Date() : date, (i10 & 4) != 0 ? new Date() : date2, (i10 & 8) != 0 ? false : z10, (i10 & 16) != 0 ? "" : str2, (i10 & 32) != 0 ? false : z11, (i10 & 64) != 0 ? "" : str3);
        if (this instanceof o) {
            ((o) this).jj();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public MobileOrderOrderInfo(String orderId, Date startAt, Date endAt, boolean z10, String facilityCode, boolean z11, String url) {
        C4448t.f(orderId, "orderId");
        C4448t.f(startAt, "startAt");
        C4448t.f(endAt, "endAt");
        C4448t.f(facilityCode, "facilityCode");
        C4448t.f(url, "url");
        if (this instanceof o) {
            ((o) this).jj();
        }
        Ij(orderId);
        B(startAt);
        E(endAt);
        Zj(z10);
        g(facilityCode);
        I(z11);
        u(url);
    }
}
