package p022b7;

import p139k7.b;

/* JADX INFO: compiled from: Providers.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class i {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: Providers.java */
    class a<T> implements h<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ b f22763a;

        a(b bVar) {
            this.f22763a = bVar;
        }

        @Override // p139k7.b
        public T get() {
            return (T) this.f22763a.get();
        }
    }

    public static <T> h<T> a(b<T> bVar) {
        g.b(bVar);
        return new a(bVar);
    }
}
