package com.disney.wdpro.ma.orion.ui.experiences.mods.flex.modify_experience;

import com.disney.wdpro.ma.orion.ui.common.deeplinks.OrionExternalDeepLinkFactory;
import com.disney.wdpro.ma.orion.ui.experiences.OrionStandbyTypeResolver;
import com.disney.wdpro.ma.orion.ui.experiences.helper.CustomAssetColorHelper;
import com.disney.wdpro.ma.orion.ui.experiences.mods.flex.mini_tipboard.navigation.OrionFlexModsModifyExperienceNavOutputs;
import com.disney.wdpro.ma.orion.ui.experiences.mods.flex.modify_experience.analytics.OrionFlexModsModifyExperienceAnalyticsHelper;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionFlexModsModifyExperienceComposeUIModelFactory_Factory implements tk0.e<OrionFlexModsModifyExperienceComposeUIModelFactory> {
    private final tk0.j<OrionFlexModsModifyExperienceAnalyticsHelper> analyticsHelperProvider;
    private final tk0.j<CustomAssetColorHelper> assetColorHelperProvider;
    private final tk0.j<OrionExternalDeepLinkFactory> deepLinkFactoryProvider;
    private final tk0.j<OrionFlexModsModifyExperienceNavOutputs> navOutputsProvider;
    private final tk0.j<OrionStandbyTypeResolver> standbyTypeResolverProvider;
    private final tk0.j<com.disney.wdpro.commons.x> timeProvider;

    private OrionFlexModsModifyExperienceComposeUIModelFactory_Factory(tk0.j<OrionFlexModsModifyExperienceNavOutputs> jVar, tk0.j<OrionStandbyTypeResolver> jVar2, tk0.j<OrionExternalDeepLinkFactory> jVar3, tk0.j<com.disney.wdpro.commons.x> jVar4, tk0.j<CustomAssetColorHelper> jVar5, tk0.j<OrionFlexModsModifyExperienceAnalyticsHelper> jVar6) {
        this.navOutputsProvider = jVar;
        this.standbyTypeResolverProvider = jVar2;
        this.deepLinkFactoryProvider = jVar3;
        this.timeProvider = jVar4;
        this.assetColorHelperProvider = jVar5;
        this.analyticsHelperProvider = jVar6;
    }

    public static OrionFlexModsModifyExperienceComposeUIModelFactory_Factory create(tk0.j<OrionFlexModsModifyExperienceNavOutputs> jVar, tk0.j<OrionStandbyTypeResolver> jVar2, tk0.j<OrionExternalDeepLinkFactory> jVar3, tk0.j<com.disney.wdpro.commons.x> jVar4, tk0.j<CustomAssetColorHelper> jVar5, tk0.j<OrionFlexModsModifyExperienceAnalyticsHelper> jVar6) {
        return new OrionFlexModsModifyExperienceComposeUIModelFactory_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6);
    }

    public static OrionFlexModsModifyExperienceComposeUIModelFactory newInstance(OrionFlexModsModifyExperienceNavOutputs orionFlexModsModifyExperienceNavOutputs, OrionStandbyTypeResolver orionStandbyTypeResolver, OrionExternalDeepLinkFactory orionExternalDeepLinkFactory, com.disney.wdpro.commons.x xVar, CustomAssetColorHelper customAssetColorHelper, OrionFlexModsModifyExperienceAnalyticsHelper orionFlexModsModifyExperienceAnalyticsHelper) {
        return new OrionFlexModsModifyExperienceComposeUIModelFactory(orionFlexModsModifyExperienceNavOutputs, orionStandbyTypeResolver, orionExternalDeepLinkFactory, xVar, customAssetColorHelper, orionFlexModsModifyExperienceAnalyticsHelper);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionFlexModsModifyExperienceComposeUIModelFactory m312get() {
        return newInstance((OrionFlexModsModifyExperienceNavOutputs) this.navOutputsProvider.get(), (OrionStandbyTypeResolver) this.standbyTypeResolverProvider.get(), (OrionExternalDeepLinkFactory) this.deepLinkFactoryProvider.get(), (com.disney.wdpro.commons.x) this.timeProvider.get(), (CustomAssetColorHelper) this.assetColorHelperProvider.get(), (OrionFlexModsModifyExperienceAnalyticsHelper) this.analyticsHelperProvider.get());
    }
}
