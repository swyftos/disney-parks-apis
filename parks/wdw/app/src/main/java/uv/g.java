package uv;

import com.disney.wdpro.hawkeye.ui.navigation.HawkeyeScreenNavigator;
import jm0.i;
import jm0.j;

/* JADX INFO: loaded from: classes3.dex */
public final class g implements jm0.e<HawkeyeScreenNavigator> {
    private final b module;
    private final j<cy.a> partyScreenNavigationProvider;

    private g(b bVar, j<cy.a> jVar) {
        this.module = bVar;
        this.partyScreenNavigationProvider = jVar;
    }

    public static g a(b bVar, j<cy.a> jVar) {
        return new g(bVar, jVar);
    }

    public static HawkeyeScreenNavigator c(b bVar, cy.a aVar) {
        return (HawkeyeScreenNavigator) i.e(bVar.e(aVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public HawkeyeScreenNavigator get() {
        return c(this.module, (cy.a) this.partyScreenNavigationProvider.get());
    }
}
