package h70;

import android.content.Context;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
public final class w implements tk0.e<com.disney.wdpro.commons.deeplink.a0> {
    private final tk0.j<Context> contextProvider;
    private final q module;

    private w(q qVar, tk0.j<Context> jVar) {
        this.module = qVar;
        this.contextProvider = jVar;
    }

    public static w a(q qVar, tk0.j<Context> jVar) {
        return new w(qVar, jVar);
    }

    public static com.disney.wdpro.commons.deeplink.a0 c(q qVar, Context context) {
        return (com.disney.wdpro.commons.deeplink.a0) tk0.i.e(qVar.f(context));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.commons.deeplink.a0 get() {
        return c(this.module, (Context) this.contextProvider.get());
    }
}
