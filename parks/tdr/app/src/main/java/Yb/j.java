package Yb;

/* JADX INFO: compiled from: OperatorDistinctUntilChanged.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public final class j<T, U> implements Tb.c.b<T, T> {
    final Xb.d<? super T, ? extends U> a;

    /* JADX INFO: compiled from: OperatorDistinctUntilChanged.java */
    class a extends Tb.g<T> {
        U e;
        boolean f;
        final /* synthetic */ Tb.g g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(Tb.g gVar, Tb.g gVar2) {
            super(gVar);
            this.g = gVar2;
        }

        @Override // Tb.d
        public void a() {
            this.g.a();
        }

        @Override // Tb.d
        public void e(T t) {
            U u = this.e;
            try {
                U uA = j.this.a.a(t);
                this.e = uA;
                if (!this.f) {
                    this.f = true;
                    this.g.e(t);
                } else if (u == uA || (uA != null && uA.equals(u))) {
                    i(1L);
                } else {
                    this.g.e(t);
                }
            } catch (Throwable th) {
                Wb.a.f(th, this.g, t);
            }
        }

        @Override // Tb.d
        public void onError(Throwable th) {
            this.g.onError(th);
        }
    }

    public j(Xb.d<? super T, ? extends U> dVar) {
        this.a = dVar;
    }

    @Override // Xb.d
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Tb.g<? super T> a(Tb.g<? super T> gVar) {
        return new a(gVar, gVar);
    }
}
