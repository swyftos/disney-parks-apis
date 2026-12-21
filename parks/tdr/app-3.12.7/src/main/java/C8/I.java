package C8;

import java.util.Date;
import java.util.List;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.FacilitySuspensionResponse;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.ParkConditionResponseV3;
import jp.tokyodisneyresort.portalapp.domain.data.ParkOperationCalendar;

/* JADX INFO: compiled from: ParkInfoScreenStore.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
public final class I extends p178n7.a<H> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final hc.a<p217q7.a> f1181b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final hc.a<Date> f1182c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final hc.a<List<? extends Date>> f1183d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final hc.a<L7.N> f1184e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final hc.a<List<? extends ParkOperationCalendar>> f1185f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final hc.a<ParkConditionResponseV3> f1186g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final hc.a<FacilitySuspensionResponse> f1187h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final hc.a<A8.a<H>> f1188i;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [C8.H, T] */
    public I() {
        this.f48859a = new H();
        this.f1181b = hc.a.B();
        this.f1182c = hc.a.C(((H) this.f48859a).getSelectedDate());
        this.f1183d = hc.a.B();
        this.f1184e = hc.a.B();
        this.f1185f = hc.a.B();
        this.f1186g = hc.a.B();
        this.f1187h = hc.a.B();
        this.f1188i = hc.a.B();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p178n7.a
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public H a() {
        H h10 = new H();
        h10.n(((H) this.f48859a).getRequestStatus());
        h10.o(((H) this.f48859a).getSelectedDate());
        h10.q(((H) this.f48859a).i());
        h10.p(((H) this.f48859a).getSelectedPark());
        h10.l(((H) this.f48859a).d());
        h10.m(((H) this.f48859a).getParkCondition());
        h10.k(((H) this.f48859a).getFacilitySuspension());
        h10.j(((H) this.f48859a).b());
        return h10;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p178n7.a
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public void c(H h10) {
        if (h10.getRequestStatus() != null && (((H) this.f48859a).getRequestStatus() == null || !((H) this.f48859a).getRequestStatus().equals(h10.getRequestStatus()))) {
            ((H) this.f48859a).n(h10.getRequestStatus());
            this.f1181b.e(h10.getRequestStatus());
        }
        if (h10.getSelectedDate() != null && (((H) this.f48859a).getSelectedDate() == null || !((H) this.f48859a).getSelectedDate().equals(h10.getSelectedDate()))) {
            ((H) this.f48859a).o(h10.getSelectedDate());
            this.f1182c.e(h10.getSelectedDate());
        }
        if (h10.i() != null && (((H) this.f48859a).i() == null || !((H) this.f48859a).i().equals(h10.i()))) {
            ((H) this.f48859a).q(h10.i());
            this.f1183d.e(h10.i());
        }
        if (h10.getSelectedPark() != null && (((H) this.f48859a).getSelectedPark() == null || !((H) this.f48859a).getSelectedPark().equals(h10.getSelectedPark()))) {
            ((H) this.f48859a).p(h10.getSelectedPark());
            this.f1184e.e(h10.getSelectedPark());
        }
        if (h10.d() != null && (((H) this.f48859a).d() == null || !((H) this.f48859a).d().equals(h10.d()))) {
            ((H) this.f48859a).l(h10.d());
            this.f1185f.e(h10.d());
        }
        if (h10.getParkCondition() != null && (((H) this.f48859a).getParkCondition() == null || !((H) this.f48859a).getParkCondition().equals(h10.getParkCondition()))) {
            ((H) this.f48859a).m(h10.getParkCondition());
            this.f1186g.e(h10.getParkCondition());
        }
        if (h10.getFacilitySuspension() != null && (((H) this.f48859a).getFacilitySuspension() == null || !((H) this.f48859a).getFacilitySuspension().equals(h10.getFacilitySuspension()))) {
            ((H) this.f48859a).k(h10.getFacilitySuspension());
            this.f1187h.e(h10.getFacilitySuspension());
        }
        if (((H) this.f48859a).b() == null || !((H) this.f48859a).b().equals(h10.b())) {
            ((H) this.f48859a).j(h10.b());
            this.f1188i.e(h10.b());
        }
    }
}
