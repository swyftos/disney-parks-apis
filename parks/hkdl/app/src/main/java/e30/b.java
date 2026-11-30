package e30;

import android.content.Context;
import dl0.e;
import dl0.j;
import w00.a6;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class b implements e<a> {
    private final j<Context> contextProvider;
    private final j<a6> parkWorkerFactoryProvider;

    private b(j<Context> jVar, j<a6> jVar2) {
        this.contextProvider = jVar;
        this.parkWorkerFactoryProvider = jVar2;
    }

    public static b a(j<Context> jVar, j<a6> jVar2) {
        return new b(jVar, jVar2);
    }

    public static a c(Context context, a6 a6Var) {
        return new a(context, a6Var);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public a get() {
        return c((Context) this.contextProvider.get(), (a6) this.parkWorkerFactoryProvider.get());
    }
}
