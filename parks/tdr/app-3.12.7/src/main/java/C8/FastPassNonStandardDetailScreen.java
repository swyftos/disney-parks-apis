package C8;

import R7.FastPassNonStandardInfoV2;
import java.util.List;
import jp.tokyodisneyresort.portalapp.domain.data.AttractionV2;
import p144kotlin.Metadata;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p283v8.RequestStatus;

/* JADX INFO: renamed from: C8.m, reason: case insensitive filesystem and from toString */
/* JADX INFO: compiled from: FastPassNonStandardDetailScreen.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001d\b\u0087\b\u0018\u00002\u00020\u0001BW\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\t\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\"\u0010\u0003\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001a\u0010\u001eR$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R(\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R*\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b'\u0010+\u001a\u0004\b\u001f\u0010,\"\u0004\b-\u0010.R$\u0010\u000b\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b/\u0010 \u001a\u0004\b%\u0010\"\"\u0004\b0\u0010$R$\u0010\r\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b!\u00101\u001a\u0004\b/\u0010\u0011\"\u0004\b2\u00103¨\u00064"}, d2 = {"LC8/m;", "Lv8/k;", "Lv8/u;", "requestStatus", "LR7/o;", "fastPassNonStandardInfo", "", "Ljp/tokyodisneyresort/portalapp/domain/data/AttractionV2;", "availableAttractions", "LA8/a;", "actionsError", "afterChangedFastPassNonStandardInfo", "", "entitlementId", "<init>", "(Lv8/u;LR7/o;Ljava/util/List;LA8/a;LR7/o;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lv8/u;", "g", "()Lv8/u;", "(Lv8/u;)V", "b", "LR7/o;", "f", "()LR7/o;", "l", "(LR7/o;)V", "c", "Ljava/util/List;", "d", "()Ljava/util/List;", "j", "(Ljava/util/List;)V", "LA8/a;", "()LA8/a;", "h", "(LA8/a;)V", "e", "i", "Ljava/lang/String;", "k", "(Ljava/lang/String;)V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class FastPassNonStandardDetailScreen implements p283v8.k {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private RequestStatus requestStatus;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private FastPassNonStandardInfoV2 fastPassNonStandardInfo;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private List<? extends AttractionV2> availableAttractions;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    private A8.a<FastPassNonStandardDetailScreen> actionsError;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata and from toString */
    private FastPassNonStandardInfoV2 afterChangedFastPassNonStandardInfo;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata and from toString */
    private String entitlementId;

    public FastPassNonStandardDetailScreen() {
        this(null, null, null, null, null, null, 63, null);
    }

    @Override // p283v8.k
    public void a(RequestStatus requestStatus) {
        C4448t.f(requestStatus, "<set-?>");
        this.requestStatus = requestStatus;
    }

    public final A8.a<FastPassNonStandardDetailScreen> b() {
        return this.actionsError;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final FastPassNonStandardInfoV2 getAfterChangedFastPassNonStandardInfo() {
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
        return C4448t.a(this.requestStatus, fastPassNonStandardDetailScreen.requestStatus) && C4448t.a(this.fastPassNonStandardInfo, fastPassNonStandardDetailScreen.fastPassNonStandardInfo) && C4448t.a(this.availableAttractions, fastPassNonStandardDetailScreen.availableAttractions) && C4448t.a(this.actionsError, fastPassNonStandardDetailScreen.actionsError) && C4448t.a(this.afterChangedFastPassNonStandardInfo, fastPassNonStandardDetailScreen.afterChangedFastPassNonStandardInfo) && C4448t.a(this.entitlementId, fastPassNonStandardDetailScreen.entitlementId);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final FastPassNonStandardInfoV2 getFastPassNonStandardInfo() {
        return this.fastPassNonStandardInfo;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public RequestStatus getRequestStatus() {
        return this.requestStatus;
    }

    public final void h(A8.a<FastPassNonStandardDetailScreen> aVar) {
        this.actionsError = aVar;
    }

    public int hashCode() {
        int iHashCode = this.requestStatus.hashCode() * 31;
        FastPassNonStandardInfoV2 oVar = this.fastPassNonStandardInfo;
        int iHashCode2 = (((iHashCode + (oVar == null ? 0 : oVar.hashCode())) * 31) + this.availableAttractions.hashCode()) * 31;
        A8.a<FastPassNonStandardDetailScreen> aVar = this.actionsError;
        int iHashCode3 = (iHashCode2 + (aVar == null ? 0 : aVar.hashCode())) * 31;
        FastPassNonStandardInfoV2 oVar2 = this.afterChangedFastPassNonStandardInfo;
        int iHashCode4 = (iHashCode3 + (oVar2 == null ? 0 : oVar2.hashCode())) * 31;
        String str = this.entitlementId;
        return iHashCode4 + (str != null ? str.hashCode() : 0);
    }

    public final void i(FastPassNonStandardInfoV2 oVar) {
        this.afterChangedFastPassNonStandardInfo = oVar;
    }

    public final void j(List<? extends AttractionV2> list) {
        C4448t.f(list, "<set-?>");
        this.availableAttractions = list;
    }

    public final void k(String str) {
        this.entitlementId = str;
    }

    public final void l(FastPassNonStandardInfoV2 oVar) {
        this.fastPassNonStandardInfo = oVar;
    }

    public String toString() {
        return "FastPassNonStandardDetailScreen(requestStatus=" + this.requestStatus + ", fastPassNonStandardInfo=" + this.fastPassNonStandardInfo + ", availableAttractions=" + this.availableAttractions + ", actionsError=" + this.actionsError + ", afterChangedFastPassNonStandardInfo=" + this.afterChangedFastPassNonStandardInfo + ", entitlementId=" + this.entitlementId + ")";
    }

    public FastPassNonStandardDetailScreen(RequestStatus requestStatus, FastPassNonStandardInfoV2 oVar, List<? extends AttractionV2> availableAttractions, A8.a<FastPassNonStandardDetailScreen> aVar, FastPassNonStandardInfoV2 oVar2, String str) {
        C4448t.f(requestStatus, "requestStatus");
        C4448t.f(availableAttractions, "availableAttractions");
        this.requestStatus = requestStatus;
        this.fastPassNonStandardInfo = oVar;
        this.availableAttractions = availableAttractions;
        this.actionsError = aVar;
        this.afterChangedFastPassNonStandardInfo = oVar2;
        this.entitlementId = str;
    }

    public /* synthetic */ FastPassNonStandardDetailScreen(RequestStatus requestStatus, FastPassNonStandardInfoV2 oVar, List list, A8.a aVar, FastPassNonStandardInfoV2 oVar2, String str, int i10, C4440k c4440k) {
        this((i10 & 1) != 0 ? new RequestStatus(null, null, 3, null) : requestStatus, (i10 & 2) != 0 ? null : oVar, (i10 & 4) != 0 ? C4423q.k() : list, (i10 & 8) != 0 ? null : aVar, (i10 & 16) != 0 ? null : oVar2, (i10 & 32) != 0 ? null : str);
    }
}
