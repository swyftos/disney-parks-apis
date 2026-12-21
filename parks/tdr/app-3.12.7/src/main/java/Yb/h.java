package Yb;

import rx.exceptions.OnErrorThrowable;

/* JADX INFO: compiled from: OperatorCast.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
public class h<T, R> implements Tb.c.b<R, T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Class<R> f13831a;

    /* JADX INFO: compiled from: OperatorCast.java */
    static final class a<T, R> extends Tb.g<T> {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final Tb.g<? super R> f13832e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final Class<R> f13833f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        boolean f13834g;

        public a(Tb.g<? super R> gVar, Class<R> cls) {
            this.f13832e = gVar;
            this.f13833f = cls;
        }

        @Override // Tb.d
        public void a() {
            if (this.f13834g) {
                return;
            }
            this.f13832e.a();
        }

        @Override // Tb.d
        public void e(T t10) {
            try {
                this.f13832e.e(this.f13833f.cast(t10));
            } catch (Throwable th) {
                Wb.a.d(th);
                d();
                onError(OnErrorThrowable.a(th, t10));
            }
        }

        @Override // Tb.g
        public void j(Tb.e eVar) {
            this.f13832e.j(eVar);
        }

        @Override // Tb.d
        public void onError(Throwable th) {
            if (this.f13834g) {
                bc.f.a(th);
            } else {
                this.f13834g = true;
                this.f13832e.onError(th);
            }
        }
    }

    public h(Class<R> cls) {
        this.f13831a = cls;
    }

    @Override // Xb.d
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Tb.g<? super T> a(Tb.g<? super R> gVar) {
        a aVar = new a(gVar, this.f13831a);
        gVar.f(aVar);
        return aVar;
    }
}
