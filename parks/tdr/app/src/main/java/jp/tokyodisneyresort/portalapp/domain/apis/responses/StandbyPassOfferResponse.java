package jp.tokyodisneyresort.portalapp.domain.apis.responses;

import io.realm.AbstractC1490c0;
import io.realm.InterfaceC1576n1;
import io.realm.W;
import io.realm.internal.o;
import java.util.Date;
import jp.tokyodisneyresort.portalapp.domain.realm.primitives.RealmString;
import kotlin.Metadata;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.t;
import p050r6.c;

/* JADX INFO: compiled from: StandbyPassOfferResponse.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b$\b\u0096\b\u0018\u00002\u00020\u0001BS\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0004\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\b\u0012\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0017\u001a\u00020\u00022\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\"\u0010\u0003\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\"\u0010\u0005\u001a\u00020\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\u0011\"\u0004\b\"\u0010#R\"\u0010\u0006\u001a\u00020\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b$\u0010 \u001a\u0004\b%\u0010\u0011\"\u0004\b&\u0010#R\"\u0010\u0007\u001a\u00020\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b'\u0010 \u001a\u0004\b(\u0010\u0011\"\u0004\b)\u0010#R\"\u0010\t\u001a\u00020\b8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R\"\u0010\n\u001a\u00020\b8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b0\u0010+\u001a\u0004\b1\u0010-\"\u0004\b2\u0010/R(\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b3\u00104\u001a\u0004\b5\u00106\"\u0004\b7\u00108¨\u00069"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/apis/responses/StandbyPassOfferResponse;", "Lio/realm/c0;", "", "hasOfferChanged", "", "requestId", "facilityCode", "offerId", "Ljava/util/Date;", "startAt", "endAt", "Lio/realm/W;", "Ljp/tokyodisneyresort/portalapp/domain/realm/primitives/RealmString;", "conflicts", "<init>", "(ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Date;Ljava/util/Date;Lio/realm/W;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Z", "bn", "()Z", "setHasOfferChanged", "(Z)V", "b", "Ljava/lang/String;", "dn", "setRequestId", "(Ljava/lang/String;)V", "c", "a4", "setFacilityCode", "d", "cn", "setOfferId", "e", "Ljava/util/Date;", "en", "()Ljava/util/Date;", "setStartAt", "(Ljava/util/Date;)V", "f", "an", "setEndAt", "g", "Lio/realm/W;", "Zm", "()Lio/realm/W;", "setConflicts", "(Lio/realm/W;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class StandbyPassOfferResponse extends AbstractC1490c0 implements InterfaceC1576n1 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @c("hasOfferChanged")
    private boolean hasOfferChanged;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @c("requestId")
    private String requestId;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @c("facilityCode")
    private String facilityCode;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @c("offerId")
    private String offerId;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @c("startAt")
    private Date startAt;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @c("endAt")
    private Date endAt;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @c("conflicts")
    private W<RealmString> conflicts;

    /* JADX WARN: Multi-variable type inference failed */
    public StandbyPassOfferResponse() {
        this(false, null, null, null, null, null, null, 127, null);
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

    public void Km(String str) {
        this.requestId = str;
    }

    public void X0(String str) {
        this.offerId = str;
    }

    /* JADX INFO: renamed from: X3, reason: from getter */
    public boolean getHasOfferChanged() {
        return this.hasOfferChanged;
    }

    public W<RealmString> Zm() {
        return getConflicts();
    }

    public String a4() {
        return getFacilityCode();
    }

    public Date an() {
        return getEndAt();
    }

    public boolean bn() {
        return getHasOfferChanged();
    }

    public String cn() {
        return getOfferId();
    }

    public String dn() {
        return getRequestId();
    }

    public Date en() {
        return getStartAt();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StandbyPassOfferResponse)) {
            return false;
        }
        StandbyPassOfferResponse standbyPassOfferResponse = (StandbyPassOfferResponse) other;
        return bn() == standbyPassOfferResponse.bn() && t.a(dn(), standbyPassOfferResponse.dn()) && t.a(a4(), standbyPassOfferResponse.a4()) && t.a(cn(), standbyPassOfferResponse.cn()) && t.a(en(), standbyPassOfferResponse.en()) && t.a(an(), standbyPassOfferResponse.an()) && t.a(Zm(), standbyPassOfferResponse.Zm());
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public String getFacilityCode() {
        return this.facilityCode;
    }

    public void g(String str) {
        this.facilityCode = str;
    }

    public int hashCode() {
        return (((((((((((Boolean.hashCode(bn()) * 31) + dn().hashCode()) * 31) + a4().hashCode()) * 31) + cn().hashCode()) * 31) + en().hashCode()) * 31) + an().hashCode()) * 31) + Zm().hashCode();
    }

    /* JADX INFO: renamed from: p1, reason: from getter */
    public String getOfferId() {
        return this.offerId;
    }

    public void s3(boolean z) {
        this.hasOfferChanged = z;
    }

    public void t2(W w) {
        this.conflicts = w;
    }

    /* JADX INFO: renamed from: tb, reason: from getter */
    public String getRequestId() {
        return this.requestId;
    }

    public String toString() {
        return "StandbyPassOfferResponse(hasOfferChanged=" + bn() + ", requestId=" + dn() + ", facilityCode=" + a4() + ", offerId=" + cn() + ", startAt=" + en() + ", endAt=" + an() + ", conflicts=" + Zm() + ")";
    }

    /* JADX INFO: renamed from: w, reason: from getter */
    public Date getStartAt() {
        return this.startAt;
    }

    /* JADX INFO: renamed from: w2, reason: from getter */
    public W getConflicts() {
        return this.conflicts;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ StandbyPassOfferResponse(boolean z, String str, String str2, String str3, Date date, Date date2, W w, int i, k kVar) {
        this((i & 1) != 0 ? false : z, (i & 2) != 0 ? "" : str, (i & 4) != 0 ? "" : str2, (i & 8) != 0 ? "" : str3, (i & 16) != 0 ? new Date() : date, (i & 32) != 0 ? new Date() : date2, (i & 64) != 0 ? new W() : w);
        if (this instanceof o) {
            ((o) this).Ki();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public StandbyPassOfferResponse(boolean z, String str, String str2, String str3, Date date, Date date2, W<RealmString> w) {
        t.f(str, "requestId");
        t.f(str2, "facilityCode");
        t.f(str3, "offerId");
        t.f(date, "startAt");
        t.f(date2, "endAt");
        t.f(w, "conflicts");
        if (this instanceof o) {
            ((o) this).Ki();
        }
        s3(z);
        Km(str);
        g(str2);
        X0(str3);
        B(date);
        E(date2);
        t2(w);
    }
}
