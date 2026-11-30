package s90;

import javax.inject.Provider;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public final class g implements o90.b<t90.f> {
    private final Provider<w90.a> a;

    public g(Provider<w90.a> provider) {
        this.a = provider;
    }

    public static t90.f a(w90.a aVar) {
        return (t90.f) o90.d.c(f.a(aVar), "Cannot return null from a non-@Nullable @Provides method");
    }

    public static g b(Provider<w90.a> provider) {
        return new g(provider);
    }

    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public t90.f get() {
        return a((w90.a) this.a.get());
    }
}
