package s70;

import androidx.lifecycle.r1;
import dl0.e;
import dl0.i;
import dl0.j;
import p001t10.a;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class c0 implements e<r1> {
    private final j<a> aboutRepositoryProvider;
    private final a0 module;

    private c0(a0 a0Var, j<a> jVar) {
        this.module = a0Var;
        this.aboutRepositoryProvider = jVar;
    }

    public static c0 a(a0 a0Var, j<a> jVar) {
        return new c0(a0Var, jVar);
    }

    public static r1 c(a0 a0Var, a aVar) {
        return (r1) i.e(a0Var.b(aVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public r1 get() {
        return c(this.module, (a) this.aboutRepositoryProvider.get());
    }
}
