package C8;

import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p283v8.RequestStatus;

/* JADX INFO: renamed from: C8.J, reason: from toString */
/* JADX INFO: compiled from: PortalFirebaseMessagingScreen.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\"\u0010\u0003\u001a\u00020\u00028\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0013\u0010\u0017R*\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u001a\"\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"LC8/J;", "Lv8/k;", "Lv8/u;", "requestStatus", "LA8/a;", "actionsError", "<init>", "(Lv8/u;LA8/a;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lv8/u;", "getRequestStatus", "()Lv8/u;", "(Lv8/u;)V", "b", "LA8/a;", "()LA8/a;", "c", "(LA8/a;)V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class PortalFirebaseMessagingScreen implements p283v8.k {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private RequestStatus requestStatus;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private A8.a<PortalFirebaseMessagingScreen> actionsError;

    /* JADX WARN: Multi-variable type inference failed */
    public PortalFirebaseMessagingScreen() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    @Override // p283v8.k
    public void a(RequestStatus uVar) {
        C4448t.f(uVar, "<set-?>");
        this.requestStatus = uVar;
    }

    public final A8.a<PortalFirebaseMessagingScreen> b() {
        return this.actionsError;
    }

    public final void c(A8.a<PortalFirebaseMessagingScreen> aVar) {
        this.actionsError = aVar;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PortalFirebaseMessagingScreen)) {
            return false;
        }
        PortalFirebaseMessagingScreen portalFirebaseMessagingScreen = (PortalFirebaseMessagingScreen) other;
        return C4448t.a(this.requestStatus, portalFirebaseMessagingScreen.requestStatus) && C4448t.a(this.actionsError, portalFirebaseMessagingScreen.actionsError);
    }

    public int hashCode() {
        int iHashCode = this.requestStatus.hashCode() * 31;
        A8.a<PortalFirebaseMessagingScreen> aVar = this.actionsError;
        return iHashCode + (aVar == null ? 0 : aVar.hashCode());
    }

    public String toString() {
        return "PortalFirebaseMessagingScreen(requestStatus=" + this.requestStatus + ", actionsError=" + this.actionsError + ")";
    }

    public PortalFirebaseMessagingScreen(RequestStatus requestStatus, A8.a<PortalFirebaseMessagingScreen> aVar) {
        C4448t.f(requestStatus, "requestStatus");
        this.requestStatus = requestStatus;
        this.actionsError = aVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ PortalFirebaseMessagingScreen(RequestStatus uVar, A8.a aVar, int i10, C4440k c4440k) {
        p283v8.t tVar = null;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        if ((i10 & 1) != 0) {
            uVar = new RequestStatus(tVar, objArr2 == true ? 1 : 0, 3, objArr == true ? 1 : 0);
        }
        this(uVar, (i10 & 2) != 0 ? null : aVar);
    }
}
