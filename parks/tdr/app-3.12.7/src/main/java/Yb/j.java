package Yb;

/* JADX INFO: compiled from: OperatorDistinctUntilChanged.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
public final class j<T, U> implements Tb.c.b<T, T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Xb.d<? super T, ? extends U> f13851a;

    /* JADX INFO: compiled from: OperatorDistinctUntilChanged.java */
    class a extends Tb.g<T> {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        U f13852e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        boolean f13853f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ Tb.g f13854g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(Tb.g gVar, Tb.g gVar2) {
            super(gVar);
            this.f13854g = gVar2;
        }

        @Override // Tb.d
        public void a() {
            this.f13854g.a();
        }

        @Override // Tb.d
        public void e(T t10) {
            U u10 = this.f13852e;
            try {
                U uA = j.this.f13851a.a(t10);
                this.f13852e = uA;
                if (!this.f13853f) {
                    this.f13853f = true;
                    this.f13854g.e(t10);
                } else if (u10 == uA || (uA != null && uA.equals(u10))) {
                    i(1L);
                } else {
                    this.f13854g.e(t10);
                }
            } catch (Throwable th) {
                Wb.a.f(th, this.f13854g, t10);
            }
        }

        @Override // Tb.d
        public void onError(Throwable th) {
            this.f13854g.onError(th);
        }
    }

    public j(Xb.d<? super T, ? extends U> dVar) {
        this.f13851a = dVar;
    }

    @Override // Xb.d
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Tb.g<? super T> a(Tb.g<? super T> gVar) {
        return new a(gVar, gVar);
    }
}
