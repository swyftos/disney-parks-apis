package xv;

import android.content.Context;
import com.disney.wdpro.profile_ui.ProfileConfiguration;
import com.disney.wdpro.profile_ui.identity.IdentityClient;
import com.disney.wdpro.profile_ui.utils.ProfileIdentityNewRelicLogger;
import com.disney.wdpro.service.business.AgeBandManager;
import com.disney.wdpro.service.model.ProfileEnvironment;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class p5 implements dl0.e<IdentityClient> {
    private final dl0.j<AgeBandManager> ageBandManagerProvider;
    private final dl0.j<Context> contextProvider;
    private final dl0.j<kotlinx.coroutines.l0> coroutineDispatcherProvider;
    private final dl0.j<so.a> disneyLocaleProvider;
    private final e5 module;
    private final dl0.j<ProfileConfiguration> profileConfigurationProvider;
    private final dl0.j<ProfileEnvironment> profileEnvironmentProvider;
    private final dl0.j<ProfileIdentityNewRelicLogger> profileIdentityNewRelicLoggerProvider;

    private p5(e5 e5Var, dl0.j<ProfileConfiguration> jVar, dl0.j<Context> jVar2, dl0.j<so.a> jVar3, dl0.j<ProfileEnvironment> jVar4, dl0.j<kotlinx.coroutines.l0> jVar5, dl0.j<AgeBandManager> jVar6, dl0.j<ProfileIdentityNewRelicLogger> jVar7) {
        this.module = e5Var;
        this.profileConfigurationProvider = jVar;
        this.contextProvider = jVar2;
        this.disneyLocaleProvider = jVar3;
        this.profileEnvironmentProvider = jVar4;
        this.coroutineDispatcherProvider = jVar5;
        this.ageBandManagerProvider = jVar6;
        this.profileIdentityNewRelicLoggerProvider = jVar7;
    }

    public static p5 a(e5 e5Var, dl0.j<ProfileConfiguration> jVar, dl0.j<Context> jVar2, dl0.j<so.a> jVar3, dl0.j<ProfileEnvironment> jVar4, dl0.j<kotlinx.coroutines.l0> jVar5, dl0.j<AgeBandManager> jVar6, dl0.j<ProfileIdentityNewRelicLogger> jVar7) {
        return new p5(e5Var, jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7);
    }

    public static IdentityClient c(e5 e5Var, ProfileConfiguration profileConfiguration, Context context, so.a aVar, ProfileEnvironment profileEnvironment, kotlinx.coroutines.l0 l0Var, AgeBandManager ageBandManager, ProfileIdentityNewRelicLogger profileIdentityNewRelicLogger) {
        return (IdentityClient) dl0.i.e(e5Var.k(profileConfiguration, context, aVar, profileEnvironment, l0Var, ageBandManager, profileIdentityNewRelicLogger));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public IdentityClient get() {
        return c(this.module, (ProfileConfiguration) this.profileConfigurationProvider.get(), (Context) this.contextProvider.get(), (so.a) this.disneyLocaleProvider.get(), (ProfileEnvironment) this.profileEnvironmentProvider.get(), (kotlinx.coroutines.l0) this.coroutineDispatcherProvider.get(), (AgeBandManager) this.ageBandManagerProvider.get(), (ProfileIdentityNewRelicLogger) this.profileIdentityNewRelicLoggerProvider.get());
    }
}
