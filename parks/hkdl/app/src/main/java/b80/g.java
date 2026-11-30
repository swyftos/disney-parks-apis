package b80;

import android.content.Context;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public final class g implements dl0.e<com.disney.wdpro.commons.deeplink.x> {
    private final dl0.j<Context> contextProvider;
    private final c module;

    private g(c cVar, dl0.j<Context> jVar) {
        this.module = cVar;
        this.contextProvider = jVar;
    }

    public static g a(c cVar, dl0.j<Context> jVar) {
        return new g(cVar, jVar);
    }

    public static com.disney.wdpro.commons.deeplink.x c(c cVar, Context context) {
        return (com.disney.wdpro.commons.deeplink.x) dl0.i.e(cVar.d(context));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.commons.deeplink.x get() {
        return c(this.module, (Context) this.contextProvider.get());
    }
}
