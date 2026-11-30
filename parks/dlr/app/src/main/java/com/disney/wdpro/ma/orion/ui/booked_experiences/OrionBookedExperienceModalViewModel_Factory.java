package com.disney.wdpro.ma.orion.ui.booked_experiences;

import com.disney.wdpro.ma.orion.cms.dynamicdata.booked_experience.OrionBookedExperienceModalScreenContent;
import com.disney.wdpro.ma.orion.ui.booked_experiences.analytics.OrionBookedExperienceAnalyticsHelper;
import com.disney.wdpro.ma.orion.ui.booked_experiences.view_factory.OrionBookedExperiencesModalViewItemsFactory;
import com.disney.wdpro.ma.support.core.configuration.MAParkAppConfiguration;
import com.disney.wdpro.ma.support.couchbase.MAScreenContentSuspendRepository;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionBookedExperienceModalViewModel_Factory implements tk0.e<OrionBookedExperienceModalViewModel> {
    private final tk0.j<OrionBookedExperienceAnalyticsHelper> analyticsHelperProvider;
    private final tk0.j<MAScreenContentSuspendRepository<OrionBookedExperienceModalScreenContent>> contentRepositoryProvider;
    private final tk0.j<MAParkAppConfiguration> parkAppConfigurationProvider;
    private final tk0.j<OrionBookedExperiencesModalViewItemsFactory> viewItemsFactoryProvider;

    private OrionBookedExperienceModalViewModel_Factory(tk0.j<MAScreenContentSuspendRepository<OrionBookedExperienceModalScreenContent>> jVar, tk0.j<OrionBookedExperiencesModalViewItemsFactory> jVar2, tk0.j<OrionBookedExperienceAnalyticsHelper> jVar3, tk0.j<MAParkAppConfiguration> jVar4) {
        this.contentRepositoryProvider = jVar;
        this.viewItemsFactoryProvider = jVar2;
        this.analyticsHelperProvider = jVar3;
        this.parkAppConfigurationProvider = jVar4;
    }

    public static OrionBookedExperienceModalViewModel_Factory create(tk0.j<MAScreenContentSuspendRepository<OrionBookedExperienceModalScreenContent>> jVar, tk0.j<OrionBookedExperiencesModalViewItemsFactory> jVar2, tk0.j<OrionBookedExperienceAnalyticsHelper> jVar3, tk0.j<MAParkAppConfiguration> jVar4) {
        return new OrionBookedExperienceModalViewModel_Factory(jVar, jVar2, jVar3, jVar4);
    }

    public static OrionBookedExperienceModalViewModel newInstance(MAScreenContentSuspendRepository<OrionBookedExperienceModalScreenContent> mAScreenContentSuspendRepository, OrionBookedExperiencesModalViewItemsFactory orionBookedExperiencesModalViewItemsFactory, OrionBookedExperienceAnalyticsHelper orionBookedExperienceAnalyticsHelper, MAParkAppConfiguration mAParkAppConfiguration) {
        return new OrionBookedExperienceModalViewModel(mAScreenContentSuspendRepository, orionBookedExperiencesModalViewItemsFactory, orionBookedExperienceAnalyticsHelper, mAParkAppConfiguration);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionBookedExperienceModalViewModel m13get() {
        return newInstance((MAScreenContentSuspendRepository) this.contentRepositoryProvider.get(), (OrionBookedExperiencesModalViewItemsFactory) this.viewItemsFactoryProvider.get(), (OrionBookedExperienceAnalyticsHelper) this.analyticsHelperProvider.get(), (MAParkAppConfiguration) this.parkAppConfigurationProvider.get());
    }
}
