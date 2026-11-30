package bt;

import android.content.Context;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class s1 implements dl0.e<at.h0> {
    private final dl0.j<Context> contextProvider;
    private final m module;

    private s1(m mVar, dl0.j<Context> jVar) {
        this.module = mVar;
        this.contextProvider = jVar;
    }

    public static s1 a(m mVar, dl0.j<Context> jVar) {
        return new s1(mVar, jVar);
    }

    public static at.h0 c(m mVar, Context context) {
        return (at.h0) dl0.i.e(mVar.f0(context));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public at.h0 get() {
        return c(this.module, (Context) this.contextProvider.get());
    }
}
