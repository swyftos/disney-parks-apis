package com.disney.wdpro.recommender.ui.itinerary.factory;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.facility.MAFacilityRepository;
import com.disney.wdpro.ma.support.images.peptasia.MAPeptasiaHexToPeptasiaIconMapper;
import com.disney.wdpro.recommender.cms.myday_banners.ll_bundle_banner.RecommenderLLBundleBannerSectionContent;
import com.disney.wdpro.recommender.core.themer.RecommenderThemer;
import com.disney.wdpro.recommender.core.utils.StringUtils;
import com.disney.wdpro.recommender.domain.genie_day.usecase.RecommenderGetItineraryDateFromGenieDayUseCase;
import com.disney.wdpro.recommender.domain.lightning_lane_banners.RecommenderGetFacilityParkIDFromProductContentIdUseCase;
import com.disney.wdpro.recommender.domain.usecases.RecommenderFilterGuestsFromGuestIdsUseCase;
import com.disney.wdpro.recommender.domain.usecases.RecommenderMapGuestsToAvatarListUseCase;
import com.disney.wdpro.recommender.services.RecommenderServiceConstants;
import com.disney.wdpro.recommender.services.utils.IDateTimeUtils;
import com.disney.wdpro.recommender.ui.common.peptasia.PeptasiaIconConverter;
import com.disney.wdpro.recommender.ui.itinerary.model.RecommenderLLBundleContent;
import com.disney.wdpro.recommender.ui.itinerary.usecase.RecommenderGuestIdToJamModifiableGuestsUseCase;
import com.disney.wdpro.recommender.ui.itinerary.usecase.RecommenderReplaceTemplateInTextWithAccessibilityUseCase;
import com.disney.wdpro.recommender.ui.utils.SubMenuType;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import java.time.LocalDateTime;
import java.util.Date;
import java.util.Map;
import java.util.TimeZone;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000Æ\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0007\u0018\u00002\u00020\u0001Bi\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001a\u0010\u001bJ%\u0010!\u001a\u0004\u0018\u00010 2\u0012\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u001e0\u001cH\u0002¢\u0006\u0004\b!\u0010\"J!\u0010'\u001a\u00020%2\b\u0010$\u001a\u0004\u0018\u00010#2\u0006\u0010&\u001a\u00020%H\u0002¢\u0006\u0004\b'\u0010(J\u0017\u0010,\u001a\u00020+2\u0006\u0010*\u001a\u00020)H\u0002¢\u0006\u0004\b,\u0010-J-\u00100\u001a\u0004\u0018\u00010\u001d2\b\u0010.\u001a\u0004\u0018\u00010\u001d2\u0006\u0010*\u001a\u00020)2\b\u0010/\u001a\u0004\u0018\u00010\u001dH\u0002¢\u0006\u0004\b0\u00101J'\u00105\u001a\u00020%2\u0006\u00102\u001a\u00020\u001d2\u0006\u00103\u001a\u00020\u001d2\u0006\u00104\u001a\u00020%H\u0002¢\u0006\u0004\b5\u00106J\u008b\u0001\u0010J\u001a\b\u0012\u0004\u0012\u00020I072\u000e\u00109\u001a\n\u0012\u0004\u0012\u000208\u0018\u0001072\u000e\u0010;\u001a\n\u0012\u0004\u0012\u00020:\u0018\u0001072\u0006\u0010=\u001a\u00020<2\u0012\u0010A\u001a\u000e\u0012\u0004\u0012\u00020?\u0012\u0004\u0012\u00020@0>2\u0014\u0010B\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u001d\u0012\u0004\u0012\u00020@0>2\u001a\u0010F\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010D\u0012\u0004\u0012\u00020E\u0012\u0004\u0012\u00020@0C2\b\u0010H\u001a\u0004\u0018\u00010G¢\u0006\u0004\bJ\u0010KR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010LR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010MR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010NR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010OR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010PR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010QR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010RR\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010SR\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010TR\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010UR\u0014\u0010\u0017\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010VR\u0014\u0010\u0019\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010W¨\u0006X"}, d2 = {"Lcom/disney/wdpro/recommender/ui/itinerary/factory/RecommenderMyDayBundleBannerStateFactory;", "", "Lcom/disney/wdpro/ma/support/facility/MAFacilityRepository;", "maFacilityRepository", "Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;", "recommenderThemer", "Lcom/disney/wdpro/commons/x;", "time", "Lcom/disney/wdpro/recommender/domain/genie_day/usecase/RecommenderGetItineraryDateFromGenieDayUseCase;", "getItineraryDateFromGenieDayUseCase", "Lcom/disney/wdpro/recommender/domain/usecases/RecommenderMapGuestsToAvatarListUseCase;", "mapGuestsToAvatarListUseCase", "Lcom/disney/wdpro/ma/support/images/peptasia/MAPeptasiaHexToPeptasiaIconMapper;", "peptasiaIconMapper", "Lcom/disney/wdpro/recommender/services/utils/IDateTimeUtils;", "dateTimeUtils", "Lcom/disney/wdpro/recommender/ui/itinerary/usecase/RecommenderReplaceTemplateInTextWithAccessibilityUseCase;", "replaceTemplateTextWithAccessibilityUseCase", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "Lcom/disney/wdpro/recommender/domain/lightning_lane_banners/RecommenderGetFacilityParkIDFromProductContentIdUseCase;", "getFacilityParkIDFromProductContentIdUseCase", "Lcom/disney/wdpro/recommender/domain/usecases/RecommenderFilterGuestsFromGuestIdsUseCase;", "filterGuestsFromGuestIdsUseCase", "Lcom/disney/wdpro/recommender/ui/itinerary/usecase/RecommenderGuestIdToJamModifiableGuestsUseCase;", "guestIdToJamModifiableGuestsUseCase", "<init>", "(Lcom/disney/wdpro/ma/support/facility/MAFacilityRepository;Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;Lcom/disney/wdpro/commons/x;Lcom/disney/wdpro/recommender/domain/genie_day/usecase/RecommenderGetItineraryDateFromGenieDayUseCase;Lcom/disney/wdpro/recommender/domain/usecases/RecommenderMapGuestsToAvatarListUseCase;Lcom/disney/wdpro/ma/support/images/peptasia/MAPeptasiaHexToPeptasiaIconMapper;Lcom/disney/wdpro/recommender/services/utils/IDateTimeUtils;Lcom/disney/wdpro/recommender/ui/itinerary/usecase/RecommenderReplaceTemplateInTextWithAccessibilityUseCase;Lcom/disney/wdpro/analytics/o;Lcom/disney/wdpro/recommender/domain/lightning_lane_banners/RecommenderGetFacilityParkIDFromProductContentIdUseCase;Lcom/disney/wdpro/recommender/domain/usecases/RecommenderFilterGuestsFromGuestIdsUseCase;Lcom/disney/wdpro/recommender/ui/itinerary/usecase/RecommenderGuestIdToJamModifiableGuestsUseCase;)V", "", "", "Lcom/disney/wdpro/recommender/cms/myday_banners/ll_bundle_banner/RecommenderLLBundleBannerSectionContent$PeekMenuContentCTA;", "options", "Lcom/disney/wdpro/recommender/ui/itinerary/model/RecommenderLLBundleContent$BundleBannerPeekMenuOption;", "createRemoveFromMyDayPeekMenuOption", "(Ljava/util/Map;)Lcom/disney/wdpro/recommender/ui/itinerary/model/RecommenderLLBundleContent$BundleBannerPeekMenuOption;", "Ljava/time/LocalDateTime;", "eligibilityDateTime", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "headerTitle", "replaceEligibilityDateTime", "(Ljava/time/LocalDateTime;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;)Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "Ljava/util/Date;", "itineraryDate", "", "isDayOf", "(Ljava/util/Date;)Z", "deepLink", RecommenderServiceConstants.PARK_ID, "formatBookDeepLink", "(Ljava/lang/String;Ljava/util/Date;Ljava/lang/String;)Ljava/lang/String;", "productName", "parkName", "submenuPartySectionTitle", "getHalfstackBundleName", "(Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;)Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "", "Lcom/disney/wdpro/recommender/cms/myday_banners/ll_bundle_banner/RecommenderLLBundleBannerSectionContent;", "bundleBannersContent", "Lcom/disney/wdpro/recommender/domain/lightning_lane_banners/RecommenderLLBannerDisplayData;", "bundleBanners", "Lcom/disney/wdpro/recommender/domain/genie_day/RecommenderGenieDay;", "recommenderGenieDay", "Lkotlin/Function1;", "Lcom/disney/wdpro/support/dashboard/Action$DeepLink;", "", "onLLBundleBannerTapped", "onBundleRemoved", "Lkotlin/Function2;", "Lcom/disney/wdpro/recommender/ui/itinerary/RecommenderTrackingContent;", "Lcom/disney/wdpro/recommender/core/analytics/itinerary/RecommenderAnalyticsCardClickTypeInfo;", "analyticsTrackAction", "Lcom/disney/wdpro/recommender/cms/passes/plan_data/RecommenderPlanDataContent;", "planData", "Lcom/disney/wdpro/recommender/ui/itinerary/model/RecommenderLLBundleContent;", "transformBundleBanners", "(Ljava/util/List;Ljava/util/List;Lcom/disney/wdpro/recommender/domain/genie_day/RecommenderGenieDay;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lcom/disney/wdpro/recommender/cms/passes/plan_data/RecommenderPlanDataContent;)Ljava/util/List;", "Lcom/disney/wdpro/ma/support/facility/MAFacilityRepository;", "Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;", "Lcom/disney/wdpro/commons/x;", "Lcom/disney/wdpro/recommender/domain/genie_day/usecase/RecommenderGetItineraryDateFromGenieDayUseCase;", "Lcom/disney/wdpro/recommender/domain/usecases/RecommenderMapGuestsToAvatarListUseCase;", "Lcom/disney/wdpro/ma/support/images/peptasia/MAPeptasiaHexToPeptasiaIconMapper;", "Lcom/disney/wdpro/recommender/services/utils/IDateTimeUtils;", "Lcom/disney/wdpro/recommender/ui/itinerary/usecase/RecommenderReplaceTemplateInTextWithAccessibilityUseCase;", "Lcom/disney/wdpro/analytics/o;", "Lcom/disney/wdpro/recommender/domain/lightning_lane_banners/RecommenderGetFacilityParkIDFromProductContentIdUseCase;", "Lcom/disney/wdpro/recommender/domain/usecases/RecommenderFilterGuestsFromGuestIdsUseCase;", "Lcom/disney/wdpro/recommender/ui/itinerary/usecase/RecommenderGuestIdToJamModifiableGuestsUseCase;", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRecommenderMyDayBundleBannerStateFactory.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RecommenderMyDayBundleBannerStateFactory.kt\ncom/disney/wdpro/recommender/ui/itinerary/factory/RecommenderMyDayBundleBannerStateFactory\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 EnumUtil.kt\ncom/disney/wdpro/support/util/EnumUtilKt\n+ 4 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,479:1\n1583#2,11:480\n1878#2,2:491\n295#2,2:498\n1563#2:500\n1634#2,2:501\n295#2,2:503\n1636#2:505\n1563#2:506\n1634#2,3:507\n1869#2:510\n1870#2:516\n1880#2:518\n1594#2:519\n4#3:493\n5#3:495\n6#3:497\n4#3:511\n5#3:513\n6#3:515\n1400#4:494\n1401#4:496\n1400#4:512\n1401#4:514\n1#5:517\n1#5:520\n*S KotlinDebug\n*F\n+ 1 RecommenderMyDayBundleBannerStateFactory.kt\ncom/disney/wdpro/recommender/ui/itinerary/factory/RecommenderMyDayBundleBannerStateFactory\n*L\n87#1:480,11\n87#1:491,2\n129#1:498,2\n138#1:500\n138#1:501,2\n159#1:503,2\n138#1:505\n212#1:506\n212#1:507,3\n241#1:510\n241#1:516\n87#1:518\n87#1:519\n113#1:493\n113#1:495\n113#1:497\n243#1:511\n243#1:513\n243#1:515\n113#1:494\n113#1:496\n243#1:512\n243#1:514\n87#1:517\n*E\n"})
public final class RecommenderMyDayBundleBannerStateFactory {
    public static final int $stable = 8;

    @NotNull
    private final o crashHelper;

    @NotNull
    private final IDateTimeUtils dateTimeUtils;

    @NotNull
    private final RecommenderFilterGuestsFromGuestIdsUseCase filterGuestsFromGuestIdsUseCase;

    @NotNull
    private final RecommenderGetFacilityParkIDFromProductContentIdUseCase getFacilityParkIDFromProductContentIdUseCase;

    @NotNull
    private final RecommenderGetItineraryDateFromGenieDayUseCase getItineraryDateFromGenieDayUseCase;

    @NotNull
    private final RecommenderGuestIdToJamModifiableGuestsUseCase guestIdToJamModifiableGuestsUseCase;

    @NotNull
    private final MAFacilityRepository maFacilityRepository;

    @NotNull
    private final RecommenderMapGuestsToAvatarListUseCase mapGuestsToAvatarListUseCase;

    @NotNull
    private final MAPeptasiaHexToPeptasiaIconMapper peptasiaIconMapper;

    @NotNull
    private final RecommenderThemer recommenderThemer;

    @NotNull
    private final RecommenderReplaceTemplateInTextWithAccessibilityUseCase replaceTemplateTextWithAccessibilityUseCase;

    @NotNull
    private final x time;

    @Metadata(k = 3, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[RecommenderLLBundleBannerSectionContent.RecommenderLLBannerDisplayState.values().length];
            try {
                iArr[RecommenderLLBundleBannerSectionContent.RecommenderLLBannerDisplayState.FINISH_BOOKING_LL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[RecommenderLLBundleBannerSectionContent.RecommenderLLBannerDisplayState.SELECTIONS_SECURED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[RecommenderLLBundleBannerSectionContent.RecommenderLLBannerDisplayState.BOOK_LL_NOW.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[RecommenderLLBundleBannerSectionContent.RecommenderLLBannerDisplayState.BOOK_LL_AFTER_REDEEMING.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[RecommenderLLBundleBannerSectionContent.RecommenderLLBannerDisplayState.PURCHASE_LL.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[RecommenderLLBundleBannerSectionContent.RecommenderLLBannerDisplayState.LEARN_MORE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Inject
    public RecommenderMyDayBundleBannerStateFactory(@NotNull MAFacilityRepository mAFacilityRepository, @NotNull RecommenderThemer recommenderThemer, @NotNull x xVar, @NotNull RecommenderGetItineraryDateFromGenieDayUseCase recommenderGetItineraryDateFromGenieDayUseCase, @NotNull RecommenderMapGuestsToAvatarListUseCase recommenderMapGuestsToAvatarListUseCase, @NotNull MAPeptasiaHexToPeptasiaIconMapper mAPeptasiaHexToPeptasiaIconMapper, @NotNull IDateTimeUtils iDateTimeUtils, @NotNull RecommenderReplaceTemplateInTextWithAccessibilityUseCase recommenderReplaceTemplateInTextWithAccessibilityUseCase, @NotNull o oVar, @NotNull RecommenderGetFacilityParkIDFromProductContentIdUseCase recommenderGetFacilityParkIDFromProductContentIdUseCase, @NotNull RecommenderFilterGuestsFromGuestIdsUseCase recommenderFilterGuestsFromGuestIdsUseCase, @NotNull RecommenderGuestIdToJamModifiableGuestsUseCase recommenderGuestIdToJamModifiableGuestsUseCase) {
        Intrinsics.checkNotNullParameter(mAFacilityRepository, "maFacilityRepository");
        Intrinsics.checkNotNullParameter(recommenderThemer, "recommenderThemer");
        Intrinsics.checkNotNullParameter(xVar, "time");
        Intrinsics.checkNotNullParameter(recommenderGetItineraryDateFromGenieDayUseCase, "getItineraryDateFromGenieDayUseCase");
        Intrinsics.checkNotNullParameter(recommenderMapGuestsToAvatarListUseCase, "mapGuestsToAvatarListUseCase");
        Intrinsics.checkNotNullParameter(mAPeptasiaHexToPeptasiaIconMapper, "peptasiaIconMapper");
        Intrinsics.checkNotNullParameter(iDateTimeUtils, "dateTimeUtils");
        Intrinsics.checkNotNullParameter(recommenderReplaceTemplateInTextWithAccessibilityUseCase, "replaceTemplateTextWithAccessibilityUseCase");
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        Intrinsics.checkNotNullParameter(recommenderGetFacilityParkIDFromProductContentIdUseCase, "getFacilityParkIDFromProductContentIdUseCase");
        Intrinsics.checkNotNullParameter(recommenderFilterGuestsFromGuestIdsUseCase, "filterGuestsFromGuestIdsUseCase");
        Intrinsics.checkNotNullParameter(recommenderGuestIdToJamModifiableGuestsUseCase, "guestIdToJamModifiableGuestsUseCase");
        this.maFacilityRepository = mAFacilityRepository;
        this.recommenderThemer = recommenderThemer;
        this.time = xVar;
        this.getItineraryDateFromGenieDayUseCase = recommenderGetItineraryDateFromGenieDayUseCase;
        this.mapGuestsToAvatarListUseCase = recommenderMapGuestsToAvatarListUseCase;
        this.peptasiaIconMapper = mAPeptasiaHexToPeptasiaIconMapper;
        this.dateTimeUtils = iDateTimeUtils;
        this.replaceTemplateTextWithAccessibilityUseCase = recommenderReplaceTemplateInTextWithAccessibilityUseCase;
        this.crashHelper = oVar;
        this.getFacilityParkIDFromProductContentIdUseCase = recommenderGetFacilityParkIDFromProductContentIdUseCase;
        this.filterGuestsFromGuestIdsUseCase = recommenderFilterGuestsFromGuestIdsUseCase;
        this.guestIdToJamModifiableGuestsUseCase = recommenderGuestIdToJamModifiableGuestsUseCase;
    }

    private final RecommenderLLBundleContent.BundleBannerPeekMenuOption createRemoveFromMyDayPeekMenuOption(Map<String, RecommenderLLBundleBannerSectionContent.PeekMenuContentCTA> options) {
        RecommenderLLBundleBannerSectionContent.PeekMenuContentCTA peekMenuContentCTA = options.get("REMOVE_FROM_MY_DAY");
        if (peekMenuContentCTA != null) {
            return new RecommenderLLBundleContent.BundleBannerPeekMenuOption(SubMenuType.REMOVE_FROM_MY_DAY, peekMenuContentCTA.getTitle(), null, PeptasiaIconConverter.INSTANCE.getIcon(peekMenuContentCTA.getIcon()), peekMenuContentCTA.getDeepLink(), null, false, null, null, 484, null);
        }
        return null;
    }

    private final String formatBookDeepLink(String deepLink, Date itineraryDate, String parkId) {
        String themedString = deepLink;
        if (themedString != null && StringsKt.contains$default(themedString, "selectedDate", false, 2, (Object) null)) {
            IDateTimeUtils iDateTimeUtils = this.dateTimeUtils;
            long time = itineraryDate.getTime();
            TimeZone timeZoneF = this.time.F();
            Intrinsics.checkNotNullExpressionValue(timeZoneF, "getTimeZone(...)");
            themedString = StringUtils.getThemedString(themedString, MapsKt.mapOf(TuplesKt.to("selectedDate", IDateTimeUtils.formatServerDate$default(iDateTimeUtils, time, null, timeZoneF, 2, null))), this.crashHelper, "{", "}");
        }
        if (themedString == null || !StringsKt.contains$default(themedString, RecommenderServiceConstants.PARK_ID, false, 2, (Object) null)) {
            return themedString;
        }
        return StringUtils.getThemedString(themedString, MapsKt.mapOf(TuplesKt.to(RecommenderServiceConstants.PARK_ID, parkId == null ? "" : parkId)), this.crashHelper, "{", "}");
    }

    private final TextWithAccessibility getHalfstackBundleName(String productName, String parkName, TextWithAccessibility submenuPartySectionTitle) {
        return this.replaceTemplateTextWithAccessibilityUseCase.invoke(submenuPartySectionTitle, MapsKt.mapOf(new Pair[]{TuplesKt.to("productName", productName), TuplesKt.to("parkTemplate", parkName)}));
    }

    private final boolean isDayOf(Date itineraryDate) {
        return this.time.L(itineraryDate.getTime());
    }

    private final TextWithAccessibility replaceEligibilityDateTime(LocalDateTime eligibilityDateTime, TextWithAccessibility headerTitle) {
        String toMonthDayYear;
        String to12hrTime;
        String str = "";
        if (eligibilityDateTime == null || (toMonthDayYear = this.dateTimeUtils.formatToMonthDayYear(eligibilityDateTime)) == null) {
            toMonthDayYear = "";
        }
        if (eligibilityDateTime != null && (to12hrTime = this.dateTimeUtils.formatTo12hrTime(eligibilityDateTime)) != null) {
            str = to12hrTime;
        }
        return this.replaceTemplateTextWithAccessibilityUseCase.invoke(headerTitle, MapsKt.mapOf(new Pair[]{TuplesKt.to(RecommenderServiceConstants.DATE, toMonthDayYear), TuplesKt.to("time", str)}));
    }

    /* JADX WARN: Code duplicated, block: B:122:0x0399  */
    /* JADX WARN: Code duplicated, block: B:145:0x0401  */
    /* JADX WARN: Code duplicated, block: B:44:0x013e  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v19 */
    /* JADX WARN: Type inference failed for: r12v6 */
    /* JADX WARN: Type inference failed for: r12v7, types: [int] */
    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r13v41 java.lang.Object, still in use, count: 2, list:
          (r13v41 java.lang.Object) from 0x038e: PHI (r13 I:??) = (r13v38 java.lang.Object), (r13v41 java.lang.Object) binds: [B:116:0x038d, B:255:0x038e] A[DONT_GENERATE, DONT_INLINE]
          (r13v41 java.lang.Object) from 0x037e: CHECK_CAST (com.disney.wdpro.recommender.cms.database.dto.model.ParkHeaderData) (r13v41 java.lang.Object)
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:93)
        	at jadx.core.dex.visitors.regions.TernaryMod.makeTernaryInsn(TernaryMod.java:132)
        	at jadx.core.dex.visitors.regions.TernaryMod.processRegion(TernaryMod.java:67)
        	at jadx.core.dex.visitors.regions.TernaryMod.enterRegion(TernaryMod.java:50)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:96)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:27)
        	at jadx.core.dex.visitors.regions.TernaryMod.process(TernaryMod.java:36)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.process(IfRegionVisitor.java:44)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.visit(IfRegionVisitor.java:30)
        */
    @org.jetbrains.annotations.NotNull
    public final java.util.List<com.disney.wdpro.recommender.ui.itinerary.model.RecommenderLLBundleContent> transformBundleBanners(@org.jetbrains.annotations.Nullable java.util.List<com.disney.wdpro.recommender.cms.myday_banners.ll_bundle_banner.RecommenderLLBundleBannerSectionContent> r49, @org.jetbrains.annotations.Nullable java.util.List<com.disney.wdpro.recommender.domain.lightning_lane_banners.RecommenderLLBannerDisplayData> r50, @org.jetbrains.annotations.NotNull com.disney.wdpro.recommender.domain.genie_day.RecommenderGenieDay r51, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function1<? super com.disney.wdpro.support.dashboard.Action.DeepLink, kotlin.Unit> r52, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r53, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function2<? super com.disney.wdpro.recommender.ui.itinerary.RecommenderTrackingContent, ? super com.disney.wdpro.recommender.core.analytics.itinerary.RecommenderAnalyticsCardClickTypeInfo, kotlin.Unit> r54, @org.jetbrains.annotations.Nullable com.disney.wdpro.recommender.cms.passes.plan_data.RecommenderPlanDataContent r55) {
        /*
            Method dump skipped, instruction units count: 1878
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.disney.wdpro.recommender.ui.itinerary.factory.RecommenderMyDayBundleBannerStateFactory.transformBundleBanners(java.util.List, java.util.List, com.disney.wdpro.recommender.domain.genie_day.RecommenderGenieDay, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function2, com.disney.wdpro.recommender.cms.passes.plan_data.RecommenderPlanDataContent):java.util.List");
    }
}
