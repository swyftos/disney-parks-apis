package C8;

import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p283v8.RequestStatus;

/* JADX INFO: renamed from: C8.a, reason: case insensitive filesystem and from toString */
/* JADX INFO: compiled from: BaseFastPassState.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0012\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\"\u0010\u0003\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0015\u0010\u0019R$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR*\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010 \u001a\u0004\b\u001a\u0010!\"\u0004\b\"\u0010#¨\u0006$"}, d2 = {"LC8/a;", "Lv8/k;", "Lv8/u;", "requestStatus", "LR7/c;", "fastPassInfo", "LA8/a;", "actionsError", "<init>", "(Lv8/u;LR7/c;LA8/a;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lv8/u;", "d", "()Lv8/u;", "(Lv8/u;)V", "b", "LR7/c;", "c", "()LR7/c;", "f", "(LR7/c;)V", "LA8/a;", "()LA8/a;", "e", "(LA8/a;)V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class BaseFastPassState implements p283v8.k {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private RequestStatus requestStatus;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private R7.c fastPassInfo;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private A8.a<BaseFastPassState> actionsError;

    public BaseFastPassState() {
        this(null, null, null, 7, null);
    }

    @Override // p283v8.k
    public void a(RequestStatus requestStatus) {
        C4448t.f(requestStatus, "<set-?>");
        this.requestStatus = requestStatus;
    }

    public final A8.a<BaseFastPassState> b() {
        return this.actionsError;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final R7.c getFastPassInfo() {
        return this.fastPassInfo;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public RequestStatus getRequestStatus() {
        return this.requestStatus;
    }

    public final void e(A8.a<BaseFastPassState> aVar) {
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
        return C4448t.a(this.requestStatus, baseFastPassState.requestStatus) && C4448t.a(this.fastPassInfo, baseFastPassState.fastPassInfo) && C4448t.a(this.actionsError, baseFastPassState.actionsError);
    }

    public final void f(R7.c cVar) {
        this.fastPassInfo = cVar;
    }

    public int hashCode() {
        int iHashCode = this.requestStatus.hashCode() * 31;
        R7.c cVar = this.fastPassInfo;
        int iHashCode2 = (iHashCode + (cVar == null ? 0 : cVar.hashCode())) * 31;
        A8.a<BaseFastPassState> aVar = this.actionsError;
        return iHashCode2 + (aVar != null ? aVar.hashCode() : 0);
    }

    public String toString() {
        return "BaseFastPassState(requestStatus=" + this.requestStatus + ", fastPassInfo=" + this.fastPassInfo + ", actionsError=" + this.actionsError + ")";
    }

    public BaseFastPassState(RequestStatus requestStatus, R7.c cVar, A8.a<BaseFastPassState> aVar) {
        C4448t.f(requestStatus, "requestStatus");
        this.requestStatus = requestStatus;
        this.fastPassInfo = cVar;
        this.actionsError = aVar;
    }

    public /* synthetic */ BaseFastPassState(RequestStatus requestStatus, R7.c cVar, A8.a aVar, int i10, C4440k c4440k) {
        this((i10 & 1) != 0 ? new RequestStatus(null, null, 3, null) : requestStatus, (i10 & 2) != 0 ? null : cVar, (i10 & 4) != 0 ? null : aVar);
    }
}
