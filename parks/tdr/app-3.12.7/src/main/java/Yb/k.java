package Yb;

import rx.exceptions.OnErrorThrowable;

/* JADX INFO: compiled from: OperatorFilter.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
public final class k<T> implements Tb.c.b<T, T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Xb.d<? super T, Boolean> f13856a;

    /* JADX INFO: compiled from: OperatorFilter.java */
    static final class a<T> extends Tb.g<T> {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final Tb.g<? super T> f13857e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final Xb.d<? super T, Boolean> f13858f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        boolean f13859g;

        public a(Tb.g<? super T> gVar, Xb.d<? super T, Boolean> dVar) {
            this.f13857e = gVar;
            this.f13858f = dVar;
            i(0L);
        }

        @Override // Tb.d
        public void a() {
            if (this.f13859g) {
                return;
            }
            this.f13857e.a();
        }

        @Override // Tb.d
        public void e(T t10) {
            try {
                if (this.f13858f.a(t10).booleanValue()) {
                    this.f13857e.e(t10);
                } else {
                    i(1L);
                }
            } catch (Throwable th) {
                Wb.a.d(th);
                d();
                onError(OnErrorThrowable.a(th, t10));
            }
        }

        @Override // Tb.g
        public void j(Tb.e eVar) {
            super.j(eVar);
            this.f13857e.j(eVar);
        }

        @Override // Tb.d
        public void onError(Throwable th) {
            if (this.f13859g) {
                bc.f.a(th);
            } else {
                this.f13859g = true;
                this.f13857e.onError(th);
            }
        }
    }

    public k(Xb.d<? super T, Boolean> dVar) {
        this.f13856a = dVar;
    }

    @Override // Xb.d
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Tb.g<? super T> a(Tb.g<? super T> gVar) {
        a aVar = new a(gVar, this.f13856a);
        gVar.f(aVar);
        return aVar;
    }
}
