package t90;

import java.util.concurrent.Executor;
import javax.inject.Provider;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public final class w implements o90.b<v> {
    private final Provider<Executor> a;
    private final Provider<u90.d> b;
    private final Provider<x> c;
    private final Provider<v90.b> d;

    public w(Provider<Executor> provider, Provider<u90.d> provider2, Provider<x> provider3, Provider<v90.b> provider4) {
        this.a = provider;
        this.b = provider2;
        this.c = provider3;
        this.d = provider4;
    }

    public static w a(Provider<Executor> provider, Provider<u90.d> provider2, Provider<x> provider3, Provider<v90.b> provider4) {
        return new w(provider, provider2, provider3, provider4);
    }

    public static v c(Executor executor, u90.d dVar, x xVar, v90.b bVar) {
        return new v(executor, dVar, xVar, bVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public v get() {
        return c((Executor) this.a.get(), (u90.d) this.b.get(), (x) this.c.get(), (v90.b) this.d.get());
    }
}
