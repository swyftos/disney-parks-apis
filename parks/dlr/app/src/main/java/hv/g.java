package hv;

import com.disney.wdpro.hawkeye.ui.navigation.HawkeyeScreenNavigator;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class g implements tk0.e<HawkeyeScreenNavigator> {
    private final b module;
    private final j<ox.a> partyScreenNavigationProvider;

    private g(b bVar, j<ox.a> jVar) {
        this.module = bVar;
        this.partyScreenNavigationProvider = jVar;
    }

    public static g a(b bVar, j<ox.a> jVar) {
        return new g(bVar, jVar);
    }

    public static HawkeyeScreenNavigator c(b bVar, ox.a aVar) {
        return (HawkeyeScreenNavigator) i.e(bVar.e(aVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public HawkeyeScreenNavigator get() {
        return c(this.module, (ox.a) this.partyScreenNavigationProvider.get());
    }
}
