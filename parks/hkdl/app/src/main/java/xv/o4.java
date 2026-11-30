package xv;

import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class o4 implements dl0.e<List<au.a0>> {
    private final c2 module;

    private o4(c2 c2Var) {
        this.module = c2Var;
    }

    public static o4 a(c2 c2Var) {
        return new o4(c2Var);
    }

    public static List<au.a0> c(c2 c2Var) {
        return (List) dl0.i.e(c2Var.l0());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public List<au.a0> get() {
        return c(this.module);
    }
}
