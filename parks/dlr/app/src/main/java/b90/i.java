package b90;

import android.content.Context;
import c90.x;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes28.dex */
public final class i implements x80.b<x> {
    private final Provider<Context> a;
    private final Provider<d90.d> b;
    private final Provider<c90.f> c;
    private final Provider<f90.a> d;

    public i(Provider<Context> provider, Provider<d90.d> provider2, Provider<c90.f> provider3, Provider<f90.a> provider4) {
        this.a = provider;
        this.b = provider2;
        this.c = provider3;
        this.d = provider4;
    }

    public static i a(Provider<Context> provider, Provider<d90.d> provider2, Provider<c90.f> provider3, Provider<f90.a> provider4) {
        return new i(provider, provider2, provider3, provider4);
    }

    public static x c(Context context, d90.d dVar, c90.f fVar, f90.a aVar) {
        return (x) x80.d.c(h.a(context, dVar, fVar, aVar), "Cannot return null from a non-@Nullable @Provides method");
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public x get() {
        return c((Context) this.a.get(), (d90.d) this.b.get(), (c90.f) this.c.get(), (f90.a) this.d.get());
    }
}
