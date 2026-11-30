package com.disney.wdpro.recommender.domain.genie_day.mapper;

import com.disney.wdpro.ma.support.core.mappers.ModelMapper;
import com.disney.wdpro.recommender.cms.database.dto.model.RecommenderGeniePlusPurchaseReminderSection;
import com.disney.wdpro.recommender.domain.genie_day.RecommenderGenieDay;
import com.disney.wdpro.recommender.domain.genie_day.RecommenderItinerary;
import com.disney.wdpro.recommender.domain.genie_day.RecommenderMinimumGuest;
import com.disney.wdpro.recommender.domain.genie_day.RecommenderMultivariateData;
import com.disney.wdpro.recommender.domain.genie_day.model.RecommenderItineraryAlertIndicator;
import com.disney.wdpro.recommender.domain.lightning_lane_banners.RecommenderLLBannerDisplayData;
import com.disney.wdpro.recommender.domain.premier_pass_banner.RecommenderPremierPassBannerDisplayData;
import com.disney.wdpro.recommender.domain.premier_pass_banner.mapper.RecommenderServiceToDomainLLPremierPassBannerMapper;
import com.disney.wdpro.recommender.domain.recommended_activities.RecommenderRecommendedActivities;
import com.disney.wdpro.recommender.domain.recommended_activities.mapper.RecommenderServiceToDomainRecommendedActivitiesMapper;
import com.disney.wdpro.recommender.services.model.Guest;
import com.disney.wdpro.recommender.services.model.ItineraryAlertIndicator;
import com.disney.wdpro.recommender.services.model.ItineraryLightningLaneBannerDisplayResponse;
import com.disney.wdpro.recommender.services.model.ItineraryRecommendedActivityResponse;
import com.disney.wdpro.recommender.services.model.MultivariateResponse;
import com.disney.wdpro.recommender.services.model.OnboardedParty;
import com.disney.wdpro.recommender.services.model.PremierPassBannerResponse;
import com.disney.wdpro.recommender.services.model.V1ItineraryResponse;
import com.disney.wdpro.recommender.services.model.V3Itinerary;
import com.disney.wdpro.recommender.services.model.reminder.RecommenderGeniePlusPurchaseReminderSectionResponse;
import com.disney.wdpro.service.model.itinerary.ItineraryItem;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0002%&Bk\b\u0007\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0001\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0001\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0018\u0010\u0010\u001a\u0014\u0012\u0004\u0012\u00020\u0011\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u00120\u0001\u0012\u0006\u0010\u0014\u001a\u00020\u0015¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u00032\u0006\u0010\u0019\u001a\u00020\u0002H\u0016J\u0014\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\b\u0010\u0019\u001a\u0004\u0018\u00010\u001cH\u0002J\u0010\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 H\u0002J\u0010\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020$H\u0002R\u001a\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\u0010\u001a\u0014\u0012\u0004\u0012\u00020\u0011\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u00120\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006'"}, d2 = {"Lcom/disney/wdpro/recommender/domain/genie_day/mapper/RecommenderItineraryResponseToRecommenderGenieDayMapper;", "Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;", "Lcom/disney/wdpro/recommender/domain/genie_day/mapper/RecommenderItineraryResponseToRecommenderGenieDayMapper$GenieDayInput;", "Lcom/disney/wdpro/recommender/domain/genie_day/RecommenderGenieDay;", "v3ItineraryToRecommenderItineraryMapper", "Lcom/disney/wdpro/recommender/services/model/V3Itinerary;", "Lcom/disney/wdpro/recommender/domain/genie_day/RecommenderItinerary;", "serviceToDomainGpPurchaseReminderSectionMapper", "Lcom/disney/wdpro/recommender/services/model/reminder/RecommenderGeniePlusPurchaseReminderSectionResponse;", "Lcom/disney/wdpro/recommender/cms/database/dto/model/RecommenderGeniePlusPurchaseReminderSection;", "recommenderServiceToDomainDynamicDataMapper", "Lcom/disney/wdpro/recommender/domain/genie_day/mapper/RecommenderServerToDomainDynamicDataMapper;", "recommenderServiceToDomainRecommendedActivitiesMapper", "Lcom/disney/wdpro/recommender/domain/recommended_activities/mapper/RecommenderServiceToDomainRecommendedActivitiesMapper;", "recommenderServiceToDomainItineraryAlertsMapper", "Lcom/disney/wdpro/recommender/domain/genie_day/mapper/RecommenderServiceToDomainItineraryAlertsMapper;", "recommenderServiceToDomainBundleBannerDisplay", "Lcom/disney/wdpro/recommender/services/model/ItineraryLightningLaneBannerDisplayResponse;", "", "Lcom/disney/wdpro/recommender/domain/lightning_lane_banners/RecommenderLLBannerDisplayData;", "recommenderServiceToDomainLLPremierPassBannerMapper", "Lcom/disney/wdpro/recommender/domain/premier_pass_banner/mapper/RecommenderServiceToDomainLLPremierPassBannerMapper;", "<init>", "(Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;Lcom/disney/wdpro/recommender/domain/genie_day/mapper/RecommenderServerToDomainDynamicDataMapper;Lcom/disney/wdpro/recommender/domain/recommended_activities/mapper/RecommenderServiceToDomainRecommendedActivitiesMapper;Lcom/disney/wdpro/recommender/domain/genie_day/mapper/RecommenderServiceToDomainItineraryAlertsMapper;Lcom/disney/wdpro/ma/support/core/mappers/ModelMapper;Lcom/disney/wdpro/recommender/domain/premier_pass_banner/mapper/RecommenderServiceToDomainLLPremierPassBannerMapper;)V", "map", "input", "mapGeniePlusData", "Lcom/disney/wdpro/recommender/domain/genie_day/RecommenderGenieDay$GeniePlusData;", "Lcom/disney/wdpro/recommender/services/model/V1ItineraryResponse;", "mapOnboardedParty", "Lcom/disney/wdpro/recommender/domain/genie_day/RecommenderGenieDay$OnboardedParty;", "onboardedParty", "Lcom/disney/wdpro/recommender/services/model/OnboardedParty;", "mapMultivariateData", "Lcom/disney/wdpro/recommender/domain/genie_day/RecommenderMultivariateData;", "multivariateResponse", "Lcom/disney/wdpro/recommender/services/model/MultivariateResponse;", "GenieDayInput", "RecommenderItineraryResponseFailureException", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRecommenderItineraryResponseToRecommenderGenieDayMapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RecommenderItineraryResponseToRecommenderGenieDayMapper.kt\ncom/disney/wdpro/recommender/domain/genie_day/mapper/RecommenderItineraryResponseToRecommenderGenieDayMapper\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 EnumUtil.kt\ncom/disney/wdpro/support/util/EnumUtilKt\n+ 4 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,103:1\n1#2:104\n1#2:120\n4#3:105\n5#3:107\n6#3:109\n1400#4:106\n1401#4:108\n11879#4,9:110\n13805#4:119\n13806#4:121\n11888#4:122\n*S KotlinDebug\n*F\n+ 1 RecommenderItineraryResponseToRecommenderGenieDayMapper.kt\ncom/disney/wdpro/recommender/domain/genie_day/mapper/RecommenderItineraryResponseToRecommenderGenieDayMapper\n*L\n80#1:120\n63#1:105\n63#1:107\n63#1:109\n63#1:106\n63#1:108\n80#1:110,9\n80#1:119\n80#1:121\n80#1:122\n*E\n"})
public final class RecommenderItineraryResponseToRecommenderGenieDayMapper implements ModelMapper<GenieDayInput, RecommenderGenieDay> {
    public static final int $stable = 8;

    @NotNull
    private final ModelMapper<ItineraryLightningLaneBannerDisplayResponse, List<RecommenderLLBannerDisplayData>> recommenderServiceToDomainBundleBannerDisplay;

    @NotNull
    private final RecommenderServerToDomainDynamicDataMapper recommenderServiceToDomainDynamicDataMapper;

    @NotNull
    private final RecommenderServiceToDomainItineraryAlertsMapper recommenderServiceToDomainItineraryAlertsMapper;

    @NotNull
    private final RecommenderServiceToDomainLLPremierPassBannerMapper recommenderServiceToDomainLLPremierPassBannerMapper;

    @NotNull
    private final RecommenderServiceToDomainRecommendedActivitiesMapper recommenderServiceToDomainRecommendedActivitiesMapper;

    @NotNull
    private final ModelMapper<RecommenderGeniePlusPurchaseReminderSectionResponse, RecommenderGeniePlusPurchaseReminderSection> serviceToDomainGpPurchaseReminderSectionMapper;

    @NotNull
    private final ModelMapper<V3Itinerary, RecommenderItinerary> v3ItineraryToRecommenderItineraryMapper;

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J%\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/recommender/domain/genie_day/mapper/RecommenderItineraryResponseToRecommenderGenieDayMapper$GenieDayInput;", "", "itineraryResponse", "Lcom/disney/wdpro/recommender/services/model/V1ItineraryResponse;", "existingItineraryItems", "", "Lcom/disney/wdpro/service/model/itinerary/ItineraryItem;", "<init>", "(Lcom/disney/wdpro/recommender/services/model/V1ItineraryResponse;Ljava/util/List;)V", "getItineraryResponse", "()Lcom/disney/wdpro/recommender/services/model/V1ItineraryResponse;", "getExistingItineraryItems", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class GenieDayInput {
        public static final int $stable = 8;

        @NotNull
        private final List<ItineraryItem> existingItineraryItems;

        @Nullable
        private final V1ItineraryResponse itineraryResponse;

        public GenieDayInput(@Nullable V1ItineraryResponse v1ItineraryResponse, @NotNull List<? extends ItineraryItem> list) {
            Intrinsics.checkNotNullParameter(list, "existingItineraryItems");
            this.itineraryResponse = v1ItineraryResponse;
            this.existingItineraryItems = list;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ GenieDayInput copy$default(GenieDayInput genieDayInput, V1ItineraryResponse v1ItineraryResponse, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                v1ItineraryResponse = genieDayInput.itineraryResponse;
            }
            if ((i & 2) != 0) {
                list = genieDayInput.existingItineraryItems;
            }
            return genieDayInput.copy(v1ItineraryResponse, list);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final V1ItineraryResponse getItineraryResponse() {
            return this.itineraryResponse;
        }

        @NotNull
        public final List<ItineraryItem> component2() {
            return this.existingItineraryItems;
        }

        @NotNull
        public final GenieDayInput copy(@Nullable V1ItineraryResponse itineraryResponse, @NotNull List<? extends ItineraryItem> existingItineraryItems) {
            Intrinsics.checkNotNullParameter(existingItineraryItems, "existingItineraryItems");
            return new GenieDayInput(itineraryResponse, existingItineraryItems);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof GenieDayInput)) {
                return false;
            }
            GenieDayInput genieDayInput = (GenieDayInput) other;
            return Intrinsics.areEqual(this.itineraryResponse, genieDayInput.itineraryResponse) && Intrinsics.areEqual(this.existingItineraryItems, genieDayInput.existingItineraryItems);
        }

        @NotNull
        public final List<ItineraryItem> getExistingItineraryItems() {
            return this.existingItineraryItems;
        }

        @Nullable
        public final V1ItineraryResponse getItineraryResponse() {
            return this.itineraryResponse;
        }

        public int hashCode() {
            V1ItineraryResponse v1ItineraryResponse = this.itineraryResponse;
            return ((v1ItineraryResponse == null ? 0 : v1ItineraryResponse.hashCode()) * 31) + this.existingItineraryItems.hashCode();
        }

        @NotNull
        public String toString() {
            return "GenieDayInput(itineraryResponse=" + this.itineraryResponse + ", existingItineraryItems=" + this.existingItineraryItems + ")";
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u00002\u00060\u0001j\u0002`\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/recommender/domain/genie_day/mapper/RecommenderItineraryResponseToRecommenderGenieDayMapper$RecommenderItineraryResponseFailureException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "field", "", "<init>", "(Ljava/lang/String;)V", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class RecommenderItineraryResponseFailureException extends Exception {
        public static final int $stable = 8;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RecommenderItineraryResponseFailureException(@NotNull String str) {
            super(str + " was null in itinerary response");
            Intrinsics.checkNotNullParameter(str, "field");
        }
    }

    @Inject
    public RecommenderItineraryResponseToRecommenderGenieDayMapper(@NotNull ModelMapper<V3Itinerary, RecommenderItinerary> modelMapper, @NotNull ModelMapper<RecommenderGeniePlusPurchaseReminderSectionResponse, RecommenderGeniePlusPurchaseReminderSection> modelMapper2, @NotNull RecommenderServerToDomainDynamicDataMapper recommenderServerToDomainDynamicDataMapper, @NotNull RecommenderServiceToDomainRecommendedActivitiesMapper recommenderServiceToDomainRecommendedActivitiesMapper, @NotNull RecommenderServiceToDomainItineraryAlertsMapper recommenderServiceToDomainItineraryAlertsMapper, @NotNull ModelMapper<ItineraryLightningLaneBannerDisplayResponse, List<RecommenderLLBannerDisplayData>> modelMapper3, @NotNull RecommenderServiceToDomainLLPremierPassBannerMapper recommenderServiceToDomainLLPremierPassBannerMapper) {
        Intrinsics.checkNotNullParameter(modelMapper, "v3ItineraryToRecommenderItineraryMapper");
        Intrinsics.checkNotNullParameter(modelMapper2, "serviceToDomainGpPurchaseReminderSectionMapper");
        Intrinsics.checkNotNullParameter(recommenderServerToDomainDynamicDataMapper, "recommenderServiceToDomainDynamicDataMapper");
        Intrinsics.checkNotNullParameter(recommenderServiceToDomainRecommendedActivitiesMapper, "recommenderServiceToDomainRecommendedActivitiesMapper");
        Intrinsics.checkNotNullParameter(recommenderServiceToDomainItineraryAlertsMapper, "recommenderServiceToDomainItineraryAlertsMapper");
        Intrinsics.checkNotNullParameter(modelMapper3, "recommenderServiceToDomainBundleBannerDisplay");
        Intrinsics.checkNotNullParameter(recommenderServiceToDomainLLPremierPassBannerMapper, "recommenderServiceToDomainLLPremierPassBannerMapper");
        this.v3ItineraryToRecommenderItineraryMapper = modelMapper;
        this.serviceToDomainGpPurchaseReminderSectionMapper = modelMapper2;
        this.recommenderServiceToDomainDynamicDataMapper = recommenderServerToDomainDynamicDataMapper;
        this.recommenderServiceToDomainRecommendedActivitiesMapper = recommenderServiceToDomainRecommendedActivitiesMapper;
        this.recommenderServiceToDomainItineraryAlertsMapper = recommenderServiceToDomainItineraryAlertsMapper;
        this.recommenderServiceToDomainBundleBannerDisplay = modelMapper3;
        this.recommenderServiceToDomainLLPremierPassBannerMapper = recommenderServiceToDomainLLPremierPassBannerMapper;
    }

    private final RecommenderGenieDay.GeniePlusData mapGeniePlusData(V1ItineraryResponse input) {
        String geniePlusBannerState;
        if (input == null || (geniePlusBannerState = input.getGeniePlusBannerState()) == null) {
            return null;
        }
        return new RecommenderGenieDay.GeniePlusData(geniePlusBannerState, input.getGeniePlusPrice(), input.getHasGeniePlus(), input.getGeniePlusSalesStartTime());
    }

    private final RecommenderMultivariateData mapMultivariateData(MultivariateResponse multivariateResponse) {
        return new RecommenderMultivariateData(multivariateResponse.getId(), multivariateResponse.getName(), multivariateResponse.getAnalyticsId(), multivariateResponse.getVariantId(), multivariateResponse.getTestId());
    }

    private final RecommenderGenieDay.OnboardedParty mapOnboardedParty(OnboardedParty onboardedParty) throws RecommenderItineraryResponseFailureException {
        String idType;
        String parkId = onboardedParty.getParkId();
        if (parkId == null) {
            throw new RecommenderItineraryResponseFailureException("Park Id");
        }
        Guest[] guests = onboardedParty.getGuests();
        if (guests == null) {
            throw new RecommenderItineraryResponseFailureException("onboarded guests");
        }
        ArrayList arrayList = new ArrayList();
        for (Guest guest : guests) {
            String id = guest.getId();
            RecommenderMinimumGuest recommenderMinimumGuest = null;
            if (id != null && (idType = guest.getIdType()) != null) {
                recommenderMinimumGuest = new RecommenderMinimumGuest(id, idType);
            }
            if (recommenderMinimumGuest != null) {
                arrayList.add(recommenderMinimumGuest);
            }
        }
        return new RecommenderGenieDay.OnboardedParty(parkId, arrayList);
    }

    @NotNull
    public RecommenderGenieDay map(@NotNull GenieDayInput input) {
        Map mapEmptyMap;
        List listEmptyList;
        V1ItineraryResponse v1ItineraryResponse;
        RecommenderGenieDay.BookingFlow bookingFlow;
        Boolean boolIsParkHopEligible;
        String bookingFlow2;
        Enum r3;
        List guests;
        List<ItineraryAlertIndicator> itineraryAlerts;
        MultivariateResponse multivariateData;
        List<PremierPassBannerResponse> premierPassBanners;
        ItineraryLightningLaneBannerDisplayResponse bundleBannerDisplay;
        List<ItineraryRecommendedActivityResponse> recommendedActivities;
        OnboardedParty earliestOnboardedParty;
        OnboardedParty mostRecentOnboardedParty;
        Map dynamicData;
        RecommenderGeniePlusPurchaseReminderSectionResponse geniePlusReminderSection;
        V3Itinerary itinerary;
        Intrinsics.checkNotNullParameter(input, "input");
        V1ItineraryResponse itineraryResponse = input.getItineraryResponse();
        RecommenderItinerary recommenderItinerary = (itineraryResponse == null || (itinerary = itineraryResponse.getItinerary()) == null) ? null : (RecommenderItinerary) this.v3ItineraryToRecommenderItineraryMapper.map(itinerary);
        RecommenderGeniePlusPurchaseReminderSection recommenderGeniePlusPurchaseReminderSection = (itineraryResponse == null || (geniePlusReminderSection = itineraryResponse.getGeniePlusReminderSection()) == null) ? null : (RecommenderGeniePlusPurchaseReminderSection) this.serviceToDomainGpPurchaseReminderSectionMapper.map(geniePlusReminderSection);
        if (itineraryResponse == null || (dynamicData = itineraryResponse.getDynamicData()) == null || (mapEmptyMap = (Map) this.recommenderServiceToDomainDynamicDataMapper.map(dynamicData)) == null) {
            mapEmptyMap = MapsKt.emptyMap();
        }
        Map map = mapEmptyMap;
        RecommenderGenieDay.OnboardedPartyData onboardedPartyData = new RecommenderGenieDay.OnboardedPartyData((itineraryResponse == null || (mostRecentOnboardedParty = itineraryResponse.getMostRecentOnboardedParty()) == null) ? null : mapOnboardedParty(mostRecentOnboardedParty), (itineraryResponse == null || (earliestOnboardedParty = itineraryResponse.getEarliestOnboardedParty()) == null) ? null : earliestOnboardedParty.getParkId(), itineraryResponse != null ? Boolean.valueOf(itineraryResponse.getHasOnboarded()) : null);
        List<RecommenderRecommendedActivities> map2 = (itineraryResponse == null || (recommendedActivities = itineraryResponse.getRecommendedActivities()) == null) ? null : this.recommenderServiceToDomainRecommendedActivitiesMapper.map(recommendedActivities);
        List list = (itineraryResponse == null || (bundleBannerDisplay = itineraryResponse.getBundleBannerDisplay()) == null) ? null : (List) this.recommenderServiceToDomainBundleBannerDisplay.map(bundleBannerDisplay);
        List<RecommenderPremierPassBannerDisplayData> map3 = (itineraryResponse == null || (premierPassBanners = itineraryResponse.getPremierPassBanners()) == null) ? null : this.recommenderServiceToDomainLLPremierPassBannerMapper.map(premierPassBanners);
        RecommenderMultivariateData recommenderMultivariateDataMapMultivariateData = (itineraryResponse == null || (multivariateData = itineraryResponse.getMultivariateData()) == null) ? null : mapMultivariateData(multivariateData);
        RecommenderGenieDay.GeniePlusData geniePlusDataMapGeniePlusData = mapGeniePlusData(itineraryResponse);
        List<ItineraryItem> existingItineraryItems = input.getExistingItineraryItems();
        V1ItineraryResponse itineraryResponse2 = input.getItineraryResponse();
        List<RecommenderItineraryAlertIndicator> map4 = (itineraryResponse2 == null || (itineraryAlerts = itineraryResponse2.getItineraryAlerts()) == null) ? null : this.recommenderServiceToDomainItineraryAlertsMapper.map(itineraryAlerts);
        V1ItineraryResponse itineraryResponse3 = input.getItineraryResponse();
        if (itineraryResponse3 == null || (guests = itineraryResponse3.getGuests()) == null || (listEmptyList = CollectionsKt.filterNotNull(guests)) == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        List list2 = listEmptyList;
        V1ItineraryResponse itineraryResponse4 = input.getItineraryResponse();
        if (itineraryResponse4 == null || (bookingFlow2 = itineraryResponse4.getBookingFlow()) == null) {
            v1ItineraryResponse = itineraryResponse;
            bookingFlow = null;
        } else {
            Enum[] enumArr = (Enum[]) RecommenderGenieDay.BookingFlow.class.getEnumConstants();
            if (enumArr == null) {
                v1ItineraryResponse = itineraryResponse;
                r3 = null;
                break;
            }
            int length = enumArr.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    v1ItineraryResponse = itineraryResponse;
                    r3 = null;
                    break;
                }
                Enum r17 = enumArr[i];
                v1ItineraryResponse = itineraryResponse;
                if (StringsKt.equals(r17.name(), bookingFlow2, true)) {
                    r3 = r17;
                    break;
                }
                i++;
                itineraryResponse = v1ItineraryResponse;
            }
            bookingFlow = (RecommenderGenieDay.BookingFlow) r3;
        }
        return new RecommenderGenieDay(recommenderItinerary, recommenderGeniePlusPurchaseReminderSection, onboardedPartyData, map, map2, list, map3, map4, recommenderMultivariateDataMapMultivariateData, geniePlusDataMapGeniePlusData, existingItineraryItems, false, list2, bookingFlow, (v1ItineraryResponse == null || (boolIsParkHopEligible = v1ItineraryResponse.isParkHopEligible()) == null) ? false : boolIsParkHopEligible.booleanValue());
    }
}
