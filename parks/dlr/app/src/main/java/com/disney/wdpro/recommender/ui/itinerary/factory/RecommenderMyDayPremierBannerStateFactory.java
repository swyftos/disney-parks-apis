package com.disney.wdpro.recommender.ui.itinerary.factory;

import android.graphics.Color;
import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.graphics.k0;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.ma.orion.ui.purchased_entitlement_modal.config.ModifyState;
import com.disney.wdpro.ma.orion.ui.purchased_entitlement_modal.config.OrderDetails;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.configuration.MAParkAppConfiguration;
import com.disney.wdpro.ma.support.core.graphics.MAColorType;
import com.disney.wdpro.ma.support.core.result.ResultKt;
import com.disney.wdpro.ma.support.images.MAImageAssetType;
import com.disney.wdpro.ma.support.images.MAImageCropStrategy;
import com.disney.wdpro.ma.support.images.drawable.spec.factory.MADrawableSpec;
import com.disney.wdpro.ma.support.images.peptasia.MAPeptasiaHexToPeptasiaIconMapper;
import com.disney.wdpro.recommender.R;
import com.disney.wdpro.recommender.cms.database.dto.model.ParkHeaderData;
import com.disney.wdpro.recommender.cms.myday_banners.premier_banner.RecommenderPremierBannerSectionContent;
import com.disney.wdpro.recommender.cms.passes.plan_data.RecommenderPlanDataContent;
import com.disney.wdpro.recommender.core.analytics.itinerary.RecommenderAnalyticsCardClickTypeInfo;
import com.disney.wdpro.recommender.core.themer.RecommenderThemer;
import com.disney.wdpro.recommender.core.utils.DateTimeUtils;
import com.disney.wdpro.recommender.core.utils.StringUtils;
import com.disney.wdpro.recommender.domain.genie_day.RecommenderGenieDay;
import com.disney.wdpro.recommender.domain.premier_pass_banner.RecommenderPremierPassBannerDisplayData;
import com.disney.wdpro.recommender.domain.usecases.RecommenderFilterGuestsFromGuestIdsUseCase;
import com.disney.wdpro.recommender.services.RecommenderServiceConstants;
import com.disney.wdpro.recommender.services.model.V3LinkedGuest;
import com.disney.wdpro.recommender.ui.common.peptasia.PeptasiaIconConverter;
import com.disney.wdpro.recommender.ui.itinerary.RecommenderEllipsisButtonAccessibilityProvider;
import com.disney.wdpro.recommender.ui.itinerary.RecommenderTrackingContent;
import com.disney.wdpro.recommender.ui.itinerary.model.RecommenderPremierPassBannerContent;
import com.disney.wdpro.recommender.ui.itinerary.usecase.RecommenderGuestIdToJamModifiableGuestsUseCase;
import com.disney.wdpro.recommender.ui.utils.SubMenuType;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import com.disney.wdpro.support.dashboard.Action;
import com.disney.wdpro.support.flex.ColorUI;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TimeZone;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000¼\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\b\u0007\u0018\u0000 X2\u00020\u0001:\u0001XBI\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013JM\u0010!\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u001f\u0012\u0004\u0012\u00020 0\u001e2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b!\u0010\"JI\u0010#\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u001f\u0012\u0006\u0012\u0004\u0018\u00010 \u0018\u00010\u001e2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u00142\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b#\u0010$J\u0019\u0010'\u001a\u00020&2\b\u0010%\u001a\u0004\u0018\u00010\u001fH\u0002¢\u0006\u0004\b'\u0010(J+\u0010+\u001a\u00020\u001f2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001f2\u0006\u0010\u0016\u001a\u00020\u00142\b\u0010*\u001a\u0004\u0018\u00010)H\u0002¢\u0006\u0004\b+\u0010,JQ\u00106\u001a\b\u0012\u0004\u0012\u000205002\u0012\u0010/\u001a\u000e\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020.0-2\u0006\u0010\u001b\u001a\u00020\u001a2\f\u00102\u001a\b\u0012\u0004\u0012\u000201002\u0006\u0010\u0016\u001a\u00020\u00142\b\u00104\u001a\u0004\u0018\u000103H\u0002¢\u0006\u0004\b6\u00107J'\u0010;\u001a\u00020\u001f2\u0006\u00108\u001a\u00020\u001f2\u0006\u00109\u001a\u00020\u001f2\u0006\u0010:\u001a\u00020\u001fH\u0002¢\u0006\u0004\b;\u0010<J)\u0010=\u001a\u00020 2\u0006\u00108\u001a\u00020\u001f2\u0006\u0010\u001b\u001a\u00020\u001a2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0002¢\u0006\u0004\b=\u0010>J'\u0010@\u001a\u00020 2\u0006\u00108\u001a\u00020\u001f2\u0006\u0010?\u001a\u00020\u001f2\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b@\u0010AJ\u0081\u0001\u0010N\u001a\b\u0012\u0004\u0012\u00020M002\u000e\u0010B\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u0001002\u000e\u0010C\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u0001002\u0006\u0010E\u001a\u00020D2\u0012\u0010H\u001a\u000e\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020G0F2\b\u00104\u001a\u0004\u0018\u0001032\u001a\u0010L\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010J\u0012\u0004\u0012\u00020K\u0012\u0004\u0012\u00020G0I2\n\b\u0002\u0010*\u001a\u0004\u0018\u00010)¢\u0006\u0004\bN\u0010OR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010PR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010QR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010RR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010SR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010TR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010UR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010VR\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010W¨\u0006Y"}, d2 = {"Lcom/disney/wdpro/recommender/ui/itinerary/factory/RecommenderMyDayPremierBannerStateFactory;", "", "Lcom/disney/wdpro/commons/x;", "time", "Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;", "recommenderThemer", "Lcom/disney/wdpro/ma/support/images/peptasia/MAPeptasiaHexToPeptasiaIconMapper;", "peptasiaIconMapper", "Lcom/disney/wdpro/ma/support/core/configuration/MAParkAppConfiguration;", "parkAppConfiguration", "Lcom/disney/wdpro/recommender/core/utils/DateTimeUtils;", "dateTimeUtils", "Lcom/disney/wdpro/recommender/domain/usecases/RecommenderFilterGuestsFromGuestIdsUseCase;", "filterGuestsFromGuestIdsUseCase", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "Lcom/disney/wdpro/recommender/ui/itinerary/usecase/RecommenderGuestIdToJamModifiableGuestsUseCase;", "guestIdToJamModifiableGuestsUseCase", "<init>", "(Lcom/disney/wdpro/commons/x;Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;Lcom/disney/wdpro/ma/support/images/peptasia/MAPeptasiaHexToPeptasiaIconMapper;Lcom/disney/wdpro/ma/support/core/configuration/MAParkAppConfiguration;Lcom/disney/wdpro/recommender/core/utils/DateTimeUtils;Lcom/disney/wdpro/recommender/domain/usecases/RecommenderFilterGuestsFromGuestIdsUseCase;Lcom/disney/wdpro/analytics/o;Lcom/disney/wdpro/recommender/ui/itinerary/usecase/RecommenderGuestIdToJamModifiableGuestsUseCase;)V", "", "isRedeemed", "isDayOf", "isDLR", "Lcom/disney/wdpro/recommender/cms/myday_banners/premier_banner/RecommenderPremierBannerSectionContent;", "contentBanner", "Lcom/disney/wdpro/recommender/domain/premier_pass_banner/RecommenderPremierPassBannerDisplayData;", "bannerData", "Ljava/util/Date;", RecommenderServiceConstants.DATE, "Lkotlin/Pair;", "", "Lcom/disney/wdpro/support/dashboard/Action$DeepLink;", "getPrimaryDeepLink", "(ZZZLcom/disney/wdpro/recommender/cms/myday_banners/premier_banner/RecommenderPremierBannerSectionContent;Lcom/disney/wdpro/recommender/domain/premier_pass_banner/RecommenderPremierPassBannerDisplayData;Ljava/util/Date;)Lkotlin/Pair;", "getSecondaryDeepLink", "(ZZLcom/disney/wdpro/recommender/cms/myday_banners/premier_banner/RecommenderPremierBannerSectionContent;Lcom/disney/wdpro/recommender/domain/premier_pass_banner/RecommenderPremierPassBannerDisplayData;Ljava/util/Date;)Lkotlin/Pair;", RecommenderServiceConstants.START_DATE_TIME, "Ljava/time/LocalDateTime;", "transformStartDate", "(Ljava/lang/String;)Ljava/time/LocalDateTime;", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "todayLabel", "getArrivalTime", "(Ljava/lang/String;ZLcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;)Ljava/lang/String;", "", "Lcom/disney/wdpro/recommender/cms/myday_banners/premier_banner/RecommenderPremierBannerSectionContent$PeekMenuContentCTA;", "peekMenuCTAContent", "", "Lcom/disney/wdpro/recommender/services/model/V3LinkedGuest;", "guests", "Lcom/disney/wdpro/recommender/cms/passes/plan_data/RecommenderPlanDataContent;", "planData", "Lcom/disney/wdpro/recommender/ui/itinerary/model/RecommenderPremierPassBannerContent$PremierPassBannerPeekMenuOption;", "getPeekMenuOptions", "(Ljava/util/Map;Lcom/disney/wdpro/recommender/domain/premier_pass_banner/RecommenderPremierPassBannerDisplayData;Ljava/util/List;ZLcom/disney/wdpro/recommender/cms/passes/plan_data/RecommenderPlanDataContent;)Ljava/util/List;", "deeplink", "orderId", "orderItemId", "getModifyDeeplink", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "getRedeemDeeplink", "(Ljava/lang/String;Lcom/disney/wdpro/recommender/domain/premier_pass_banner/RecommenderPremierPassBannerDisplayData;Ljava/util/Date;)Lcom/disney/wdpro/support/dashboard/Action$DeepLink;", "productId", "getShowExperiencesDeeplink", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Date;)Lcom/disney/wdpro/support/dashboard/Action$DeepLink;", "premierBannersContent", "premierPassBanners", "Lcom/disney/wdpro/recommender/domain/genie_day/RecommenderGenieDay;", "recommenderGenieDay", "Lkotlin/Function1;", "", "onPremierPassBannerTapped", "Lkotlin/Function2;", "Lcom/disney/wdpro/recommender/ui/itinerary/RecommenderTrackingContent;", "Lcom/disney/wdpro/recommender/core/analytics/itinerary/RecommenderAnalyticsCardClickTypeInfo;", "analyticsTrackAction", "Lcom/disney/wdpro/recommender/ui/itinerary/model/RecommenderPremierPassBannerContent;", "transformPremierPassBanner", "(Ljava/util/List;Ljava/util/List;Lcom/disney/wdpro/recommender/domain/genie_day/RecommenderGenieDay;Lkotlin/jvm/functions/Function1;Lcom/disney/wdpro/recommender/cms/passes/plan_data/RecommenderPlanDataContent;Lkotlin/jvm/functions/Function2;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;)Ljava/util/List;", "Lcom/disney/wdpro/commons/x;", "Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;", "Lcom/disney/wdpro/ma/support/images/peptasia/MAPeptasiaHexToPeptasiaIconMapper;", "Lcom/disney/wdpro/ma/support/core/configuration/MAParkAppConfiguration;", "Lcom/disney/wdpro/recommender/core/utils/DateTimeUtils;", "Lcom/disney/wdpro/recommender/domain/usecases/RecommenderFilterGuestsFromGuestIdsUseCase;", "Lcom/disney/wdpro/analytics/o;", "Lcom/disney/wdpro/recommender/ui/itinerary/usecase/RecommenderGuestIdToJamModifiableGuestsUseCase;", "Companion", "recommender-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRecommenderMyDayPremierBannerStateFactory.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RecommenderMyDayPremierBannerStateFactory.kt\ncom/disney/wdpro/recommender/ui/itinerary/factory/RecommenderMyDayPremierBannerStateFactory\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Color.kt\nandroidx/core/graphics/ColorKt\n+ 5 EnumUtil.kt\ncom/disney/wdpro/support/util/EnumUtilKt\n+ 6 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,404:1\n1583#2,11:405\n1878#2,2:416\n295#2,2:418\n1563#2:421\n1634#2,3:422\n1563#2:425\n1634#2,2:426\n1636#2:429\n1880#2:431\n1594#2:432\n1869#2:433\n1870#2:439\n1#3:420\n1#3:430\n404#4:428\n4#5:434\n5#5:436\n6#5:438\n1400#6:435\n1401#6:437\n*S KotlinDebug\n*F\n+ 1 RecommenderMyDayPremierBannerStateFactory.kt\ncom/disney/wdpro/recommender/ui/itinerary/factory/RecommenderMyDayPremierBannerStateFactory\n*L\n75#1:405,11\n75#1:416,2\n96#1:418,2\n133#1:421\n133#1:422,3\n146#1:425\n146#1:426,2\n146#1:429\n75#1:431\n75#1:432\n303#1:433\n303#1:439\n75#1:430\n147#1:428\n305#1:434\n305#1:436\n305#1:438\n305#1:435\n305#1:437\n*E\n"})
public final class RecommenderMyDayPremierBannerStateFactory {

    @NotNull
    private final o crashHelper;

    @NotNull
    private final DateTimeUtils dateTimeUtils;

    @NotNull
    private final RecommenderFilterGuestsFromGuestIdsUseCase filterGuestsFromGuestIdsUseCase;

    @NotNull
    private final RecommenderGuestIdToJamModifiableGuestsUseCase guestIdToJamModifiableGuestsUseCase;

    @NotNull
    private final MAParkAppConfiguration parkAppConfiguration;

    @NotNull
    private final MAPeptasiaHexToPeptasiaIconMapper peptasiaIconMapper;

    @NotNull
    private final RecommenderThemer recommenderThemer;

    @NotNull
    private final x time;
    public static final int $stable = 8;

    @NotNull
    private static final TextWithAccessibility TODAY_LABEL = new TextWithAccessibility("Today", (String) null, 2, (DefaultConstructorMarker) null);

    @Inject
    public RecommenderMyDayPremierBannerStateFactory(@NotNull x xVar, @NotNull RecommenderThemer recommenderThemer, @NotNull MAPeptasiaHexToPeptasiaIconMapper mAPeptasiaHexToPeptasiaIconMapper, @NotNull MAParkAppConfiguration mAParkAppConfiguration, @NotNull DateTimeUtils dateTimeUtils, @NotNull RecommenderFilterGuestsFromGuestIdsUseCase recommenderFilterGuestsFromGuestIdsUseCase, @NotNull o oVar, @NotNull RecommenderGuestIdToJamModifiableGuestsUseCase recommenderGuestIdToJamModifiableGuestsUseCase) {
        Intrinsics.checkNotNullParameter(xVar, "time");
        Intrinsics.checkNotNullParameter(recommenderThemer, "recommenderThemer");
        Intrinsics.checkNotNullParameter(mAPeptasiaHexToPeptasiaIconMapper, "peptasiaIconMapper");
        Intrinsics.checkNotNullParameter(mAParkAppConfiguration, "parkAppConfiguration");
        Intrinsics.checkNotNullParameter(dateTimeUtils, "dateTimeUtils");
        Intrinsics.checkNotNullParameter(recommenderFilterGuestsFromGuestIdsUseCase, "filterGuestsFromGuestIdsUseCase");
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        Intrinsics.checkNotNullParameter(recommenderGuestIdToJamModifiableGuestsUseCase, "guestIdToJamModifiableGuestsUseCase");
        this.time = xVar;
        this.recommenderThemer = recommenderThemer;
        this.peptasiaIconMapper = mAPeptasiaHexToPeptasiaIconMapper;
        this.parkAppConfiguration = mAParkAppConfiguration;
        this.dateTimeUtils = dateTimeUtils;
        this.filterGuestsFromGuestIdsUseCase = recommenderFilterGuestsFromGuestIdsUseCase;
        this.crashHelper = oVar;
        this.guestIdToJamModifiableGuestsUseCase = recommenderGuestIdToJamModifiableGuestsUseCase;
    }

    private final String getArrivalTime(String date, boolean isDayOf, TextWithAccessibility todayLabel) {
        String text;
        LocalDateTime localDateTimeTransformStartDate = transformStartDate(date);
        if (this.parkAppConfiguration.isDLR() || !isDayOf) {
            String str = DateTimeFormatter.ofPattern("EEE, MMM d, yyyy").format(localDateTimeTransformStartDate);
            Intrinsics.checkNotNull(str);
            return str;
        }
        if (todayLabel == null || (text = todayLabel.getText()) == null) {
            text = "Today";
        }
        return text + ", " + DateTimeFormatter.ofPattern("MMM d").format(localDateTimeTransformStartDate);
    }

    private final String getModifyDeeplink(String deeplink, String orderId, String orderItemId) {
        if (StringsKt.contains$default(deeplink, "orderId", false, 2, (Object) null)) {
            deeplink = StringUtils.getThemedString(deeplink, MapsKt.mapOf(TuplesKt.to("orderId", orderId)), this.crashHelper, "{", "}");
        }
        return StringsKt.contains$default(deeplink, "orderItemId", false, 2, (Object) null) ? StringUtils.getThemedString(deeplink, MapsKt.mapOf(TuplesKt.to("orderItemId", orderItemId)), this.crashHelper, "{", "}") : deeplink;
    }

    private final List<RecommenderPremierPassBannerContent.PremierPassBannerPeekMenuOption> getPeekMenuOptions(Map<String, RecommenderPremierBannerSectionContent.PeekMenuContentCTA> peekMenuCTAContent, RecommenderPremierPassBannerDisplayData bannerData, List<V3LinkedGuest> guests, boolean isDayOf, RecommenderPlanDataContent planData) {
        List<String> premierBenefits;
        Enum r4;
        RecommenderPremierBannerSectionContent.PeekMenuContentCTA peekMenuContentCTA;
        RecommenderPremierBannerSectionContent.PeekMenuContentCTA peekMenuContentCTA2;
        String modifyDeeplink;
        RecommenderPremierBannerSectionContent.PeekMenuContentCTA peekMenuContentCTA3;
        ArrayList arrayList = new ArrayList();
        if (bannerData.getStatus() != RecommenderPremierPassBannerDisplayData.PremierPassStatus.REDEEMED && isDayOf && (peekMenuContentCTA3 = peekMenuCTAContent.get("REDEEM")) != null) {
            arrayList.add(new RecommenderPremierPassBannerContent.PremierPassBannerPeekMenuOption(SubMenuType.REDEEM, peekMenuContentCTA3.getTitle(), PeptasiaIconConverter.INSTANCE.getIcon(peekMenuContentCTA3.getIcon()), getRedeemDeeplink(peekMenuContentCTA3.getDeepLink(), bannerData, null).getUrl()));
        }
        if (bannerData.getModifiableProduct() != null && (peekMenuContentCTA2 = peekMenuCTAContent.get("MODIFY")) != null) {
            if (bannerData.getModifiableProduct().getModifiableOrders().size() == 1) {
                RecommenderPremierPassBannerDisplayData.RecommenderPremierPassBannerModifiableOrder recommenderPremierPassBannerModifiableOrder = (RecommenderPremierPassBannerDisplayData.RecommenderPremierPassBannerModifiableOrder) CollectionsKt.first(bannerData.getModifiableProduct().getModifiableOrders());
                modifyDeeplink = getModifyDeeplink(peekMenuContentCTA2.getDeepLink(), recommenderPremierPassBannerModifiableOrder.getOrderId(), recommenderPremierPassBannerModifiableOrder.getOrderItemId());
            } else {
                modifyDeeplink = null;
            }
            arrayList.add(new RecommenderPremierPassBannerContent.PremierPassBannerPeekMenuOption(SubMenuType.MODIFY, peekMenuContentCTA2.getTitle(), PeptasiaIconConverter.INSTANCE.getIcon(peekMenuContentCTA2.getIcon()), modifyDeeplink));
        }
        if (!guests.isEmpty() && (peekMenuContentCTA = peekMenuCTAContent.get("SHOW_PARTY")) != null) {
            arrayList.add(new RecommenderPremierPassBannerContent.PremierPassBannerPeekMenuOption(SubMenuType.SHOW_PARTY, peekMenuContentCTA.getTitle(), PeptasiaIconConverter.INSTANCE.getIcon(peekMenuContentCTA.getIcon()), peekMenuContentCTA.getDeepLink()));
        }
        List premierBenefits2 = planData != null ? planData.getPremierBenefits() : null;
        if (premierBenefits2 != null && !premierBenefits2.isEmpty() && planData != null && (premierBenefits = planData.getPremierBenefits()) != null) {
            for (String str : premierBenefits) {
                RecommenderPremierBannerSectionContent.PeekMenuContentCTA peekMenuContentCTA4 = peekMenuCTAContent.get(str);
                if (peekMenuContentCTA4 != null) {
                    Enum[] enumArr = (Enum[]) SubMenuType.class.getEnumConstants();
                    if (enumArr == null) {
                        r4 = null;
                        break;
                    }
                    int length = enumArr.length;
                    int i = 0;
                    while (true) {
                        if (i >= length) {
                            r4 = null;
                            break;
                        }
                        r4 = enumArr[i];
                        if (StringsKt.equals(r4.name(), str, true)) {
                            break;
                        }
                        i++;
                    }
                    SubMenuType subMenuType = (SubMenuType) r4;
                    if (subMenuType != null) {
                        arrayList.add(new RecommenderPremierPassBannerContent.PremierPassBannerPeekMenuOption(subMenuType, peekMenuContentCTA4.getTitle(), PeptasiaIconConverter.INSTANCE.getIcon(peekMenuContentCTA4.getIcon()), peekMenuContentCTA4.getDeepLink()));
                    }
                }
            }
        }
        return arrayList;
    }

    private final Pair<String, Action.DeepLink> getPrimaryDeepLink(boolean isRedeemed, boolean isDayOf, boolean isDLR, RecommenderPremierBannerSectionContent contentBanner, RecommenderPremierPassBannerDisplayData bannerData, Date date) {
        if (!isRedeemed) {
            return isDayOf ? new Pair<>(contentBanner.getPrimaryCTATitle(), getRedeemDeeplink(contentBanner.getPrimaryCTADeepLink(), bannerData, date)) : new Pair<>(contentBanner.getPrimaryCTATitle(), getShowExperiencesDeeplink(contentBanner.getPrimaryCTADeepLink(), bannerData.getProductId(), date));
        }
        if (!isDayOf) {
            return new Pair<>(contentBanner.getPrimaryCTATitle(), getShowExperiencesDeeplink(contentBanner.getPrimaryCTADeepLink(), bannerData.getProductId(), date));
        }
        if (isDLR) {
            String secondaryCTATitle = contentBanner.getSecondaryCTATitle();
            String secondaryCTADeepLink = contentBanner.getSecondaryCTADeepLink();
            return new Pair<>(secondaryCTATitle, getShowExperiencesDeeplink(secondaryCTADeepLink != null ? secondaryCTADeepLink : "", bannerData.getProductId(), date));
        }
        String primaryCTATitle = contentBanner.getPrimaryCTATitle();
        String primaryCTATitle2 = contentBanner.getPrimaryCTATitle();
        return new Pair<>(primaryCTATitle, getShowExperiencesDeeplink(primaryCTATitle2 != null ? primaryCTATitle2 : "", bannerData.getProductId(), date));
    }

    private final Action.DeepLink getRedeemDeeplink(String deeplink, RecommenderPremierPassBannerDisplayData bannerData, Date date) {
        String themedString;
        if (StringsKt.contains$default(deeplink, "id", false, 2, (Object) null)) {
            themedString = StringUtils.getThemedString(deeplink, MapsKt.mapOf(TuplesKt.to("id", bannerData.getId())), this.crashHelper, "{", "}") + ";type=FASTPASS";
        } else {
            themedString = deeplink;
        }
        if (StringsKt.contains$default(themedString, "productId", false, 2, (Object) null)) {
            themedString = StringUtils.getThemedString(deeplink, MapsKt.mapOf(TuplesKt.to("productId", bannerData.getProductId())), this.crashHelper, "{", "}");
        }
        if (StringsKt.contains$default(themedString, "selectedDate", false, 2, (Object) null) && date != null) {
            DateTimeUtils dateTimeUtils = this.dateTimeUtils;
            long time = date.getTime();
            TimeZone timeZoneF = this.time.F();
            Intrinsics.checkNotNullExpressionValue(timeZoneF, "getTimeZone(...)");
            themedString = StringUtils.getThemedString(themedString, MapsKt.mapOf(TuplesKt.to("selectedDate", dateTimeUtils.formatServerDate(time, RecommenderServiceConstants.ITINERARY_DATE_FORMAT, timeZoneF))), this.crashHelper, "{", "}");
        }
        return new Action.DeepLink(themedString, (String) null, (Boolean) null, 6, (DefaultConstructorMarker) null);
    }

    private final Pair<String, Action.DeepLink> getSecondaryDeepLink(boolean isRedeemed, boolean isDayOf, RecommenderPremierBannerSectionContent contentBanner, RecommenderPremierPassBannerDisplayData bannerData, Date date) {
        if (isRedeemed || !isDayOf) {
            return null;
        }
        String secondaryCTATitle = contentBanner.getSecondaryCTATitle();
        String secondaryCTADeepLink = contentBanner.getSecondaryCTADeepLink();
        if (secondaryCTADeepLink == null) {
            secondaryCTADeepLink = "";
        }
        return new Pair<>(secondaryCTATitle, getShowExperiencesDeeplink(secondaryCTADeepLink, bannerData.getProductId(), date));
    }

    private final Action.DeepLink getShowExperiencesDeeplink(String deeplink, String productId, Date date) {
        if (StringsKt.contains$default(deeplink, "productId", false, 2, (Object) null)) {
            deeplink = StringUtils.getThemedString(deeplink, MapsKt.mapOf(TuplesKt.to("productId", productId)), this.crashHelper, "{", "}");
        }
        if (StringsKt.contains$default(deeplink, "selectedDate", false, 2, (Object) null)) {
            DateTimeUtils dateTimeUtils = this.dateTimeUtils;
            long time = date.getTime();
            TimeZone timeZoneF = this.time.F();
            Intrinsics.checkNotNullExpressionValue(timeZoneF, "getTimeZone(...)");
            deeplink = StringUtils.getThemedString(deeplink, MapsKt.mapOf(TuplesKt.to("selectedDate", dateTimeUtils.formatServerDate(time, RecommenderServiceConstants.ITINERARY_DATE_FORMAT, timeZoneF))), this.crashHelper, "{", "}");
        }
        return new Action.DeepLink(deeplink, (String) null, (Boolean) null, 6, (DefaultConstructorMarker) null);
    }

    private final LocalDateTime transformStartDate(String startDateTime) {
        LocalDateTime localDateTime;
        DateTimeFormatter dateTimeFormatterOfPattern = DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss", this.time.r());
        if (startDateTime != null && (localDateTime = LocalDateTime.parse(startDateTime, dateTimeFormatterOfPattern)) != null) {
            return localDateTime;
        }
        LocalDateTime localDateTimeNow = LocalDateTime.now();
        Intrinsics.checkNotNullExpressionValue(localDateTimeNow, "now(...)");
        return localDateTimeNow;
    }

    /* JADX WARN: Code duplicated, block: B:42:0x010f  */
    /* JADX WARN: Code duplicated, block: B:70:0x01dd  */
    /* JADX WARN: Code duplicated, block: B:73:0x01f6 A[LOOP:2: B:71:0x01f0->B:73:0x01f6, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:75:0x022b  */
    /* JADX WARN: Code duplicated, block: B:78:0x023e A[Catch: IllegalArgumentException -> 0x027c, TryCatch #0 {IllegalArgumentException -> 0x027c, blocks: (B:76:0x022d, B:78:0x023e, B:79:0x024f, B:81:0x0255), top: B:109:0x022d }] */
    /* JADX WARN: Code duplicated, block: B:81:0x0255 A[Catch: IllegalArgumentException -> 0x027c, TRY_LEAVE, TryCatch #0 {IllegalArgumentException -> 0x027c, blocks: (B:76:0x022d, B:78:0x023e, B:79:0x024f, B:81:0x0255), top: B:109:0x022d }] */
    /* JADX WARN: Code duplicated, block: B:85:0x0282  */
    /* JADX WARN: Code duplicated, block: B:88:0x028d  */
    /* JADX WARN: Code duplicated, block: B:89:0x02a6  */
    /* JADX WARN: Code duplicated, block: B:93:0x02d7  */
    /* JADX WARN: Code duplicated, block: B:96:0x02e1  */
    /* JADX WARN: Code duplicated, block: B:97:0x02ea  */
    /* JADX WARN: Code duplicated, block: B:99:0x02ee  */
    /* JADX WARN: Instruction removed from duplicated block: B:81:0x0255, please report this as an issue */
    @NotNull
    public final List<RecommenderPremierPassBannerContent> transformPremierPassBanner(@Nullable List<RecommenderPremierBannerSectionContent> premierBannersContent, @Nullable List<RecommenderPremierPassBannerDisplayData> premierPassBanners, @NotNull RecommenderGenieDay recommenderGenieDay, @NotNull Function1<? super Action.DeepLink, Unit> onPremierPassBannerTapped, @Nullable RecommenderPlanDataContent planData, @NotNull Function2<? super RecommenderTrackingContent, ? super RecommenderAnalyticsCardClickTypeInfo, Unit> analyticsTrackAction, @Nullable TextWithAccessibility todayLabel) {
        RecommenderPremierPassBannerContent recommenderPremierPassBannerContent;
        RecommenderPremierPassBannerDisplayData recommenderPremierPassBannerDisplayData;
        String parkName;
        Date date;
        TextWithAccessibility subtitle;
        TextWithAccessibility textWithAccessibility;
        Pair<String, Action.DeepLink> secondaryDeepLink;
        List<V3LinkedGuest> listInvoke;
        RecommenderPremierPassBannerDisplayData.RecommenderPremierPassBannerModifiableProduct modifiableProduct;
        ArrayList arrayList;
        ArrayList arrayList2;
        Action.DeepLink deepLink;
        MAAssetType.MAImageAsset mAImageAsset;
        Action.DeepLink deepLink2;
        List listColorList$default;
        Iterator it;
        ArrayList arrayList3;
        Object next;
        RecommenderMyDayPremierBannerStateFactory recommenderMyDayPremierBannerStateFactory = this;
        Intrinsics.checkNotNullParameter(recommenderGenieDay, "recommenderGenieDay");
        Intrinsics.checkNotNullParameter(onPremierPassBannerTapped, "onPremierPassBannerTapped");
        Function2<? super RecommenderTrackingContent, ? super RecommenderAnalyticsCardClickTypeInfo, Unit> function2 = analyticsTrackAction;
        Intrinsics.checkNotNullParameter(function2, "analyticsTrackAction");
        RecommenderEllipsisButtonAccessibilityProvider recommenderEllipsisButtonAccessibilityProvider = new RecommenderEllipsisButtonAccessibilityProvider(recommenderMyDayPremierBannerStateFactory.recommenderThemer);
        if (premierBannersContent == null) {
            return CollectionsKt.emptyList();
        }
        ArrayList arrayList4 = new ArrayList();
        int i = 0;
        for (Object obj : premierBannersContent) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            RecommenderPremierBannerSectionContent recommenderPremierBannerSectionContent = (RecommenderPremierBannerSectionContent) obj;
            if (premierPassBanners == null || (recommenderPremierPassBannerDisplayData = premierPassBanners.get(i)) == null) {
                recommenderPremierPassBannerContent = null;
            } else {
                MAAssetType.MAImageAsset mAImageAsset2 = recommenderPremierBannerSectionContent.getImageUrl().length() == 0 ? new MAAssetType.MAImageAsset(new MAImageAssetType.MAPeptasiaIcon("\uf8fe", 0.0f, (MAColorType) null, 6, (DefaultConstructorMarker) null), (MAImageCropStrategy) null, 2, (DefaultConstructorMarker) null) : new MAAssetType.MAImageAsset(new MAImageAssetType.MAImageUrl(recommenderPremierBannerSectionContent.getImageUrl(), (Integer) null, (Float) null, (MADrawableSpec) null, 14, (DefaultConstructorMarker) null), (MAImageCropStrategy) null, 2, (DefaultConstructorMarker) null);
                MAImageAssetType.MAPeptasiaIcon mAPeptasiaIcon = (MAImageAssetType.MAPeptasiaIcon) ResultKt.getData(recommenderMyDayPremierBannerStateFactory.peptasiaIconMapper.transform(recommenderPremierBannerSectionContent.getHeaderIcon()));
                MAImageAssetType.MAPeptasiaIcon mAPeptasiaIconCopy$default = mAPeptasiaIcon != null ? MAImageAssetType.MAPeptasiaIcon.copy$default(mAPeptasiaIcon, (String) null, 0.0f, new MAColorType.MAResourceColor(R.color.hyperion_slate_600), 3, (Object) null) : null;
                String ellipsesMenuButtonAccessibilityLabel = recommenderEllipsisButtonAccessibilityProvider.getEllipsesMenuButtonAccessibilityLabel();
                boolean z = recommenderPremierPassBannerDisplayData.getModifiableProduct() != null;
                String facilityId = recommenderPremierPassBannerDisplayData.getFacilityId();
                List parkHeaders = recommenderMyDayPremierBannerStateFactory.recommenderThemer.getParkHeaders();
                if (parkHeaders != null) {
                    Iterator it2 = parkHeaders.iterator();
                    do {
                        if (!it2.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it2.next();
                    } while (!Intrinsics.areEqual(((ParkHeaderData) next).getFacilityId(), facilityId));
                    ParkHeaderData parkHeaderData = (ParkHeaderData) next;
                    if (parkHeaderData == null || (parkName = parkHeaderData.getParkName()) == null) {
                        parkName = "";
                    }
                } else {
                    parkName = "";
                }
                RecommenderPremierPassBannerContent.PremierPassDisplay premierPassDisplay = new RecommenderPremierPassBannerContent.PremierPassDisplay(z, recommenderPremierPassBannerDisplayData.getProductContentId(), ellipsesMenuButtonAccessibilityLabel, parkName);
                TextWithAccessibility title = recommenderPremierBannerSectionContent.getTitle();
                TextWithAccessibility title2 = recommenderMyDayPremierBannerStateFactory.parkAppConfiguration.isDLR() ? recommenderPremierBannerSectionContent.getPeekMenuContent().getTitle() : recommenderPremierBannerSectionContent.getTitle();
                String startDateTime = recommenderPremierPassBannerDisplayData.getStartDateTime();
                if (startDateTime == null || (date = recommenderMyDayPremierBannerStateFactory.dateTimeUtils.parseServerDate(startDateTime, "yyyy-MM-dd'T'HH:mm:ss")) == null) {
                    date = new Date();
                }
                Date date2 = date;
                String arrivalTime = recommenderMyDayPremierBannerStateFactory.getArrivalTime(recommenderPremierPassBannerDisplayData.getStartDateTime(), recommenderPremierPassBannerDisplayData.isDayOf(), todayLabel);
                boolean z2 = recommenderPremierPassBannerDisplayData.getStatus() == RecommenderPremierPassBannerDisplayData.PremierPassStatus.REDEEMED;
                try {
                    if (recommenderMyDayPremierBannerStateFactory.parkAppConfiguration.isDLR() && recommenderPremierPassBannerDisplayData.isDayOf()) {
                        if (todayLabel == null) {
                            subtitle = TODAY_LABEL;
                        } else {
                            textWithAccessibility = todayLabel;
                        }
                        Pair<String, Action.DeepLink> primaryDeepLink = recommenderMyDayPremierBannerStateFactory.getPrimaryDeepLink(z2, recommenderPremierPassBannerDisplayData.isDayOf(), recommenderMyDayPremierBannerStateFactory.parkAppConfiguration.isDLR(), recommenderPremierBannerSectionContent, recommenderPremierPassBannerDisplayData, date2);
                        recommenderMyDayPremierBannerStateFactory = this;
                        secondaryDeepLink = recommenderMyDayPremierBannerStateFactory.getSecondaryDeepLink(z2, recommenderPremierPassBannerDisplayData.isDayOf(), recommenderPremierBannerSectionContent, recommenderPremierPassBannerDisplayData, date2);
                        boolean z3 = z2;
                        Map<String, RecommenderPremierBannerSectionContent.PeekMenuContentCTA> cta = recommenderPremierBannerSectionContent.getPeekMenuContent().getCta();
                        listInvoke = recommenderMyDayPremierBannerStateFactory.filterGuestsFromGuestIdsUseCase.invoke(recommenderPremierPassBannerDisplayData.getPartyGuestIds(), recommenderGenieDay.getGuests());
                        List<RecommenderPremierPassBannerContent.PremierPassBannerPeekMenuOption> peekMenuOptions = recommenderMyDayPremierBannerStateFactory.getPeekMenuOptions(cta, recommenderPremierPassBannerDisplayData, listInvoke, recommenderPremierPassBannerDisplayData.isDayOf(), planData);
                        modifiableProduct = recommenderPremierPassBannerDisplayData.getModifiableProduct();
                        if (modifiableProduct != null) {
                            List<RecommenderPremierPassBannerDisplayData.RecommenderPremierPassBannerModifiableOrder> modifiableOrders = modifiableProduct.getModifiableOrders();
                            arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(modifiableOrders, 10));
                            for (RecommenderPremierPassBannerDisplayData.RecommenderPremierPassBannerModifiableOrder recommenderPremierPassBannerModifiableOrder : modifiableOrders) {
                                arrayList3.add(new OrderDetails(recommenderPremierPassBannerModifiableOrder.getOrderId(), recommenderPremierPassBannerModifiableOrder.getOrderItemId(), recommenderPremierPassBannerModifiableOrder.getModifiableGuestIds(), ModifyState.PREMIER, recommenderMyDayPremierBannerStateFactory.guestIdToJamModifiableGuestsUseCase.invoke(recommenderPremierPassBannerModifiableOrder.getModifiableGuestIds(), listInvoke), (String) null, 32, (DefaultConstructorMarker) null));
                            }
                            arrayList = arrayList3;
                        } else {
                            arrayList = null;
                        }
                        listColorList$default = ColorUI.colorList$default(new ColorUI(recommenderPremierBannerSectionContent.getBackgroundGradient()), (String) null, 1, (Object) null);
                        if (listColorList$default != null) {
                            List list = listColorList$default;
                            arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                            it = list.iterator();
                            while (it.hasNext()) {
                                arrayList2.add(i0.m(k0.b(Color.parseColor("#" + ((String) it.next())))));
                            }
                        } else {
                            arrayList2 = null;
                        }
                        if (recommenderPremierBannerSectionContent.getBackgroundUrl().length() == 0) {
                            deepLink = null;
                            mAImageAsset = new MAAssetType.MAImageAsset(new MAImageAssetType.MAPeptasiaIcon("\uf8fe", 0.0f, (MAColorType) null, 6, (DefaultConstructorMarker) null), (MAImageCropStrategy) null, 2, (DefaultConstructorMarker) null);
                        } else {
                            deepLink = null;
                            mAImageAsset = new MAAssetType.MAImageAsset(new MAImageAssetType.MAImageUrl(recommenderPremierBannerSectionContent.getBackgroundUrl(), (Integer) null, (Float) null, (MADrawableSpec) null, 14, (DefaultConstructorMarker) null), (MAImageCropStrategy) null, 2, (DefaultConstructorMarker) null);
                        }
                        String strName = recommenderPremierPassBannerDisplayData.getStatus().name();
                        TextWithAccessibility headerText = recommenderPremierBannerSectionContent.getHeaderText();
                        String str = (String) primaryDeepLink.getFirst();
                        String str2 = str != null ? str : "";
                        Action.DeepLink deepLink3 = (Action.DeepLink) primaryDeepLink.getSecond();
                        if (secondaryDeepLink != null) {
                            deepLink2 = (String) secondaryDeepLink.getFirst();
                        } else {
                            deepLink2 = deepLink;
                        }
                        if (secondaryDeepLink != null) {
                            deepLink = (Action.DeepLink) secondaryDeepLink.getSecond();
                        }
                        recommenderPremierPassBannerContent = new RecommenderPremierPassBannerContent(strName, mAImageAsset, arrayList2, headerText, mAPeptasiaIconCopy$default, title, textWithAccessibility, arrivalTime, str2, deepLink3, deepLink2, deepLink, onPremierPassBannerTapped, title2, date2, mAImageAsset2, listInvoke, z3, premierPassDisplay, function2, arrayList, peekMenuOptions);
                    } else {
                        subtitle = recommenderPremierBannerSectionContent.getSubtitle();
                    }
                    listColorList$default = ColorUI.colorList$default(new ColorUI(recommenderPremierBannerSectionContent.getBackgroundGradient()), (String) null, 1, (Object) null);
                    if (listColorList$default != null) {
                        List list2 = listColorList$default;
                        arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
                        it = list2.iterator();
                        while (it.hasNext()) {
                            arrayList2.add(i0.m(k0.b(Color.parseColor("#" + ((String) it.next())))));
                        }
                    } else {
                        arrayList2 = null;
                    }
                } catch (IllegalArgumentException e) {
                    recommenderMyDayPremierBannerStateFactory.crashHelper.recordHandledException(e);
                }
                textWithAccessibility = subtitle;
                Pair<String, Action.DeepLink> primaryDeepLink2 = recommenderMyDayPremierBannerStateFactory.getPrimaryDeepLink(z2, recommenderPremierPassBannerDisplayData.isDayOf(), recommenderMyDayPremierBannerStateFactory.parkAppConfiguration.isDLR(), recommenderPremierBannerSectionContent, recommenderPremierPassBannerDisplayData, date2);
                recommenderMyDayPremierBannerStateFactory = this;
                secondaryDeepLink = recommenderMyDayPremierBannerStateFactory.getSecondaryDeepLink(z2, recommenderPremierPassBannerDisplayData.isDayOf(), recommenderPremierBannerSectionContent, recommenderPremierPassBannerDisplayData, date2);
                boolean z4 = z2;
                Map<String, RecommenderPremierBannerSectionContent.PeekMenuContentCTA> cta2 = recommenderPremierBannerSectionContent.getPeekMenuContent().getCta();
                listInvoke = recommenderMyDayPremierBannerStateFactory.filterGuestsFromGuestIdsUseCase.invoke(recommenderPremierPassBannerDisplayData.getPartyGuestIds(), recommenderGenieDay.getGuests());
                List<RecommenderPremierPassBannerContent.PremierPassBannerPeekMenuOption> peekMenuOptions2 = recommenderMyDayPremierBannerStateFactory.getPeekMenuOptions(cta2, recommenderPremierPassBannerDisplayData, listInvoke, recommenderPremierPassBannerDisplayData.isDayOf(), planData);
                modifiableProduct = recommenderPremierPassBannerDisplayData.getModifiableProduct();
                if (modifiableProduct != null) {
                    List<RecommenderPremierPassBannerDisplayData.RecommenderPremierPassBannerModifiableOrder> modifiableOrders2 = modifiableProduct.getModifiableOrders();
                    arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(modifiableOrders2, 10));
                    while (r0.hasNext()) {
                        arrayList3.add(new OrderDetails(recommenderPremierPassBannerModifiableOrder.getOrderId(), recommenderPremierPassBannerModifiableOrder.getOrderItemId(), recommenderPremierPassBannerModifiableOrder.getModifiableGuestIds(), ModifyState.PREMIER, recommenderMyDayPremierBannerStateFactory.guestIdToJamModifiableGuestsUseCase.invoke(recommenderPremierPassBannerModifiableOrder.getModifiableGuestIds(), listInvoke), (String) null, 32, (DefaultConstructorMarker) null));
                    }
                    arrayList = arrayList3;
                } else {
                    arrayList = null;
                }
                if (recommenderPremierBannerSectionContent.getBackgroundUrl().length() == 0) {
                    deepLink = null;
                    mAImageAsset = new MAAssetType.MAImageAsset(new MAImageAssetType.MAPeptasiaIcon("\uf8fe", 0.0f, (MAColorType) null, 6, (DefaultConstructorMarker) null), (MAImageCropStrategy) null, 2, (DefaultConstructorMarker) null);
                } else {
                    deepLink = null;
                    mAImageAsset = new MAAssetType.MAImageAsset(new MAImageAssetType.MAImageUrl(recommenderPremierBannerSectionContent.getBackgroundUrl(), (Integer) null, (Float) null, (MADrawableSpec) null, 14, (DefaultConstructorMarker) null), (MAImageCropStrategy) null, 2, (DefaultConstructorMarker) null);
                }
                String strName2 = recommenderPremierPassBannerDisplayData.getStatus().name();
                TextWithAccessibility headerText2 = recommenderPremierBannerSectionContent.getHeaderText();
                String str3 = (String) primaryDeepLink2.getFirst();
                if (str3 != null) {
                }
                Action.DeepLink deepLink4 = (Action.DeepLink) primaryDeepLink2.getSecond();
                if (secondaryDeepLink != null) {
                    deepLink2 = (String) secondaryDeepLink.getFirst();
                } else {
                    deepLink2 = deepLink;
                }
                if (secondaryDeepLink != null) {
                    deepLink = (Action.DeepLink) secondaryDeepLink.getSecond();
                }
                recommenderPremierPassBannerContent = new RecommenderPremierPassBannerContent(strName2, mAImageAsset, arrayList2, headerText2, mAPeptasiaIconCopy$default, title, textWithAccessibility, arrivalTime, str2, deepLink4, deepLink2, deepLink, onPremierPassBannerTapped, title2, date2, mAImageAsset2, listInvoke, z4, premierPassDisplay, function2, arrayList, peekMenuOptions2);
            }
            if (recommenderPremierPassBannerContent != null) {
                arrayList4.add(recommenderPremierPassBannerContent);
            }
            function2 = analyticsTrackAction;
            recommenderEllipsisButtonAccessibilityProvider = recommenderEllipsisButtonAccessibilityProvider;
            arrayList4 = arrayList4;
            i = i2;
        }
        return arrayList4;
    }
}
