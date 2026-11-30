package com.disney.wdpro.itinerary_cache.domain.interactor;

import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import javax.inject.Inject;
import javax.inject.Singleton;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Singleton
public class v implements mw.r {
    private final AuthenticationManager authenticationManager;
    private final o0 itineraryItemEntityInserter;

    @Inject
    public v(AuthenticationManager authenticationManager, o0 o0Var) {
        this.authenticationManager = authenticationManager;
        this.itineraryItemEntityInserter = o0Var;
    }

    @Override // mw.r
    public qw.a a(pw.a aVar) {
        qw.a aVar2 = new qw.a();
        this.itineraryItemEntityInserter.e(this.authenticationManager.getUserSwid(), aVar.a(), sw.g.SYNCED);
        aVar2.setResult(true);
        return aVar2;
    }
}
