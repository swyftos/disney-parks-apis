package com.disney.wdpro.support.acp;

import com.disney.wdpro.support.acp.model.DashboardPopularExperiences;
import com.disney.wdpro.support.acp.model.DashboardSpotlights;
import java.util.List;
import javax.inject.Inject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
public class DashboardRecommendationManagerImpl implements DashboardRecommendationManager {
    private final ACPUtils acpUtils;

    @Inject
    public DashboardRecommendationManagerImpl(ACPUtils aCPUtils) {
        this.acpUtils = aCPUtils;
    }

    @Override // com.disney.wdpro.support.acp.DashboardRecommendationManager
    public DashboardRecommendationManager.PopularExperienceListEvent fetchDashboardPopularExperienceList() {
        DashboardRecommendationManager.PopularExperienceListEvent popularExperienceListEvent = new DashboardRecommendationManager.PopularExperienceListEvent();
        List<DashboardPopularExperiences> experienceContents = this.acpUtils.getExperienceContents();
        if (experienceContents == null) {
            popularExperienceListEvent.setResult(false);
            return popularExperienceListEvent;
        }
        popularExperienceListEvent.setResult(experienceContents);
        return popularExperienceListEvent;
    }

    @Override // com.disney.wdpro.support.acp.DashboardRecommendationManager
    public void fetchDashboardRecommendationInfo() {
        fetchDashboardSpotlightList();
        fetchDashboardPopularExperienceList();
    }

    @Override // com.disney.wdpro.support.acp.DashboardRecommendationManager
    public DashboardRecommendationManager.SpotlightListEvent fetchDashboardSpotlightList() {
        DashboardRecommendationManager.SpotlightListEvent spotlightListEvent = new DashboardRecommendationManager.SpotlightListEvent();
        List<DashboardSpotlights> promotionContents = this.acpUtils.getPromotionContents();
        if (promotionContents == null) {
            spotlightListEvent.setResult(false);
            return spotlightListEvent;
        }
        spotlightListEvent.setResult(promotionContents);
        return spotlightListEvent;
    }
}
