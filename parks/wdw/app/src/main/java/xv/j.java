package xv;

import com.disney.wdpro.hawkeye.ui.navigation.HawkeyeScreenNavigator;

/* JADX INFO: loaded from: classes3.dex */
public final class j implements jm0.e<HawkeyeScreenNavigator> {
    private final g module;
    private final jm0.j<com.disney.wdpro.aligator.c> navigatorProvider;

    private j(g gVar, jm0.j<com.disney.wdpro.aligator.c> jVar) {
        this.module = gVar;
        this.navigatorProvider = jVar;
    }

    public static j a(g gVar, jm0.j<com.disney.wdpro.aligator.c> jVar) {
        return new j(gVar, jVar);
    }

    public static HawkeyeScreenNavigator c(g gVar, com.disney.wdpro.aligator.c cVar) {
        return (HawkeyeScreenNavigator) jm0.i.e(gVar.c(cVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public HawkeyeScreenNavigator get() {
        return c(this.module, (com.disney.wdpro.aligator.c) this.navigatorProvider.get());
    }
}
