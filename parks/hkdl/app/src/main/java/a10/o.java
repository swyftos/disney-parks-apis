package a10;

import android.content.Context;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class o implements dl0.e<n> {
    private final dl0.j<AuthenticationManager> authenticationManagerProvider;
    private final dl0.j<Context> contextProvider;
    private final dl0.j<g> firebaseTokenHelperProvider;
    private final dl0.j<p> mobileAdobeIdentityProvider;
    private final dl0.j<com.disney.wdpro.commons.n> parkAppConfigurationProvider;

    private o(dl0.j<p> jVar, dl0.j<AuthenticationManager> jVar2, dl0.j<com.disney.wdpro.commons.n> jVar3, dl0.j<Context> jVar4, dl0.j<g> jVar5) {
        this.mobileAdobeIdentityProvider = jVar;
        this.authenticationManagerProvider = jVar2;
        this.parkAppConfigurationProvider = jVar3;
        this.contextProvider = jVar4;
        this.firebaseTokenHelperProvider = jVar5;
    }

    public static o a(dl0.j<p> jVar, dl0.j<AuthenticationManager> jVar2, dl0.j<com.disney.wdpro.commons.n> jVar3, dl0.j<Context> jVar4, dl0.j<g> jVar5) {
        return new o(jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static n c(p pVar, AuthenticationManager authenticationManager, com.disney.wdpro.commons.n nVar, Context context, g gVar) {
        return new n(pVar, authenticationManager, nVar, context, gVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public n get() {
        return c((p) this.mobileAdobeIdentityProvider.get(), (AuthenticationManager) this.authenticationManagerProvider.get(), (com.disney.wdpro.commons.n) this.parkAppConfigurationProvider.get(), (Context) this.contextProvider.get(), (g) this.firebaseTokenHelperProvider.get());
    }
}
