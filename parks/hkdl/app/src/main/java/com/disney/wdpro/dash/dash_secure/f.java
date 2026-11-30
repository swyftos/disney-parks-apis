package com.disney.wdpro.dash.dash_secure;

import android.content.Context;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import java.util.Optional;
import java.util.Set;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class f implements dl0.e<d> {
    private final dl0.j<AuthenticationManager> authenticationManagerProvider;
    private final dl0.j<Optional<Set<ln0.n>>> collectionChangeListenersProvider;
    private final dl0.j<Context> contextProvider;
    private final dl0.j<ln0.j> couchBaseEnvironmentProvider;
    private final dl0.j<qm.n> crashHelperProvider;
    private final dl0.j<DashSecureConfig> dashSecureConfigProvider;
    private final dl0.j<ln0.m> databaseManagerProvider;
    private final dl0.j<so.a> disneyLocaleProvider;
    private final dl0.j<com.disney.wdpro.commons.n> parkAppConfigurationProvider;
    private final dl0.j<c0> sessionProvider;
    private final dl0.j<com.disney.wdpro.commons.x> timeProvider;

    private f(dl0.j<Context> jVar, dl0.j<qm.n> jVar2, dl0.j<ln0.j> jVar3, dl0.j<so.a> jVar4, dl0.j<DashSecureConfig> jVar5, dl0.j<ln0.m> jVar6, dl0.j<AuthenticationManager> jVar7, dl0.j<com.disney.wdpro.commons.n> jVar8, dl0.j<Optional<Set<ln0.n>>> jVar9, dl0.j<c0> jVar10, dl0.j<com.disney.wdpro.commons.x> jVar11) {
        this.contextProvider = jVar;
        this.crashHelperProvider = jVar2;
        this.couchBaseEnvironmentProvider = jVar3;
        this.disneyLocaleProvider = jVar4;
        this.dashSecureConfigProvider = jVar5;
        this.databaseManagerProvider = jVar6;
        this.authenticationManagerProvider = jVar7;
        this.parkAppConfigurationProvider = jVar8;
        this.collectionChangeListenersProvider = jVar9;
        this.sessionProvider = jVar10;
        this.timeProvider = jVar11;
    }

    public static f a(dl0.j<Context> jVar, dl0.j<qm.n> jVar2, dl0.j<ln0.j> jVar3, dl0.j<so.a> jVar4, dl0.j<DashSecureConfig> jVar5, dl0.j<ln0.m> jVar6, dl0.j<AuthenticationManager> jVar7, dl0.j<com.disney.wdpro.commons.n> jVar8, dl0.j<Optional<Set<ln0.n>>> jVar9, dl0.j<c0> jVar10, dl0.j<com.disney.wdpro.commons.x> jVar11) {
        return new f(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11);
    }

    public static d c(Context context, qm.n nVar, ln0.j jVar, so.a aVar, DashSecureConfig dashSecureConfig, ln0.m mVar, AuthenticationManager authenticationManager, com.disney.wdpro.commons.n nVar2, Optional<Set<ln0.n>> optional, c0 c0Var, com.disney.wdpro.commons.x xVar) {
        return new d(context, nVar, jVar, aVar, dashSecureConfig, mVar, authenticationManager, nVar2, optional, c0Var, xVar);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public d get() {
        return c((Context) this.contextProvider.get(), (qm.n) this.crashHelperProvider.get(), (ln0.j) this.couchBaseEnvironmentProvider.get(), (so.a) this.disneyLocaleProvider.get(), (DashSecureConfig) this.dashSecureConfigProvider.get(), (ln0.m) this.databaseManagerProvider.get(), (AuthenticationManager) this.authenticationManagerProvider.get(), (com.disney.wdpro.commons.n) this.parkAppConfigurationProvider.get(), (Optional) this.collectionChangeListenersProvider.get(), (c0) this.sessionProvider.get(), (com.disney.wdpro.commons.x) this.timeProvider.get());
    }
}
