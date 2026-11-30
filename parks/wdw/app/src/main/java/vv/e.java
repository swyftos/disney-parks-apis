package vv;

import com.disney.wdpro.hawkeye.ui.navigation.HawkeyeScreenNavigator;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes3.dex */
public final class e implements jm0.e<HawkeyeScreenNavigator> {
    private final b module;
    private final j<com.disney.wdpro.aligator.c> navigatorProvider;

    private e(b bVar, j<com.disney.wdpro.aligator.c> jVar) {
        this.module = bVar;
        this.navigatorProvider = jVar;
    }

    public static e a(b bVar, j<com.disney.wdpro.aligator.c> jVar) {
        return new e(bVar, jVar);
    }

    public static HawkeyeScreenNavigator c(b bVar, com.disney.wdpro.aligator.c cVar) {
        return (HawkeyeScreenNavigator) i.e(bVar.c(cVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public HawkeyeScreenNavigator get() {
        return c(this.module, (com.disney.wdpro.aligator.c) this.navigatorProvider.get());
    }
}
