package com.disney.wdpro.ma.orion.ui.di;

import android.content.Context;
import com.disney.wdpro.commons.config.RemoteConfiguration;
import com.disney.wdpro.commons.deeplink.a0;
import com.disney.wdpro.ma.orion.domain.repositories.park.OrionParkPreselectionChannel;
import com.disney.wdpro.ma.orion.ui.common.OrionFacilityConsumableDataSource;
import com.disney.wdpro.ma.orion.ui.common.deeplinks.reporting.event_modules.OrionDeepLinkReporter;
import com.disney.wdpro.ma.orion.ui.deeplink.TripsTabDeepLinkNavigationFactory;
import com.disney.wdpro.ma.support.core.configuration.MAParkAppConfiguration;
import java.util.Optional;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionDeepLinkingModule_ProvideOrionDeepLinks$orion_ui_releaseFactory implements tk0.e<a0> {
    private final tk0.j<com.disney.wdpro.commons.utils.a> appVersionUtilsProvider;
    private final tk0.j<Context> contextProvider;
    private final tk0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final tk0.j<OrionFacilityConsumableDataSource> facilityConsumableDataSourceProvider;
    private final OrionDeepLinkingModule module;
    private final tk0.j<OrionDeepLinkReporter> newRelicDeeplinkReporterProvider;
    private final tk0.j<OrionDeepLinkHelper> orionDeepLinkHelperProvider;
    private final tk0.j<MAParkAppConfiguration> parkAppConfigurationProvider;
    private final tk0.j<OrionParkPreselectionChannel> parkPreselectionChannelProvider;
    private final tk0.j<RemoteConfiguration> remoteConfigurationProvider;
    private final tk0.j<Optional<TripsTabDeepLinkNavigationFactory>> tripsTabDeepLinkNavigationFactoryProvider;

    private OrionDeepLinkingModule_ProvideOrionDeepLinks$orion_ui_releaseFactory(OrionDeepLinkingModule orionDeepLinkingModule, tk0.j<Context> jVar, tk0.j<OrionFacilityConsumableDataSource> jVar2, tk0.j<OrionDeepLinkReporter> jVar3, tk0.j<OrionParkPreselectionChannel> jVar4, tk0.j<com.disney.wdpro.analytics.o> jVar5, tk0.j<OrionDeepLinkHelper> jVar6, tk0.j<MAParkAppConfiguration> jVar7, tk0.j<RemoteConfiguration> jVar8, tk0.j<com.disney.wdpro.commons.utils.a> jVar9, tk0.j<Optional<TripsTabDeepLinkNavigationFactory>> jVar10) {
        this.module = orionDeepLinkingModule;
        this.contextProvider = jVar;
        this.facilityConsumableDataSourceProvider = jVar2;
        this.newRelicDeeplinkReporterProvider = jVar3;
        this.parkPreselectionChannelProvider = jVar4;
        this.crashHelperProvider = jVar5;
        this.orionDeepLinkHelperProvider = jVar6;
        this.parkAppConfigurationProvider = jVar7;
        this.remoteConfigurationProvider = jVar8;
        this.appVersionUtilsProvider = jVar9;
        this.tripsTabDeepLinkNavigationFactoryProvider = jVar10;
    }

    public static OrionDeepLinkingModule_ProvideOrionDeepLinks$orion_ui_releaseFactory create(OrionDeepLinkingModule orionDeepLinkingModule, tk0.j<Context> jVar, tk0.j<OrionFacilityConsumableDataSource> jVar2, tk0.j<OrionDeepLinkReporter> jVar3, tk0.j<OrionParkPreselectionChannel> jVar4, tk0.j<com.disney.wdpro.analytics.o> jVar5, tk0.j<OrionDeepLinkHelper> jVar6, tk0.j<MAParkAppConfiguration> jVar7, tk0.j<RemoteConfiguration> jVar8, tk0.j<com.disney.wdpro.commons.utils.a> jVar9, tk0.j<Optional<TripsTabDeepLinkNavigationFactory>> jVar10) {
        return new OrionDeepLinkingModule_ProvideOrionDeepLinks$orion_ui_releaseFactory(orionDeepLinkingModule, jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9, jVar10);
    }

    public static a0 provideOrionDeepLinks$orion_ui_release(OrionDeepLinkingModule orionDeepLinkingModule, Context context, OrionFacilityConsumableDataSource orionFacilityConsumableDataSource, OrionDeepLinkReporter orionDeepLinkReporter, OrionParkPreselectionChannel orionParkPreselectionChannel, com.disney.wdpro.analytics.o oVar, OrionDeepLinkHelper orionDeepLinkHelper, MAParkAppConfiguration mAParkAppConfiguration, RemoteConfiguration remoteConfiguration, com.disney.wdpro.commons.utils.a aVar, Optional<TripsTabDeepLinkNavigationFactory> optional) {
        return (a0) tk0.i.e(orionDeepLinkingModule.provideOrionDeepLinks$orion_ui_release(context, orionFacilityConsumableDataSource, orionDeepLinkReporter, orionParkPreselectionChannel, oVar, orionDeepLinkHelper, mAParkAppConfiguration, remoteConfiguration, aVar, optional));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public a0 m200get() {
        return provideOrionDeepLinks$orion_ui_release(this.module, (Context) this.contextProvider.get(), (OrionFacilityConsumableDataSource) this.facilityConsumableDataSourceProvider.get(), (OrionDeepLinkReporter) this.newRelicDeeplinkReporterProvider.get(), (OrionParkPreselectionChannel) this.parkPreselectionChannelProvider.get(), (com.disney.wdpro.analytics.o) this.crashHelperProvider.get(), (OrionDeepLinkHelper) this.orionDeepLinkHelperProvider.get(), (MAParkAppConfiguration) this.parkAppConfigurationProvider.get(), (RemoteConfiguration) this.remoteConfigurationProvider.get(), (com.disney.wdpro.commons.utils.a) this.appVersionUtilsProvider.get(), (Optional) this.tripsTabDeepLinkNavigationFactoryProvider.get());
    }
}
