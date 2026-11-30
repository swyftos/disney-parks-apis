package c90;

import java.util.concurrent.Executor;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes28.dex */
public final class w implements x80.b<v> {
    private final Provider<Executor> a;
    private final Provider<d90.d> b;
    private final Provider<x> c;
    private final Provider<e90.b> d;

    public w(Provider<Executor> provider, Provider<d90.d> provider2, Provider<x> provider3, Provider<e90.b> provider4) {
        this.a = provider;
        this.b = provider2;
        this.c = provider3;
        this.d = provider4;
    }

    public static w a(Provider<Executor> provider, Provider<d90.d> provider2, Provider<x> provider3, Provider<e90.b> provider4) {
        return new w(provider, provider2, provider3, provider4);
    }

    public static v c(Executor executor, d90.d dVar, x xVar, e90.b bVar) {
        return new v(executor, dVar, xVar, bVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public v get() {
        return c((Executor) this.a.get(), (d90.d) this.b.get(), (x) this.c.get(), (e90.b) this.d.get());
    }
}
