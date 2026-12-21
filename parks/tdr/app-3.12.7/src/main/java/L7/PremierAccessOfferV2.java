package L7;

import java.util.Date;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: renamed from: L7.h0, reason: case insensitive filesystem and from toString */
/* JADX INFO: compiled from: PremierAccessOfferV2.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B1\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000b\"\u0004\b\u0016\u0010\u0017R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\"\u0010\u0006\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u0018\u001a\u0004\b\u0013\u0010\u001a\"\u0004\b\u001e\u0010\u001cR$\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u0014\u001a\u0004\b\u001f\u0010\u000b\"\u0004\b \u0010\u0017R(\u0010&\u001a\u0004\u0018\u00010!2\b\u0010\"\u001a\u0004\u0018\u00010!8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u001d\u0010#\"\u0004\b$\u0010%¨\u0006'"}, d2 = {"LL7/h0;", "", "", "offerId", "Ljava/util/Date;", "startAt", "endAt", "premierAccessShowSeatTypeValue", "<init>", "(Ljava/lang/String;Ljava/util/Date;Ljava/util/Date;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "b", "setOfferId", "(Ljava/lang/String;)V", "Ljava/util/Date;", "d", "()Ljava/util/Date;", "setStartAt", "(Ljava/util/Date;)V", "c", "setEndAt", "getPremierAccessShowSeatTypeValue", "setPremierAccessShowSeatTypeValue", "LL7/j0;", "value", "()LL7/j0;", "setSeatType", "(LL7/j0;)V", "seatType", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class PremierAccessOfferV2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    @p177n6.c("offerId")
    private String offerId;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    @p177n6.c("startAt")
    private Date startAt;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    @p177n6.c("endAt")
    private Date endAt;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    @p177n6.c("seatType")
    private String premierAccessShowSeatTypeValue;

    public PremierAccessOfferV2() {
        this(null, null, null, null, 15, null);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final Date getEndAt() {
        return this.endAt;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getOfferId() {
        return this.offerId;
    }

    public final EnumC1448j0 c() {
        for (EnumC1448j0 enumC1448j0 : EnumC1448j0.values()) {
            if (C4448t.a(enumC1448j0.getValue(), this.premierAccessShowSeatTypeValue)) {
                return enumC1448j0;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final Date getStartAt() {
        return this.startAt;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PremierAccessOfferV2)) {
            return false;
        }
        PremierAccessOfferV2 premierAccessOfferV2 = (PremierAccessOfferV2) other;
        return C4448t.a(this.offerId, premierAccessOfferV2.offerId) && C4448t.a(this.startAt, premierAccessOfferV2.startAt) && C4448t.a(this.endAt, premierAccessOfferV2.endAt) && C4448t.a(this.premierAccessShowSeatTypeValue, premierAccessOfferV2.premierAccessShowSeatTypeValue);
    }

    public int hashCode() {
        int iHashCode = ((((this.offerId.hashCode() * 31) + this.startAt.hashCode()) * 31) + this.endAt.hashCode()) * 31;
        String str = this.premierAccessShowSeatTypeValue;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "PremierAccessOfferV2(offerId=" + this.offerId + ", startAt=" + this.startAt + ", endAt=" + this.endAt + ", premierAccessShowSeatTypeValue=" + this.premierAccessShowSeatTypeValue + ")";
    }

    public PremierAccessOfferV2(String offerId, Date startAt, Date endAt, String str) {
        C4448t.f(offerId, "offerId");
        C4448t.f(startAt, "startAt");
        C4448t.f(endAt, "endAt");
        this.offerId = offerId;
        this.startAt = startAt;
        this.endAt = endAt;
        this.premierAccessShowSeatTypeValue = str;
    }

    public /* synthetic */ PremierAccessOfferV2(String str, Date date, Date date2, String str2, int i10, C4440k c4440k) {
        this((i10 & 1) != 0 ? "" : str, (i10 & 2) != 0 ? new Date() : date, (i10 & 4) != 0 ? new Date() : date2, (i10 & 8) != 0 ? null : str2);
    }
}
