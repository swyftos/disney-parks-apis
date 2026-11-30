package z20;

import a30.o;
import dl0.j;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class g implements dl0.e<f> {
    private final j<d> splashAnimationConfigProvider;
    private final j<o> tutorialUtilsProvider;

    private g(j<d> jVar, j<o> jVar2) {
        this.splashAnimationConfigProvider = jVar;
        this.tutorialUtilsProvider = jVar2;
    }

    public static g a(j<d> jVar, j<o> jVar2) {
        return new g(jVar, jVar2);
    }

    public static f c(d dVar, o oVar) {
        return new f(dVar, oVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public f get() {
        return c((d) this.splashAnimationConfigProvider.get(), (o) this.tutorialUtilsProvider.get());
    }
}
