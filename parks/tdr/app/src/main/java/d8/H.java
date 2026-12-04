package D8;

import java.util.Date;
import java.util.List;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.FacilitySuspensionResponse;
import jp.tokyodisneyresort.portalapp.domain.apis.responses.ParkConditionResponseV3;
import jp.tokyodisneyresort.portalapp.domain.data.ParkOperationCalendar;

/* JADX INFO: compiled from: ParkInfoScreenStore.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public final class H extends r7.a<G> {
    public final hc.a<u7.a> b;
    public final hc.a<Date> c;
    public final hc.a<List<? extends Date>> d;
    public final hc.a<O7.N> e;
    public final hc.a<List<? extends ParkOperationCalendar>> f;
    public final hc.a<ParkConditionResponseV3> g;
    public final hc.a<FacilitySuspensionResponse> h;
    public final hc.a<B8.a<G>> i;

    public H() {
        ((r7.a) this).a = new G();
        this.b = hc.a.B();
        this.c = hc.a.C(((G) ((r7.a) this).a).getSelectedDate());
        this.d = hc.a.B();
        this.e = hc.a.B();
        this.f = hc.a.B();
        this.g = hc.a.B();
        this.h = hc.a.B();
        this.i = hc.a.B();
    }

    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public G a() {
        G g = new G();
        g.n(((G) ((r7.a) this).a).getRequestStatus());
        g.o(((G) ((r7.a) this).a).getSelectedDate());
        g.q(((G) ((r7.a) this).a).i());
        g.p(((G) ((r7.a) this).a).getSelectedPark());
        g.l(((G) ((r7.a) this).a).d());
        g.m(((G) ((r7.a) this).a).getParkCondition());
        g.k(((G) ((r7.a) this).a).getFacilitySuspension());
        g.j(((G) ((r7.a) this).a).b());
        return g;
    }

    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public void c(G g) {
        if (g.getRequestStatus() != null && (((G) ((r7.a) this).a).getRequestStatus() == null || !((G) ((r7.a) this).a).getRequestStatus().equals(g.getRequestStatus()))) {
            ((G) ((r7.a) this).a).n(g.getRequestStatus());
            this.b.e(g.getRequestStatus());
        }
        if (g.getSelectedDate() != null && (((G) ((r7.a) this).a).getSelectedDate() == null || !((G) ((r7.a) this).a).getSelectedDate().equals(g.getSelectedDate()))) {
            ((G) ((r7.a) this).a).o(g.getSelectedDate());
            this.c.e(g.getSelectedDate());
        }
        if (g.i() != null && (((G) ((r7.a) this).a).i() == null || !((G) ((r7.a) this).a).i().equals(g.i()))) {
            ((G) ((r7.a) this).a).q(g.i());
            this.d.e(g.i());
        }
        if (g.getSelectedPark() != null && (((G) ((r7.a) this).a).getSelectedPark() == null || !((G) ((r7.a) this).a).getSelectedPark().equals(g.getSelectedPark()))) {
            ((G) ((r7.a) this).a).p(g.getSelectedPark());
            this.e.e(g.getSelectedPark());
        }
        if (g.d() != null && (((G) ((r7.a) this).a).d() == null || !((G) ((r7.a) this).a).d().equals(g.d()))) {
            ((G) ((r7.a) this).a).l(g.d());
            this.f.e(g.d());
        }
        if (g.getParkCondition() != null && (((G) ((r7.a) this).a).getParkCondition() == null || !((G) ((r7.a) this).a).getParkCondition().equals(g.getParkCondition()))) {
            ((G) ((r7.a) this).a).m(g.getParkCondition());
            this.g.e(g.getParkCondition());
        }
        if (g.getFacilitySuspension() != null && (((G) ((r7.a) this).a).getFacilitySuspension() == null || !((G) ((r7.a) this).a).getFacilitySuspension().equals(g.getFacilitySuspension()))) {
            ((G) ((r7.a) this).a).k(g.getFacilitySuspension());
            this.h.e(g.getFacilitySuspension());
        }
        if (((G) ((r7.a) this).a).b() == null || !((G) ((r7.a) this).a).b().equals(g.b())) {
            ((G) ((r7.a) this).a).j(g.b());
            this.i.e(g.b());
        }
    }
}
