package cm;

import android.content.Context;

/* JADX INFO: loaded from: classes33.dex */
public final class v implements jm0.e<em.d> {
    private final jm0.j<Context> contextProvider;
    private final l module;

    private v(l lVar, jm0.j<Context> jVar) {
        this.module = lVar;
        this.contextProvider = jVar;
    }

    public static v a(l lVar, jm0.j<Context> jVar) {
        return new v(lVar, jVar);
    }

    public static em.d c(l lVar, Context context) {
        return (em.d) jm0.i.e(lVar.j(context));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public em.d get() {
        return c(this.module, (Context) this.contextProvider.get());
    }
}
