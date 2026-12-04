package D8;

import jp.tokyodisneyresort.portalapp.domain.apis.responses.FutureMultiAssignResponse;
import p066w8.RequestStatus;

/* JADX INFO: renamed from: D8.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FastPassInfoScreenStore.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public final class C0310l extends r7.a<C0309k> {
    public final hc.a<RequestStatus> b;
    public final hc.a<U7.c> c;
    public final hc.a<Integer> d;
    public final hc.a<FutureMultiAssignResponse> e;
    public final hc.a<B8.a<C0309k>> f;

    public C0310l() {
        ((r7.a) this).a = new C0309k();
        this.b = hc.a.B();
        this.c = hc.a.B();
        this.d = hc.a.B();
        this.e = hc.a.B();
        this.f = hc.a.B();
    }

    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public C0309k a() {
        C0309k c0309k = new C0309k();
        c0309k.a(((C0309k) ((r7.a) this).a).getRequestStatus());
        c0309k.h(((C0309k) ((r7.a) this).a).getFastPassInfo());
        c0309k.j(((C0309k) ((r7.a) this).a).getSelectedPosition());
        c0309k.i(((C0309k) ((r7.a) this).a).getFutureMultiAssignResponse());
        c0309k.g(((C0309k) ((r7.a) this).a).b());
        return c0309k;
    }

    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public void c(C0309k c0309k) {
        if (c0309k.getRequestStatus() != null && (((C0309k) ((r7.a) this).a).getRequestStatus() == null || !((C0309k) ((r7.a) this).a).getRequestStatus().equals(c0309k.getRequestStatus()))) {
            ((C0309k) ((r7.a) this).a).a(c0309k.getRequestStatus());
            this.b.e(c0309k.getRequestStatus());
        }
        if (c0309k.getFastPassInfo() != null && (((C0309k) ((r7.a) this).a).getFastPassInfo() == null || !((C0309k) ((r7.a) this).a).getFastPassInfo().equals(c0309k.getFastPassInfo()))) {
            ((C0309k) ((r7.a) this).a).h(c0309k.getFastPassInfo());
            this.c.e(c0309k.getFastPassInfo());
        }
        if (((C0309k) ((r7.a) this).a).getSelectedPosition() != c0309k.getSelectedPosition()) {
            ((C0309k) ((r7.a) this).a).j(c0309k.getSelectedPosition());
            this.d.e(Integer.valueOf(c0309k.getSelectedPosition()));
        }
        if (((C0309k) ((r7.a) this).a).getFutureMultiAssignResponse() == null || !((C0309k) ((r7.a) this).a).getFutureMultiAssignResponse().equals(c0309k.getFutureMultiAssignResponse())) {
            ((C0309k) ((r7.a) this).a).i(c0309k.getFutureMultiAssignResponse());
            this.e.e(c0309k.getFutureMultiAssignResponse());
        }
        if (((C0309k) ((r7.a) this).a).b() == null || !((C0309k) ((r7.a) this).a).b().equals(c0309k.b())) {
            ((C0309k) ((r7.a) this).a).g(c0309k.b());
            this.f.e(c0309k.b());
        }
    }
}
