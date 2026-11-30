package xv;

import android.content.Context;
import com.disney.wdpro.commons.settings.SecretConfig;
import java.util.Optional;
import java.util.Set;
import javax.inject.Provider;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class f4 implements dl0.e<ln0.m> {
    private final dl0.j<com.disney.wdpro.park.analytics.i> appInstanceIdProvider;
    private final dl0.j<Optional<Set<ln0.n>>> collectionChangeListenersProvider;
    private final dl0.j<Context> contextProvider;
    private final dl0.j<ln0.j> couchBaseEnvironmentProvider;
    private final dl0.j<qm.n> crashHelperProvider;
    private final dl0.j<so.a> disneyLocaleProvider;
    private final c2 module;
    private final dl0.j<SecretConfig> secretConfigProvider;
    private final dl0.j<fp.i> sessionSyncRegistrationProvider;

    private f4(c2 c2Var, dl0.j<Context> jVar, dl0.j<ln0.j> jVar2, dl0.j<so.a> jVar3, dl0.j<qm.n> jVar4, dl0.j<com.disney.wdpro.park.analytics.i> jVar5, dl0.j<Optional<Set<ln0.n>>> jVar6, dl0.j<SecretConfig> jVar7, dl0.j<fp.i> jVar8) {
        this.module = c2Var;
        this.contextProvider = jVar;
        this.couchBaseEnvironmentProvider = jVar2;
        this.disneyLocaleProvider = jVar3;
        this.crashHelperProvider = jVar4;
        this.appInstanceIdProvider = jVar5;
        this.collectionChangeListenersProvider = jVar6;
        this.secretConfigProvider = jVar7;
        this.sessionSyncRegistrationProvider = jVar8;
    }

    public static f4 a(c2 c2Var, dl0.j<Context> jVar, dl0.j<ln0.j> jVar2, dl0.j<so.a> jVar3, dl0.j<qm.n> jVar4, dl0.j<com.disney.wdpro.park.analytics.i> jVar5, dl0.j<Optional<Set<ln0.n>>> jVar6, dl0.j<SecretConfig> jVar7, dl0.j<fp.i> jVar8) {
        return new f4(c2Var, jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8);
    }

    public static ln0.m c(c2 c2Var, Context context, ln0.j jVar, so.a aVar, qm.n nVar, com.disney.wdpro.park.analytics.i iVar, Optional<Set<ln0.n>> optional, SecretConfig secretConfig, Provider<fp.i> provider) {
        return (ln0.m) dl0.i.e(c2Var.c0(context, jVar, aVar, nVar, iVar, optional, secretConfig, provider));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ln0.m get() {
        return c(this.module, (Context) this.contextProvider.get(), (ln0.j) this.couchBaseEnvironmentProvider.get(), (so.a) this.disneyLocaleProvider.get(), (qm.n) this.crashHelperProvider.get(), (com.disney.wdpro.park.analytics.i) this.appInstanceIdProvider.get(), (Optional) this.collectionChangeListenersProvider.get(), (SecretConfig) this.secretConfigProvider.get(), this.sessionSyncRegistrationProvider);
    }
}
