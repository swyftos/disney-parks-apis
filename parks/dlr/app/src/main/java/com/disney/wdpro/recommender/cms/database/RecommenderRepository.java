package com.disney.wdpro.recommender.cms.database;

import com.disney.wdpro.dash.g;
import com.disney.wdpro.recommender.cms.database.dto.VirtualQueueDocument;
import com.disney.wdpro.recommender.cms.database.dto.model.CreatePartyData;
import com.disney.wdpro.recommender.cms.database.dto.model.DashboardData;
import com.disney.wdpro.recommender.cms.database.dto.model.DateAndParkData;
import com.disney.wdpro.recommender.cms.database.dto.model.ExperiencesData;
import com.disney.wdpro.recommender.cms.database.dto.model.GeniePlusData;
import com.disney.wdpro.recommender.cms.database.dto.model.GetExpeditedAccessData;
import com.disney.wdpro.recommender.cms.database.dto.model.GetFlexExpeditedAccessData;
import com.disney.wdpro.recommender.cms.database.dto.model.GlobalsData;
import com.disney.wdpro.recommender.cms.database.dto.model.InterestsData;
import com.disney.wdpro.recommender.cms.database.dto.model.ItineraryData;
import com.disney.wdpro.recommender.cms.database.dto.model.JoinVirtualQueueData;
import com.disney.wdpro.recommender.cms.database.dto.model.JustAMomentData;
import com.disney.wdpro.recommender.cms.database.dto.model.NotSoFastData;
import com.disney.wdpro.recommender.cms.database.dto.model.ParkTimeData;
import com.disney.wdpro.recommender.cms.database.dto.model.PreferencesData;
import com.disney.wdpro.recommender.cms.database.dto.model.RemovePlanData;
import com.disney.wdpro.recommender.cms.database.dto.model.SwapExperienceData;
import com.disney.wdpro.recommender.cms.database.dto.model.WelcomeData;
import com.disney.wdpro.recommender.core.RecommenderConstants;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000®\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0017\u0010\u0018J\u0019\u0010\u001a\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u001a\u0010\u001bJ\u0019\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u001d\u0010\u001eJ\u0019\u0010 \u001a\u0004\u0018\u00010\u001f2\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b \u0010!J\u0019\u0010#\u001a\u0004\u0018\u00010\"2\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b#\u0010$J\u0019\u0010&\u001a\u0004\u0018\u00010%2\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b&\u0010'J\u0019\u0010)\u001a\u0004\u0018\u00010(2\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b)\u0010*J\u0019\u0010,\u001a\u0004\u0018\u00010+2\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b,\u0010-J\u0019\u0010/\u001a\u0004\u0018\u00010.2\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b/\u00100J\u0019\u00102\u001a\u0004\u0018\u0001012\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b2\u00103J\u0019\u00105\u001a\u0004\u0018\u0001042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b5\u00106J\u0019\u00108\u001a\u0004\u0018\u0001072\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b8\u00109J\u0019\u0010;\u001a\u0004\u0018\u00010:2\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b;\u0010<J\u001d\u0010>\u001a\b\u0012\u0004\u0012\u00020\u00070=2\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b>\u0010?J\u001d\u0010@\u001a\b\u0012\u0004\u0012\u00020\u001f0=2\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b@\u0010?¨\u0006AÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/recommender/cms/database/RecommenderRepository;", "", "", RecommenderConstants.ID, "Lcom/disney/wdpro/recommender/cms/database/dto/model/CreatePartyData;", "getCreatePartyData", "(Ljava/lang/String;)Lcom/disney/wdpro/recommender/cms/database/dto/model/CreatePartyData;", "Lcom/disney/wdpro/recommender/cms/database/dto/model/DashboardData;", "getDashboardData", "(Ljava/lang/String;)Lcom/disney/wdpro/recommender/cms/database/dto/model/DashboardData;", "Lcom/disney/wdpro/recommender/cms/database/dto/model/DateAndParkData;", "getDateAndParkData", "(Ljava/lang/String;)Lcom/disney/wdpro/recommender/cms/database/dto/model/DateAndParkData;", "Lcom/disney/wdpro/recommender/cms/database/dto/model/ExperiencesData;", "getExperiencesData", "(Ljava/lang/String;)Lcom/disney/wdpro/recommender/cms/database/dto/model/ExperiencesData;", "Lcom/disney/wdpro/recommender/cms/database/dto/model/GetExpeditedAccessData;", "getGetExpeditedAccessData", "(Ljava/lang/String;)Lcom/disney/wdpro/recommender/cms/database/dto/model/GetExpeditedAccessData;", "Lcom/disney/wdpro/recommender/cms/database/dto/model/GetFlexExpeditedAccessData;", "getGetFlexExpeditedAccessData", "(Ljava/lang/String;)Lcom/disney/wdpro/recommender/cms/database/dto/model/GetFlexExpeditedAccessData;", "Lcom/disney/wdpro/recommender/cms/database/dto/model/GeniePlusData;", "getGeniePlusData", "(Ljava/lang/String;)Lcom/disney/wdpro/recommender/cms/database/dto/model/GeniePlusData;", "Lcom/disney/wdpro/recommender/cms/database/dto/model/GlobalsData;", "getGlobalsData", "(Ljava/lang/String;)Lcom/disney/wdpro/recommender/cms/database/dto/model/GlobalsData;", "Lcom/disney/wdpro/recommender/cms/database/dto/model/InterestsData;", "getInterestsData", "(Ljava/lang/String;)Lcom/disney/wdpro/recommender/cms/database/dto/model/InterestsData;", "Lcom/disney/wdpro/recommender/cms/database/dto/model/ItineraryData;", "getItineraryData", "(Ljava/lang/String;)Lcom/disney/wdpro/recommender/cms/database/dto/model/ItineraryData;", "Lcom/disney/wdpro/recommender/cms/database/dto/model/JoinVirtualQueueData;", "getJoinVirtualQueueData", "(Ljava/lang/String;)Lcom/disney/wdpro/recommender/cms/database/dto/model/JoinVirtualQueueData;", "Lcom/disney/wdpro/recommender/cms/database/dto/model/JustAMomentData;", "getJustAMomentData", "(Ljava/lang/String;)Lcom/disney/wdpro/recommender/cms/database/dto/model/JustAMomentData;", "Lcom/disney/wdpro/recommender/cms/database/dto/model/NotSoFastData;", "getNotSoFastData", "(Ljava/lang/String;)Lcom/disney/wdpro/recommender/cms/database/dto/model/NotSoFastData;", "Lcom/disney/wdpro/recommender/cms/database/dto/model/ParkTimeData;", "getParkTimeData", "(Ljava/lang/String;)Lcom/disney/wdpro/recommender/cms/database/dto/model/ParkTimeData;", "Lcom/disney/wdpro/recommender/cms/database/dto/model/PreferencesData;", "getPreferencesData", "(Ljava/lang/String;)Lcom/disney/wdpro/recommender/cms/database/dto/model/PreferencesData;", "Lcom/disney/wdpro/recommender/cms/database/dto/model/RemovePlanData;", "getRemovePlanData", "(Ljava/lang/String;)Lcom/disney/wdpro/recommender/cms/database/dto/model/RemovePlanData;", "Lcom/disney/wdpro/recommender/cms/database/dto/model/SwapExperienceData;", "getSwapExperienceData", "(Ljava/lang/String;)Lcom/disney/wdpro/recommender/cms/database/dto/model/SwapExperienceData;", "Lcom/disney/wdpro/recommender/cms/database/dto/model/WelcomeData;", "getWelcomeData", "(Ljava/lang/String;)Lcom/disney/wdpro/recommender/cms/database/dto/model/WelcomeData;", "Lcom/disney/wdpro/recommender/cms/database/dto/VirtualQueueDocument;", "getVirtualQueueInfo", "(Ljava/lang/String;)Lcom/disney/wdpro/recommender/cms/database/dto/VirtualQueueDocument;", "Lcom/disney/wdpro/dash/g;", "getDashboardDocumentResult", "(Ljava/lang/String;)Lcom/disney/wdpro/dash/g;", "getItineraryDocumentResult", "recommender-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface RecommenderRepository {
    @Nullable
    CreatePartyData getCreatePartyData(@NotNull String id);

    @Nullable
    DashboardData getDashboardData(@NotNull String id);

    @NotNull
    g<DashboardData> getDashboardDocumentResult(@NotNull String id);

    @Nullable
    DateAndParkData getDateAndParkData(@NotNull String id);

    @Nullable
    ExperiencesData getExperiencesData(@NotNull String id);

    @Nullable
    GeniePlusData getGeniePlusData(@NotNull String id);

    @Nullable
    GetExpeditedAccessData getGetExpeditedAccessData(@NotNull String id);

    @Nullable
    GetFlexExpeditedAccessData getGetFlexExpeditedAccessData(@NotNull String id);

    @Nullable
    GlobalsData getGlobalsData(@NotNull String id);

    @Nullable
    InterestsData getInterestsData(@NotNull String id);

    @Nullable
    ItineraryData getItineraryData(@NotNull String id);

    @NotNull
    g<ItineraryData> getItineraryDocumentResult(@NotNull String id);

    @Nullable
    JoinVirtualQueueData getJoinVirtualQueueData(@NotNull String id);

    @Nullable
    JustAMomentData getJustAMomentData(@NotNull String id);

    @Nullable
    NotSoFastData getNotSoFastData(@NotNull String id);

    @Nullable
    ParkTimeData getParkTimeData(@NotNull String id);

    @Nullable
    PreferencesData getPreferencesData(@NotNull String id);

    @Nullable
    RemovePlanData getRemovePlanData(@NotNull String id);

    @Nullable
    SwapExperienceData getSwapExperienceData(@NotNull String id);

    @Nullable
    VirtualQueueDocument getVirtualQueueInfo(@NotNull String id);

    @Nullable
    WelcomeData getWelcomeData(@NotNull String id);
}
