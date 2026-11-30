package w00;

import android.content.Context;
import android.os.PowerManager;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class c4 implements dl0.e<PowerManager> {
    private final dl0.j<Context> contextProvider;
    private final k1 module;

    private c4(k1 k1Var, dl0.j<Context> jVar) {
        this.module = k1Var;
        this.contextProvider = jVar;
    }

    public static c4 a(k1 k1Var, dl0.j<Context> jVar) {
        return new c4(k1Var, jVar);
    }

    public static PowerManager c(k1 k1Var, Context context) {
        return (PowerManager) dl0.i.e(k1Var.Q0(context));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public PowerManager get() {
        return c(this.module, (Context) this.contextProvider.get());
    }
}
