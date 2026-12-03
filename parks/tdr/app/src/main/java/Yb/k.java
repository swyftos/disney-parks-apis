package Yb;

import rx.exceptions.OnErrorThrowable;

/* JADX INFO: compiled from: OperatorFilter.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public final class k<T> implements Tb.c.b<T, T> {
    final Xb.d<? super T, Boolean> a;

    /* JADX INFO: compiled from: OperatorFilter.java */
    static final class a<T> extends Tb.g<T> {
        final Tb.g<? super T> e;
        final Xb.d<? super T, Boolean> f;
        boolean g;

        public a(Tb.g<? super T> gVar, Xb.d<? super T, Boolean> dVar) {
            this.e = gVar;
            this.f = dVar;
            i(0L);
        }

        @Override // Tb.d
        public void a() {
            if (this.g) {
                return;
            }
            this.e.a();
        }

        @Override // Tb.d
        public void e(T t) {
            try {
                if (this.f.a(t).booleanValue()) {
                    this.e.e(t);
                } else {
                    i(1L);
                }
            } catch (Throwable th) {
                Wb.a.d(th);
                d();
                onError(OnErrorThrowable.a(th, t));
            }
        }

        @Override // Tb.g
        public void j(Tb.e eVar) {
            super.j(eVar);
            this.e.j(eVar);
        }

        @Override // Tb.d
        public void onError(Throwable th) {
            if (this.g) {
                bc.f.a(th);
            } else {
                this.g = true;
                this.e.onError(th);
            }
        }
    }

    public k(Xb.d<? super T, Boolean> dVar) {
        this.a = dVar;
    }

    @Override // Xb.d
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Tb.g<? super T> a(Tb.g<? super T> gVar) {
        a aVar = new a(gVar, this.a);
        gVar.f(aVar);
        return aVar;
    }
}
