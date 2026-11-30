package ka0;

import java.util.concurrent.Executor;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes30.dex */
public final class w implements fa0.b<v> {
    private final Provider<Executor> a;
    private final Provider<la0.d> b;
    private final Provider<x> c;
    private final Provider<ma0.b> d;

    public w(Provider<Executor> provider, Provider<la0.d> provider2, Provider<x> provider3, Provider<ma0.b> provider4) {
        this.a = provider;
        this.b = provider2;
        this.c = provider3;
        this.d = provider4;
    }

    public static w a(Provider<Executor> provider, Provider<la0.d> provider2, Provider<x> provider3, Provider<ma0.b> provider4) {
        return new w(provider, provider2, provider3, provider4);
    }

    public static v c(Executor executor, la0.d dVar, x xVar, ma0.b bVar) {
        return new v(executor, dVar, xVar, bVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public v get() {
        return c((Executor) this.a.get(), (la0.d) this.b.get(), (x) this.c.get(), (ma0.b) this.d.get());
    }
}
