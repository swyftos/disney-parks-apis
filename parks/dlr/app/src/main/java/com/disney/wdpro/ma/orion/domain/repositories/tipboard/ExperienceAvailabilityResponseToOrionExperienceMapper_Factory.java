package com.disney.wdpro.ma.orion.domain.repositories.tipboard;

import android.content.Context;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.mapper.OrionGeniePlusEligibilityMapperHelper;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.wait_time.OrionWaitTimeProvider;
import com.disney.wdpro.ma.orion.domain.repositories.virtual_queue.OrionVQCustomContentProvider;
import com.disney.wdpro.ma.orion.domain.repositories.virtual_queue.OrionVQRepository;
import com.disney.wdpro.ma.support.facility.MAFacilityRepository;
import tk0.e;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
public final class ExperienceAvailabilityResponseToOrionExperienceMapper_Factory implements e<ExperienceAvailabilityResponseToOrionExperienceMapper> {
    private final j<Context> contextProvider;
    private final j<o> crashHelperProvider;
    private final j<MAFacilityRepository> facilityRepositoryProvider;
    private final j<OrionGeniePlusEligibilityMapperHelper> orionGeniePlusEligibilityMapperHelperProvider;
    private final j<OrionVQCustomContentProvider> orionVQCustomContentProvider;
    private final j<OrionWaitTimeProvider> orionWaitTimeProvider;
    private final j<OrionVQRepository> virtualQueueRepositoryProvider;

    private ExperienceAvailabilityResponseToOrionExperienceMapper_Factory(j<MAFacilityRepository> jVar, j<OrionWaitTimeProvider> jVar2, j<OrionGeniePlusEligibilityMapperHelper> jVar3, j<OrionVQRepository> jVar4, j<OrionVQCustomContentProvider> jVar5, j<Context> jVar6, j<o> jVar7) {
        this.facilityRepositoryProvider = jVar;
        this.orionWaitTimeProvider = jVar2;
        this.orionGeniePlusEligibilityMapperHelperProvider = jVar3;
        this.virtualQueueRepositoryProvider = jVar4;
        this.orionVQCustomContentProvider = jVar5;
        this.contextProvider = jVar6;
        this.crashHelperProvider = jVar7;
    }

    public static ExperienceAvailabilityResponseToOrionExperienceMapper_Factory create(j<MAFacilityRepository> jVar, j<OrionWaitTimeProvider> jVar2, j<OrionGeniePlusEligibilityMapperHelper> jVar3, j<OrionVQRepository> jVar4, j<OrionVQCustomContentProvider> jVar5, j<Context> jVar6, j<o> jVar7) {
        return new ExperienceAvailabilityResponseToOrionExperienceMapper_Factory(jVar, jVar2, jVar3, jVar4, jVar5, jVar6, jVar7);
    }

    public static ExperienceAvailabilityResponseToOrionExperienceMapper newInstance(MAFacilityRepository mAFacilityRepository, OrionWaitTimeProvider orionWaitTimeProvider, OrionGeniePlusEligibilityMapperHelper orionGeniePlusEligibilityMapperHelper, OrionVQRepository orionVQRepository, OrionVQCustomContentProvider orionVQCustomContentProvider, Context context, o oVar) {
        return new ExperienceAvailabilityResponseToOrionExperienceMapper(mAFacilityRepository, orionWaitTimeProvider, orionGeniePlusEligibilityMapperHelper, orionVQRepository, orionVQCustomContentProvider, context, oVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public ExperienceAvailabilityResponseToOrionExperienceMapper m94get() {
        return newInstance((MAFacilityRepository) this.facilityRepositoryProvider.get(), (OrionWaitTimeProvider) this.orionWaitTimeProvider.get(), (OrionGeniePlusEligibilityMapperHelper) this.orionGeniePlusEligibilityMapperHelperProvider.get(), (OrionVQRepository) this.virtualQueueRepositoryProvider.get(), (OrionVQCustomContentProvider) this.orionVQCustomContentProvider.get(), (Context) this.contextProvider.get(), (o) this.crashHelperProvider.get());
    }
}
