package C8;

import L7.EnumC1451l;
import java.util.List;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p283v8.RequestStatus;

/* JADX INFO: renamed from: C8.i, reason: case insensitive filesystem and from toString */
/* JADX INFO: compiled from: FastPassDetailScreen.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001c\b\u0087\b\u0018\u00002\u00020\u0001BM\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\"\u0010\u0003\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001a\u0010\u001eR*\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R$\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R$\u0010\n\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b'\u0010+\u001a\u0004\b%\u0010,\"\u0004\b-\u0010.R*\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010/\u001a\u0004\b\u001f\u00100\"\u0004\b1\u00102¨\u00063"}, d2 = {"LC8/i;", "Lv8/k;", "Lv8/u;", "requestStatus", "", "LR7/a;", "reservedTickets", "LR7/c;", "fastPassInfo", "LL7/l;", "fastPassFacilityCategory", "LA8/a;", "actionsError", "<init>", "(Lv8/u;Ljava/util/List;LR7/c;LL7/l;LA8/a;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lv8/u;", "e", "()Lv8/u;", "(Lv8/u;)V", "b", "Ljava/util/List;", "f", "()Ljava/util/List;", "j", "(Ljava/util/List;)V", "c", "LR7/c;", "d", "()LR7/c;", "i", "(LR7/c;)V", "LL7/l;", "()LL7/l;", "h", "(LL7/l;)V", "LA8/a;", "()LA8/a;", "g", "(LA8/a;)V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class FastPassDetailScreen implements p283v8.k {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private RequestStatus requestStatus;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private List<? extends R7.a> reservedTickets;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private R7.c fastPassInfo;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    private EnumC1451l fastPassFacilityCategory;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata and from toString */
    private A8.a<FastPassDetailScreen> actionsError;

    public FastPassDetailScreen() {
        this(null, null, null, null, null, 31, null);
    }

    @Override // p283v8.k
    public void a(RequestStatus requestStatus) {
        C4448t.f(requestStatus, "<set-?>");
        this.requestStatus = requestStatus;
    }

    public final A8.a<FastPassDetailScreen> b() {
        return this.actionsError;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final EnumC1451l getFastPassFacilityCategory() {
        return this.fastPassFacilityCategory;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final R7.c getFastPassInfo() {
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
        return C4448t.a(this.requestStatus, fastPassDetailScreen.requestStatus) && C4448t.a(this.reservedTickets, fastPassDetailScreen.reservedTickets) && C4448t.a(this.fastPassInfo, fastPassDetailScreen.fastPassInfo) && this.fastPassFacilityCategory == fastPassDetailScreen.fastPassFacilityCategory && C4448t.a(this.actionsError, fastPassDetailScreen.actionsError);
    }

    public final List<R7.a> f() {
        return this.reservedTickets;
    }

    public final void g(A8.a<FastPassDetailScreen> aVar) {
        this.actionsError = aVar;
    }

    public final void h(EnumC1451l enumC1451l) {
        this.fastPassFacilityCategory = enumC1451l;
    }

    public int hashCode() {
        int iHashCode = this.requestStatus.hashCode() * 31;
        List<? extends R7.a> list = this.reservedTickets;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        R7.c cVar = this.fastPassInfo;
        int iHashCode3 = (iHashCode2 + (cVar == null ? 0 : cVar.hashCode())) * 31;
        EnumC1451l enumC1451l = this.fastPassFacilityCategory;
        int iHashCode4 = (iHashCode3 + (enumC1451l == null ? 0 : enumC1451l.hashCode())) * 31;
        A8.a<FastPassDetailScreen> aVar = this.actionsError;
        return iHashCode4 + (aVar != null ? aVar.hashCode() : 0);
    }

    public final void i(R7.c cVar) {
        this.fastPassInfo = cVar;
    }

    public final void j(List<? extends R7.a> list) {
        this.reservedTickets = list;
    }

    public String toString() {
        return "FastPassDetailScreen(requestStatus=" + this.requestStatus + ", reservedTickets=" + this.reservedTickets + ", fastPassInfo=" + this.fastPassInfo + ", fastPassFacilityCategory=" + this.fastPassFacilityCategory + ", actionsError=" + this.actionsError + ")";
    }

    public FastPassDetailScreen(RequestStatus requestStatus, List<? extends R7.a> list, R7.c cVar, EnumC1451l enumC1451l, A8.a<FastPassDetailScreen> aVar) {
        C4448t.f(requestStatus, "requestStatus");
        this.requestStatus = requestStatus;
        this.reservedTickets = list;
        this.fastPassInfo = cVar;
        this.fastPassFacilityCategory = enumC1451l;
        this.actionsError = aVar;
    }

    public /* synthetic */ FastPassDetailScreen(RequestStatus requestStatus, List list, R7.c cVar, EnumC1451l enumC1451l, A8.a aVar, int i10, C4440k c4440k) {
        this((i10 & 1) != 0 ? new RequestStatus(null, null, 3, null) : requestStatus, (i10 & 2) != 0 ? null : list, (i10 & 4) != 0 ? null : cVar, (i10 & 8) != 0 ? null : enumC1451l, (i10 & 16) != 0 ? null : aVar);
    }
}
