package au;

import android.content.Context;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class g implements dl0.e<f> {
    private final dl0.j<Context> contextProvider;

    private g(dl0.j<Context> jVar) {
        this.contextProvider = jVar;
    }

    public static g a(dl0.j<Context> jVar) {
        return new g(jVar);
    }

    public static f c(Context context) {
        return new f(context);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public f get() {
        return c((Context) this.contextProvider.get());
    }
}
