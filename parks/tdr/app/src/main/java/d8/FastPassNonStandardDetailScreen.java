package D8;

import java.util.List;
import jp.tokyodisneyresort.portalapp.domain.data.AttractionV2;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;
import p066w8.RequestStatus;

/* JADX INFO: renamed from: D8.m, reason: case insensitive filesystem and from toString */
/* JADX INFO: compiled from: FastPassNonStandardDetailScreen.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001d\b\u0087\b\u0018\u00002\u00020\u0001BW\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\t\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\"\u0010\u0003\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001a\u0010\u001eR$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R(\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R*\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b'\u0010+\u001a\u0004\b\u001f\u0010,\"\u0004\b-\u0010.R$\u0010\u000b\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b/\u0010 \u001a\u0004\b%\u0010\"\"\u0004\b0\u0010$R$\u0010\r\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b!\u00101\u001a\u0004\b/\u0010\u0011\"\u0004\b2\u00103¨\u00064"}, d2 = {"LD8/m;", "Lw8/j;", "Lw8/t;", "requestStatus", "LU7/o;", "fastPassNonStandardInfo", "", "Ljp/tokyodisneyresort/portalapp/domain/data/AttractionV2;", "availableAttractions", "LB8/a;", "actionsError", "afterChangedFastPassNonStandardInfo", "", "entitlementId", "<init>", "(Lw8/t;LU7/o;Ljava/util/List;LB8/a;LU7/o;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lw8/t;", "g", "()Lw8/t;", "(Lw8/t;)V", "b", "LU7/o;", "f", "()LU7/o;", "l", "(LU7/o;)V", "c", "Ljava/util/List;", "d", "()Ljava/util/List;", "j", "(Ljava/util/List;)V", "LB8/a;", "()LB8/a;", "h", "(LB8/a;)V", "e", "i", "Ljava/lang/String;", "k", "(Ljava/lang/String;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final /* data */ class FastPassNonStandardDetailScreen implements p066w8.j {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    private RequestStatus requestStatus;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    private U7.o fastPassNonStandardInfo;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    private List<? extends AttractionV2> availableAttractions;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    private B8.a<FastPassNonStandardDetailScreen> actionsError;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    private U7.o afterChangedFastPassNonStandardInfo;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
    private String entitlementId;

    public FastPassNonStandardDetailScreen() {
        this(null, null, null, null, null, null, 63, null);
    }

    @Override // p066w8.j
    public void a(RequestStatus requestStatus) {
        C1346t.f(requestStatus, "<set-?>");
        this.requestStatus = requestStatus;
    }

    public final B8.a<FastPassNonStandardDetailScreen> b() {
        return this.actionsError;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final U7.o getAfterChangedFastPassNonStandardInfo() {
        return this.afterChangedFastPassNonStandardInfo;
    }

    public final List<AttractionV2> d() {
        return this.availableAttractions;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getEntitlementId() {
        return this.entitlementId;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FastPassNonStandardDetailScreen)) {
            return false;
        }
        FastPassNonStandardDetailScreen fastPassNonStandardDetailScreen = (FastPassNonStandardDetailScreen) other;
        return C1346t.a(this.requestStatus, fastPassNonStandardDetailScreen.requestStatus) && C1346t.a(this.fastPassNonStandardInfo, fastPassNonStandardDetailScreen.fastPassNonStandardInfo) && C1346t.a(this.availableAttractions, fastPassNonStandardDetailScreen.availableAttractions) && C1346t.a(this.actionsError, fastPassNonStandardDetailScreen.actionsError) && C1346t.a(this.afterChangedFastPassNonStandardInfo, fastPassNonStandardDetailScreen.afterChangedFastPassNonStandardInfo) && C1346t.a(this.entitlementId, fastPassNonStandardDetailScreen.entitlementId);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final U7.o getFastPassNonStandardInfo() {
        return this.fastPassNonStandardInfo;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public RequestStatus getRequestStatus() {
        return this.requestStatus;
    }

    public final void h(B8.a<FastPassNonStandardDetailScreen> aVar) {
        this.actionsError = aVar;
    }

    public int hashCode() {
        int iHashCode = this.requestStatus.hashCode() * 31;
        U7.o oVar = this.fastPassNonStandardInfo;
        int iHashCode2 = (((iHashCode + (oVar == null ? 0 : oVar.hashCode())) * 31) + this.availableAttractions.hashCode()) * 31;
        B8.a<FastPassNonStandardDetailScreen> aVar = this.actionsError;
        int iHashCode3 = (iHashCode2 + (aVar == null ? 0 : aVar.hashCode())) * 31;
        U7.o oVar2 = this.afterChangedFastPassNonStandardInfo;
        int iHashCode4 = (iHashCode3 + (oVar2 == null ? 0 : oVar2.hashCode())) * 31;
        String str = this.entitlementId;
        return iHashCode4 + (str != null ? str.hashCode() : 0);
    }

    public final void i(U7.o oVar) {
        this.afterChangedFastPassNonStandardInfo = oVar;
    }

    public final void j(List<? extends AttractionV2> list) {
        C1346t.f(list, "<set-?>");
        this.availableAttractions = list;
    }

    public final void k(String str) {
        this.entitlementId = str;
    }

    public final void l(U7.o oVar) {
        this.fastPassNonStandardInfo = oVar;
    }

    public String toString() {
        return "FastPassNonStandardDetailScreen(requestStatus=" + this.requestStatus + ", fastPassNonStandardInfo=" + this.fastPassNonStandardInfo + ", availableAttractions=" + this.availableAttractions + ", actionsError=" + this.actionsError + ", afterChangedFastPassNonStandardInfo=" + this.afterChangedFastPassNonStandardInfo + ", entitlementId=" + this.entitlementId + ")";
    }

    public FastPassNonStandardDetailScreen(RequestStatus requestStatus, U7.o oVar, List<? extends AttractionV2> availableAttractions, B8.a<FastPassNonStandardDetailScreen> aVar, U7.o oVar2, String str) {
        C1346t.f(requestStatus, "requestStatus");
        C1346t.f(availableAttractions, "availableAttractions");
        this.requestStatus = requestStatus;
        this.fastPassNonStandardInfo = oVar;
        this.availableAttractions = availableAttractions;
        this.actionsError = aVar;
        this.afterChangedFastPassNonStandardInfo = oVar2;
        this.entitlementId = str;
    }

    public /* synthetic */ FastPassNonStandardDetailScreen(RequestStatus requestStatus, U7.o oVar, List list, B8.a aVar, U7.o oVar2, String str, int i, C1338k c1338k) {
        this((i & 1) != 0 ? new RequestStatus(null, null, 3, null) : requestStatus, (i & 2) != 0 ? null : oVar, (i & 4) != 0 ? C1321q.k() : list, (i & 8) != 0 ? null : aVar, (i & 16) != 0 ? null : oVar2, (i & 32) != 0 ? null : str);
    }
}
