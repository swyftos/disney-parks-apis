package D8;

import jp.tokyodisneyresort.portalapp.domain.data.PremierAccessMasterV3;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: renamed from: D8.e, reason: case insensitive filesystem and from toString */
/* JADX INFO: compiled from: DetailScreen.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014\"\u0004\b\u0015\u0010\u0016R$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0017\u0010\u0019\"\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, d2 = {"LD8/e;", "", "LP7/a;", "facility", "Ljp/tokyodisneyresort/portalapp/domain/data/PremierAccessMasterV3;", "premierAccessMaster", "<init>", "(LP7/a;Ljp/tokyodisneyresort/portalapp/domain/data/PremierAccessMasterV3;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "LP7/a;", "()LP7/a;", "c", "(LP7/a;)V", "b", "Ljp/tokyodisneyresort/portalapp/domain/data/PremierAccessMasterV3;", "()Ljp/tokyodisneyresort/portalapp/domain/data/PremierAccessMasterV3;", "d", "(Ljp/tokyodisneyresort/portalapp/domain/data/PremierAccessMasterV3;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final /* data */ class DetailScreen {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    private P7.a facility;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    private PremierAccessMasterV3 premierAccessMaster;

    /* JADX WARN: Illegal instructions before constructor call */
    public DetailScreen() {
        P7.a aVar = null;
        this(aVar, aVar, 3, aVar);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final P7.a getFacility() {
        return this.facility;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final PremierAccessMasterV3 getPremierAccessMaster() {
        return this.premierAccessMaster;
    }

    public final void c(P7.a aVar) {
        this.facility = aVar;
    }

    public final void d(PremierAccessMasterV3 premierAccessMasterV3) {
        this.premierAccessMaster = premierAccessMasterV3;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DetailScreen)) {
            return false;
        }
        DetailScreen detailScreen = (DetailScreen) other;
        return C1346t.a(this.facility, detailScreen.facility) && C1346t.a(this.premierAccessMaster, detailScreen.premierAccessMaster);
    }

    public int hashCode() {
        P7.a aVar = this.facility;
        int iHashCode = (aVar == null ? 0 : aVar.hashCode()) * 31;
        PremierAccessMasterV3 premierAccessMasterV3 = this.premierAccessMaster;
        return iHashCode + (premierAccessMasterV3 != null ? premierAccessMasterV3.hashCode() : 0);
    }

    public String toString() {
        return "DetailScreen(facility=" + this.facility + ", premierAccessMaster=" + this.premierAccessMaster + ")";
    }

    public DetailScreen(P7.a aVar, PremierAccessMasterV3 premierAccessMasterV3) {
        this.facility = aVar;
        this.premierAccessMaster = premierAccessMasterV3;
    }

    public /* synthetic */ DetailScreen(P7.a aVar, PremierAccessMasterV3 premierAccessMasterV3, int i, C1338k c1338k) {
        this((i & 1) != 0 ? null : aVar, (i & 2) != 0 ? null : premierAccessMasterV3);
    }
}
