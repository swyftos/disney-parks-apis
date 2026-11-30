package ls;

import android.content.Context;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class g0 implements dl0.e<lp.a> {
    private final dl0.j<Context> contextProvider;
    private final dl0.j<so.a> localeProvider;
    private final d module;

    private g0(d dVar, dl0.j<Context> jVar, dl0.j<so.a> jVar2) {
        this.module = dVar;
        this.contextProvider = jVar;
        this.localeProvider = jVar2;
    }

    public static g0 a(d dVar, dl0.j<Context> jVar, dl0.j<so.a> jVar2) {
        return new g0(dVar, jVar, jVar2);
    }

    public static lp.a c(d dVar, Context context, so.a aVar) {
        return (lp.a) dl0.i.e(dVar.D(context, aVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public lp.a get() {
        return c(this.module, (Context) this.contextProvider.get(), (so.a) this.localeProvider.get());
    }
}
