package mw;

import com.disney.wdpro.httpclient.authentication.AuthenticationManager;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class s implements dl0.e<com.disney.wdpro.itinerary_cache.domain.interactor.v> {
    private final dl0.j<AuthenticationManager> authenticationManagerProvider;
    private final dl0.j<com.disney.wdpro.itinerary_cache.domain.interactor.o0> itineraryItemEntityInserterProvider;

    private s(dl0.j<AuthenticationManager> jVar, dl0.j<com.disney.wdpro.itinerary_cache.domain.interactor.o0> jVar2) {
        this.authenticationManagerProvider = jVar;
        this.itineraryItemEntityInserterProvider = jVar2;
    }

    public static s a(dl0.j<AuthenticationManager> jVar, dl0.j<com.disney.wdpro.itinerary_cache.domain.interactor.o0> jVar2) {
        return new s(jVar, jVar2);
    }

    public static com.disney.wdpro.itinerary_cache.domain.interactor.v c(AuthenticationManager authenticationManager, com.disney.wdpro.itinerary_cache.domain.interactor.o0 o0Var) {
        return new com.disney.wdpro.itinerary_cache.domain.interactor.v(authenticationManager, o0Var);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.itinerary_cache.domain.interactor.v get() {
        return c((AuthenticationManager) this.authenticationManagerProvider.get(), (com.disney.wdpro.itinerary_cache.domain.interactor.o0) this.itineraryItemEntityInserterProvider.get());
    }
}
