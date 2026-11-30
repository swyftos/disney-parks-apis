package s70;

import androidx.lifecycle.r1;
import dl0.e;
import dl0.i;
import dl0.j;
import y20.u;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class d0 implements e<r1> {
    private final a0 module;
    private final j<u> parkLibSecretConfigProvider;

    private d0(a0 a0Var, j<u> jVar) {
        this.module = a0Var;
        this.parkLibSecretConfigProvider = jVar;
    }

    public static d0 a(a0 a0Var, j<u> jVar) {
        return new d0(a0Var, jVar);
    }

    public static r1 c(a0 a0Var, u uVar) {
        return (r1) i.e(a0Var.c(uVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public r1 get() {
        return c(this.module, (u) this.parkLibSecretConfigProvider.get());
    }
}
