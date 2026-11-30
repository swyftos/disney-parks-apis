package xv;

import android.content.Context;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class n0 implements dl0.e<st.b> {
    private final dl0.j<Context> contextProvider;
    private final dl0.j<o80.b> mapFeatureToggleProvider;
    private final dl0.j<wt.j> mapStatusProvider;
    private final h0 module;

    private n0(h0 h0Var, dl0.j<o80.b> jVar, dl0.j<wt.j> jVar2, dl0.j<Context> jVar3) {
        this.module = h0Var;
        this.mapFeatureToggleProvider = jVar;
        this.mapStatusProvider = jVar2;
        this.contextProvider = jVar3;
    }

    public static n0 a(h0 h0Var, dl0.j<o80.b> jVar, dl0.j<wt.j> jVar2, dl0.j<Context> jVar3) {
        return new n0(h0Var, jVar, jVar2, jVar3);
    }

    public static st.b c(h0 h0Var, o80.b bVar, wt.j jVar, Context context) {
        return (st.b) dl0.i.e(h0Var.f(bVar, jVar, context));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public st.b get() {
        return c(this.module, (o80.b) this.mapFeatureToggleProvider.get(), (wt.j) this.mapStatusProvider.get(), (Context) this.contextProvider.get());
    }
}
