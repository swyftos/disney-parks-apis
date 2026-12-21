package jp.tokyodisneyresort.portalapp.domain.apis.responses;

import io.realm.AbstractC3465c0;
import io.realm.InterfaceC3551n1;
import io.realm.W;
import io.realm.internal.o;
import java.util.Date;
import jp.tokyodisneyresort.portalapp.domain.realm.primitives.RealmString;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p177n6.c;

/* JADX INFO: compiled from: StandbyPassOfferResponse.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b$\b\u0096\b\u0018\u00002\u00020\u0001BS\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0004\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\b\u0012\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0017\u001a\u00020\u00022\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\"\u0010\u0003\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\"\u0010\u0005\u001a\u00020\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\u0011\"\u0004\b\"\u0010#R\"\u0010\u0006\u001a\u00020\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b$\u0010 \u001a\u0004\b%\u0010\u0011\"\u0004\b&\u0010#R\"\u0010\u0007\u001a\u00020\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b'\u0010 \u001a\u0004\b(\u0010\u0011\"\u0004\b)\u0010#R\"\u0010\t\u001a\u00020\b8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R\"\u0010\n\u001a\u00020\b8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b0\u0010+\u001a\u0004\b1\u0010-\"\u0004\b2\u0010/R(\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b3\u00104\u001a\u0004\b5\u00106\"\u0004\b7\u00108¨\u00069"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/apis/responses/StandbyPassOfferResponse;", "Lio/realm/c0;", "", "hasOfferChanged", "", "requestId", "facilityCode", "offerId", "Ljava/util/Date;", "startAt", "endAt", "Lio/realm/W;", "Ljp/tokyodisneyresort/portalapp/domain/realm/primitives/RealmString;", "conflicts", "<init>", "(ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Date;Ljava/util/Date;Lio/realm/W;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Z", "Hn", "()Z", "setHasOfferChanged", "(Z)V", "b", "Ljava/lang/String;", "Jn", "setRequestId", "(Ljava/lang/String;)V", "c", "a4", "setFacilityCode", "d", "In", "setOfferId", "e", "Ljava/util/Date;", "Kn", "()Ljava/util/Date;", "setStartAt", "(Ljava/util/Date;)V", "f", "Gn", "setEndAt", "g", "Lio/realm/W;", "Fn", "()Lio/realm/W;", "setConflicts", "(Lio/realm/W;)V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class StandbyPassOfferResponse extends AbstractC3465c0 implements InterfaceC3551n1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @c("hasOfferChanged")
    private boolean hasOfferChanged;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @c("requestId")
    private String requestId;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @c("facilityCode")
    private String facilityCode;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @c("offerId")
    private String offerId;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @c("startAt")
    private Date startAt;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    @c("endAt")
    private Date endAt;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    @c("conflicts")
    private W<RealmString> conflicts;

    /* JADX WARN: Multi-variable type inference failed */
    public StandbyPassOfferResponse() {
        this(false, null, null, null, null, null, null, 127, null);
        if (this instanceof o) {
            ((o) this).jj();
        }
    }

    public void B(Date date) {
        this.startAt = date;
    }

    /* JADX INFO: renamed from: Db, reason: from getter */
    public String getRequestId() {
        return this.requestId;
    }

    public void E(Date date) {
        this.endAt = date;
    }

    /* JADX INFO: renamed from: F, reason: from getter */
    public Date getEndAt() {
        return this.endAt;
    }

    public W<RealmString> Fn() {
        return getConflicts();
    }

    public Date Gn() {
        return getEndAt();
    }

    public boolean Hn() {
        return getHasOfferChanged();
    }

    public String In() {
        return getOfferId();
    }

    public String Jn() {
        return getRequestId();
    }

    public Date Kn() {
        return getStartAt();
    }

    public void X0(String str) {
        this.offerId = str;
    }

    /* JADX INFO: renamed from: X3, reason: from getter */
    public boolean getHasOfferChanged() {
        return this.hasOfferChanged;
    }

    public String a4() {
        return getFacilityCode();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StandbyPassOfferResponse)) {
            return false;
        }
        StandbyPassOfferResponse standbyPassOfferResponse = (StandbyPassOfferResponse) other;
        return Hn() == standbyPassOfferResponse.Hn() && C4448t.a(Jn(), standbyPassOfferResponse.Jn()) && C4448t.a(a4(), standbyPassOfferResponse.a4()) && C4448t.a(In(), standbyPassOfferResponse.In()) && C4448t.a(Kn(), standbyPassOfferResponse.Kn()) && C4448t.a(Gn(), standbyPassOfferResponse.Gn()) && C4448t.a(Fn(), standbyPassOfferResponse.Fn());
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public String getFacilityCode() {
        return this.facilityCode;
    }

    public void g(String str) {
        this.facilityCode = str;
    }

    public int hashCode() {
        return (((((((((((Boolean.hashCode(Hn()) * 31) + Jn().hashCode()) * 31) + a4().hashCode()) * 31) + In().hashCode()) * 31) + Kn().hashCode()) * 31) + Gn().hashCode()) * 31) + Fn().hashCode();
    }

    /* JADX INFO: renamed from: p1, reason: from getter */
    public String getOfferId() {
        return this.offerId;
    }

    public void qn(String str) {
        this.requestId = str;
    }

    public void s3(boolean z10) {
        this.hasOfferChanged = z10;
    }

    public void t2(W w10) {
        this.conflicts = w10;
    }

    public String toString() {
        return "StandbyPassOfferResponse(hasOfferChanged=" + Hn() + ", requestId=" + Jn() + ", facilityCode=" + a4() + ", offerId=" + In() + ", startAt=" + Kn() + ", endAt=" + Gn() + ", conflicts=" + Fn() + ")";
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
    public /* synthetic */ StandbyPassOfferResponse(boolean z10, String str, String str2, String str3, Date date, Date date2, W w10, int i10, C4440k c4440k) {
        this((i10 & 1) != 0 ? false : z10, (i10 & 2) != 0 ? "" : str, (i10 & 4) != 0 ? "" : str2, (i10 & 8) != 0 ? "" : str3, (i10 & 16) != 0 ? new Date() : date, (i10 & 32) != 0 ? new Date() : date2, (i10 & 64) != 0 ? new W() : w10);
        if (this instanceof o) {
            ((o) this).jj();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public StandbyPassOfferResponse(boolean z10, String requestId, String facilityCode, String offerId, Date startAt, Date endAt, W<RealmString> conflicts) {
        C4448t.f(requestId, "requestId");
        C4448t.f(facilityCode, "facilityCode");
        C4448t.f(offerId, "offerId");
        C4448t.f(startAt, "startAt");
        C4448t.f(endAt, "endAt");
        C4448t.f(conflicts, "conflicts");
        if (this instanceof o) {
            ((o) this).jj();
        }
        s3(z10);
        qn(requestId);
        g(facilityCode);
        X0(offerId);
        B(startAt);
        E(endAt);
        t2(conflicts);
    }
}
