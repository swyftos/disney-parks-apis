package C8;

import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;

/* JADX INFO: renamed from: C8.y, reason: from toString */
/* JADX INFO: compiled from: MainScreen.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\f\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\rR\"\u0010\u0004\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u0019\u001a\u0004\b\u001e\u0010\u001b\"\u0004\b\u001f\u0010\rR*\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010 \u001a\u0004\b\u001d\u0010!\"\u0004\b\"\u0010#¨\u0006$"}, d2 = {"LC8/y;", "Lo7/a;", "Lq7/a;", "requestStatus", "receivedTicketRequestStatus", "LA8/a;", "LC8/s;", "actionsError", "<init>", "(Lq7/a;Lq7/a;LA8/a;)V", "status", "Lza/G;", "a", "(Lq7/a;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lq7/a;", "d", "()Lq7/a;", "g", "b", "c", "f", "LA8/a;", "()LA8/a;", "e", "(LA8/a;)V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class MainScreen implements p191o7.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private p217q7.a requestStatus;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private p217q7.a receivedTicketRequestStatus;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private A8.a<LoadingScreen> actionsError;

    public MainScreen() {
        this(null, null, null, 7, null);
    }

    @Override // p191o7.a
    public void a(p217q7.a status) {
        C4448t.f(status, "status");
        this.requestStatus = status;
    }

    public final A8.a<LoadingScreen> b() {
        return this.actionsError;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final p217q7.a getReceivedTicketRequestStatus() {
        return this.receivedTicketRequestStatus;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final p217q7.a getRequestStatus() {
        return this.requestStatus;
    }

    public final void e(A8.a<LoadingScreen> aVar) {
        this.actionsError = aVar;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MainScreen)) {
            return false;
        }
        MainScreen mainScreen = (MainScreen) other;
        return this.requestStatus == mainScreen.requestStatus && this.receivedTicketRequestStatus == mainScreen.receivedTicketRequestStatus && C4448t.a(this.actionsError, mainScreen.actionsError);
    }

    public final void f(p217q7.a aVar) {
        C4448t.f(aVar, "<set-?>");
        this.receivedTicketRequestStatus = aVar;
    }

    public final void g(p217q7.a aVar) {
        C4448t.f(aVar, "<set-?>");
        this.requestStatus = aVar;
    }

    public int hashCode() {
        int iHashCode = ((this.requestStatus.hashCode() * 31) + this.receivedTicketRequestStatus.hashCode()) * 31;
        A8.a<LoadingScreen> aVar = this.actionsError;
        return iHashCode + (aVar == null ? 0 : aVar.hashCode());
    }

    public String toString() {
        return "MainScreen(requestStatus=" + this.requestStatus + ", receivedTicketRequestStatus=" + this.receivedTicketRequestStatus + ", actionsError=" + this.actionsError + ")";
    }

    public MainScreen(p217q7.a requestStatus, p217q7.a receivedTicketRequestStatus, A8.a<LoadingScreen> aVar) {
        C4448t.f(requestStatus, "requestStatus");
        C4448t.f(receivedTicketRequestStatus, "receivedTicketRequestStatus");
        this.requestStatus = requestStatus;
        this.receivedTicketRequestStatus = receivedTicketRequestStatus;
        this.actionsError = aVar;
    }

    public /* synthetic */ MainScreen(p217q7.a aVar, p217q7.a aVar2, A8.a aVar3, int i10, C4440k c4440k) {
        this((i10 & 1) != 0 ? p217q7.a.STILL : aVar, (i10 & 2) != 0 ? p217q7.a.STILL : aVar2, (i10 & 4) != 0 ? null : aVar3);
    }
}
