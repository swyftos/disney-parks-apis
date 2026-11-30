package s90;

import android.content.Context;
import javax.inject.Provider;
import t90.x;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public final class i implements o90.b<x> {
    private final Provider<Context> a;
    private final Provider<u90.d> b;
    private final Provider<t90.f> c;
    private final Provider<w90.a> d;

    public i(Provider<Context> provider, Provider<u90.d> provider2, Provider<t90.f> provider3, Provider<w90.a> provider4) {
        this.a = provider;
        this.b = provider2;
        this.c = provider3;
        this.d = provider4;
    }

    public static i a(Provider<Context> provider, Provider<u90.d> provider2, Provider<t90.f> provider3, Provider<w90.a> provider4) {
        return new i(provider, provider2, provider3, provider4);
    }

    public static x c(Context context, u90.d dVar, t90.f fVar, w90.a aVar) {
        return (x) o90.d.c(h.a(context, dVar, fVar, aVar), "Cannot return null from a non-@Nullable @Provides method");
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public x get() {
        return c((Context) this.a.get(), (u90.d) this.b.get(), (t90.f) this.c.get(), (w90.a) this.d.get());
    }
}
