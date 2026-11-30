package com.disney.wdpro.recommender.core.di.genie_day;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.ma.support.time.serialization.MALocalDateTypeAdapter;
import com.disney.wdpro.recommender.cms.configuration.GenieRecommenderConfiguration;
import com.disney.wdpro.recommender.cms.database.dto.model.RecommenderMaxRACardDisplayImpressionsConfig;
import com.disney.wdpro.recommender.core.di.coroutines.RecommenderIoCoroutineContext;
import com.disney.wdpro.recommender.core.di.coroutines.RecommenderMainCoroutineContext;
import com.disney.wdpro.recommender.core.di.genie_day.recommended_activities.RecommenderGsonInstance;
import com.disney.wdpro.recommender.core.themer.MerlinIntType;
import com.disney.wdpro.recommender.core.themer.RecommenderThemer;
import com.disney.wdpro.recommender.ui.itinerary.usecase.GetEnabledRecommendedActivityCardsUseCase;
import com.disney.wdpro.recommender.ui.itinerary.usecase.GetEnabledRecommendedActivityCardsUseCaseImpl;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;
import java.time.LocalDate;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.g1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\t\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\r\u001a\u00020\nH\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0019\u001a\u00020\u00162\u0006\u0010\u0005\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001d\u001a\u00020\u001aH\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001f\u001a\u00020\u001aH\u0001¢\u0006\u0004\b\u001e\u0010\u001c¨\u0006 "}, d2 = {"Lcom/disney/wdpro/recommender/core/di/genie_day/RecommenderGenieDayModule;", "", "<init>", "()V", "Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;", "recommenderThemer", "Lcom/disney/wdpro/recommender/cms/database/dto/model/RecommenderMaxRACardDisplayImpressionsConfig;", "provideMaxRACardDisplayImpressionsData$recommender_lib_release", "(Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;)Lcom/disney/wdpro/recommender/cms/database/dto/model/RecommenderMaxRACardDisplayImpressionsConfig;", "provideMaxRACardDisplayImpressionsData", "Lcom/google/gson/Gson;", "provideGson$recommender_lib_release", "()Lcom/google/gson/Gson;", "provideGson", "Lcom/disney/wdpro/recommender/cms/configuration/GenieRecommenderConfiguration;", "configuration", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "Lcom/disney/wdpro/recommender/ui/itinerary/usecase/GetEnabledRecommendedActivityCardsUseCase;", "provideEnabledRACardsUseCase$recommender_lib_release", "(Lcom/disney/wdpro/recommender/cms/configuration/GenieRecommenderConfiguration;Lcom/disney/wdpro/analytics/o;)Lcom/disney/wdpro/recommender/ui/itinerary/usecase/GetEnabledRecommendedActivityCardsUseCase;", "provideEnabledRACardsUseCase", "", "provideCacheTTLInSeconds$recommender_lib_release", "(Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;)I", "provideCacheTTLInSeconds", "Lkotlin/coroutines/CoroutineContext;", "provideIoCoroutineContext$recommender_lib_release", "()Lkotlin/coroutines/CoroutineContext;", "provideIoCoroutineContext", "provideMainCoroutineContext$recommender_lib_release", "provideMainCoroutineContext", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class RecommenderGenieDayModule {
    public static final int $stable = 0;

    @RecommenderItineraryCacheTTLInSeconds
    public final int provideCacheTTLInSeconds$recommender_lib_release(@NotNull RecommenderThemer recommenderThemer) {
        Intrinsics.checkNotNullParameter(recommenderThemer, "recommenderThemer");
        return recommenderThemer.getInt(MerlinIntType.ItineraryCacheTimeSeconds);
    }

    @NotNull
    public final GetEnabledRecommendedActivityCardsUseCase provideEnabledRACardsUseCase$recommender_lib_release(@NotNull GenieRecommenderConfiguration configuration, @NotNull o crashHelper) {
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        Intrinsics.checkNotNullParameter(crashHelper, "crashHelper");
        return new GetEnabledRecommendedActivityCardsUseCaseImpl(configuration, crashHelper);
    }

    @RecommenderGsonInstance
    @NotNull
    public final Gson provideGson$recommender_lib_release() {
        Gson gsonCreate = new GsonBuilder().registerTypeAdapter(new TypeToken<LocalDate>() { // from class: com.disney.wdpro.recommender.core.di.genie_day.RecommenderGenieDayModule$provideGson$localDateType$1
        }.getType(), new MALocalDateTypeAdapter()).create();
        Intrinsics.checkNotNullExpressionValue(gsonCreate, "create(...)");
        return gsonCreate;
    }

    @RecommenderIoCoroutineContext
    @NotNull
    public final CoroutineContext provideIoCoroutineContext$recommender_lib_release() {
        return g1.b();
    }

    @RecommenderMainCoroutineContext
    @NotNull
    public final CoroutineContext provideMainCoroutineContext$recommender_lib_release() {
        return g1.c();
    }

    @Nullable
    public final RecommenderMaxRACardDisplayImpressionsConfig provideMaxRACardDisplayImpressionsData$recommender_lib_release(@NotNull RecommenderThemer recommenderThemer) {
        Intrinsics.checkNotNullParameter(recommenderThemer, "recommenderThemer");
        recommenderThemer.refreshDocuments();
        return recommenderThemer.getMaxRACardDisplayImpressionsData();
    }
}
