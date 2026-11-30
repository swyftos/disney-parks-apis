package com.disney.wdpro.support.acp;

import com.disney.wdpro.commons.ResponseEvent;
import com.disney.wdpro.midichlorian.annotations.UIEvent;
import com.disney.wdpro.support.acp.model.DashboardPopularExperiences;
import com.disney.wdpro.support.acp.model.DashboardSpotlights;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001:\u0002\b\tJ\b\u0010\u0002\u001a\u00020\u0003H'J\b\u0010\u0004\u001a\u00020\u0005H'J\b\u0010\u0006\u001a\u00020\u0007H&¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/support/acp/DashboardRecommendationManager;", "", "fetchDashboardSpotlightList", "Lcom/disney/wdpro/support/acp/DashboardRecommendationManager$SpotlightListEvent;", "fetchDashboardPopularExperienceList", "Lcom/disney/wdpro/support/acp/DashboardRecommendationManager$PopularExperienceListEvent;", "fetchDashboardRecommendationInfo", "", "SpotlightListEvent", "PopularExperienceListEvent", "disney-support-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface DashboardRecommendationManager {

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/support/acp/DashboardRecommendationManager$PopularExperienceListEvent;", "Lcom/disney/wdpro/commons/ResponseEvent;", "", "Lcom/disney/wdpro/support/acp/model/DashboardPopularExperiences;", "<init>", "()V", "disney-support-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class PopularExperienceListEvent extends ResponseEvent<List<? extends DashboardPopularExperiences>> {
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/disney/wdpro/support/acp/DashboardRecommendationManager$SpotlightListEvent;", "Lcom/disney/wdpro/commons/ResponseEvent;", "", "Lcom/disney/wdpro/support/acp/model/DashboardSpotlights;", "<init>", "()V", "disney-support-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class SpotlightListEvent extends ResponseEvent<List<? extends DashboardSpotlights>> {
    }

    @UIEvent
    PopularExperienceListEvent fetchDashboardPopularExperienceList();

    void fetchDashboardRecommendationInfo();

    @UIEvent
    SpotlightListEvent fetchDashboardSpotlightList();
}
