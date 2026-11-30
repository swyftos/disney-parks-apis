package ja0;

import javax.inject.Provider;

/* JADX INFO: loaded from: classes30.dex */
public final class g implements fa0.b<ka0.f> {
    private final Provider<na0.a> a;

    public g(Provider<na0.a> provider) {
        this.a = provider;
    }

    public static ka0.f a(na0.a aVar) {
        return (ka0.f) fa0.d.c(f.a(aVar), "Cannot return null from a non-@Nullable @Provides method");
    }

    public static g b(Provider<na0.a> provider) {
        return new g(provider);
    }

    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public ka0.f get() {
        return a((na0.a) this.a.get());
    }
}
