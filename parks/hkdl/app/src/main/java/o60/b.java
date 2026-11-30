package o60;

import android.content.Context;
import dl0.e;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public final class b implements e<a> {
    private final j<qm.j> analyticsHelperProvider;
    private final j<Context> contextProvider;

    private b(j<Context> jVar, j<qm.j> jVar2) {
        this.contextProvider = jVar;
        this.analyticsHelperProvider = jVar2;
    }

    public static b a(j<Context> jVar, j<qm.j> jVar2) {
        return new b(jVar, jVar2);
    }

    public static a c(Context context, qm.j jVar) {
        return new a(context, jVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public a get() {
        return c((Context) this.contextProvider.get(), (qm.j) this.analyticsHelperProvider.get());
    }
}
