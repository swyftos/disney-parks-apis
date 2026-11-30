package xv;

import android.app.Application;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class m2 implements dl0.e<Application> {
    private final c2 module;

    private m2(c2 c2Var) {
        this.module = c2Var;
    }

    public static m2 a(c2 c2Var) {
        return new m2(c2Var);
    }

    public static Application c(c2 c2Var) {
        return (Application) dl0.i.e(c2Var.j());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Application get() {
        return c(this.module);
    }
}
