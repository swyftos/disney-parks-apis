package C8;

import jp.tokyodisneyresort.portalapp.domain.data.PremierAccessMasterV3;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: renamed from: C8.e, reason: case insensitive filesystem and from toString */
/* JADX INFO: compiled from: DetailScreen.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014\"\u0004\b\u0015\u0010\u0016R$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0017\u0010\u0019\"\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, d2 = {"LC8/e;", "", "LM7/a;", "facility", "Ljp/tokyodisneyresort/portalapp/domain/data/PremierAccessMasterV3;", "premierAccessMaster", "<init>", "(LM7/a;Ljp/tokyodisneyresort/portalapp/domain/data/PremierAccessMasterV3;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "LM7/a;", "()LM7/a;", "c", "(LM7/a;)V", "b", "Ljp/tokyodisneyresort/portalapp/domain/data/PremierAccessMasterV3;", "()Ljp/tokyodisneyresort/portalapp/domain/data/PremierAccessMasterV3;", "d", "(Ljp/tokyodisneyresort/portalapp/domain/data/PremierAccessMasterV3;)V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class DetailScreen {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private M7.a facility;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private PremierAccessMasterV3 premierAccessMaster;

    /* JADX WARN: Multi-variable type inference failed */
    public DetailScreen() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final M7.a getFacility() {
        return this.facility;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final PremierAccessMasterV3 getPremierAccessMaster() {
        return this.premierAccessMaster;
    }

    public final void c(M7.a aVar) {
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
        return C4448t.a(this.facility, detailScreen.facility) && C4448t.a(this.premierAccessMaster, detailScreen.premierAccessMaster);
    }

    public int hashCode() {
        M7.a aVar = this.facility;
        int iHashCode = (aVar == null ? 0 : aVar.hashCode()) * 31;
        PremierAccessMasterV3 premierAccessMasterV3 = this.premierAccessMaster;
        return iHashCode + (premierAccessMasterV3 != null ? premierAccessMasterV3.hashCode() : 0);
    }

    public String toString() {
        return "DetailScreen(facility=" + this.facility + ", premierAccessMaster=" + this.premierAccessMaster + ")";
    }

    public DetailScreen(M7.a aVar, PremierAccessMasterV3 premierAccessMasterV3) {
        this.facility = aVar;
        this.premierAccessMaster = premierAccessMasterV3;
    }

    public /* synthetic */ DetailScreen(M7.a aVar, PremierAccessMasterV3 premierAccessMasterV3, int i10, C4440k c4440k) {
        this((i10 & 1) != 0 ? null : aVar, (i10 & 2) != 0 ? null : premierAccessMasterV3);
    }
}
