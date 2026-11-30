package qs;

import android.content.Context;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class j implements dl0.e<i> {
    private final dl0.j<Context> contextProvider;
    private final dl0.j<bp.l> glueTextUtilProvider;

    private j(dl0.j<Context> jVar, dl0.j<bp.l> jVar2) {
        this.contextProvider = jVar;
        this.glueTextUtilProvider = jVar2;
    }

    public static j a(dl0.j<Context> jVar, dl0.j<bp.l> jVar2) {
        return new j(jVar, jVar2);
    }

    public static i c(Context context, bp.l lVar) {
        return new i(context, lVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public i get() {
        return c((Context) this.contextProvider.get(), (bp.l) this.glueTextUtilProvider.get());
    }
}
