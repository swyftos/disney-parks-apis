package dl0;

import javax.inject.Provider;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
public final class k {

    /* JADX INFO: Add missing generic type declarations: [T] */
    class a<T> implements j<T> {
        final /* synthetic */ Provider a;

        a(Provider provider) {
            this.a = provider;
        }

        @Override // javax.inject.Provider
        public T get() {
            return (T) this.a.get();
        }
    }

    public static <T> j<T> a(Provider<T> provider) {
        i.b(provider);
        return provider instanceof j ? (j) provider : new a(provider);
    }
}
