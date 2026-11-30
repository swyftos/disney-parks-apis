package q70;

import kotlinx.coroutines.l0;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public final class u implements dl0.e<t> {
    private final dl0.j<h> badgeCounterRepositoryProvider;
    private final dl0.j<l0> ioDispatcherProvider;

    private u(dl0.j<h> jVar, dl0.j<l0> jVar2) {
        this.badgeCounterRepositoryProvider = jVar;
        this.ioDispatcherProvider = jVar2;
    }

    public static u a(dl0.j<h> jVar, dl0.j<l0> jVar2) {
        return new u(jVar, jVar2);
    }

    public static t c(h hVar, l0 l0Var) {
        return new t(hVar, l0Var);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public t get() {
        return c((h) this.badgeCounterRepositoryProvider.get(), (l0) this.ioDispatcherProvider.get());
    }
}
