package G7;

import io.realm.W;
import jp.tokyodisneyresort.portalapp.domain.data.PremierAccessContentV3;
import jp.tokyodisneyresort.portalapp.domain.data.PremierAccessSelectionTime;
import kotlin.Metadata;

/* JADX INFO: renamed from: G7.y, reason: from toString */
/* JADX INFO: compiled from: PremierAccessAuthorizeResponseV4.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u001d\b\u0086\b\u0018\u00002\u00020\u0001BQ\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0015\u001a\u00020\u00022\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0017\u0010\u0019\"\u0004\b\u001a\u0010\u001bR$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u0010\"\u0004\b\u001f\u0010 R$\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b!\u0010\u001d\u001a\u0004\b\"\u0010\u0010\"\u0004\b#\u0010 R$\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b$\u0010\u001d\u001a\u0004\b\u001c\u0010\u0010\"\u0004\b%\u0010 R$\u0010\t\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010&\u001a\u0004\b!\u0010'\"\u0004\b(\u0010)R(\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\"\u0010*\u001a\u0004\b$\u0010+\"\u0004\b,\u0010-¨\u0006."}, d2 = {"LG7/y;", "", "", "active3dSecure", "", "responseContents", "successUrl", "errorUrl", "Ljp/tokyodisneyresort/portalapp/domain/data/PremierAccessContentV3;", "premierAccesses", "Lio/realm/W;", "Ljp/tokyodisneyresort/portalapp/domain/data/PremierAccessSelectionTime;", "premierAccessesSelectionTime", "<init>", "(ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljp/tokyodisneyresort/portalapp/domain/data/PremierAccessContentV3;Lio/realm/W;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Z", "()Z", "setActive3dSecure", "(Z)V", "b", "Ljava/lang/String;", "e", "setResponseContents", "(Ljava/lang/String;)V", "c", "f", "setSuccessUrl", "d", "setErrorUrl", "Ljp/tokyodisneyresort/portalapp/domain/data/PremierAccessContentV3;", "()Ljp/tokyodisneyresort/portalapp/domain/data/PremierAccessContentV3;", "setPremierAccesses", "(Ljp/tokyodisneyresort/portalapp/domain/data/PremierAccessContentV3;)V", "Lio/realm/W;", "()Lio/realm/W;", "setPremierAccessesSelectionTime", "(Lio/realm/W;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class PremierAccessAuthorizeResponseV4 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    @p050r6.c("active3dSecure")
    private boolean active3dSecure;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    @p050r6.c("responseContents")
    private String responseContents;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    @p050r6.c("successUrl")
    private String successUrl;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    @p050r6.c("errorUrl")
    private String errorUrl;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    @p050r6.c("premierAccesses")
    private PremierAccessContentV3 premierAccesses;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
    @p050r6.c("premierAccessesSelectionTime")
    private W<PremierAccessSelectionTime> premierAccessesSelectionTime;

    public PremierAccessAuthorizeResponseV4() {
        this(false, null, null, null, null, null, 63, null);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final boolean getActive3dSecure() {
        return this.active3dSecure;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getErrorUrl() {
        return this.errorUrl;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final PremierAccessContentV3 getPremierAccesses() {
        return this.premierAccesses;
    }

    public final W<PremierAccessSelectionTime> d() {
        return this.premierAccessesSelectionTime;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getResponseContents() {
        return this.responseContents;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PremierAccessAuthorizeResponseV4)) {
            return false;
        }
        PremierAccessAuthorizeResponseV4 premierAccessAuthorizeResponseV4 = (PremierAccessAuthorizeResponseV4) other;
        return this.active3dSecure == premierAccessAuthorizeResponseV4.active3dSecure && kotlin.jvm.internal.t.a(this.responseContents, premierAccessAuthorizeResponseV4.responseContents) && kotlin.jvm.internal.t.a(this.successUrl, premierAccessAuthorizeResponseV4.successUrl) && kotlin.jvm.internal.t.a(this.errorUrl, premierAccessAuthorizeResponseV4.errorUrl) && kotlin.jvm.internal.t.a(this.premierAccesses, premierAccessAuthorizeResponseV4.premierAccesses) && kotlin.jvm.internal.t.a(this.premierAccessesSelectionTime, premierAccessAuthorizeResponseV4.premierAccessesSelectionTime);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getSuccessUrl() {
        return this.successUrl;
    }

    public int hashCode() {
        int iHashCode = Boolean.hashCode(this.active3dSecure) * 31;
        String str = this.responseContents;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.successUrl;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.errorUrl;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        PremierAccessContentV3 premierAccessContentV3 = this.premierAccesses;
        return ((iHashCode4 + (premierAccessContentV3 != null ? premierAccessContentV3.hashCode() : 0)) * 31) + this.premierAccessesSelectionTime.hashCode();
    }

    public String toString() {
        return "PremierAccessAuthorizeResponseV4(active3dSecure=" + this.active3dSecure + ", responseContents=" + this.responseContents + ", successUrl=" + this.successUrl + ", errorUrl=" + this.errorUrl + ", premierAccesses=" + this.premierAccesses + ", premierAccessesSelectionTime=" + this.premierAccessesSelectionTime + ")";
    }

    public PremierAccessAuthorizeResponseV4(boolean z, String str, String str2, String str3, PremierAccessContentV3 premierAccessContentV3, W<PremierAccessSelectionTime> w) {
        kotlin.jvm.internal.t.f(w, "premierAccessesSelectionTime");
        this.active3dSecure = z;
        this.responseContents = str;
        this.successUrl = str2;
        this.errorUrl = str3;
        this.premierAccesses = premierAccessContentV3;
        this.premierAccessesSelectionTime = w;
    }

    public /* synthetic */ PremierAccessAuthorizeResponseV4(boolean z, String str, String str2, String str3, PremierAccessContentV3 premierAccessContentV3, W w, int i, kotlin.jvm.internal.k kVar) {
        this((i & 1) != 0 ? false : z, (i & 2) != 0 ? null : str, (i & 4) != 0 ? null : str2, (i & 8) != 0 ? null : str3, (i & 16) != 0 ? null : premierAccessContentV3, (i & 32) != 0 ? new W() : w);
    }
}
