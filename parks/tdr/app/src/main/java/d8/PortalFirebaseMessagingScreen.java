package D8;

import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;
import p066w8.RequestStatus;

/* JADX INFO: renamed from: D8.I, reason: from toString */
/* JADX INFO: compiled from: PortalFirebaseMessagingScreen.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\"\u0010\u0003\u001a\u00020\u00028\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0013\u0010\u0017R*\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u001a\"\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"LD8/I;", "Lw8/j;", "Lw8/t;", "requestStatus", "LB8/a;", "actionsError", "<init>", "(Lw8/t;LB8/a;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lw8/t;", "getRequestStatus", "()Lw8/t;", "(Lw8/t;)V", "b", "LB8/a;", "()LB8/a;", "c", "(LB8/a;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final /* data */ class PortalFirebaseMessagingScreen implements p066w8.j {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    private RequestStatus requestStatus;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    private B8.a<PortalFirebaseMessagingScreen> actionsError;

    /* JADX WARN: Multi-variable type inference failed */
    public PortalFirebaseMessagingScreen() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    @Override // p066w8.j
    public void a(RequestStatus tVar) {
        C1346t.f(tVar, "<set-?>");
        this.requestStatus = tVar;
    }

    public final B8.a<PortalFirebaseMessagingScreen> b() {
        return this.actionsError;
    }

    public final void c(B8.a<PortalFirebaseMessagingScreen> aVar) {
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
        return C1346t.a(this.requestStatus, portalFirebaseMessagingScreen.requestStatus) && C1346t.a(this.actionsError, portalFirebaseMessagingScreen.actionsError);
    }

    public int hashCode() {
        int iHashCode = this.requestStatus.hashCode() * 31;
        B8.a<PortalFirebaseMessagingScreen> aVar = this.actionsError;
        return iHashCode + (aVar == null ? 0 : aVar.hashCode());
    }

    public String toString() {
        return "PortalFirebaseMessagingScreen(requestStatus=" + this.requestStatus + ", actionsError=" + this.actionsError + ")";
    }

    public PortalFirebaseMessagingScreen(RequestStatus requestStatus, B8.a<PortalFirebaseMessagingScreen> aVar) {
        C1346t.f(requestStatus, "requestStatus");
        this.requestStatus = requestStatus;
        this.actionsError = aVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ PortalFirebaseMessagingScreen(RequestStatus tVar, B8.a aVar, int i, C1338k c1338k) {
        p066w8.s sVar = null;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        if ((i & 1) != 0) {
            tVar = new RequestStatus(sVar, objArr2 == true ? 1 : 0, 3, objArr == true ? 1 : 0);
        }
        this(tVar, (i & 2) != 0 ? null : aVar);
    }
}
