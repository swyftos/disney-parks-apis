package at;

import android.content.Context;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class k implements dl0.e<j> {
    private final dl0.j<Context> contextProvider;
    private final dl0.j<bp.l> glueTextUtilProvider;

    private k(dl0.j<Context> jVar, dl0.j<bp.l> jVar2) {
        this.contextProvider = jVar;
        this.glueTextUtilProvider = jVar2;
    }

    public static k a(dl0.j<Context> jVar, dl0.j<bp.l> jVar2) {
        return new k(jVar, jVar2);
    }

    public static j c(Context context, bp.l lVar) {
        return new j(context, lVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public j get() {
        return c((Context) this.contextProvider.get(), (bp.l) this.glueTextUtilProvider.get());
    }
}
