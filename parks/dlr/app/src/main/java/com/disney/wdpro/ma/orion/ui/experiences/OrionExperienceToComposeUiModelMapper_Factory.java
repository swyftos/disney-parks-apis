package com.disney.wdpro.ma.orion.ui.experiences;

import com.disney.wdpro.ma.orion.ui.common.OrionFacilityConsumableDataSource;
import com.disney.wdpro.ma.orion.ui.experiences.helper.OrionExperienceToComposeUIModelEAActionViewHelper;
import com.disney.wdpro.ma.orion.ui.experiences.helper.OrionExperienceToComposeUIModelFlexActionViewHelper;
import com.disney.wdpro.ma.orion.ui.experiences.helper.OrionExperienceToComposeUIModelStandbyActionViewHelper;
import com.disney.wdpro.ma.orion.ui.experiences.helper.vq.OrionExperienceToComposeUIModelVQActionViewHelper;
import com.disney.wdpro.ma.orion.ui.experiences.navigation.OrionExperiencesNavOutputs;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionExperienceToComposeUiModelMapper_Factory implements tk0.e<OrionExperienceToComposeUiModelMapper> {
    private final tk0.j<OrionFlexExperienceToBrcTitleMapper> brcTitleMapperProvider;
    private final tk0.j<com.disney.wdpro.analytics.o> crashHelperProvider;
    private final tk0.j<OrionExperienceToComposeUIModelEAActionViewHelper> eaActionViewHelperProvider;
    private final tk0.j<OrionFacilityConsumableDataSource> facilityConsumableDataSourceProvider;
    private final tk0.j<OrionExperienceToComposeUIModelFlexActionViewHelper> flexActionViewHelperProvider;
    private final tk0.j<OrionExperiencesNavOutputs> orionExperiencesNavOutputsProvider;
    private final tk0.j<OrionExperienceToComposeUIModelStandbyActionViewHelper> standbyActionViewHelperProvider;
    private final tk0.j<OrionStandbyTypeResolver> standbyTypeResolverProvider;
    private final tk0.j<OrionExperienceToComposeUIModelVQActionViewHelper> vqActionViewHelperProvider;

    private OrionExperienceToComposeUiModelMapper_Factory(tk0.j<OrionStandbyTypeResolver> jVar, tk0.j<OrionExperienceToComposeUIModelStandbyActionViewHelper> jVar2, tk0.j<OrionExperienceToComposeUIModelVQActionViewHelper> jVar3, tk0.j<OrionExperienceToComposeUIModelEAActionViewHelper> jVar4, tk0.j<OrionExperienceToComposeUIModelFlexActionViewHelper> jVar5, tk0.j<OrionExperiencesNavOutputs> jVar6, tk0.j<com.disney.wdpro.analytics.o> jVar7, tk0.j<OrionFlexExperienceToBrcTitleMapper> jVar8, tk0.j<OrionFacilityConsumableDataSource> jVar9) {
        this.standbyTypeResolverProvider = jVar;
        this.standbyActionViewHelperProvider = jVar2;
        this.vqActionViewHelperProvider = jVar3;
        this.eaActionViewHelperProvider = jVar4;
        this.flexActionViewHelperProvider = jVar5;
        this.orionExperiencesNavOutputsProvider = jVar6;
        this.crashHelperProvider = jVar7;
        this.brcTitleMapperProvider = jVar8;
        this.facilityConsumableDataSourceProvider = jVar9;
    }

    public static OrionExperienceToComposeUiModelMapper_Factory create(tk0.j<OrionStandbyTypeResolver> jVar, tk0.j<OrionExperienceToComposeUIModelStandbyActionViewHelper> jVar2, tk0.j<OrionExperienceToComposeUIModelVQActionViewHelper> jVar3, tk0.j<OrionExperienceToComposeUIModelEAActionViewHelper> jVar4, tk0.j<OrionExperienceToComposeUIModelFlexActionViewHelper> jVar5, tk0.j<OrionExperiencesNavOutputs> jVar6, tk0.j<com.disney.wdpro.analytics.o> jVar7, tk0.j<OrionFlexExperienceToBrcTitleMapper> jVar8, tk0.j<OrionFacilityConsumableDataSource> jVar9) {
        return new OrionExperienceToComposeUiModelMapper_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7, jVar8, jVar9);
    }

    public static OrionExperienceToComposeUiModelMapper newInstance(OrionStandbyTypeResolver orionStandbyTypeResolver, OrionExperienceToComposeUIModelStandbyActionViewHelper orionExperienceToComposeUIModelStandbyActionViewHelper, OrionExperienceToComposeUIModelVQActionViewHelper orionExperienceToComposeUIModelVQActionViewHelper, OrionExperienceToComposeUIModelEAActionViewHelper orionExperienceToComposeUIModelEAActionViewHelper, OrionExperienceToComposeUIModelFlexActionViewHelper orionExperienceToComposeUIModelFlexActionViewHelper, OrionExperiencesNavOutputs orionExperiencesNavOutputs, com.disney.wdpro.analytics.o oVar, OrionFlexExperienceToBrcTitleMapper orionFlexExperienceToBrcTitleMapper, OrionFacilityConsumableDataSource orionFacilityConsumableDataSource) {
        return new OrionExperienceToComposeUiModelMapper(orionStandbyTypeResolver, orionExperienceToComposeUIModelStandbyActionViewHelper, orionExperienceToComposeUIModelVQActionViewHelper, orionExperienceToComposeUIModelEAActionViewHelper, orionExperienceToComposeUIModelFlexActionViewHelper, orionExperiencesNavOutputs, oVar, orionFlexExperienceToBrcTitleMapper, orionFacilityConsumableDataSource);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionExperienceToComposeUiModelMapper m225get() {
        return newInstance((OrionStandbyTypeResolver) this.standbyTypeResolverProvider.get(), (OrionExperienceToComposeUIModelStandbyActionViewHelper) this.standbyActionViewHelperProvider.get(), (OrionExperienceToComposeUIModelVQActionViewHelper) this.vqActionViewHelperProvider.get(), (OrionExperienceToComposeUIModelEAActionViewHelper) this.eaActionViewHelperProvider.get(), (OrionExperienceToComposeUIModelFlexActionViewHelper) this.flexActionViewHelperProvider.get(), (OrionExperiencesNavOutputs) this.orionExperiencesNavOutputsProvider.get(), (com.disney.wdpro.analytics.o) this.crashHelperProvider.get(), (OrionFlexExperienceToBrcTitleMapper) this.brcTitleMapperProvider.get(), (OrionFacilityConsumableDataSource) this.facilityConsumableDataSourceProvider.get());
    }
}
