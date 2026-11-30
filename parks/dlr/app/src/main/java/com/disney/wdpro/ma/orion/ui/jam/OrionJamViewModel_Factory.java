package com.disney.wdpro.ma.orion.ui.jam;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ma.orion.cms.dynamicdata.jam.OrionJamContent;
import com.disney.wdpro.ma.orion.domain.repositories.model.common.OrionProductType;
import com.disney.wdpro.ma.orion.ui.common.models.OrionGuestModel;
import com.disney.wdpro.ma.orion.ui.jam.analytics.OrionJamAnalyticsHelper;
import com.disney.wdpro.ma.orion.ui.jam.config.OrionJamScreenConfig;
import com.disney.wdpro.ma.orion.ui.jam.navigation.OrionJamNavOutputs;
import com.disney.wdpro.ma.support.couchbase.MAScreenContentSuspendRepository;
import com.disney.wdpro.ma.support.jam.MAJamSectionsManager;
import tk0.j;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public final class OrionJamViewModel_Factory implements tk0.e<OrionJamViewModel> {
    private final j<OrionJamAnalyticsHelper> analyticsHelperProvider;
    private final j<MAScreenContentSuspendRepository<OrionJamContent>> contentRepositoryProvider;
    private final j<o> crashHelperProvider;
    private final j<OrionJamNavOutputs> navOutputsProvider;
    private final j<MAJamSectionsManager.Factory<OrionGuestModel, OrionJamContent, OrionJamScreenConfig, OrionProductType>> sectionsManagerFactoryProvider;

    private OrionJamViewModel_Factory(j<MAJamSectionsManager.Factory<OrionGuestModel, OrionJamContent, OrionJamScreenConfig, OrionProductType>> jVar, j<MAScreenContentSuspendRepository<OrionJamContent>> jVar2, j<OrionJamAnalyticsHelper> jVar3, j<OrionJamNavOutputs> jVar4, j<o> jVar5) {
        this.sectionsManagerFactoryProvider = jVar;
        this.contentRepositoryProvider = jVar2;
        this.analyticsHelperProvider = jVar3;
        this.navOutputsProvider = jVar4;
        this.crashHelperProvider = jVar5;
    }

    public static OrionJamViewModel_Factory create(j<MAJamSectionsManager.Factory<OrionGuestModel, OrionJamContent, OrionJamScreenConfig, OrionProductType>> jVar, j<MAScreenContentSuspendRepository<OrionJamContent>> jVar2, j<OrionJamAnalyticsHelper> jVar3, j<OrionJamNavOutputs> jVar4, j<o> jVar5) {
        return new OrionJamViewModel_Factory(jVar, jVar2, jVar3, jVar4, jVar5);
    }

    public static OrionJamViewModel newInstance(MAJamSectionsManager.Factory<OrionGuestModel, OrionJamContent, OrionJamScreenConfig, OrionProductType> factory, MAScreenContentSuspendRepository<OrionJamContent> mAScreenContentSuspendRepository, OrionJamAnalyticsHelper orionJamAnalyticsHelper, OrionJamNavOutputs orionJamNavOutputs, o oVar) {
        return new OrionJamViewModel(factory, mAScreenContentSuspendRepository, orionJamAnalyticsHelper, orionJamNavOutputs, oVar);
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public OrionJamViewModel m450get() {
        return newInstance((MAJamSectionsManager.Factory) this.sectionsManagerFactoryProvider.get(), (MAScreenContentSuspendRepository) this.contentRepositoryProvider.get(), (OrionJamAnalyticsHelper) this.analyticsHelperProvider.get(), (OrionJamNavOutputs) this.navOutputsProvider.get(), (o) this.crashHelperProvider.get());
    }
}
