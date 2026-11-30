package ja0;

import android.content.Context;
import javax.inject.Provider;
import ka0.x;

/* JADX INFO: loaded from: classes30.dex */
public final class i implements fa0.b<x> {
    private final Provider<Context> a;
    private final Provider<la0.d> b;
    private final Provider<ka0.f> c;
    private final Provider<na0.a> d;

    public i(Provider<Context> provider, Provider<la0.d> provider2, Provider<ka0.f> provider3, Provider<na0.a> provider4) {
        this.a = provider;
        this.b = provider2;
        this.c = provider3;
        this.d = provider4;
    }

    public static i a(Provider<Context> provider, Provider<la0.d> provider2, Provider<ka0.f> provider3, Provider<na0.a> provider4) {
        return new i(provider, provider2, provider3, provider4);
    }

    public static x c(Context context, la0.d dVar, ka0.f fVar, na0.a aVar) {
        return (x) fa0.d.c(h.a(context, dVar, fVar, aVar), "Cannot return null from a non-@Nullable @Provides method");
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public x get() {
        return c((Context) this.a.get(), (la0.d) this.b.get(), (ka0.f) this.c.get(), (na0.a) this.d.get());
    }
}
