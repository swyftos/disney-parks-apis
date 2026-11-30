package kv;

import com.disney.wdpro.hawkeye.ui.navigation.HawkeyeScreenNavigator;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class j implements tk0.e<HawkeyeScreenNavigator> {
    private final g module;
    private final tk0.j<com.disney.wdpro.aligator.c> navigatorProvider;

    private j(g gVar, tk0.j<com.disney.wdpro.aligator.c> jVar) {
        this.module = gVar;
        this.navigatorProvider = jVar;
    }

    public static j a(g gVar, tk0.j<com.disney.wdpro.aligator.c> jVar) {
        return new j(gVar, jVar);
    }

    public static HawkeyeScreenNavigator c(g gVar, com.disney.wdpro.aligator.c cVar) {
        return (HawkeyeScreenNavigator) tk0.i.e(gVar.c(cVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public HawkeyeScreenNavigator get() {
        return c(this.module, (com.disney.wdpro.aligator.c) this.navigatorProvider.get());
    }
}
