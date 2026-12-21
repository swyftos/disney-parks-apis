package jp.tokyodisneyresort.portalapp.domain.apis.responses;

import io.realm.AbstractC3465c0;
import io.realm.InterfaceC3502i1;
import io.realm.internal.o;
import java.util.Date;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p177n6.c;

/* JADX INFO: compiled from: SbpAttractionOffersResponse.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u001b\b\u0096\b\u0018\u00002\u00020\u0001B9\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00022\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\"\u0010\u0003\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\"\u0010\u0005\u001a\u00020\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\r\"\u0004\b\u001e\u0010\u001fR\"\u0010\u0006\u001a\u00020\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b \u0010\u001c\u001a\u0004\b!\u0010\r\"\u0004\b\"\u0010\u001fR\"\u0010\b\u001a\u00020\u00078\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\"\u0010\t\u001a\u00020\u00078\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b)\u0010$\u001a\u0004\b*\u0010&\"\u0004\b+\u0010(¨\u0006,"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/apis/responses/SbpAttractionOffersResponse;", "Lio/realm/c0;", "", "hasOfferChanged", "", "offerId", "facilityCode", "Ljava/util/Date;", "startAt", "endAt", "<init>", "(ZLjava/lang/String;Ljava/lang/String;Ljava/util/Date;Ljava/util/Date;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Z", "Gn", "()Z", "setHasOfferChanged", "(Z)V", "b", "Ljava/lang/String;", "Hn", "setOfferId", "(Ljava/lang/String;)V", "c", "a4", "setFacilityCode", "d", "Ljava/util/Date;", "In", "()Ljava/util/Date;", "setStartAt", "(Ljava/util/Date;)V", "e", "Fn", "setEndAt", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class SbpAttractionOffersResponse extends AbstractC3465c0 implements InterfaceC3502i1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @c("hasOfferChanged")
    private boolean hasOfferChanged;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @c("offerId")
    private String offerId;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @c("facilityCode")
    private String facilityCode;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @c("startAt")
    private Date startAt;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @c("endAt")
    private Date endAt;

    /* JADX WARN: Multi-variable type inference failed */
    public SbpAttractionOffersResponse() {
        this(false, null, null, null, null, 31, null);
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

    public boolean Gn() {
        return getHasOfferChanged();
    }

    public String Hn() {
        return getOfferId();
    }

    public Date In() {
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
        if (!(other instanceof SbpAttractionOffersResponse)) {
            return false;
        }
        SbpAttractionOffersResponse sbpAttractionOffersResponse = (SbpAttractionOffersResponse) other;
        return Gn() == sbpAttractionOffersResponse.Gn() && C4448t.a(Hn(), sbpAttractionOffersResponse.Hn()) && C4448t.a(a4(), sbpAttractionOffersResponse.a4()) && C4448t.a(In(), sbpAttractionOffersResponse.In()) && C4448t.a(Fn(), sbpAttractionOffersResponse.Fn());
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public String getFacilityCode() {
        return this.facilityCode;
    }

    public void g(String str) {
        this.facilityCode = str;
    }

    public int hashCode() {
        return (((((((Boolean.hashCode(Gn()) * 31) + Hn().hashCode()) * 31) + a4().hashCode()) * 31) + In().hashCode()) * 31) + Fn().hashCode();
    }

    /* JADX INFO: renamed from: p1, reason: from getter */
    public String getOfferId() {
        return this.offerId;
    }

    public void s3(boolean z10) {
        this.hasOfferChanged = z10;
    }

    public String toString() {
        return "SbpAttractionOffersResponse(hasOfferChanged=" + Gn() + ", offerId=" + Hn() + ", facilityCode=" + a4() + ", startAt=" + In() + ", endAt=" + Fn() + ")";
    }

    /* JADX INFO: renamed from: w, reason: from getter */
    public Date getStartAt() {
        return this.startAt;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ SbpAttractionOffersResponse(boolean z10, String str, String str2, Date date, Date date2, int i10, C4440k c4440k) {
        this((i10 & 1) != 0 ? false : z10, (i10 & 2) != 0 ? "" : str, (i10 & 4) != 0 ? "" : str2, (i10 & 8) != 0 ? new Date() : date, (i10 & 16) != 0 ? new Date() : date2);
        if (this instanceof o) {
            ((o) this).jj();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SbpAttractionOffersResponse(boolean z10, String offerId, String facilityCode, Date startAt, Date endAt) {
        C4448t.f(offerId, "offerId");
        C4448t.f(facilityCode, "facilityCode");
        C4448t.f(startAt, "startAt");
        C4448t.f(endAt, "endAt");
        if (this instanceof o) {
            ((o) this).jj();
        }
        s3(z10);
        X0(offerId);
        g(facilityCode);
        B(startAt);
        E(endAt);
    }
}
