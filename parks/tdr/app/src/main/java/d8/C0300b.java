package D8;

import p066w8.RequestStatus;

/* JADX INFO: renamed from: D8.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: BaseFastPassStateStore.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public final class C0300b extends r7.a<BaseFastPassState> {
    public final hc.a<RequestStatus> b;
    public final hc.a<U7.c> c;
    public final hc.a<B8.a<BaseFastPassState>> d;

    public C0300b() {
        ((r7.a) this).a = new BaseFastPassState();
        this.b = hc.a.B();
        this.c = hc.a.B();
        this.d = hc.a.B();
    }

    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public BaseFastPassState a() {
        BaseFastPassState baseFastPassState = new BaseFastPassState();
        baseFastPassState.a(((BaseFastPassState) ((r7.a) this).a).getRequestStatus());
        baseFastPassState.f(((BaseFastPassState) ((r7.a) this).a).getFastPassInfo());
        baseFastPassState.e(((BaseFastPassState) ((r7.a) this).a).b());
        return baseFastPassState;
    }

    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public void c(BaseFastPassState baseFastPassState) {
        if (baseFastPassState.getRequestStatus() != null && (((BaseFastPassState) ((r7.a) this).a).getRequestStatus() == null || !((BaseFastPassState) ((r7.a) this).a).getRequestStatus().equals(baseFastPassState.getRequestStatus()))) {
            ((BaseFastPassState) ((r7.a) this).a).a(baseFastPassState.getRequestStatus());
            this.b.e(baseFastPassState.getRequestStatus());
        }
        if (((BaseFastPassState) ((r7.a) this).a).getFastPassInfo() == null || !((BaseFastPassState) ((r7.a) this).a).getFastPassInfo().equals(baseFastPassState.getFastPassInfo())) {
            ((BaseFastPassState) ((r7.a) this).a).f(baseFastPassState.getFastPassInfo());
            this.c.e(baseFastPassState.getFastPassInfo());
        }
        if (((BaseFastPassState) ((r7.a) this).a).b() == null || !((BaseFastPassState) ((r7.a) this).a).b().equals(baseFastPassState.b())) {
            ((BaseFastPassState) ((r7.a) this).a).e(baseFastPassState.b());
            this.d.e(baseFastPassState.b());
        }
    }
}
