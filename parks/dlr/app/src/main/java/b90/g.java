package b90;

import javax.inject.Provider;

/* JADX INFO: loaded from: classes28.dex */
public final class g implements x80.b<c90.f> {
    private final Provider<f90.a> a;

    public g(Provider<f90.a> provider) {
        this.a = provider;
    }

    public static c90.f a(f90.a aVar) {
        return (c90.f) x80.d.c(f.a(aVar), "Cannot return null from a non-@Nullable @Provides method");
    }

    public static g b(Provider<f90.a> provider) {
        return new g(provider);
    }

    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public c90.f get() {
        return a((f90.a) this.a.get());
    }
}
