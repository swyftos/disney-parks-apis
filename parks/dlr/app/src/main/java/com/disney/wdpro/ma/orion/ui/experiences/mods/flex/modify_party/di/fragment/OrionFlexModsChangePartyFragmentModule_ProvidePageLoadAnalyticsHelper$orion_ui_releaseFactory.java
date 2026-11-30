package com.disney.wdpro.ma.orion.ui.experiences.mods.flex.modify_party.di.fragment;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.ma.orion.ui.experiences.mods.flex.modify_party.analytics.OrionFlexModsChangePartyPageLoadAnalytics;
import com.disney.wdpro.ma.support.analytics.MAAnalyticsSearchDataFactory;
import tk0.e;
import tk0.i;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionFlexModsChangePartyFragmentModule_ProvidePageLoadAnalyticsHelper$orion_ui_releaseFactory implements e<OrionFlexModsChangePartyPageLoadAnalytics> {
    private final j<k> analyticsHelperProvider;
    private final j<String> callingClassProvider;
    private final OrionFlexModsChangePartyFragmentModule module;
    private final j<MAAnalyticsSearchDataFactory> searchDataFactoryProvider;
    private final j<x> timeProvider;

    private OrionFlexModsChangePartyFragmentModule_ProvidePageLoadAnalyticsHelper$orion_ui_releaseFactory(OrionFlexModsChangePartyFragmentModule orionFlexModsChangePartyFragmentModule, j<String> jVar, j<x> jVar2, j<k> jVar3, j<MAAnalyticsSearchDataFactory> jVar4) {
        this.module = orionFlexModsChangePartyFragmentModule;
        this.callingClassProvider = jVar;
        this.timeProvider = jVar2;
        this.analyticsHelperProvider = jVar3;
        this.searchDataFactoryProvider = jVar4;
    }

    public static OrionFlexModsChangePartyFragmentModule_ProvidePageLoadAnalyticsHelper$orion_ui_releaseFactory create(OrionFlexModsChangePartyFragmentModule orionFlexModsChangePartyFragmentModule, j<String> jVar, j<x> jVar2, j<k> jVar3, j<MAAnalyticsSearchDataFactory> jVar4) {
        return new OrionFlexModsChangePartyFragmentModule_ProvidePageLoadAnalyticsHelper$orion_ui_releaseFactory(orionFlexModsChangePartyFragmentModule, jVar, jVar2, jVar3, jVar4);
    }

    public static OrionFlexModsChangePartyPageLoadAnalytics providePageLoadAnalyticsHelper$orion_ui_release(OrionFlexModsChangePartyFragmentModule orionFlexModsChangePartyFragmentModule, String str, x xVar, k kVar, MAAnalyticsSearchDataFactory mAAnalyticsSearchDataFactory) {
        return (OrionFlexModsChangePartyPageLoadAnalytics) i.e(orionFlexModsChangePartyFragmentModule.providePageLoadAnalyticsHelper$orion_ui_release(str, xVar, kVar, mAAnalyticsSearchDataFactory));
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionFlexModsChangePartyPageLoadAnalytics m344get() {
        return providePageLoadAnalyticsHelper$orion_ui_release(this.module, (String) this.callingClassProvider.get(), (x) this.timeProvider.get(), (k) this.analyticsHelperProvider.get(), (MAAnalyticsSearchDataFactory) this.searchDataFactoryProvider.get());
    }
}
