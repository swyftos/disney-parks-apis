package mx;

import com.disney.wdpro.hawkeye.ui.navigation.HawkeyeScreenNavigator;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public final class j implements tk0.e<HawkeyeScreenNavigator> {
    private final f module;
    private final tk0.j<ox.a> partyScreenNavigationProvider;

    private j(f fVar, tk0.j<ox.a> jVar) {
        this.module = fVar;
        this.partyScreenNavigationProvider = jVar;
    }

    public static j a(f fVar, tk0.j<ox.a> jVar) {
        return new j(fVar, jVar);
    }

    public static HawkeyeScreenNavigator c(f fVar, ox.a aVar) {
        return (HawkeyeScreenNavigator) tk0.i.e(fVar.d(aVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public HawkeyeScreenNavigator get() {
        return c(this.module, (ox.a) this.partyScreenNavigationProvider.get());
    }
}
