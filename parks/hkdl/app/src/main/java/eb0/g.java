package eb0;

import android.os.Handler;
import android.os.Looper;
import java.util.Set;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
final class g implements b {
    private final s a;
    private final o0 b;
    private final j0 c;
    private final u d;
    private final Handler e = new Handler(Looper.getMainLooper());

    g(s sVar, o0 o0Var, j0 j0Var, u uVar) {
        this.a = sVar;
        this.b = o0Var;
        this.c = j0Var;
        this.d = uVar;
    }

    @Override // eb0.b
    public final synchronized void a(e eVar) {
        this.b.b(eVar);
    }

    @Override // eb0.b
    public final Set<String> b() {
        return this.c.b();
    }

    @Override // eb0.b
    public final synchronized void c(e eVar) {
        this.b.d(eVar);
    }
}
