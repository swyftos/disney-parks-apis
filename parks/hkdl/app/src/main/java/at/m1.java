package at;

import android.content.Context;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class m1 implements dl0.e<l1> {
    private final dl0.j<Context> contextProvider;
    private final dl0.j<bp.l> glueTextUtilProvider;

    private m1(dl0.j<Context> jVar, dl0.j<bp.l> jVar2) {
        this.contextProvider = jVar;
        this.glueTextUtilProvider = jVar2;
    }

    public static m1 a(dl0.j<Context> jVar, dl0.j<bp.l> jVar2) {
        return new m1(jVar, jVar2);
    }

    public static l1 c(Context context, bp.l lVar) {
        return new l1(context, lVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public l1 get() {
        return c((Context) this.contextProvider.get(), (bp.l) this.glueTextUtilProvider.get());
    }
}
