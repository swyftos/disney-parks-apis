package C8;

import p283v8.RequestStatus;

/* JADX INFO: renamed from: C8.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: BaseFastPassStateStore.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
public final class C0743b extends p178n7.a<BaseFastPassState> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final hc.a<RequestStatus> f1235b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final hc.a<R7.c> f1236c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final hc.a<A8.a<BaseFastPassState>> f1237d;

    /* JADX WARN: Type inference failed for: r0v0, types: [C8.a, T] */
    public C0743b() {
        this.f48859a = new BaseFastPassState();
        this.f1235b = hc.a.B();
        this.f1236c = hc.a.B();
        this.f1237d = hc.a.B();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p178n7.a
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public BaseFastPassState a() {
        BaseFastPassState baseFastPassState = new BaseFastPassState();
        baseFastPassState.a(((BaseFastPassState) this.f48859a).getRequestStatus());
        baseFastPassState.f(((BaseFastPassState) this.f48859a).getFastPassInfo());
        baseFastPassState.e(((BaseFastPassState) this.f48859a).b());
        return baseFastPassState;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p178n7.a
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public void c(BaseFastPassState baseFastPassState) {
        if (baseFastPassState.getRequestStatus() != null && (((BaseFastPassState) this.f48859a).getRequestStatus() == null || !((BaseFastPassState) this.f48859a).getRequestStatus().equals(baseFastPassState.getRequestStatus()))) {
            ((BaseFastPassState) this.f48859a).a(baseFastPassState.getRequestStatus());
            this.f1235b.e(baseFastPassState.getRequestStatus());
        }
        if (((BaseFastPassState) this.f48859a).getFastPassInfo() == null || !((BaseFastPassState) this.f48859a).getFastPassInfo().equals(baseFastPassState.getFastPassInfo())) {
            ((BaseFastPassState) this.f48859a).f(baseFastPassState.getFastPassInfo());
            this.f1236c.e(baseFastPassState.getFastPassInfo());
        }
        if (((BaseFastPassState) this.f48859a).b() == null || !((BaseFastPassState) this.f48859a).b().equals(baseFastPassState.b())) {
            ((BaseFastPassState) this.f48859a).e(baseFastPassState.b());
            this.f1237d.e(baseFastPassState.b());
        }
    }
}
