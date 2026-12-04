package D8;

import java.util.List;
import jp.tokyodisneyresort.portalapp.domain.data.FastPassStandardEntitlementV2;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;
import p066w8.RequestStatus;

/* JADX INFO: renamed from: D8.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FastPassCancelScreen.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0017\b\u0007\u0018\u00002\u00020\u0001BS\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0004\u0012\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rR\"\u0010\u0003\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u000e\u0010\u0012R(\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R(\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u0014\u001a\u0004\b\u001a\u0010\u0016\"\u0004\b\u001b\u0010\u0018R(\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0014\u001a\u0004\b\u0019\u0010\u0016\"\u0004\b\u001c\u0010\u0018R*\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\n8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001d\u001a\u0004\b\u0013\u0010\u001e\"\u0004\b\u001f\u0010 ¨\u0006!"}, d2 = {"LD8/g;", "Lw8/j;", "Lw8/t;", "requestStatus", "", "Ljp/tokyodisneyresort/portalapp/domain/data/FastPassStandardEntitlementV2;", "tickets", "selectedTickets", "", "canceledEntitlementIds", "LB8/a;", "actionsError", "<init>", "(Lw8/t;Ljava/util/List;Ljava/util/List;Ljava/util/List;LB8/a;)V", "a", "Lw8/t;", "d", "()Lw8/t;", "(Lw8/t;)V", "b", "Ljava/util/List;", "f", "()Ljava/util/List;", "j", "(Ljava/util/List;)V", "c", "e", "i", "h", "LB8/a;", "()LB8/a;", "g", "(LB8/a;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class C0305g implements p066w8.j {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private RequestStatus requestStatus;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private List<? extends FastPassStandardEntitlementV2> tickets;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private List<? extends FastPassStandardEntitlementV2> selectedTickets;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private List<String> canceledEntitlementIds;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private B8.a<C0305g> actionsError;

    public C0305g() {
        this(null, null, null, null, null, 31, null);
    }

    @Override // p066w8.j
    public void a(RequestStatus tVar) {
        C1346t.f(tVar, "<set-?>");
        this.requestStatus = tVar;
    }

    public final B8.a<C0305g> b() {
        return this.actionsError;
    }

    public final List<String> c() {
        return this.canceledEntitlementIds;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public RequestStatus getRequestStatus() {
        return this.requestStatus;
    }

    public final List<FastPassStandardEntitlementV2> e() {
        return this.selectedTickets;
    }

    public final List<FastPassStandardEntitlementV2> f() {
        return this.tickets;
    }

    public final void g(B8.a<C0305g> aVar) {
        this.actionsError = aVar;
    }

    public final void h(List<String> list) {
        C1346t.f(list, "<set-?>");
        this.canceledEntitlementIds = list;
    }

    public final void i(List<? extends FastPassStandardEntitlementV2> list) {
        C1346t.f(list, "<set-?>");
        this.selectedTickets = list;
    }

    public final void j(List<? extends FastPassStandardEntitlementV2> list) {
        C1346t.f(list, "<set-?>");
        this.tickets = list;
    }

    public C0305g(RequestStatus requestStatus, List<? extends FastPassStandardEntitlementV2> tickets, List<? extends FastPassStandardEntitlementV2> selectedTickets, List<String> canceledEntitlementIds, B8.a<C0305g> aVar) {
        C1346t.f(requestStatus, "requestStatus");
        C1346t.f(tickets, "tickets");
        C1346t.f(selectedTickets, "selectedTickets");
        C1346t.f(canceledEntitlementIds, "canceledEntitlementIds");
        this.requestStatus = requestStatus;
        this.tickets = tickets;
        this.selectedTickets = selectedTickets;
        this.canceledEntitlementIds = canceledEntitlementIds;
        this.actionsError = aVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ C0305g(RequestStatus tVar, List list, List list2, List list3, B8.a aVar, int i, C1338k c1338k) {
        this((i & 1) != 0 ? new RequestStatus(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0) : tVar, (i & 2) != 0 ? C1321q.k() : list, (i & 4) != 0 ? C1321q.k() : list2, (i & 8) != 0 ? C1321q.k() : list3, (i & 16) != 0 ? null : aVar);
    }
}
