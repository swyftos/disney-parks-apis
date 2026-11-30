package com.disney.wdpro.recommender.core.manager.use_cases;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.httpclient.f0;
import com.disney.wdpro.recommender.core.manager.event.BuildItineraryV3Event;
import com.disney.wdpro.recommender.core.manager.event.BuildItineraryV3EventNoOp;
import com.disney.wdpro.recommender.core.manager.event.GetPriorityExperiencesV3Event;
import com.disney.wdpro.recommender.core.manager.event.PriorityExperiencesSelectionV3Event;
import com.disney.wdpro.recommender.domain.location.RecommenderLocationRegionRepository;
import com.disney.wdpro.recommender.services.genie_vas.RecommenderGenieVASServiceApi;
import com.disney.wdpro.recommender.services.model.OnboardPartyRequest;
import com.disney.wdpro.recommender.services.model.SelectedInterestOption;
import com.disney.wdpro.recommender.services.model.SelectedPreferenceOption;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ]\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00102\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u00172\b\u0010\u0019\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ[\u0010%\u001a\u00020$2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u001d\u001a\u00020\n2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\n0\u00102\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\n0\u00102\u0006\u0010 \u001a\u00020\n2\u0006\u0010!\u001a\u00020\n2\u0006\u0010\"\u001a\u00020\u00142\u0006\u0010#\u001a\u00020\u0014H\u0016¢\u0006\u0004\b%\u0010&R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010'R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010(R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010)¨\u0006*"}, d2 = {"Lcom/disney/wdpro/recommender/core/manager/use_cases/WDWOnBoardingServiceCallUseCaseImpl;", "Lcom/disney/wdpro/recommender/core/manager/use_cases/OnBoardingServiceCallUseCase;", "Lcom/disney/wdpro/recommender/domain/location/RecommenderLocationRegionRepository;", "locationRegionRepository", "Lcom/disney/wdpro/recommender/services/genie_vas/RecommenderGenieVASServiceApi;", "genieVASApi", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "<init>", "(Lcom/disney/wdpro/recommender/domain/location/RecommenderLocationRegionRepository;Lcom/disney/wdpro/recommender/services/genie_vas/RecommenderGenieVASServiceApi;Lcom/disney/wdpro/analytics/o;)V", "", "parkId", "date", "Lcom/disney/wdpro/recommender/core/manager/event/GetPriorityExperiencesV3Event;", "priorityExperiences", "(Ljava/lang/String;Ljava/lang/String;)Lcom/disney/wdpro/recommender/core/manager/event/GetPriorityExperiencesV3Event;", "", "Lcom/disney/wdpro/recommender/services/model/SelectedPreferenceOption;", "Lcom/disney/wdpro/recommender/services/model/SelectedInterestOption;", "priorityInterests", "", "heightConsiderationsSelection", "showAccessibilitySelected", "Lcom/disney/wdpro/recommender/services/model/OnboardPartyRequest;", "onboardPartyRequest", "editingPreferences", "Lcom/disney/wdpro/recommender/core/manager/event/PriorityExperiencesSelectionV3Event;", "priorityExperiencesSelection", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;ZZLcom/disney/wdpro/recommender/services/model/OnboardPartyRequest;Ljava/lang/Boolean;)Lcom/disney/wdpro/recommender/core/manager/event/PriorityExperiencesSelectionV3Event;", "primaryGuestId", "guestAffiliations", "guestIds", "startTime", "endTime", "isParkOpen", "isParkClose", "Lcom/disney/wdpro/recommender/core/manager/event/BuildItineraryV3Event;", "buildItinerary", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;ZZ)Lcom/disney/wdpro/recommender/core/manager/event/BuildItineraryV3Event;", "Lcom/disney/wdpro/recommender/domain/location/RecommenderLocationRegionRepository;", "Lcom/disney/wdpro/recommender/services/genie_vas/RecommenderGenieVASServiceApi;", "Lcom/disney/wdpro/analytics/o;", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class WDWOnBoardingServiceCallUseCaseImpl implements OnBoardingServiceCallUseCase {
    public static final int $stable = 8;

    @NotNull
    private final o crashHelper;

    @NotNull
    private final RecommenderGenieVASServiceApi genieVASApi;

    @NotNull
    private final RecommenderLocationRegionRepository locationRegionRepository;

    @Inject
    public WDWOnBoardingServiceCallUseCaseImpl(@NotNull RecommenderLocationRegionRepository recommenderLocationRegionRepository, @NotNull RecommenderGenieVASServiceApi recommenderGenieVASServiceApi, @NotNull o oVar) {
        Intrinsics.checkNotNullParameter(recommenderLocationRegionRepository, "locationRegionRepository");
        Intrinsics.checkNotNullParameter(recommenderGenieVASServiceApi, "genieVASApi");
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        this.locationRegionRepository = recommenderLocationRegionRepository;
        this.genieVASApi = recommenderGenieVASServiceApi;
        this.crashHelper = oVar;
    }

    @Override // com.disney.wdpro.recommender.core.manager.use_cases.OnBoardingServiceCallUseCase
    @NotNull
    public BuildItineraryV3Event buildItinerary(@NotNull String parkId, @NotNull String primaryGuestId, @NotNull List<String> guestAffiliations, @NotNull List<String> guestIds, @NotNull String startTime, @NotNull String endTime, boolean isParkOpen, boolean isParkClose) {
        Intrinsics.checkNotNullParameter(parkId, "parkId");
        Intrinsics.checkNotNullParameter(primaryGuestId, "primaryGuestId");
        Intrinsics.checkNotNullParameter(guestAffiliations, "guestAffiliations");
        Intrinsics.checkNotNullParameter(guestIds, "guestIds");
        Intrinsics.checkNotNullParameter(startTime, "startTime");
        Intrinsics.checkNotNullParameter(endTime, "endTime");
        return new BuildItineraryV3EventNoOp();
    }

    @Override // com.disney.wdpro.recommender.core.manager.use_cases.OnBoardingServiceCallUseCase
    @NotNull
    public GetPriorityExperiencesV3Event priorityExperiences(@NotNull String parkId, @NotNull String date) {
        Intrinsics.checkNotNullParameter(parkId, "parkId");
        Intrinsics.checkNotNullParameter(date, "date");
        GetPriorityExperiencesV3Event getPriorityExperiencesV3Event = new GetPriorityExperiencesV3Event();
        try {
            f0 f0VarPriorityExperiences = this.genieVASApi.priorityExperiences(parkId, date);
            int iD = f0VarPriorityExperiences.d();
            if (iD == 200 || iD == 202 || iD == 204) {
                getPriorityExperiencesV3Event.setResult(f0VarPriorityExperiences.c());
                return getPriorityExperiencesV3Event;
            }
            getPriorityExperiencesV3Event.setResult(false);
            return getPriorityExperiencesV3Event;
        } catch (Throwable th) {
            this.crashHelper.recordHandledException(new Exception(th));
            getPriorityExperiencesV3Event.setResult(false);
            return getPriorityExperiencesV3Event;
        }
    }

    @Override // com.disney.wdpro.recommender.core.manager.use_cases.OnBoardingServiceCallUseCase
    @NotNull
    public PriorityExperiencesSelectionV3Event priorityExperiencesSelection(@NotNull String parkId, @NotNull String date, @NotNull List<SelectedPreferenceOption> priorityExperiences, @NotNull List<SelectedInterestOption> priorityInterests, boolean heightConsiderationsSelection, boolean showAccessibilitySelected, @NotNull OnboardPartyRequest onboardPartyRequest, @Nullable Boolean editingPreferences) {
        Intrinsics.checkNotNullParameter(parkId, "parkId");
        Intrinsics.checkNotNullParameter(date, "date");
        Intrinsics.checkNotNullParameter(priorityExperiences, "priorityExperiences");
        Intrinsics.checkNotNullParameter(priorityInterests, "priorityInterests");
        Intrinsics.checkNotNullParameter(onboardPartyRequest, "onboardPartyRequest");
        PriorityExperiencesSelectionV3Event priorityExperiencesSelectionV3Event = new PriorityExperiencesSelectionV3Event();
        try {
            f0 f0VarPriorityExperiencesSelection = this.genieVASApi.priorityExperiencesSelection(parkId, date, priorityExperiences, priorityInterests, heightConsiderationsSelection, showAccessibilitySelected, onboardPartyRequest, editingPreferences);
            int iD = f0VarPriorityExperiencesSelection.d();
            if (iD == 200 || iD == 202 || iD == 204) {
                priorityExperiencesSelectionV3Event.setResult(new Pair(priorityInterests, f0VarPriorityExperiencesSelection.c()));
                return priorityExperiencesSelectionV3Event;
            }
            priorityExperiencesSelectionV3Event.setResult(false);
            return priorityExperiencesSelectionV3Event;
        } catch (Throwable th) {
            this.crashHelper.recordHandledException(new Exception(th));
            priorityExperiencesSelectionV3Event.setResult(false);
            return priorityExperiencesSelectionV3Event;
        }
    }
}
