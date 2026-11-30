package qt;

import android.content.Context;
import com.disney.wdpro.commons.config.LiveConfigurations;
import com.disney.wdpro.commons.config.Vendomatic;
import com.disney.wdpro.facilityui.fragments.y0;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class e0 implements dl0.e<d0> {
    private final dl0.j<AuthenticationManager> authenticationManagerProvider;
    private final dl0.j<js.d> charactersRepositoryProvider;
    private final dl0.j<Context> contextProvider;
    private final dl0.j<js.l> facilityCategoryRepositoryProvider;
    private final dl0.j<y0> facilityConfigProvider;
    private final dl0.j<js.m> facilityRepositoryProvider;
    private final dl0.j<gs.h> facilitySearchApiClientProvider;
    private final dl0.j<j> facilityTypeContainerProvider;
    private final dl0.j<au.y> finderItemSorterProvider;
    private final dl0.j<js.x> glueTextRepositoryProvider;
    private final dl0.j<LiveConfigurations> liveConfigurationsProvider;
    private final dl0.j<com.disney.wdpro.commons.monitor.l> locationManagerMonitorProvider;
    private final dl0.j<js.a0> mealPeriodRepositoryProvider;
    private final dl0.j<com.disney.wdpro.commons.n> parkAppConfigurationProvider;
    private final dl0.j<List<au.a0>> propertiesProvider;
    private final dl0.j<js.d0> schedulesRepositoryProvider;
    private final dl0.j<com.disney.wdpro.commons.x> timeProvider;
    private final dl0.j<Vendomatic> vendomaticProvider;
    private final dl0.j<js.n> waitTimesApiClientProvider;

    private e0(dl0.j<Context> jVar, dl0.j<com.disney.wdpro.commons.x> jVar2, dl0.j<js.m> jVar3, dl0.j<js.d0> jVar4, dl0.j<js.d> jVar5, dl0.j<js.a0> jVar6, dl0.j<js.n> jVar7, dl0.j<gs.h> jVar8, dl0.j<List<au.a0>> jVar9, dl0.j<j> jVar10, dl0.j<au.y> jVar11, dl0.j<y0> jVar12, dl0.j<Vendomatic> jVar13, dl0.j<com.disney.wdpro.commons.monitor.l> jVar14, dl0.j<js.l> jVar15, dl0.j<com.disney.wdpro.commons.n> jVar16, dl0.j<AuthenticationManager> jVar17, dl0.j<js.x> jVar18, dl0.j<LiveConfigurations> jVar19) {
        this.contextProvider = jVar;
        this.timeProvider = jVar2;
        this.facilityRepositoryProvider = jVar3;
        this.schedulesRepositoryProvider = jVar4;
        this.charactersRepositoryProvider = jVar5;
        this.mealPeriodRepositoryProvider = jVar6;
        this.waitTimesApiClientProvider = jVar7;
        this.facilitySearchApiClientProvider = jVar8;
        this.propertiesProvider = jVar9;
        this.facilityTypeContainerProvider = jVar10;
        this.finderItemSorterProvider = jVar11;
        this.facilityConfigProvider = jVar12;
        this.vendomaticProvider = jVar13;
        this.locationManagerMonitorProvider = jVar14;
        this.facilityCategoryRepositoryProvider = jVar15;
        this.parkAppConfigurationProvider = jVar16;
        this.authenticationManagerProvider = jVar17;
        this.glueTextRepositoryProvider = jVar18;
        this.liveConfigurationsProvider = jVar19;
    }

    public static e0 a(dl0.j<Context> jVar, dl0.j<com.disney.wdpro.commons.x> jVar2, dl0.j<js.m> jVar3, dl0.j<js.d0> jVar4, dl0.j<js.d> jVar5, dl0.j<js.a0> jVar6, dl0.j<js.n> jVar7, dl0.j<gs.h> jVar8, dl0.j<List<au.a0>> jVar9, dl0.j<j> jVar10, dl0.j<au.y> jVar11, dl0.j<y0> jVar12, dl0.j<Vendomatic> jVar13, dl0.j<com.disney.wdpro.commons.monitor.l> jVar14, dl0.j<js.l> jVar15, dl0.j<com.disney.wdpro.commons.n> jVar16, dl0.j<AuthenticationManager> jVar17, dl0.j<js.x> jVar18, dl0.j<LiveConfigurations> jVar19) {
        return new e0(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10, jVar11, jVar12, jVar13, jVar14, jVar15, jVar16, jVar17, jVar18, jVar19);
    }

    public static d0 c(Context context, com.disney.wdpro.commons.x xVar, js.m mVar, js.d0 d0Var, js.d dVar, js.a0 a0Var, js.n nVar, gs.h hVar, List<au.a0> list, j jVar, au.y yVar, y0 y0Var, Vendomatic vendomatic, com.disney.wdpro.commons.monitor.l lVar, js.l lVar2, com.disney.wdpro.commons.n nVar2, AuthenticationManager authenticationManager, js.x xVar2, LiveConfigurations liveConfigurations) {
        return new d0(context, xVar, mVar, d0Var, dVar, a0Var, nVar, hVar, list, jVar, yVar, y0Var, vendomatic, lVar, lVar2, nVar2, authenticationManager, xVar2, liveConfigurations);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public d0 get() {
        return c((Context) this.contextProvider.get(), (com.disney.wdpro.commons.x) this.timeProvider.get(), (js.m) this.facilityRepositoryProvider.get(), (js.d0) this.schedulesRepositoryProvider.get(), (js.d) this.charactersRepositoryProvider.get(), (js.a0) this.mealPeriodRepositoryProvider.get(), (js.n) this.waitTimesApiClientProvider.get(), (gs.h) this.facilitySearchApiClientProvider.get(), (List) this.propertiesProvider.get(), (j) this.facilityTypeContainerProvider.get(), (au.y) this.finderItemSorterProvider.get(), (y0) this.facilityConfigProvider.get(), (Vendomatic) this.vendomaticProvider.get(), (com.disney.wdpro.commons.monitor.l) this.locationManagerMonitorProvider.get(), (js.l) this.facilityCategoryRepositoryProvider.get(), (com.disney.wdpro.commons.n) this.parkAppConfigurationProvider.get(), (AuthenticationManager) this.authenticationManagerProvider.get(), (js.x) this.glueTextRepositoryProvider.get(), (LiveConfigurations) this.liveConfigurationsProvider.get());
    }
}
