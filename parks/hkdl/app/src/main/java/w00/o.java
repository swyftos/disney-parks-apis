package w00;

import android.content.Context;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class o implements dl0.e<n> {
    private final dl0.j<AuthenticationManager> authenticationManagerProvider;
    private final dl0.j<Context> contextProvider;
    private final dl0.j<qm.n> crashHelperProvider;
    private final dl0.j<js.j> experienceRepositoryProvider;
    private final dl0.j<b20.b> finderConfigurationProvider;
    private final dl0.j<ep.w> finderDBProvider;
    private final dl0.j<com.disney.wdpro.commons.n> parkAppConfigurationProvider;

    private o(dl0.j<Context> jVar, dl0.j<b20.b> jVar2, dl0.j<com.disney.wdpro.commons.n> jVar3, dl0.j<AuthenticationManager> jVar4, dl0.j<js.j> jVar5, dl0.j<qm.n> jVar6, dl0.j<ep.w> jVar7) {
        this.contextProvider = jVar;
        this.finderConfigurationProvider = jVar2;
        this.parkAppConfigurationProvider = jVar3;
        this.authenticationManagerProvider = jVar4;
        this.experienceRepositoryProvider = jVar5;
        this.crashHelperProvider = jVar6;
        this.finderDBProvider = jVar7;
    }

    public static o a(dl0.j<Context> jVar, dl0.j<b20.b> jVar2, dl0.j<com.disney.wdpro.commons.n> jVar3, dl0.j<AuthenticationManager> jVar4, dl0.j<js.j> jVar5, dl0.j<qm.n> jVar6, dl0.j<ep.w> jVar7) {
        return new o(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7);
    }

    public static n c(Context context, b20.b bVar, com.disney.wdpro.commons.n nVar, AuthenticationManager authenticationManager, js.j jVar, qm.n nVar2, ep.w wVar) {
        return new n(context, bVar, nVar, authenticationManager, jVar, nVar2, wVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public n get() {
        return c((Context) this.contextProvider.get(), (b20.b) this.finderConfigurationProvider.get(), (com.disney.wdpro.commons.n) this.parkAppConfigurationProvider.get(), (AuthenticationManager) this.authenticationManagerProvider.get(), (js.j) this.experienceRepositoryProvider.get(), (qm.n) this.crashHelperProvider.get(), (ep.w) this.finderDBProvider.get());
    }
}
