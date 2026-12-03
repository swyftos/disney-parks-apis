package D8;

import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;
import p066w8.RequestStatus;

/* JADX INFO: renamed from: D8.a, reason: case insensitive filesystem and from toString */
/* JADX INFO: compiled from: BaseFastPassState.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0012\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\"\u0010\u0003\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0015\u0010\u0019R$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR*\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010 \u001a\u0004\b\u001a\u0010!\"\u0004\b\"\u0010#¨\u0006$"}, d2 = {"LD8/a;", "Lw8/j;", "Lw8/t;", "requestStatus", "LU7/c;", "fastPassInfo", "LB8/a;", "actionsError", "<init>", "(Lw8/t;LU7/c;LB8/a;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lw8/t;", "d", "()Lw8/t;", "(Lw8/t;)V", "b", "LU7/c;", "c", "()LU7/c;", "f", "(LU7/c;)V", "LB8/a;", "()LB8/a;", "e", "(LB8/a;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final /* data */ class BaseFastPassState implements p066w8.j {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    private RequestStatus requestStatus;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    private U7.c fastPassInfo;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    private B8.a<BaseFastPassState> actionsError;

    public BaseFastPassState() {
        this(null, null, null, 7, null);
    }

    @Override // p066w8.j
    public void a(RequestStatus requestStatus) {
        C1346t.f(requestStatus, "<set-?>");
        this.requestStatus = requestStatus;
    }

    public final B8.a<BaseFastPassState> b() {
        return this.actionsError;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final U7.c getFastPassInfo() {
        return this.fastPassInfo;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public RequestStatus getRequestStatus() {
        return this.requestStatus;
    }

    public final void e(B8.a<BaseFastPassState> aVar) {
        this.actionsError = aVar;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BaseFastPassState)) {
            return false;
        }
        BaseFastPassState baseFastPassState = (BaseFastPassState) other;
        return C1346t.a(this.requestStatus, baseFastPassState.requestStatus) && C1346t.a(this.fastPassInfo, baseFastPassState.fastPassInfo) && C1346t.a(this.actionsError, baseFastPassState.actionsError);
    }

    public final void f(U7.c cVar) {
        this.fastPassInfo = cVar;
    }

    public int hashCode() {
        int iHashCode = this.requestStatus.hashCode() * 31;
        U7.c cVar = this.fastPassInfo;
        int iHashCode2 = (iHashCode + (cVar == null ? 0 : cVar.hashCode())) * 31;
        B8.a<BaseFastPassState> aVar = this.actionsError;
        return iHashCode2 + (aVar != null ? aVar.hashCode() : 0);
    }

    public String toString() {
        return "BaseFastPassState(requestStatus=" + this.requestStatus + ", fastPassInfo=" + this.fastPassInfo + ", actionsError=" + this.actionsError + ")";
    }

    public BaseFastPassState(RequestStatus requestStatus, U7.c cVar, B8.a<BaseFastPassState> aVar) {
        C1346t.f(requestStatus, "requestStatus");
        this.requestStatus = requestStatus;
        this.fastPassInfo = cVar;
        this.actionsError = aVar;
    }

    public /* synthetic */ BaseFastPassState(RequestStatus requestStatus, U7.c cVar, B8.a aVar, int i, C1338k c1338k) {
        this((i & 1) != 0 ? new RequestStatus(null, null, 3, null) : requestStatus, (i & 2) != 0 ? null : cVar, (i & 4) != 0 ? null : aVar);
    }
}
