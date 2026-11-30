package com.disney.wdpro.ma.orion.ui.experiences.helper;

import com.disney.wdpro.ma.orion.ui.common.OrionFacilityConsumableDataSource;
import com.disney.wdpro.ma.orion.ui.experiences.OrionActionItemAccessibilityHelper;
import com.disney.wdpro.ma.orion.ui.experiences.OrionStandbyTypeResolver;
import com.disney.wdpro.ma.orion.ui.experiences.navigation.OrionExperiencesNavOutputs;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionExperienceToComposeUIModelStandbyActionViewHelper_Factory implements e<OrionExperienceToComposeUIModelStandbyActionViewHelper> {
    private final j<OrionActionItemAccessibilityHelper> actionItemAccessibilityHelperProvider;
    private final j<OrionFacilityConsumableDataSource> facilityConsumableDataSourceProvider;
    private final j<OrionExperiencesNavOutputs> orionExperiencesNavOutputsProvider;
    private final j<OrionStandbyTypeResolver> standbyTypeResolverProvider;

    private OrionExperienceToComposeUIModelStandbyActionViewHelper_Factory(j<OrionActionItemAccessibilityHelper> jVar, j<OrionStandbyTypeResolver> jVar2, j<OrionExperiencesNavOutputs> jVar3, j<OrionFacilityConsumableDataSource> jVar4) {
        this.actionItemAccessibilityHelperProvider = jVar;
        this.standbyTypeResolverProvider = jVar2;
        this.orionExperiencesNavOutputsProvider = jVar3;
        this.facilityConsumableDataSourceProvider = jVar4;
    }

    public static OrionExperienceToComposeUIModelStandbyActionViewHelper_Factory create(j<OrionActionItemAccessibilityHelper> jVar, j<OrionStandbyTypeResolver> jVar2, j<OrionExperiencesNavOutputs> jVar3, j<OrionFacilityConsumableDataSource> jVar4) {
        return new OrionExperienceToComposeUIModelStandbyActionViewHelper_Factory(jVar, jVar2, jVar3, jVar4);
    }

    public static OrionExperienceToComposeUIModelStandbyActionViewHelper newInstance(OrionActionItemAccessibilityHelper orionActionItemAccessibilityHelper, OrionStandbyTypeResolver orionStandbyTypeResolver, OrionExperiencesNavOutputs orionExperiencesNavOutputs, OrionFacilityConsumableDataSource orionFacilityConsumableDataSource) {
        return new OrionExperienceToComposeUIModelStandbyActionViewHelper(orionActionItemAccessibilityHelper, orionStandbyTypeResolver, orionExperiencesNavOutputs, orionFacilityConsumableDataSource);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionExperienceToComposeUIModelStandbyActionViewHelper m296get() {
        return newInstance((OrionActionItemAccessibilityHelper) this.actionItemAccessibilityHelperProvider.get(), (OrionStandbyTypeResolver) this.standbyTypeResolverProvider.get(), (OrionExperiencesNavOutputs) this.orionExperiencesNavOutputsProvider.get(), (OrionFacilityConsumableDataSource) this.facilityConsumableDataSourceProvider.get());
    }
}
