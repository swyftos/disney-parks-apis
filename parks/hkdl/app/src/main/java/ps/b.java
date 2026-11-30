package ps;

import android.content.Context;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class b implements dl0.e<a> {
    private final j<qm.j> analyticsHelperProvider;
    private final j<Context> contextProvider;

    private b(j<qm.j> jVar, j<Context> jVar2) {
        this.analyticsHelperProvider = jVar;
        this.contextProvider = jVar2;
    }

    public static b a(j<qm.j> jVar, j<Context> jVar2) {
        return new b(jVar, jVar2);
    }

    public static a c(qm.j jVar, Context context) {
        return new a(jVar, context);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public a get() {
        return c((qm.j) this.analyticsHelperProvider.get(), (Context) this.contextProvider.get());
    }
}
