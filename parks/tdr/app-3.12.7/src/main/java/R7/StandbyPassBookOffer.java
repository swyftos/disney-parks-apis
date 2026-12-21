package R7;

import io.realm.W;
import jp.tokyodisneyresort.portalapp.domain.data.FastPassStandardV2;
import jp.tokyodisneyresort.portalapp.domain.data.SbpAttractionSelectionTime;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: renamed from: R7.t, reason: from toString */
/* JADX INFO: compiled from: StandbyPassBookOffer.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016R\"\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0017\u0010\u0019¨\u0006\u001a"}, d2 = {"LR7/t;", "LR7/u;", "Ljp/tokyodisneyresort/portalapp/domain/data/FastPassStandardV2;", "standard", "Lio/realm/W;", "Ljp/tokyodisneyresort/portalapp/domain/data/SbpAttractionSelectionTime;", "ticketsSelectionTime", "<init>", "(Ljp/tokyodisneyresort/portalapp/domain/data/FastPassStandardV2;Lio/realm/W;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljp/tokyodisneyresort/portalapp/domain/data/FastPassStandardV2;", "()Ljp/tokyodisneyresort/portalapp/domain/data/FastPassStandardV2;", "b", "Lio/realm/W;", "()Lio/realm/W;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class StandbyPassBookOffer implements u {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final FastPassStandardV2 standard;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final W<SbpAttractionSelectionTime> ticketsSelectionTime;

    public StandbyPassBookOffer(FastPassStandardV2 fastPassStandardV2, W<SbpAttractionSelectionTime> w10) {
        this.standard = fastPassStandardV2;
        this.ticketsSelectionTime = w10;
    }

    @Override // R7.u
    /* JADX INFO: renamed from: a, reason: from getter */
    public FastPassStandardV2 getStandard() {
        return this.standard;
    }

    @Override // R7.u
    public W<SbpAttractionSelectionTime> b() {
        return this.ticketsSelectionTime;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StandbyPassBookOffer)) {
            return false;
        }
        StandbyPassBookOffer standbyPassBookOffer = (StandbyPassBookOffer) other;
        return C4448t.a(this.standard, standbyPassBookOffer.standard) && C4448t.a(this.ticketsSelectionTime, standbyPassBookOffer.ticketsSelectionTime);
    }

    public int hashCode() {
        FastPassStandardV2 fastPassStandardV2 = this.standard;
        int iHashCode = (fastPassStandardV2 == null ? 0 : fastPassStandardV2.hashCode()) * 31;
        W<SbpAttractionSelectionTime> w10 = this.ticketsSelectionTime;
        return iHashCode + (w10 != null ? w10.hashCode() : 0);
    }

    public String toString() {
        return "StandbyPassBookOffer(standard=" + this.standard + ", ticketsSelectionTime=" + this.ticketsSelectionTime + ")";
    }
}
