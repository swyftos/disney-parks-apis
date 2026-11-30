package w00;

import android.content.Context;
import android.net.Uri;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.commons.config.LiveConfigurations;
import com.disney.wdpro.commons.settings.SecretConfig;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public final class g3 implements dl0.e<com.disney.wdpro.commons.deeplink.x> {
    private final dl0.j<bp.a> appVersionUtilsProvider;
    private final dl0.j<Context> contextProvider;
    private final dl0.j<qm.n> crashHelperProvider;
    private final dl0.j<Function1<Uri, IntentNavigationEntry>> deepLinkFinderNavigationFunctionProvider;
    private final dl0.j<js.j> experienceRepositoryProvider;
    private final dl0.j<jt.c> facilityDetailsMapNavigationProvider;
    private final dl0.j<jt.d> facilityDetailsNavigationProvider;
    private final dl0.j<js.m> facilityRepositoryProvider;
    private final dl0.j<qt.j> facilityTypeContainerProvider;
    private final dl0.j<LiveConfigurations> liveConfigurationsProvider;
    private final k1 module;
    private final dl0.j<com.disney.wdpro.commons.n> parkAppConfigurationProvider;
    private final dl0.j<SecretConfig> secretConfigProvider;

    private g3(k1 k1Var, dl0.j<Context> jVar, dl0.j<Function1<Uri, IntentNavigationEntry>> jVar2, dl0.j<qt.j> jVar3, dl0.j<js.m> jVar4, dl0.j<qm.n> jVar5, dl0.j<bp.a> jVar6, dl0.j<LiveConfigurations> jVar7, dl0.j<jt.d> jVar8, dl0.j<SecretConfig> jVar9, dl0.j<js.j> jVar10, dl0.j<jt.c> jVar11, dl0.j<com.disney.wdpro.commons.n> jVar12) {
        this.module = k1Var;
        this.contextProvider = jVar;
        this.deepLinkFinderNavigationFunctionProvider = jVar2;
        this.facilityTypeContainerProvider = jVar3;
        this.facilityRepositoryProvider = jVar4;
        this.crashHelperProvider = jVar5;
        this.appVersionUtilsProvider = jVar6;
        this.liveConfigurationsProvider = jVar7;
        this.facilityDetailsNavigationProvider = jVar8;
        this.secretConfigProvider = jVar9;
        this.experienceRepositoryProvider = jVar10;
        this.facilityDetailsMapNavigationProvider = jVar11;
        this.parkAppConfigurationProvider = jVar12;
    }

    public static g3 a(k1 k1Var, dl0.j<Context> jVar, dl0.j<Function1<Uri, IntentNavigationEntry>> jVar2, dl0.j<qt.j> jVar3, dl0.j<js.m> jVar4, dl0.j<qm.n> jVar5, dl0.j<bp.a> jVar6, dl0.j<LiveConfigurations> jVar7, dl0.j<jt.d> jVar8, dl0.j<SecretConfig> jVar9, dl0.j<js.j> jVar10, dl0.j<jt.c> jVar11, dl0.j<com.disney.wdpro.commons.n> jVar12) {
        return new g3(k1Var, jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12);
    }

    public static com.disney.wdpro.commons.deeplink.x c(k1 k1Var, Context context, Function1<Uri, IntentNavigationEntry> function1, qt.j jVar, bl0.a<js.m> aVar, qm.n nVar, bp.a aVar2, LiveConfigurations liveConfigurations, jt.d dVar, SecretConfig secretConfig, js.j jVar2, jt.c cVar, com.disney.wdpro.commons.n nVar2) {
        return (com.disney.wdpro.commons.deeplink.x) dl0.i.e(k1Var.u0(context, function1, jVar, aVar, nVar, aVar2, liveConfigurations, dVar, secretConfig, jVar2, cVar, nVar2));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public com.disney.wdpro.commons.deeplink.x get() {
        return c(this.module, (Context) this.contextProvider.get(), (Function1) this.deepLinkFinderNavigationFunctionProvider.get(), (qt.j) this.facilityTypeContainerProvider.get(), dl0.d.b(this.facilityRepositoryProvider), (qm.n) this.crashHelperProvider.get(), (bp.a) this.appVersionUtilsProvider.get(), (LiveConfigurations) this.liveConfigurationsProvider.get(), (jt.d) this.facilityDetailsNavigationProvider.get(), (SecretConfig) this.secretConfigProvider.get(), (js.j) this.experienceRepositoryProvider.get(), (jt.c) this.facilityDetailsMapNavigationProvider.get(), (com.disney.wdpro.commons.n) this.parkAppConfigurationProvider.get());
    }
}
