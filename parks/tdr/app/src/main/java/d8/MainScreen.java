package D8;

import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: renamed from: D8.y, reason: from toString */
/* JADX INFO: compiled from: MainScreen.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\f\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\rR\"\u0010\u0004\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u0019\u001a\u0004\b\u001e\u0010\u001b\"\u0004\b\u001f\u0010\rR*\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010 \u001a\u0004\b\u001d\u0010!\"\u0004\b\"\u0010#¨\u0006$"}, d2 = {"LD8/y;", "Ls7/a;", "Lu7/a;", "requestStatus", "receivedTicketRequestStatus", "LB8/a;", "LD8/s;", "actionsError", "<init>", "(Lu7/a;Lu7/a;LB8/a;)V", "status", "Lza/G;", "a", "(Lu7/a;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lu7/a;", "d", "()Lu7/a;", "g", "b", "c", "f", "LB8/a;", "()LB8/a;", "e", "(LB8/a;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final /* data */ class MainScreen implements s7.a {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    private u7.a requestStatus;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    private u7.a receivedTicketRequestStatus;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    private B8.a<LoadingScreen> actionsError;

    public MainScreen() {
        this(null, null, null, 7, null);
    }

    public void a(u7.a status) {
        C1346t.f(status, "status");
        this.requestStatus = status;
    }

    public final B8.a<LoadingScreen> b() {
        return this.actionsError;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final u7.a getReceivedTicketRequestStatus() {
        return this.receivedTicketRequestStatus;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final u7.a getRequestStatus() {
        return this.requestStatus;
    }

    public final void e(B8.a<LoadingScreen> aVar) {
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
        return this.requestStatus == mainScreen.requestStatus && this.receivedTicketRequestStatus == mainScreen.receivedTicketRequestStatus && C1346t.a(this.actionsError, mainScreen.actionsError);
    }

    public final void f(u7.a aVar) {
        C1346t.f(aVar, "<set-?>");
        this.receivedTicketRequestStatus = aVar;
    }

    public final void g(u7.a aVar) {
        C1346t.f(aVar, "<set-?>");
        this.requestStatus = aVar;
    }

    public int hashCode() {
        int iHashCode = ((this.requestStatus.hashCode() * 31) + this.receivedTicketRequestStatus.hashCode()) * 31;
        B8.a<LoadingScreen> aVar = this.actionsError;
        return iHashCode + (aVar == null ? 0 : aVar.hashCode());
    }

    public String toString() {
        return "MainScreen(requestStatus=" + this.requestStatus + ", receivedTicketRequestStatus=" + this.receivedTicketRequestStatus + ", actionsError=" + this.actionsError + ")";
    }

    public MainScreen(u7.a requestStatus, u7.a receivedTicketRequestStatus, B8.a<LoadingScreen> aVar) {
        C1346t.f(requestStatus, "requestStatus");
        C1346t.f(receivedTicketRequestStatus, "receivedTicketRequestStatus");
        this.requestStatus = requestStatus;
        this.receivedTicketRequestStatus = receivedTicketRequestStatus;
        this.actionsError = aVar;
    }

    public /* synthetic */ MainScreen(u7.a aVar, u7.a aVar2, B8.a aVar3, int i, C1338k c1338k) {
        this((i & 1) != 0 ? u7.a.b : aVar, (i & 2) != 0 ? u7.a.b : aVar2, (i & 4) != 0 ? null : aVar3);
    }
}
