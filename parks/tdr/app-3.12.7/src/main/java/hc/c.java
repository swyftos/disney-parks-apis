package hc;

import Tb.g;

/* JADX INFO: compiled from: SerializedSubject.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
public class c<T, R> extends d<T, R> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ec.b<T> f34303c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final d<T, R> f34304d;

    /* JADX INFO: compiled from: SerializedSubject.java */
    class a implements Tb.c.a<R> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ d f34305a;

        a(d dVar) {
            this.f34305a = dVar;
        }

        @Override // Xb.b
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(g<? super R> gVar) {
            this.f34305a.A(gVar);
        }
    }

    public c(d<T, R> dVar) {
        super(new a(dVar));
        this.f34304d = dVar;
        this.f34303c = new ec.b<>(dVar);
    }

    @Override // Tb.d
    public void a() {
        this.f34303c.a();
    }

    @Override // Tb.d
    public void e(T t10) {
        this.f34303c.e(t10);
    }

    @Override // Tb.d
    public void onError(Throwable th) {
        this.f34303c.onError(th);
    }
}
