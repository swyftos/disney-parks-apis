package xv;

import android.content.Context;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class d4 implements dl0.e<Context> {
    private final c2 module;

    private d4(c2 c2Var) {
        this.module = c2Var;
    }

    public static d4 a(c2 c2Var) {
        return new d4(c2Var);
    }

    public static Context c(c2 c2Var) {
        return (Context) dl0.i.e(c2Var.a0());
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Context get() {
        return c(this.module);
    }
}
