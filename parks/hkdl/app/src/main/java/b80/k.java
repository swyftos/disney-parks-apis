package b80;

import android.content.Context;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public final class k implements dl0.e<p80.b> {
    private final dl0.j<Context> contextProvider;
    private final i module;
    private final dl0.j<bp.y> sharedPreferencesProvider;

    private k(i iVar, dl0.j<Context> jVar, dl0.j<bp.y> jVar2) {
        this.module = iVar;
        this.contextProvider = jVar;
        this.sharedPreferencesProvider = jVar2;
    }

    public static k a(i iVar, dl0.j<Context> jVar, dl0.j<bp.y> jVar2) {
        return new k(iVar, jVar, jVar2);
    }

    public static p80.b c(i iVar, Context context, bp.y yVar) {
        return (p80.b) dl0.i.e(iVar.b(context, yVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public p80.b get() {
        return c(this.module, (Context) this.contextProvider.get(), (bp.y) this.sharedPreferencesProvider.get());
    }
}
