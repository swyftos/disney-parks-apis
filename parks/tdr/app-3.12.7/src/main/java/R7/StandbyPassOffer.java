package R7;

import io.realm.W;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.SbpAttractionOffersResponse;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.StandbyPassOfferResponse;
import jp.tokyodisneyresort.portalapp.domain.realm.primitives.RealmString;
import p144kotlin.Metadata;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: renamed from: R7.w, reason: from toString */
/* JADX INFO: compiled from: StandbyPassOffer.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0015\b\u0086\b\u0018\u00002\u00020\u0001BI\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\b\u0012\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\u000b¢\u0006\u0004\b\r\u0010\u000eB\u0011\b\u0016\u0012\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\r\u0010\u0011B\u0011\b\u0016\u0012\u0006\u0010\u0010\u001a\u00020\u0012¢\u0006\u0004\b\r\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001a\u001a\u00020\u00022\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010\u0015R\u001a\u0010\u0006\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001e\u0010!\u001a\u0004\b#\u0010\u0015R\u001a\u0010\u0007\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b#\u0010!\u001a\u0004\b$\u0010\u0015R\u001a\u0010\t\u001a\u00020\b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\"\u0010%\u001a\u0004\b&\u0010'R\u001a\u0010\n\u001a\u00020\b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b&\u0010%\u001a\u0004\b \u0010'R \u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\u000b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b\u001c\u0010*¨\u0006+"}, d2 = {"LR7/w;", "", "", "hasOfferChanged", "", "requestId", "offerId", "facilityCode", "Ljava/util/Date;", "startAt", "endAt", "", "conflictsTicketList", "<init>", "(ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Date;Ljava/util/Date;Ljava/util/List;)V", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/SbpAttractionOffersResponse;", "offerResponse", "(Ljp/tokyodisneyresort/portalapp/domain/apis/responses/SbpAttractionOffersResponse;)V", "Ljp/tokyodisneyresort/portalapp/domain/apis/responses/StandbyPassOfferResponse;", "(Ljp/tokyodisneyresort/portalapp/domain/apis/responses/StandbyPassOfferResponse;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Z", "c", "()Z", "b", "Ljava/lang/String;", "e", "d", "getFacilityCode", "Ljava/util/Date;", "f", "()Ljava/util/Date;", "g", "Ljava/util/List;", "()Ljava/util/List;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class StandbyPassOffer {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final boolean hasOfferChanged;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final String requestId;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private final String offerId;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    private final String facilityCode;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata and from toString */
    private final Date startAt;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata and from toString */
    private final Date endAt;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata and from toString */
    private final List<String> conflictsTicketList;

    public StandbyPassOffer(boolean z10, String requestId, String offerId, String facilityCode, Date startAt, Date endAt, List<String> conflictsTicketList) {
        C4448t.f(requestId, "requestId");
        C4448t.f(offerId, "offerId");
        C4448t.f(facilityCode, "facilityCode");
        C4448t.f(startAt, "startAt");
        C4448t.f(endAt, "endAt");
        C4448t.f(conflictsTicketList, "conflictsTicketList");
        this.hasOfferChanged = z10;
        this.requestId = requestId;
        this.offerId = offerId;
        this.facilityCode = facilityCode;
        this.startAt = startAt;
        this.endAt = endAt;
        this.conflictsTicketList = conflictsTicketList;
    }

    public List<String> a() {
        return this.conflictsTicketList;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public Date getEndAt() {
        return this.endAt;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public boolean getHasOfferChanged() {
        return this.hasOfferChanged;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public String getOfferId() {
        return this.offerId;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public String getRequestId() {
        return this.requestId;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StandbyPassOffer)) {
            return false;
        }
        StandbyPassOffer standbyPassOffer = (StandbyPassOffer) other;
        return this.hasOfferChanged == standbyPassOffer.hasOfferChanged && C4448t.a(this.requestId, standbyPassOffer.requestId) && C4448t.a(this.offerId, standbyPassOffer.offerId) && C4448t.a(this.facilityCode, standbyPassOffer.facilityCode) && C4448t.a(this.startAt, standbyPassOffer.startAt) && C4448t.a(this.endAt, standbyPassOffer.endAt) && C4448t.a(this.conflictsTicketList, standbyPassOffer.conflictsTicketList);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public Date getStartAt() {
        return this.startAt;
    }

    public int hashCode() {
        return (((((((((((Boolean.hashCode(this.hasOfferChanged) * 31) + this.requestId.hashCode()) * 31) + this.offerId.hashCode()) * 31) + this.facilityCode.hashCode()) * 31) + this.startAt.hashCode()) * 31) + this.endAt.hashCode()) * 31) + this.conflictsTicketList.hashCode();
    }

    public String toString() {
        return "StandbyPassOffer(hasOfferChanged=" + this.hasOfferChanged + ", requestId=" + this.requestId + ", offerId=" + this.offerId + ", facilityCode=" + this.facilityCode + ", startAt=" + this.startAt + ", endAt=" + this.endAt + ", conflictsTicketList=" + this.conflictsTicketList + ")";
    }

    public /* synthetic */ StandbyPassOffer(boolean z10, String str, String str2, String str3, Date date, Date date2, List list, int i10, C4440k c4440k) {
        this(z10, (i10 & 2) != 0 ? "" : str, str2, str3, date, date2, (i10 & 64) != 0 ? C4423q.k() : list);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public StandbyPassOffer(SbpAttractionOffersResponse offerResponse) {
        this(offerResponse.Gn(), null, offerResponse.Hn(), offerResponse.a4(), offerResponse.In(), offerResponse.Fn(), null, 66, null);
        C4448t.f(offerResponse, "offerResponse");
    }

    public StandbyPassOffer(StandbyPassOfferResponse offerResponse) {
        C4448t.f(offerResponse, "offerResponse");
        boolean zHn = offerResponse.Hn();
        String strJn = offerResponse.Jn();
        String strIn = offerResponse.In();
        String strA4 = offerResponse.a4();
        Date dateKn = offerResponse.Kn();
        Date dateGn = offerResponse.Gn();
        W<RealmString> wFn = offerResponse.Fn();
        ArrayList arrayList = new ArrayList(C4423q.v(wFn, 10));
        Iterator<RealmString> it = wFn.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().Fn());
        }
        this(zHn, strJn, strIn, strA4, dateKn, dateGn, arrayList);
    }
}
