package jp.tokyodisneyresort.portalapp.domain.apis.responses;

import io.realm.AbstractC1490c0;
import io.realm.InterfaceC1527i1;
import io.realm.internal.o;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.t;
import p050r6.c;

/* JADX INFO: compiled from: SbpAttractionOffersResponse.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u001b\b\u0096\b\u0018\u00002\u00020\u0001B9\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00022\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\"\u0010\u0003\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\"\u0010\u0005\u001a\u00020\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\r\"\u0004\b\u001e\u0010\u001fR\"\u0010\u0006\u001a\u00020\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b \u0010\u001c\u001a\u0004\b!\u0010\r\"\u0004\b\"\u0010\u001fR\"\u0010\b\u001a\u00020\u00078\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\"\u0010\t\u001a\u00020\u00078\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b)\u0010$\u001a\u0004\b*\u0010&\"\u0004\b+\u0010(¨\u0006,"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/apis/responses/SbpAttractionOffersResponse;", "Lio/realm/c0;", "", "hasOfferChanged", "", "offerId", "facilityCode", "Ljava/util/Date;", "startAt", "endAt", "<init>", "(ZLjava/lang/String;Ljava/lang/String;Ljava/util/Date;Ljava/util/Date;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Z", "an", "()Z", "setHasOfferChanged", "(Z)V", "b", "Ljava/lang/String;", "bn", "setOfferId", "(Ljava/lang/String;)V", "c", "a4", "setFacilityCode", "d", "Ljava/util/Date;", "cn", "()Ljava/util/Date;", "setStartAt", "(Ljava/util/Date;)V", "e", "Zm", "setEndAt", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class SbpAttractionOffersResponse extends AbstractC1490c0 implements InterfaceC1527i1 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @c("hasOfferChanged")
    private boolean hasOfferChanged;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @c("offerId")
    private String offerId;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @c("facilityCode")
    private String facilityCode;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @c("startAt")
    private Date startAt;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @c("endAt")
    private Date endAt;

    /* JADX WARN: Multi-variable type inference failed */
    public SbpAttractionOffersResponse() {
        this(false, null, null, null, null, 31, null);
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

    public void X0(String str) {
        this.offerId = str;
    }

    /* JADX INFO: renamed from: X3, reason: from getter */
    public boolean getHasOfferChanged() {
        return this.hasOfferChanged;
    }

    public Date Zm() {
        return getEndAt();
    }

    public String a4() {
        return getFacilityCode();
    }

    public boolean an() {
        return getHasOfferChanged();
    }

    public String bn() {
        return getOfferId();
    }

    public Date cn() {
        return getStartAt();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SbpAttractionOffersResponse)) {
            return false;
        }
        SbpAttractionOffersResponse sbpAttractionOffersResponse = (SbpAttractionOffersResponse) other;
        return an() == sbpAttractionOffersResponse.an() && t.a(bn(), sbpAttractionOffersResponse.bn()) && t.a(a4(), sbpAttractionOffersResponse.a4()) && t.a(cn(), sbpAttractionOffersResponse.cn()) && t.a(Zm(), sbpAttractionOffersResponse.Zm());
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public String getFacilityCode() {
        return this.facilityCode;
    }

    public void g(String str) {
        this.facilityCode = str;
    }

    public int hashCode() {
        return (((((((Boolean.hashCode(an()) * 31) + bn().hashCode()) * 31) + a4().hashCode()) * 31) + cn().hashCode()) * 31) + Zm().hashCode();
    }

    /* JADX INFO: renamed from: p1, reason: from getter */
    public String getOfferId() {
        return this.offerId;
    }

    public void s3(boolean z) {
        this.hasOfferChanged = z;
    }

    public String toString() {
        return "SbpAttractionOffersResponse(hasOfferChanged=" + an() + ", offerId=" + bn() + ", facilityCode=" + a4() + ", startAt=" + cn() + ", endAt=" + Zm() + ")";
    }

    /* JADX INFO: renamed from: w, reason: from getter */
    public Date getStartAt() {
        return this.startAt;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ SbpAttractionOffersResponse(boolean z, String str, String str2, Date date, Date date2, int i, k kVar) {
        this((i & 1) != 0 ? false : z, (i & 2) != 0 ? "" : str, (i & 4) != 0 ? "" : str2, (i & 8) != 0 ? new Date() : date, (i & 16) != 0 ? new Date() : date2);
        if (this instanceof o) {
            ((o) this).Ki();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SbpAttractionOffersResponse(boolean z, String str, String str2, Date date, Date date2) {
        t.f(str, "offerId");
        t.f(str2, "facilityCode");
        t.f(date, "startAt");
        t.f(date2, "endAt");
        if (this instanceof o) {
            ((o) this).Ki();
        }
        s3(z);
        X0(str);
        g(str2);
        B(date);
        E(date2);
    }
}
