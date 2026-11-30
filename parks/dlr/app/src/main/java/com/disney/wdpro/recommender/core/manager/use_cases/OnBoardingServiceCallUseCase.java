package com.disney.wdpro.recommender.core.manager.use_cases;

import com.disney.wdpro.midichlorian.annotations.UIEvent;
import com.disney.wdpro.recommender.core.manager.event.BuildItineraryV3Event;
import com.disney.wdpro.recommender.core.manager.event.GetPriorityExperiencesV3Event;
import com.disney.wdpro.recommender.core.manager.event.PriorityExperiencesSelectionV3Event;
import com.disney.wdpro.recommender.services.model.OnboardPartyRequest;
import com.disney.wdpro.recommender.services.model.SelectedInterestOption;
import com.disney.wdpro.recommender.services.model.SelectedPreferenceOption;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H'J]\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\n0\t2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\t2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u00112\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u000eH'¢\u0006\u0002\u0010\u0013JT\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u00052\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00050\t2\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00050\t2\u0006\u0010\u0019\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020\u000e2\u0006\u0010\u001c\u001a\u00020\u000eH'¨\u0006\u001dÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/recommender/core/manager/use_cases/OnBoardingServiceCallUseCase;", "", "priorityExperiences", "Lcom/disney/wdpro/recommender/core/manager/event/GetPriorityExperiencesV3Event;", "parkId", "", "date", "priorityExperiencesSelection", "Lcom/disney/wdpro/recommender/core/manager/event/PriorityExperiencesSelectionV3Event;", "", "Lcom/disney/wdpro/recommender/services/model/SelectedPreferenceOption;", "priorityInterests", "Lcom/disney/wdpro/recommender/services/model/SelectedInterestOption;", "heightConsiderationsSelection", "", "showAccessibilitySelected", "onboardPartyRequest", "Lcom/disney/wdpro/recommender/services/model/OnboardPartyRequest;", "editingPreferences", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;ZZLcom/disney/wdpro/recommender/services/model/OnboardPartyRequest;Ljava/lang/Boolean;)Lcom/disney/wdpro/recommender/core/manager/event/PriorityExperiencesSelectionV3Event;", "buildItinerary", "Lcom/disney/wdpro/recommender/core/manager/event/BuildItineraryV3Event;", "primaryGuestId", "guestAffiliations", "guestIds", "startTime", "endTime", "isParkOpen", "isParkClose", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface OnBoardingServiceCallUseCase {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    static /* synthetic */ PriorityExperiencesSelectionV3Event priorityExperiencesSelection$default(OnBoardingServiceCallUseCase onBoardingServiceCallUseCase, String str, String str2, List list, List list2, boolean z, boolean z2, OnboardPartyRequest onboardPartyRequest, Boolean bool, int i, Object obj) {
        if (obj == null) {
            return onBoardingServiceCallUseCase.priorityExperiencesSelection(str, str2, list, list2, z, z2, onboardPartyRequest, (i & 128) != 0 ? null : bool);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: priorityExperiencesSelection");
    }

    @UIEvent
    @NotNull
    BuildItineraryV3Event buildItinerary(@NotNull String parkId, @NotNull String primaryGuestId, @NotNull List<String> guestAffiliations, @NotNull List<String> guestIds, @NotNull String startTime, @NotNull String endTime, boolean isParkOpen, boolean isParkClose);

    @UIEvent
    @NotNull
    GetPriorityExperiencesV3Event priorityExperiences(@NotNull String parkId, @NotNull String date);

    @UIEvent
    @NotNull
    PriorityExperiencesSelectionV3Event priorityExperiencesSelection(@NotNull String parkId, @NotNull String date, @NotNull List<SelectedPreferenceOption> priorityExperiences, @NotNull List<SelectedInterestOption> priorityInterests, boolean heightConsiderationsSelection, boolean showAccessibilitySelected, @NotNull OnboardPartyRequest onboardPartyRequest, @Nullable Boolean editingPreferences);
}
