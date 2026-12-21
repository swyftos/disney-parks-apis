package C8;

import java.util.List;
import jp.tokyodisneyresort.portalapp.domain.data.FastPassStandardEntitlementV2;
import p144kotlin.Metadata;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p283v8.RequestStatus;

/* JADX INFO: renamed from: C8.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FastPassCancelScreen.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0017\b\u0007\u0018\u00002\u00020\u0001BS\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0004\u0012\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rR\"\u0010\u0003\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u000e\u0010\u0012R(\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R(\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u0014\u001a\u0004\b\u001a\u0010\u0016\"\u0004\b\u001b\u0010\u0018R(\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0014\u001a\u0004\b\u0019\u0010\u0016\"\u0004\b\u001c\u0010\u0018R*\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\n8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001d\u001a\u0004\b\u0013\u0010\u001e\"\u0004\b\u001f\u0010 ¨\u0006!"}, d2 = {"LC8/g;", "Lv8/k;", "Lv8/u;", "requestStatus", "", "Ljp/tokyodisneyresort/portalapp/domain/data/FastPassStandardEntitlementV2;", "tickets", "selectedTickets", "", "canceledEntitlementIds", "LA8/a;", "actionsError", "<init>", "(Lv8/u;Ljava/util/List;Ljava/util/List;Ljava/util/List;LA8/a;)V", "a", "Lv8/u;", "d", "()Lv8/u;", "(Lv8/u;)V", "b", "Ljava/util/List;", "f", "()Ljava/util/List;", "j", "(Ljava/util/List;)V", "c", "e", "i", "h", "LA8/a;", "()LA8/a;", "g", "(LA8/a;)V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C0748g implements p283v8.k {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private RequestStatus requestStatus;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private List<? extends FastPassStandardEntitlementV2> tickets;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private List<? extends FastPassStandardEntitlementV2> selectedTickets;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private List<String> canceledEntitlementIds;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private A8.a<C0748g> actionsError;

    public C0748g() {
        this(null, null, null, null, null, 31, null);
    }

    @Override // p283v8.k
    public void a(RequestStatus requestStatus) {
        C4448t.f(requestStatus, "<set-?>");
        this.requestStatus = requestStatus;
    }

    public final A8.a<C0748g> b() {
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

    public final void g(A8.a<C0748g> aVar) {
        this.actionsError = aVar;
    }

    public final void h(List<String> list) {
        C4448t.f(list, "<set-?>");
        this.canceledEntitlementIds = list;
    }

    public final void i(List<? extends FastPassStandardEntitlementV2> list) {
        C4448t.f(list, "<set-?>");
        this.selectedTickets = list;
    }

    public final void j(List<? extends FastPassStandardEntitlementV2> list) {
        C4448t.f(list, "<set-?>");
        this.tickets = list;
    }

    public C0748g(RequestStatus requestStatus, List<? extends FastPassStandardEntitlementV2> tickets, List<? extends FastPassStandardEntitlementV2> selectedTickets, List<String> canceledEntitlementIds, A8.a<C0748g> aVar) {
        C4448t.f(requestStatus, "requestStatus");
        C4448t.f(tickets, "tickets");
        C4448t.f(selectedTickets, "selectedTickets");
        C4448t.f(canceledEntitlementIds, "canceledEntitlementIds");
        this.requestStatus = requestStatus;
        this.tickets = tickets;
        this.selectedTickets = selectedTickets;
        this.canceledEntitlementIds = canceledEntitlementIds;
        this.actionsError = aVar;
    }

    public /* synthetic */ C0748g(RequestStatus requestStatus, List list, List list2, List list3, A8.a aVar, int i10, C4440k c4440k) {
        this((i10 & 1) != 0 ? new RequestStatus(null, null, 3, null) : requestStatus, (i10 & 2) != 0 ? C4423q.k() : list, (i10 & 4) != 0 ? C4423q.k() : list2, (i10 & 8) != 0 ? C4423q.k() : list3, (i10 & 16) != 0 ? null : aVar);
    }
}
