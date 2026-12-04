package hc;

import Tb.g;

/* JADX INFO: compiled from: SerializedSubject.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public class c<T, R> extends d<T, R> {
    private final ec.b<T> c;
    private final d<T, R> d;

    /* JADX INFO: compiled from: SerializedSubject.java */
    class a implements Tb.c.a<R> {
        final /* synthetic */ d a;

        a(d dVar) {
            this.a = dVar;
        }

        @Override // Xb.b
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(g<? super R> gVar) {
            this.a.A(gVar);
        }
    }

    public c(d<T, R> dVar) {
        super(new a(dVar));
        this.d = dVar;
        this.c = new ec.b<>(dVar);
    }

    @Override // Tb.d
    public void a() {
        this.c.a();
    }

    @Override // Tb.d
    public void e(T t) {
        this.c.e(t);
    }

    @Override // Tb.d
    public void onError(Throwable th) {
        this.c.onError(th);
    }
}
