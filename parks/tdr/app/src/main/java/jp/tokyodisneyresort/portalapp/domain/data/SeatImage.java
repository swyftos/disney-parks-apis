package jp.tokyodisneyresort.portalapp.domain.data;

import io.realm.AbstractC1490c0;
import io.realm.M3;
import io.realm.internal.o;
import kotlin.Metadata;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.t;
import p050r6.c;

/* JADX INFO: compiled from: SeatImage.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0096\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\"\u0010\u0003\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\b\"\u0004\b\u0014\u0010\u0015R\"\u0010\u0004\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0012\u001a\u0004\b\u0017\u0010\b\"\u0004\b\u0018\u0010\u0015¨\u0006\u0019"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/data/SeatImage;", "Lio/realm/c0;", "", "seatBlockName", "seatBlockImage", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "an", "setSeatBlockName", "(Ljava/lang/String;)V", "b", "Zm", "setSeatBlockImage", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class SeatImage extends AbstractC1490c0 implements M3 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @c("seatBlockName")
    private String seatBlockName;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @c("seatBlockImage")
    private String seatBlockImage;

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    public SeatImage() {
        String str = null;
        this(str, str, 3, str);
        if (this instanceof o) {
            ((o) this).Ki();
        }
    }

    public void Ak(String str) {
        this.seatBlockImage = str;
    }

    public void C3(String str) {
        this.seatBlockName = str;
    }

    /* JADX INFO: renamed from: H3, reason: from getter */
    public String getSeatBlockName() {
        return this.seatBlockName;
    }

    public String Zm() {
        return getSeatBlockImage();
    }

    public String an() {
        return getSeatBlockName();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SeatImage)) {
            return false;
        }
        SeatImage seatImage = (SeatImage) other;
        return t.a(an(), seatImage.an()) && t.a(Zm(), seatImage.Zm());
    }

    public int hashCode() {
        return (an().hashCode() * 31) + Zm().hashCode();
    }

    public String toString() {
        return "SeatImage(seatBlockName=" + an() + ", seatBlockImage=" + Zm() + ")";
    }

    /* JADX INFO: renamed from: yj, reason: from getter */
    public String getSeatBlockImage() {
        return this.seatBlockImage;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ SeatImage(String str, String str2, int i, k kVar) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2);
        if (this instanceof o) {
            ((o) this).Ki();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SeatImage(String str, String str2) {
        t.f(str, "seatBlockName");
        t.f(str2, "seatBlockImage");
        if (this instanceof o) {
            ((o) this).Ki();
        }
        C3(str);
        Ak(str2);
    }
}
