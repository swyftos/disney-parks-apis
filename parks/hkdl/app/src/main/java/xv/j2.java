package xv;

import android.content.Context;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class j2 implements dl0.e<com.disney.wdpro.park.analytics.i> {
    private final dl0.j<Context> contextProvider;
    private final c2 module;

    private j2(c2 c2Var, dl0.j<Context> jVar) {
        this.module = c2Var;
        this.contextProvider = jVar;
    }

    public static j2 a(c2 c2Var, dl0.j<Context> jVar) {
        return new j2(c2Var, jVar);
    }

    public static com.disney.wdpro.park.analytics.i c(c2 c2Var, Context context) {
        return (com.disney.wdpro.park.analytics.i) dl0.i.e(c2Var.g(context));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.park.analytics.i get() {
        return c(this.module, (Context) this.contextProvider.get());
    }
}
