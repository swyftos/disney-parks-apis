package j70;

import android.content.Context;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public final class w implements dl0.e<com.disney.wdpro.commons.deeplink.x> {
    private final dl0.j<Context> contextProvider;
    private final q module;

    private w(q qVar, dl0.j<Context> jVar) {
        this.module = qVar;
        this.contextProvider = jVar;
    }

    public static w a(q qVar, dl0.j<Context> jVar) {
        return new w(qVar, jVar);
    }

    public static com.disney.wdpro.commons.deeplink.x c(q qVar, Context context) {
        return (com.disney.wdpro.commons.deeplink.x) dl0.i.e(qVar.f(context));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.commons.deeplink.x get() {
        return c(this.module, (Context) this.contextProvider.get());
    }
}
