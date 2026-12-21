package C8;

import jp.tokyodisneyresort.portalapp.domain.apis.responses.CreditCardResponse;
import p283v8.RequestStatus;

/* JADX INFO: renamed from: C8.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CreditInfoScreenStore.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
public final class C0745d extends p178n7.a<C0744c> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final hc.a<RequestStatus> f1245b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final hc.a<Boolean> f1246c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final hc.a<CreditCardResponse> f1247d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final hc.a<p246sa.a> f1248e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final hc.a<Boolean> f1249f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final hc.a<Boolean> f1250g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final hc.a<A8.a<C0744c>> f1251h;

    /* JADX WARN: Type inference failed for: r0v0, types: [C8.c, T] */
    public C0745d() {
        this.f48859a = new C0744c();
        this.f1245b = hc.a.B();
        this.f1246c = hc.a.B();
        this.f1247d = hc.a.B();
        this.f1248e = hc.a.B();
        this.f1249f = hc.a.B();
        this.f1250g = hc.a.B();
        this.f1251h = hc.a.B();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p178n7.a
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public C0744c a() {
        C0744c c0744c = new C0744c();
        c0744c.a(((C0744c) this.f48859a).getRequestStatus());
        c0744c.l(((C0744c) this.f48859a).getIsCardExists());
        c0744c.m(((C0744c) this.f48859a).getCreditCardResponse());
        c0744c.n(((C0744c) this.f48859a).getCreditStep());
        c0744c.j(((C0744c) this.f48859a).getIsCardChanged());
        c0744c.k(((C0744c) this.f48859a).getIsCardDeleted());
        c0744c.i(((C0744c) this.f48859a).b());
        return c0744c;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p178n7.a
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public void c(C0744c c0744c) {
        if (c0744c.getRequestStatus() != null && (((C0744c) this.f48859a).getRequestStatus() == null || !((C0744c) this.f48859a).getRequestStatus().equals(c0744c.getRequestStatus()))) {
            ((C0744c) this.f48859a).a(c0744c.getRequestStatus());
            this.f1245b.e(c0744c.getRequestStatus());
        }
        if (((C0744c) this.f48859a).getIsCardExists() != c0744c.getIsCardExists()) {
            ((C0744c) this.f48859a).l(c0744c.getIsCardExists());
            this.f1246c.e(Boolean.valueOf(c0744c.getIsCardExists()));
        }
        if (((C0744c) this.f48859a).getCreditCardResponse() == null || !((C0744c) this.f48859a).getCreditCardResponse().equals(c0744c.getCreditCardResponse())) {
            ((C0744c) this.f48859a).m(c0744c.getCreditCardResponse());
            this.f1247d.e(c0744c.getCreditCardResponse());
        }
        if (((C0744c) this.f48859a).getCreditStep() == null || !((C0744c) this.f48859a).getCreditStep().equals(c0744c.getCreditStep())) {
            ((C0744c) this.f48859a).n(c0744c.getCreditStep());
            this.f1248e.e(c0744c.getCreditStep());
        }
        if (((C0744c) this.f48859a).getIsCardChanged() != c0744c.getIsCardChanged()) {
            ((C0744c) this.f48859a).j(c0744c.getIsCardChanged());
            this.f1249f.e(Boolean.valueOf(c0744c.getIsCardChanged()));
        }
        if (((C0744c) this.f48859a).getIsCardDeleted() != c0744c.getIsCardDeleted()) {
            ((C0744c) this.f48859a).k(c0744c.getIsCardDeleted());
            this.f1250g.e(Boolean.valueOf(c0744c.getIsCardDeleted()));
        }
        if (((C0744c) this.f48859a).b() == null || !((C0744c) this.f48859a).b().equals(c0744c.b())) {
            ((C0744c) this.f48859a).i(c0744c.b());
            this.f1251h.e(c0744c.b());
        }
    }
}
