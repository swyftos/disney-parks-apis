package w00;

import android.content.Context;
import android.view.accessibility.AccessibilityManager;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class x3 implements dl0.e<AccessibilityManager> {
    private final dl0.j<Context> contextProvider;
    private final k1 module;

    private x3(k1 k1Var, dl0.j<Context> jVar) {
        this.module = k1Var;
        this.contextProvider = jVar;
    }

    public static x3 a(k1 k1Var, dl0.j<Context> jVar) {
        return new x3(k1Var, jVar);
    }

    public static AccessibilityManager c(k1 k1Var, Context context) {
        return (AccessibilityManager) dl0.i.e(k1Var.L0(context));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public AccessibilityManager get() {
        return c(this.module, (Context) this.contextProvider.get());
    }
}
