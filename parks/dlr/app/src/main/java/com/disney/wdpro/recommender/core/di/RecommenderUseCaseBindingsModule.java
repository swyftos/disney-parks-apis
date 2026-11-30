package com.disney.wdpro.recommender.core.di;

import com.disney.wdpro.recommender.domain.genie_day.usecase.RecommenderGetGenieDayDataUseCase;
import com.disney.wdpro.recommender.domain.genie_day.usecase.RecommenderGetGenieDayDataUseCaseImpl;
import com.disney.wdpro.recommender.domain.lightning_lane_banners.RecommenderIsLLBundleBannerVisibleUseCase;
import com.disney.wdpro.recommender.domain.lightning_lane_banners.RecommenderIsLLBundleBannerVisibleUseCaseImpl;
import com.disney.wdpro.recommender.domain.park_hopping_hours.usecase.RecommenderParkHoppingHoursDataUseCase;
import com.disney.wdpro.recommender.domain.park_hopping_hours.usecase.RecommenderParkHoppingHoursDataUseCaseImpl;
import com.disney.wdpro.recommender.domain.recommended_activities.RecommenderIsRAVisibleUseCase;
import com.disney.wdpro.recommender.domain.recommended_activities.RecommenderIsRAVisibleUseCaseImpl;
import com.disney.wdpro.recommender.ui.itinerary.usecase.RecommenderGuestIdToJamModifiableGuestsUseCase;
import com.disney.wdpro.recommender.ui.itinerary.usecase.RecommenderGuestIdToJamModifiableGuestsUseCaseImpl;
import com.disney.wdpro.recommender.ui.itinerary.usecase.RecommenderItineraryAppliesForHeaderUseCase;
import com.disney.wdpro.recommender.ui.itinerary.usecase.RecommenderItineraryAppliesForHeaderUseCaseImpl;
import com.disney.wdpro.recommender.ui.itinerary.usecase.RecommenderReplaceTemplateInTextWithAccessibilityUseCase;
import com.disney.wdpro.recommender.ui.itinerary.usecase.RecommenderReplaceTemplateInTextWithAccessibilityUseCaseImpl;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H!¢\u0006\u0002\b\bJ\u0015\u0010\t\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\u000bH!¢\u0006\u0002\b\fJ\u0015\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u000fH!¢\u0006\u0002\b\u0010J\u0015\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0006\u001a\u00020\u0013H!¢\u0006\u0002\b\u0014J\u0015\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0006\u001a\u00020\u0017H!¢\u0006\u0002\b\u0018J\u0015\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u0006\u001a\u00020\u001bH!¢\u0006\u0002\b\u001cJ\u0015\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u0006\u001a\u00020\u001fH!¢\u0006\u0002\b ¨\u0006!"}, d2 = {"Lcom/disney/wdpro/recommender/core/di/RecommenderUseCaseBindingsModule;", "", "<init>", "()V", "provideIsRaVisibleUseCaseBinding", "Lcom/disney/wdpro/recommender/domain/recommended_activities/RecommenderIsRAVisibleUseCase;", "impl", "Lcom/disney/wdpro/recommender/domain/recommended_activities/RecommenderIsRAVisibleUseCaseImpl;", "provideIsRaVisibleUseCaseBinding$recommender_lib_release", "provideGetGenieDayDataUseCase", "Lcom/disney/wdpro/recommender/domain/genie_day/usecase/RecommenderGetGenieDayDataUseCase;", "Lcom/disney/wdpro/recommender/domain/genie_day/usecase/RecommenderGetGenieDayDataUseCaseImpl;", "provideGetGenieDayDataUseCase$recommender_lib_release", "provideRecommenderItineraryApplysForHeaderUseCase", "Lcom/disney/wdpro/recommender/ui/itinerary/usecase/RecommenderItineraryAppliesForHeaderUseCase;", "Lcom/disney/wdpro/recommender/ui/itinerary/usecase/RecommenderItineraryAppliesForHeaderUseCaseImpl;", "provideRecommenderItineraryApplysForHeaderUseCase$recommender_lib_release", "provideParkHoppingHoursDataUseCase", "Lcom/disney/wdpro/recommender/domain/park_hopping_hours/usecase/RecommenderParkHoppingHoursDataUseCase;", "Lcom/disney/wdpro/recommender/domain/park_hopping_hours/usecase/RecommenderParkHoppingHoursDataUseCaseImpl;", "provideParkHoppingHoursDataUseCase$recommender_lib_release", "provideIsLLBundleBannerVisibleUseCaseBinding", "Lcom/disney/wdpro/recommender/domain/lightning_lane_banners/RecommenderIsLLBundleBannerVisibleUseCase;", "Lcom/disney/wdpro/recommender/domain/lightning_lane_banners/RecommenderIsLLBundleBannerVisibleUseCaseImpl;", "provideIsLLBundleBannerVisibleUseCaseBinding$recommender_lib_release", "provideRecommenderReplaceParkTemplateTextWithAccessibilityUseCase", "Lcom/disney/wdpro/recommender/ui/itinerary/usecase/RecommenderReplaceTemplateInTextWithAccessibilityUseCase;", "Lcom/disney/wdpro/recommender/ui/itinerary/usecase/RecommenderReplaceTemplateInTextWithAccessibilityUseCaseImpl;", "provideRecommenderReplaceParkTemplateTextWithAccessibilityUseCase$recommender_lib_release", "provideRecommenderGuestIdToJamModifiableGuestsUseCase", "Lcom/disney/wdpro/recommender/ui/itinerary/usecase/RecommenderGuestIdToJamModifiableGuestsUseCase;", "Lcom/disney/wdpro/recommender/ui/itinerary/usecase/RecommenderGuestIdToJamModifiableGuestsUseCaseImpl;", "provideRecommenderGuestIdToJamModifiableGuestsUseCase$recommender_lib_release", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class RecommenderUseCaseBindingsModule {
    public static final int $stable = 0;

    @NotNull
    public abstract RecommenderGetGenieDayDataUseCase provideGetGenieDayDataUseCase$recommender_lib_release(@NotNull RecommenderGetGenieDayDataUseCaseImpl impl);

    @NotNull
    public abstract RecommenderIsLLBundleBannerVisibleUseCase provideIsLLBundleBannerVisibleUseCaseBinding$recommender_lib_release(@NotNull RecommenderIsLLBundleBannerVisibleUseCaseImpl impl);

    @NotNull
    public abstract RecommenderIsRAVisibleUseCase provideIsRaVisibleUseCaseBinding$recommender_lib_release(@NotNull RecommenderIsRAVisibleUseCaseImpl impl);

    @NotNull
    public abstract RecommenderParkHoppingHoursDataUseCase provideParkHoppingHoursDataUseCase$recommender_lib_release(@NotNull RecommenderParkHoppingHoursDataUseCaseImpl impl);

    @NotNull
    public abstract RecommenderGuestIdToJamModifiableGuestsUseCase provideRecommenderGuestIdToJamModifiableGuestsUseCase$recommender_lib_release(@NotNull RecommenderGuestIdToJamModifiableGuestsUseCaseImpl impl);

    @NotNull
    public abstract RecommenderItineraryAppliesForHeaderUseCase provideRecommenderItineraryApplysForHeaderUseCase$recommender_lib_release(@NotNull RecommenderItineraryAppliesForHeaderUseCaseImpl impl);

    @NotNull
    public abstract RecommenderReplaceTemplateInTextWithAccessibilityUseCase provideRecommenderReplaceParkTemplateTextWithAccessibilityUseCase$recommender_lib_release(@NotNull RecommenderReplaceTemplateInTextWithAccessibilityUseCaseImpl impl);
}
