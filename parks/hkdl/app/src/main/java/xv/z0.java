package xv;

import com.disney.wdpro.support.dashboard.CardSource;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class z0 implements dl0.e<CardSource> {
    private final x0 module;
    private final dl0.j<l10.b> sourceProvider;

    private z0(x0 x0Var, dl0.j<l10.b> jVar) {
        this.module = x0Var;
        this.sourceProvider = jVar;
    }

    public static z0 a(x0 x0Var, dl0.j<l10.b> jVar) {
        return new z0(x0Var, jVar);
    }

    public static CardSource c(x0 x0Var, l10.b bVar) {
        return (CardSource) dl0.i.e(x0Var.b(bVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public CardSource get() {
        return c(this.module, (l10.b) this.sourceProvider.get());
    }
}
