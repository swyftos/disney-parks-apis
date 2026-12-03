package D8;

import jp.tokyodisneyresort.portalapp.domain.apis.responses.CreditCardResponse;
import p066w8.RequestStatus;

/* JADX INFO: renamed from: D8.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CreditInfoScreenStore.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public final class C0302d extends r7.a<C0301c> {
    public final hc.a<RequestStatus> b;
    public final hc.a<Boolean> c;
    public final hc.a<CreditCardResponse> d;
    public final hc.a<p058ta.a> e;
    public final hc.a<Boolean> f;
    public final hc.a<Boolean> g;
    public final hc.a<B8.a<C0301c>> h;

    public C0302d() {
        ((r7.a) this).a = new C0301c();
        this.b = hc.a.B();
        this.c = hc.a.B();
        this.d = hc.a.B();
        this.e = hc.a.B();
        this.f = hc.a.B();
        this.g = hc.a.B();
        this.h = hc.a.B();
    }

    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public C0301c a() {
        C0301c c0301c = new C0301c();
        c0301c.a(((C0301c) ((r7.a) this).a).getRequestStatus());
        c0301c.l(((C0301c) ((r7.a) this).a).getIsCardExists());
        c0301c.m(((C0301c) ((r7.a) this).a).getCreditCardResponse());
        c0301c.n(((C0301c) ((r7.a) this).a).getCreditStep());
        c0301c.j(((C0301c) ((r7.a) this).a).getIsCardChanged());
        c0301c.k(((C0301c) ((r7.a) this).a).getIsCardDeleted());
        c0301c.i(((C0301c) ((r7.a) this).a).b());
        return c0301c;
    }

    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public void c(C0301c c0301c) {
        if (c0301c.getRequestStatus() != null && (((C0301c) ((r7.a) this).a).getRequestStatus() == null || !((C0301c) ((r7.a) this).a).getRequestStatus().equals(c0301c.getRequestStatus()))) {
            ((C0301c) ((r7.a) this).a).a(c0301c.getRequestStatus());
            this.b.e(c0301c.getRequestStatus());
        }
        if (((C0301c) ((r7.a) this).a).getIsCardExists() != c0301c.getIsCardExists()) {
            ((C0301c) ((r7.a) this).a).l(c0301c.getIsCardExists());
            this.c.e(Boolean.valueOf(c0301c.getIsCardExists()));
        }
        if (((C0301c) ((r7.a) this).a).getCreditCardResponse() == null || !((C0301c) ((r7.a) this).a).getCreditCardResponse().equals(c0301c.getCreditCardResponse())) {
            ((C0301c) ((r7.a) this).a).m(c0301c.getCreditCardResponse());
            this.d.e(c0301c.getCreditCardResponse());
        }
        if (((C0301c) ((r7.a) this).a).getCreditStep() == null || !((C0301c) ((r7.a) this).a).getCreditStep().equals(c0301c.getCreditStep())) {
            ((C0301c) ((r7.a) this).a).n(c0301c.getCreditStep());
            this.e.e(c0301c.getCreditStep());
        }
        if (((C0301c) ((r7.a) this).a).getIsCardChanged() != c0301c.getIsCardChanged()) {
            ((C0301c) ((r7.a) this).a).j(c0301c.getIsCardChanged());
            this.f.e(Boolean.valueOf(c0301c.getIsCardChanged()));
        }
        if (((C0301c) ((r7.a) this).a).getIsCardDeleted() != c0301c.getIsCardDeleted()) {
            ((C0301c) ((r7.a) this).a).k(c0301c.getIsCardDeleted());
            this.g.e(Boolean.valueOf(c0301c.getIsCardDeleted()));
        }
        if (((C0301c) ((r7.a) this).a).b() == null || !((C0301c) ((r7.a) this).a).b().equals(c0301c.b())) {
            ((C0301c) ((r7.a) this).a).i(c0301c.b());
            this.h.e(c0301c.b());
        }
    }
}
