package x20;

import android.content.Context;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class h implements dl0.e<g> {
    private final dl0.j<Context> contextProvider;

    private h(dl0.j<Context> jVar) {
        this.contextProvider = jVar;
    }

    public static h a(dl0.j<Context> jVar) {
        return new h(jVar);
    }

    public static g c(Context context) {
        return new g(context);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public g get() {
        return c((Context) this.contextProvider.get());
    }
}
