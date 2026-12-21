package D7;

import io.realm.W;
import jp.tokyodisneyresort.portalapp.domain.data.PremierAccessContentV3;
import jp.tokyodisneyresort.portalapp.domain.data.PremierAccessSelectionTime;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: renamed from: D7.B, reason: from toString */
/* JADX INFO: compiled from: PremierAccessCheckoutAuthorizeResponseV3.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015\"\u0004\b\u0016\u0010\u0017R(\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u001a\"\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"LD7/B;", "", "Ljp/tokyodisneyresort/portalapp/domain/data/PremierAccessContentV3;", "premierAccesses", "Lio/realm/W;", "Ljp/tokyodisneyresort/portalapp/domain/data/PremierAccessSelectionTime;", "premierAccessesSelectionTime", "<init>", "(Ljp/tokyodisneyresort/portalapp/domain/data/PremierAccessContentV3;Lio/realm/W;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljp/tokyodisneyresort/portalapp/domain/data/PremierAccessContentV3;", "()Ljp/tokyodisneyresort/portalapp/domain/data/PremierAccessContentV3;", "setPremierAccesses", "(Ljp/tokyodisneyresort/portalapp/domain/data/PremierAccessContentV3;)V", "b", "Lio/realm/W;", "()Lio/realm/W;", "setPremierAccessesSelectionTime", "(Lio/realm/W;)V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class PremierAccessCheckoutAuthorizeResponseV3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    @p177n6.c("premierAccesses")
    private PremierAccessContentV3 premierAccesses;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    @p177n6.c("premierAccessesSelectionTime")
    private W<PremierAccessSelectionTime> premierAccessesSelectionTime;

    /* JADX WARN: Multi-variable type inference failed */
    public PremierAccessCheckoutAuthorizeResponseV3() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final PremierAccessContentV3 getPremierAccesses() {
        return this.premierAccesses;
    }

    public final W<PremierAccessSelectionTime> b() {
        return this.premierAccessesSelectionTime;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PremierAccessCheckoutAuthorizeResponseV3)) {
            return false;
        }
        PremierAccessCheckoutAuthorizeResponseV3 premierAccessCheckoutAuthorizeResponseV3 = (PremierAccessCheckoutAuthorizeResponseV3) other;
        return C4448t.a(this.premierAccesses, premierAccessCheckoutAuthorizeResponseV3.premierAccesses) && C4448t.a(this.premierAccessesSelectionTime, premierAccessCheckoutAuthorizeResponseV3.premierAccessesSelectionTime);
    }

    public int hashCode() {
        PremierAccessContentV3 premierAccessContentV3 = this.premierAccesses;
        return ((premierAccessContentV3 == null ? 0 : premierAccessContentV3.hashCode()) * 31) + this.premierAccessesSelectionTime.hashCode();
    }

    public String toString() {
        return "PremierAccessCheckoutAuthorizeResponseV3(premierAccesses=" + this.premierAccesses + ", premierAccessesSelectionTime=" + this.premierAccessesSelectionTime + ")";
    }

    public PremierAccessCheckoutAuthorizeResponseV3(PremierAccessContentV3 premierAccessContentV3, W<PremierAccessSelectionTime> premierAccessesSelectionTime) {
        C4448t.f(premierAccessesSelectionTime, "premierAccessesSelectionTime");
        this.premierAccesses = premierAccessContentV3;
        this.premierAccessesSelectionTime = premierAccessesSelectionTime;
    }

    public /* synthetic */ PremierAccessCheckoutAuthorizeResponseV3(PremierAccessContentV3 premierAccessContentV3, W w10, int i10, C4440k c4440k) {
        this((i10 & 1) != 0 ? null : premierAccessContentV3, (i10 & 2) != 0 ? new W() : w10);
    }
}
