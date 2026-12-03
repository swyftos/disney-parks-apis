package D8;

import java.util.List;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;
import p066w8.RequestStatus;

/* JADX INFO: renamed from: D8.i, reason: case insensitive filesystem and from toString */
/* JADX INFO: compiled from: FastPassDetailScreen.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001c\b\u0087\b\u0018\u00002\u00020\u0001BM\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\"\u0010\u0003\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001a\u0010\u001eR*\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R$\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R$\u0010\n\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b'\u0010+\u001a\u0004\b%\u0010,\"\u0004\b-\u0010.R*\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010/\u001a\u0004\b\u001f\u00100\"\u0004\b1\u00102¨\u00063"}, d2 = {"LD8/i;", "Lw8/j;", "Lw8/t;", "requestStatus", "", "LU7/a;", "reservedTickets", "LU7/c;", "fastPassInfo", "LO7/l;", "fastPassFacilityCategory", "LB8/a;", "actionsError", "<init>", "(Lw8/t;Ljava/util/List;LU7/c;LO7/l;LB8/a;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lw8/t;", "e", "()Lw8/t;", "(Lw8/t;)V", "b", "Ljava/util/List;", "f", "()Ljava/util/List;", "j", "(Ljava/util/List;)V", "c", "LU7/c;", "d", "()LU7/c;", "i", "(LU7/c;)V", "LO7/l;", "()LO7/l;", "h", "(LO7/l;)V", "LB8/a;", "()LB8/a;", "g", "(LB8/a;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final /* data */ class FastPassDetailScreen implements p066w8.j {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    private RequestStatus requestStatus;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    private List<? extends U7.a> reservedTickets;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    private U7.c fastPassInfo;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    private O7.l fastPassFacilityCategory;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    private B8.a<FastPassDetailScreen> actionsError;

    public FastPassDetailScreen() {
        this(null, null, null, null, null, 31, null);
    }

    @Override // p066w8.j
    public void a(RequestStatus requestStatus) {
        C1346t.f(requestStatus, "<set-?>");
        this.requestStatus = requestStatus;
    }

    public final B8.a<FastPassDetailScreen> b() {
        return this.actionsError;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final O7.l getFastPassFacilityCategory() {
        return this.fastPassFacilityCategory;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final U7.c getFastPassInfo() {
        return this.fastPassInfo;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public RequestStatus getRequestStatus() {
        return this.requestStatus;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FastPassDetailScreen)) {
            return false;
        }
        FastPassDetailScreen fastPassDetailScreen = (FastPassDetailScreen) other;
        return C1346t.a(this.requestStatus, fastPassDetailScreen.requestStatus) && C1346t.a(this.reservedTickets, fastPassDetailScreen.reservedTickets) && C1346t.a(this.fastPassInfo, fastPassDetailScreen.fastPassInfo) && this.fastPassFacilityCategory == fastPassDetailScreen.fastPassFacilityCategory && C1346t.a(this.actionsError, fastPassDetailScreen.actionsError);
    }

    public final List<U7.a> f() {
        return this.reservedTickets;
    }

    public final void g(B8.a<FastPassDetailScreen> aVar) {
        this.actionsError = aVar;
    }

    public final void h(O7.l lVar) {
        this.fastPassFacilityCategory = lVar;
    }

    public int hashCode() {
        int iHashCode = this.requestStatus.hashCode() * 31;
        List<? extends U7.a> list = this.reservedTickets;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        U7.c cVar = this.fastPassInfo;
        int iHashCode3 = (iHashCode2 + (cVar == null ? 0 : cVar.hashCode())) * 31;
        O7.l lVar = this.fastPassFacilityCategory;
        int iHashCode4 = (iHashCode3 + (lVar == null ? 0 : lVar.hashCode())) * 31;
        B8.a<FastPassDetailScreen> aVar = this.actionsError;
        return iHashCode4 + (aVar != null ? aVar.hashCode() : 0);
    }

    public final void i(U7.c cVar) {
        this.fastPassInfo = cVar;
    }

    public final void j(List<? extends U7.a> list) {
        this.reservedTickets = list;
    }

    public String toString() {
        return "FastPassDetailScreen(requestStatus=" + this.requestStatus + ", reservedTickets=" + this.reservedTickets + ", fastPassInfo=" + this.fastPassInfo + ", fastPassFacilityCategory=" + this.fastPassFacilityCategory + ", actionsError=" + this.actionsError + ")";
    }

    public FastPassDetailScreen(RequestStatus requestStatus, List<? extends U7.a> list, U7.c cVar, O7.l lVar, B8.a<FastPassDetailScreen> aVar) {
        C1346t.f(requestStatus, "requestStatus");
        this.requestStatus = requestStatus;
        this.reservedTickets = list;
        this.fastPassInfo = cVar;
        this.fastPassFacilityCategory = lVar;
        this.actionsError = aVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ FastPassDetailScreen(RequestStatus requestStatus, List list, U7.c cVar, O7.l lVar, B8.a aVar, int i, C1338k c1338k) {
        this((i & 1) != 0 ? new RequestStatus(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0) : requestStatus, (i & 2) != 0 ? null : list, (i & 4) != 0 ? null : cVar, (i & 8) != 0 ? null : lVar, (i & 16) != 0 ? null : aVar);
    }
}
