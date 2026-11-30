package xv;

import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class e2 implements dl0.e<List<au.w>> {
    private final c2 module;

    private e2(c2 c2Var) {
        this.module = c2Var;
    }

    public static e2 a(c2 c2Var) {
        return new e2(c2Var);
    }

    public static List<au.w> c(c2 c2Var) {
        return (List) dl0.i.e(c2Var.b());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public List<au.w> get() {
        return c(this.module);
    }
}
