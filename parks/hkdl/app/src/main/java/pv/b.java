package pv;

import com.disney.wdpro.httpclient.authentication.AuthenticationManager;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class b implements dl0.e<a> {
    private final dl0.j<a30.a> apptentiveSignInHandlerProvider;
    private final dl0.j<AuthenticationManager> authenticationManagerProvider;
    private final dl0.j<c10.c> brazeHelperProvider;
    private final dl0.j<so.a> disneyLocaleProvider;
    private final dl0.j<o20.f> locationUpdateDelegateProvider;

    private b(dl0.j<AuthenticationManager> jVar, dl0.j<c10.c> jVar2, dl0.j<so.a> jVar3, dl0.j<a30.a> jVar4, dl0.j<o20.f> jVar5) {
        this.authenticationManagerProvider = jVar;
        this.brazeHelperProvider = jVar2;
        this.disneyLocaleProvider = jVar3;
        this.apptentiveSignInHandlerProvider = jVar4;
        this.locationUpdateDelegateProvider = jVar5;
    }

    public static b a(dl0.j<AuthenticationManager> jVar, dl0.j<c10.c> jVar2, dl0.j<so.a> jVar3, dl0.j<a30.a> jVar4, dl0.j<o20.f> jVar5) {
        return new b(jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static a c(AuthenticationManager authenticationManager, c10.c cVar, so.a aVar, a30.a aVar2, o20.f fVar) {
        return new a(authenticationManager, cVar, aVar, aVar2, fVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public a get() {
        return c((AuthenticationManager) this.authenticationManagerProvider.get(), (c10.c) this.brazeHelperProvider.get(), (so.a) this.disneyLocaleProvider.get(), (a30.a) this.apptentiveSignInHandlerProvider.get(), (o20.f) this.locationUpdateDelegateProvider.get());
    }
}
