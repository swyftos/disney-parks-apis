package hk0;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class hm implements ck, pa, fq0.c, r9 {
    public final fq0.b a;
    public p4 b;

    public hm(fq0.b bVar) {
        this.a = bVar;
    }

    @Override // hk0.a1
    public final boolean a(Object obj) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    @Override // hk0.p4
    public final /* bridge */ /* synthetic */ void b() {
    }

    @Override // hk0.pa
    public final int c() {
        return 2;
    }

    public final void cancel() {
        this.b.b();
        this.b = d9.DISPOSED;
    }

    @Override // hk0.a1
    public final /* bridge */ /* synthetic */ void clear() {
    }

    @Override // hk0.a1
    public final /* bridge */ /* synthetic */ Object d() {
        return null;
    }

    @Override // hk0.a1
    public final /* bridge */ /* synthetic */ boolean isEmpty() {
        return true;
    }

    @Override // hk0.ck
    public final void onComplete() {
        this.b = d9.DISPOSED;
        this.a.onComplete();
    }

    @Override // hk0.ck
    public final void onError(Throwable th) {
        this.b = d9.DISPOSED;
        this.a.onError(th);
    }

    public final /* bridge */ /* synthetic */ void request(long j) {
    }

    @Override // hk0.ck
    public final void a(p4 p4Var) {
        if (d9.a(this.b, p4Var)) {
            this.b = p4Var;
            this.a.a(this);
        }
    }
}
