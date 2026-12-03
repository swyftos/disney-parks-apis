package p015f7;

import p042o7.b;

/* JADX INFO: compiled from: Providers.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class i {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: Providers.java */
    class a<T> implements h<T> {
        final /* synthetic */ b a;

        a(b bVar) {
            this.a = bVar;
        }

        @Override // p042o7.b
        public T get() {
            return (T) this.a.get();
        }
    }

    public static <T> h<T> a(b<T> bVar) {
        g.b(bVar);
        return new a(bVar);
    }
}
