package ls;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class g implements dl0.e<qt.g> {
    private final dl0.j<kotlinx.coroutines.l0> ioDispatcherProvider;
    private final d module;
    private final dl0.j<js.d0> schedulesRepositoryProvider;

    private g(d dVar, dl0.j<js.d0> jVar, dl0.j<kotlinx.coroutines.l0> jVar2) {
        this.module = dVar;
        this.schedulesRepositoryProvider = jVar;
        this.ioDispatcherProvider = jVar2;
    }

    public static g a(d dVar, dl0.j<js.d0> jVar, dl0.j<kotlinx.coroutines.l0> jVar2) {
        return new g(dVar, jVar, jVar2);
    }

    public static qt.g c(d dVar, js.d0 d0Var, kotlinx.coroutines.l0 l0Var) {
        return (qt.g) dl0.i.e(dVar.d(d0Var, l0Var));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public qt.g get() {
        return c(this.module, (js.d0) this.schedulesRepositoryProvider.get(), (kotlinx.coroutines.l0) this.ioDispatcherProvider.get());
    }
}
