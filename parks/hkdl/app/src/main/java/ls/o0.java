package ls;

import android.content.Context;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class o0 implements dl0.e<String> {
    private final dl0.j<Context> ctxProvider;
    private final d module;

    private o0(d dVar, dl0.j<Context> jVar) {
        this.module = dVar;
        this.ctxProvider = jVar;
    }

    public static o0 a(d dVar, dl0.j<Context> jVar) {
        return new o0(dVar, jVar);
    }

    public static String c(d dVar, Context context) {
        return (String) dl0.i.e(dVar.L(context));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public String get() {
        return c(this.module, (Context) this.ctxProvider.get());
    }
}
