package xv;

import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class o3 implements dl0.e<List<au.z>> {
    private final c2 module;

    private o3(c2 c2Var) {
        this.module = c2Var;
    }

    public static o3 a(c2 c2Var) {
        return new o3(c2Var);
    }

    public static List<au.z> c(c2 c2Var) {
        return (List) dl0.i.e(c2Var.L());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public List<au.z> get() {
        return c(this.module);
    }
}
