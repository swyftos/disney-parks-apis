package xv;

import java.util.Optional;
import java.util.Set;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class q2 implements dl0.e<Optional<Set<ln0.n>>> {
    private final dl0.j<Set<ln0.n>> collectionChangeListenersProvider;
    private final c2 module;

    private q2(c2 c2Var, dl0.j<Set<ln0.n>> jVar) {
        this.module = c2Var;
        this.collectionChangeListenersProvider = jVar;
    }

    public static q2 a(c2 c2Var, dl0.j<Set<ln0.n>> jVar) {
        return new q2(c2Var, jVar);
    }

    public static Optional<Set<ln0.n>> c(c2 c2Var, Set<ln0.n> set) {
        return (Optional) dl0.i.e(c2Var.n(set));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Optional<Set<ln0.n>> get() {
        return c(this.module, (Set) this.collectionChangeListenersProvider.get());
    }
}
