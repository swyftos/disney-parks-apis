package b80;

import android.content.Context;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
public final class j implements dl0.e<o80.b> {
    private final dl0.j<Context> contextProvider;
    private final i module;
    private final dl0.j<bp.y> sharedPreferencesProvider;

    private j(i iVar, dl0.j<Context> jVar, dl0.j<bp.y> jVar2) {
        this.module = iVar;
        this.contextProvider = jVar;
        this.sharedPreferencesProvider = jVar2;
    }

    public static j a(i iVar, dl0.j<Context> jVar, dl0.j<bp.y> jVar2) {
        return new j(iVar, jVar, jVar2);
    }

    public static o80.b c(i iVar, Context context, bp.y yVar) {
        return (o80.b) dl0.i.e(iVar.a(context, yVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public o80.b get() {
        return c(this.module, (Context) this.contextProvider.get(), (bp.y) this.sharedPreferencesProvider.get());
    }
}
