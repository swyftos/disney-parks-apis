package bt;

import android.content.Context;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class n1 implements dl0.e<at.i0> {
    private final dl0.j<Context> contextProvider;
    private final m module;

    private n1(m mVar, dl0.j<Context> jVar) {
        this.module = mVar;
        this.contextProvider = jVar;
    }

    public static n1 a(m mVar, dl0.j<Context> jVar) {
        return new n1(mVar, jVar);
    }

    public static at.i0 c(m mVar, Context context) {
        return (at.i0) dl0.i.e(mVar.a0(context));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public at.i0 get() {
        return c(this.module, (Context) this.contextProvider.get());
    }
}
