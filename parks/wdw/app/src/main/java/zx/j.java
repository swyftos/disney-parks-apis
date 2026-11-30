package zx;

import com.disney.wdpro.hawkeye.ui.navigation.HawkeyeScreenNavigator;

/* JADX INFO: loaded from: classes3.dex */
public final class j implements jm0.e<HawkeyeScreenNavigator> {
    private final f module;
    private final jm0.j<cy.a> partyScreenNavigationProvider;

    private j(f fVar, jm0.j<cy.a> jVar) {
        this.module = fVar;
        this.partyScreenNavigationProvider = jVar;
    }

    public static j a(f fVar, jm0.j<cy.a> jVar) {
        return new j(fVar, jVar);
    }

    public static HawkeyeScreenNavigator c(f fVar, cy.a aVar) {
        return (HawkeyeScreenNavigator) jm0.i.e(fVar.d(aVar));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public HawkeyeScreenNavigator get() {
        return c(this.module, (cy.a) this.partyScreenNavigationProvider.get());
    }
}
