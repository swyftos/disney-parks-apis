package com.disney.wdpro.park.splash;

import com.disney.wdpro.park.tutorial.p;
import jm0.j;

/* JADX INFO: loaded from: classes22.dex */
public final class g implements jm0.e<f> {
    private final j<d> splashAnimationConfigProvider;
    private final j<p> tutorialUtilsProvider;

    private g(j<d> jVar, j<p> jVar2) {
        this.splashAnimationConfigProvider = jVar;
        this.tutorialUtilsProvider = jVar2;
    }

    public static g a(j<d> jVar, j<p> jVar2) {
        return new g(jVar, jVar2);
    }

    public static f c(d dVar, p pVar) {
        return new f(dVar, pVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public f get() {
        return c((d) this.splashAnimationConfigProvider.get(), (p) this.tutorialUtilsProvider.get());
    }
}
