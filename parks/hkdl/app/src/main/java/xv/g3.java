package xv;

import com.google.gson.Gson;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class g3 implements dl0.e<Gson> {
    private final c2 module;

    private g3(c2 c2Var) {
        this.module = c2Var;
    }

    public static g3 a(c2 c2Var) {
        return new g3(c2Var);
    }

    public static Gson c(c2 c2Var) {
        return (Gson) dl0.i.e(c2Var.D());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Gson get() {
        return c(this.module);
    }
}
