package C8;

import jp.tokyodisneyresort.portalapp.domain.apis.responses.FutureMultiAssignResponse;
import p283v8.RequestStatus;

/* JADX INFO: renamed from: C8.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FastPassInfoScreenStore.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
public final class C0753l extends p178n7.a<C0752k> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final hc.a<RequestStatus> f1281b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final hc.a<R7.c> f1282c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final hc.a<Integer> f1283d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final hc.a<FutureMultiAssignResponse> f1284e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final hc.a<A8.a<C0752k>> f1285f;

    /* JADX WARN: Type inference failed for: r0v0, types: [C8.k, T] */
    public C0753l() {
        this.f48859a = new C0752k();
        this.f1281b = hc.a.B();
        this.f1282c = hc.a.B();
        this.f1283d = hc.a.B();
        this.f1284e = hc.a.B();
        this.f1285f = hc.a.B();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p178n7.a
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public C0752k a() {
        C0752k c0752k = new C0752k();
        c0752k.a(((C0752k) this.f48859a).getRequestStatus());
        c0752k.h(((C0752k) this.f48859a).getFastPassInfo());
        c0752k.j(((C0752k) this.f48859a).getSelectedPosition());
        c0752k.i(((C0752k) this.f48859a).getFutureMultiAssignResponse());
        c0752k.g(((C0752k) this.f48859a).b());
        return c0752k;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p178n7.a
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public void c(C0752k c0752k) {
        if (c0752k.getRequestStatus() != null && (((C0752k) this.f48859a).getRequestStatus() == null || !((C0752k) this.f48859a).getRequestStatus().equals(c0752k.getRequestStatus()))) {
            ((C0752k) this.f48859a).a(c0752k.getRequestStatus());
            this.f1281b.e(c0752k.getRequestStatus());
        }
        if (c0752k.getFastPassInfo() != null && (((C0752k) this.f48859a).getFastPassInfo() == null || !((C0752k) this.f48859a).getFastPassInfo().equals(c0752k.getFastPassInfo()))) {
            ((C0752k) this.f48859a).h(c0752k.getFastPassInfo());
            this.f1282c.e(c0752k.getFastPassInfo());
        }
        if (((C0752k) this.f48859a).getSelectedPosition() != c0752k.getSelectedPosition()) {
            ((C0752k) this.f48859a).j(c0752k.getSelectedPosition());
            this.f1283d.e(Integer.valueOf(c0752k.getSelectedPosition()));
        }
        if (((C0752k) this.f48859a).getFutureMultiAssignResponse() == null || !((C0752k) this.f48859a).getFutureMultiAssignResponse().equals(c0752k.getFutureMultiAssignResponse())) {
            ((C0752k) this.f48859a).i(c0752k.getFutureMultiAssignResponse());
            this.f1284e.e(c0752k.getFutureMultiAssignResponse());
        }
        if (((C0752k) this.f48859a).b() == null || !((C0752k) this.f48859a).b().equals(c0752k.b())) {
            ((C0752k) this.f48859a).g(c0752k.b());
            this.f1285f.e(c0752k.b());
        }
    }
}
