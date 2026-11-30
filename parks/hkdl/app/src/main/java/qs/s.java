package qs;

import android.content.Context;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class s implements dl0.e<r> {
    private final dl0.j<Context> contextProvider;
    private final dl0.j<bp.l> glueTextUtilProvider;

    private s(dl0.j<Context> jVar, dl0.j<bp.l> jVar2) {
        this.contextProvider = jVar;
        this.glueTextUtilProvider = jVar2;
    }

    public static s a(dl0.j<Context> jVar, dl0.j<bp.l> jVar2) {
        return new s(jVar, jVar2);
    }

    public static r c(Context context, bp.l lVar) {
        return new r(context, lVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public r get() {
        return c((Context) this.contextProvider.get(), (bp.l) this.glueTextUtilProvider.get());
    }
}
