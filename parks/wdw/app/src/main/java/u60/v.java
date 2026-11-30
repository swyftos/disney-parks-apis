package u60;

import android.content.Context;
import com.disney.wdpro.commons.deeplink.c0;

/* JADX INFO: loaded from: classes26.dex */
public final class v implements jm0.e<c0> {
    private final jm0.j<Context> contextProvider;
    private final r module;

    private v(r rVar, jm0.j<Context> jVar) {
        this.module = rVar;
        this.contextProvider = jVar;
    }

    public static v a(r rVar, jm0.j<Context> jVar) {
        return new v(rVar, jVar);
    }

    public static c0 c(r rVar, Context context) {
        return (c0) jm0.i.e(rVar.e(context));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public c0 get() {
        return c(this.module, (Context) this.contextProvider.get());
    }
}
