package h80;

import android.content.Context;
import com.disney.wdpro.commons.deeplink.c0;

/* JADX INFO: loaded from: classes12.dex */
public final class w implements jm0.e<c0> {
    private final jm0.j<Context> contextProvider;
    private final q module;

    private w(q qVar, jm0.j<Context> jVar) {
        this.module = qVar;
        this.contextProvider = jVar;
    }

    public static w a(q qVar, jm0.j<Context> jVar) {
        return new w(qVar, jVar);
    }

    public static c0 c(q qVar, Context context) {
        return (c0) jm0.i.e(qVar.f(context));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public c0 get() {
        return c(this.module, (Context) this.contextProvider.get());
    }
}
