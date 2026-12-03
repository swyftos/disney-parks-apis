package Yb;

import rx.exceptions.OnErrorThrowable;

/* JADX INFO: compiled from: OperatorCast.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public class h<T, R> implements Tb.c.b<R, T> {
    final Class<R> a;

    /* JADX INFO: compiled from: OperatorCast.java */
    static final class a<T, R> extends Tb.g<T> {
        final Tb.g<? super R> e;
        final Class<R> f;
        boolean g;

        public a(Tb.g<? super R> gVar, Class<R> cls) {
            this.e = gVar;
            this.f = cls;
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
                this.e.e(this.f.cast(t));
            } catch (Throwable th) {
                Wb.a.d(th);
                d();
                onError(OnErrorThrowable.a(th, t));
            }
        }

        @Override // Tb.g
        public void j(Tb.e eVar) {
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

    public h(Class<R> cls) {
        this.a = cls;
    }

    @Override // Xb.d
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Tb.g<? super T> a(Tb.g<? super R> gVar) {
        a aVar = new a(gVar, this.a);
        gVar.f(aVar);
        return aVar;
    }
}
