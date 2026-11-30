package com.disney.wdpro.recommender.core.manager.dashboard.modules.passes.post_purchase.factory;

import android.graphics.Bitmap;
import android.graphics.drawable.GradientDrawable;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.commons.utils.a;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.facility.model.DynamicAnalytics;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.ma.support.core.configuration.MAParkAppConfiguration;
import com.disney.wdpro.recommender.cms.database.dto.model.ItineraryParkHeaderData;
import com.disney.wdpro.recommender.cms.database.dto.model.PremierCommonData;
import com.disney.wdpro.recommender.cms.passes.post_purchase.RecommenderPostPurchaseBannerContent;
import com.disney.wdpro.recommender.core.RecommenderConstants;
import com.disney.wdpro.recommender.core.analytics.itinerary.passes.RecommenderPostPurchaseAnalyticsHelper;
import com.disney.wdpro.recommender.core.manager.dashboard.modules.genieplusoffer.RecommenderGenieOfferCardColors;
import com.disney.wdpro.recommender.core.manager.dashboard.modules.passes.post_purchase.RecommenderPostPurchasePassModule;
import com.disney.wdpro.recommender.core.manager.dashboard.modules.passes.post_purchase.RecommenderPostPurchasePassesContainerModule;
import com.disney.wdpro.recommender.core.themer.RecommenderThemer;
import com.disney.wdpro.recommender.domain.home_banner.MultiPassHomeBannerData;
import com.disney.wdpro.recommender.domain.home_banner.RecommenderMultiPassHomeBannerDisplayData;
import com.disney.wdpro.recommender.domain.home_banner.RecommenderPremierPassHomeBannerDisplayData;
import com.disney.wdpro.recommender.domain.lightning_lane_banners.RecommenderGetFacilityParkIDFromProductContentIdUseCase;
import com.disney.wdpro.recommender.services.model.DateTimeUtils;
import com.disney.wdpro.recommender.services.model.StringUtils;
import com.disney.wdpro.recommender.services.utils.IDateTimeUtils;
import com.disney.wdpro.support.dashboard.Action;
import com.disney.wdpro.support.dashboard.CTA;
import com.disney.wdpro.support.dashboard.CardItem;
import com.disney.wdpro.support.dashboard.ImageDefinition;
import com.disney.wdpro.support.dashboard.ImageType;
import com.disney.wdpro.support.dashboard.Text;
import com.disney.wdpro.support.dashboard.TextStyle;
import com.disney.wdpro.support.flex.ColorUI;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TimeZone;
import javax.inject.Inject;
import javax.inject.Named;
import javax.inject.Provider;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\b\u0007\u0018\u0000 @2\u00020\u0001:\u0001@BY\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u000e\b\u0001\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012¢\u0006\u0004\b\u0015\u0010\u0016J5\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0018\u001a\u00020\u00172\b\u0010\u0019\u001a\u0004\u0018\u00010\u00132\b\u0010\u001a\u001a\u0004\u0018\u00010\u00132\b\u0010\u001b\u001a\u0004\u0018\u00010\u0013H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ)\u0010\"\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020\u00172\u0006\u0010!\u001a\u00020 2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0013H\u0002¢\u0006\u0004\b\"\u0010#J+\u0010'\u001a\u00020\u00132\u0006\u0010$\u001a\u00020\u00132\b\u0010%\u001a\u0004\u0018\u00010\u00132\b\u0010&\u001a\u0004\u0018\u00010\u0013H\u0002¢\u0006\u0004\b'\u0010(J#\u0010+\u001a\u00020\u00132\b\u0010)\u001a\u0004\u0018\u00010\u00132\b\u0010*\u001a\u0004\u0018\u00010\u0013H\u0002¢\u0006\u0004\b+\u0010,J\u0017\u0010-\u001a\u00020\u00132\u0006\u0010%\u001a\u00020\u0013H\u0002¢\u0006\u0004\b-\u0010.JA\u00105\u001a\u0004\u0018\u0001042\b\u00100\u001a\u0004\u0018\u00010/2\b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\b\u0010\u001f\u001a\u0004\u0018\u00010\u00172\b\u00102\u001a\u0004\u0018\u0001012\b\u00103\u001a\u0004\u0018\u00010 ¢\u0006\u0004\b5\u00106R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u00107R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u00108R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u00109R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010:R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010;R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010<R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010=R\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010>R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010?¨\u0006A"}, d2 = {"Lcom/disney/wdpro/recommender/core/manager/dashboard/modules/passes/post_purchase/factory/RecommenderPostPurchaseCardsFactory;", "", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "Lcom/disney/wdpro/commons/utils/a;", "appVersionUtils", "Lcom/disney/wdpro/recommender/core/utils/DateTimeUtils;", "dateTimeUtils", "Lcom/disney/wdpro/commons/x;", "time", "Lcom/disney/wdpro/recommender/core/analytics/itinerary/passes/RecommenderPostPurchaseAnalyticsHelper;", "postPurchaseAnalyticsHelper", "Lcom/disney/wdpro/ma/support/core/configuration/MAParkAppConfiguration;", "parkAppConfiguration", "Lcom/disney/wdpro/recommender/domain/lightning_lane_banners/RecommenderGetFacilityParkIDFromProductContentIdUseCase;", "getFacilityParkIDFromProductContentIdUseCase", "Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;", "recommenderThemer", "Ljavax/inject/Provider;", "", "localizedTodayLabelProvider", "<init>", "(Lcom/disney/wdpro/analytics/o;Lcom/disney/wdpro/commons/utils/a;Lcom/disney/wdpro/recommender/core/utils/DateTimeUtils;Lcom/disney/wdpro/commons/x;Lcom/disney/wdpro/recommender/core/analytics/itinerary/passes/RecommenderPostPurchaseAnalyticsHelper;Lcom/disney/wdpro/ma/support/core/configuration/MAParkAppConfiguration;Lcom/disney/wdpro/recommender/domain/lightning_lane_banners/RecommenderGetFacilityParkIDFromProductContentIdUseCase;Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;Ljavax/inject/Provider;)V", "Lcom/disney/wdpro/recommender/cms/passes/post_purchase/RecommenderPostPurchaseBannerContent;", "multiPassContent", "multiPassDate", "multiPassProductId", "analyticsListValue", "Lcom/disney/wdpro/recommender/core/manager/dashboard/modules/passes/post_purchase/RecommenderPostPurchasePassModule;", "createMultiPassBanner", "(Lcom/disney/wdpro/recommender/cms/passes/post_purchase/RecommenderPostPurchaseBannerContent;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/disney/wdpro/recommender/core/manager/dashboard/modules/passes/post_purchase/RecommenderPostPurchasePassModule;", "premierPassContent", "Lcom/disney/wdpro/recommender/domain/home_banner/RecommenderPremierPassHomeBannerDisplayData;", "premierResponse", "createPremierBanner", "(Lcom/disney/wdpro/recommender/cms/passes/post_purchase/RecommenderPostPurchaseBannerContent;Lcom/disney/wdpro/recommender/domain/home_banner/RecommenderPremierPassHomeBannerDisplayData;Ljava/lang/String;)Lcom/disney/wdpro/recommender/core/manager/dashboard/modules/passes/post_purchase/RecommenderPostPurchasePassModule;", "deepLink", "date", "productID", "mapDeeplink", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "imageAccessibility", "titleAccessibility", "createCardAccessibility", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "getFormattedDate", "(Ljava/lang/String;)Ljava/lang/String;", "Lcom/disney/wdpro/recommender/cms/database/dto/model/PremierCommonData$HomeScreenTitle;", "homeScreenTitleContent", "Lcom/disney/wdpro/recommender/domain/home_banner/RecommenderMultiPassHomeBannerDisplayData;", "multiPassHomeBannerResponse", "premierPassHomeBannerResponse", "Lcom/disney/wdpro/recommender/core/manager/dashboard/modules/passes/post_purchase/RecommenderPostPurchasePassesContainerModule;", "getPostPurchaseContainer", "(Lcom/disney/wdpro/recommender/cms/database/dto/model/PremierCommonData$HomeScreenTitle;Lcom/disney/wdpro/recommender/cms/passes/post_purchase/RecommenderPostPurchaseBannerContent;Lcom/disney/wdpro/recommender/cms/passes/post_purchase/RecommenderPostPurchaseBannerContent;Lcom/disney/wdpro/recommender/domain/home_banner/RecommenderMultiPassHomeBannerDisplayData;Lcom/disney/wdpro/recommender/domain/home_banner/RecommenderPremierPassHomeBannerDisplayData;)Lcom/disney/wdpro/recommender/core/manager/dashboard/modules/passes/post_purchase/RecommenderPostPurchasePassesContainerModule;", "Lcom/disney/wdpro/analytics/o;", "Lcom/disney/wdpro/commons/utils/a;", "Lcom/disney/wdpro/recommender/core/utils/DateTimeUtils;", "Lcom/disney/wdpro/commons/x;", "Lcom/disney/wdpro/recommender/core/analytics/itinerary/passes/RecommenderPostPurchaseAnalyticsHelper;", "Lcom/disney/wdpro/ma/support/core/configuration/MAParkAppConfiguration;", "Lcom/disney/wdpro/recommender/domain/lightning_lane_banners/RecommenderGetFacilityParkIDFromProductContentIdUseCase;", "Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;", "Ljavax/inject/Provider;", "Companion", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRecommenderPostPurchaseCardsFactory.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RecommenderPostPurchaseCardsFactory.kt\ncom/disney/wdpro/recommender/core/manager/dashboard/modules/passes/post_purchase/factory/RecommenderPostPurchaseCardsFactory\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,478:1\n1#2:479\n*E\n"})
public final class RecommenderPostPurchaseCardsFactory {

    @NotNull
    private static final String PARK_TEMPLATE = "park";

    @NotNull
    private final a appVersionUtils;

    @NotNull
    private final o crashHelper;

    @NotNull
    private final DateTimeUtils dateTimeUtils;

    @NotNull
    private final RecommenderGetFacilityParkIDFromProductContentIdUseCase getFacilityParkIDFromProductContentIdUseCase;

    @NotNull
    private final Provider<String> localizedTodayLabelProvider;

    @NotNull
    private final MAParkAppConfiguration parkAppConfiguration;

    @NotNull
    private final RecommenderPostPurchaseAnalyticsHelper postPurchaseAnalyticsHelper;

    @NotNull
    private final RecommenderThemer recommenderThemer;

    @NotNull
    private final x time;
    public static final int $stable = 8;

    @Inject
    public RecommenderPostPurchaseCardsFactory(@NotNull o oVar, @NotNull a aVar, @NotNull DateTimeUtils dateTimeUtils, @NotNull x xVar, @NotNull RecommenderPostPurchaseAnalyticsHelper recommenderPostPurchaseAnalyticsHelper, @NotNull MAParkAppConfiguration mAParkAppConfiguration, @NotNull RecommenderGetFacilityParkIDFromProductContentIdUseCase recommenderGetFacilityParkIDFromProductContentIdUseCase, @NotNull RecommenderThemer recommenderThemer, @Named("LocalizedTodayLabel") @NotNull Provider<String> provider) {
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        Intrinsics.checkNotNullParameter(aVar, "appVersionUtils");
        Intrinsics.checkNotNullParameter(dateTimeUtils, "dateTimeUtils");
        Intrinsics.checkNotNullParameter(xVar, "time");
        Intrinsics.checkNotNullParameter(recommenderPostPurchaseAnalyticsHelper, "postPurchaseAnalyticsHelper");
        Intrinsics.checkNotNullParameter(mAParkAppConfiguration, "parkAppConfiguration");
        Intrinsics.checkNotNullParameter(recommenderGetFacilityParkIDFromProductContentIdUseCase, "getFacilityParkIDFromProductContentIdUseCase");
        Intrinsics.checkNotNullParameter(recommenderThemer, "recommenderThemer");
        Intrinsics.checkNotNullParameter(provider, "localizedTodayLabelProvider");
        this.crashHelper = oVar;
        this.appVersionUtils = aVar;
        this.dateTimeUtils = dateTimeUtils;
        this.time = xVar;
        this.postPurchaseAnalyticsHelper = recommenderPostPurchaseAnalyticsHelper;
        this.parkAppConfiguration = mAParkAppConfiguration;
        this.getFacilityParkIDFromProductContentIdUseCase = recommenderGetFacilityParkIDFromProductContentIdUseCase;
        this.recommenderThemer = recommenderThemer;
        this.localizedTodayLabelProvider = provider;
    }

    private final String createCardAccessibility(String imageAccessibility, String titleAccessibility) {
        return CollectionsKt.joinToString$default(CollectionsKt.listOfNotNull(new String[]{imageAccessibility, titleAccessibility}), ", ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x002a  */
    /* JADX WARN: Code duplicated, block: B:35:0x008e  */
    /* JADX WARN: Code duplicated, block: B:44:0x00b2  */
    private final RecommenderPostPurchasePassModule createMultiPassBanner(RecommenderPostPurchaseBannerContent multiPassContent, String multiPassDate, String multiPassProductId, String analyticsListValue) {
        String formattedDate;
        String parkName;
        String str;
        String str2;
        ColorUI colorUI;
        ColorUI colorUI2;
        CTA cta;
        ColorUI colorUI3;
        CTA cta2;
        Text text;
        Text text2;
        String text3;
        String accessibilityText;
        String text4;
        String accessibilityText2;
        String text5;
        if (multiPassDate == null || (formattedDate = getFormattedDate(multiPassDate)) == null) {
            formattedDate = "";
        }
        String strInvoke = this.getFacilityParkIDFromProductContentIdUseCase.invoke(multiPassProductId);
        String text6 = null;
        if (strInvoke == null) {
            parkName = "";
        } else {
            ItineraryParkHeaderData itineraryParkHeader = this.recommenderThemer.getItineraryParkHeader(strInvoke);
            parkName = itineraryParkHeader != null ? itineraryParkHeader.getParkName() : null;
            if (parkName == null) {
                parkName = "";
            }
        }
        TextWithAccessibility title = multiPassContent.getTitle();
        String themedString = (title == null || (text5 = title.getText()) == null) ? null : StringUtils.getThemedString(text5, MapsKt.mapOf(TuplesKt.to("park", parkName)), this.crashHelper, StringUtils.LEFT_BRACE, StringUtils.RIGHT_BRACE);
        TextWithAccessibility title2 = multiPassContent.getTitle();
        String themedString2 = (title2 == null || (accessibilityText2 = title2.getAccessibilityText()) == null) ? null : StringUtils.getThemedString(accessibilityText2, MapsKt.mapOf(TuplesKt.to("park", parkName)), this.crashHelper, StringUtils.LEFT_BRACE, StringUtils.RIGHT_BRACE);
        TextWithAccessibility subtitle = multiPassContent.getSubtitle();
        if (subtitle == null || (text4 = subtitle.getText()) == null) {
            str = "";
        } else {
            String str3 = text4 + RecommenderConstants.SPACE + formattedDate;
            if (str3 == null) {
                str = "";
            } else {
                str = str3;
            }
        }
        TextWithAccessibility subtitle2 = multiPassContent.getSubtitle();
        if (subtitle2 == null || (accessibilityText = subtitle2.getAccessibilityText()) == null) {
            str2 = "";
        } else {
            String str4 = accessibilityText + RecommenderConstants.SPACE + formattedDate;
            if (str4 == null) {
                str2 = "";
            } else {
                str2 = str4;
            }
        }
        try {
            colorUI = new ColorUI(multiPassContent.getBackgroundGradient());
        } catch (IllegalArgumentException e) {
            this.crashHelper.recordHandledException(e);
            colorUI = null;
        }
        String id = CardItem.Template.SHOWCASE_LARGE_VARIANT1.getId();
        RecommenderPostPurchaseBannerContent.PostPurchaseBannerCTA primaryCTA = multiPassContent.getPrimaryCTA();
        if (primaryCTA != null) {
            try {
                colorUI2 = new ColorUI(primaryCTA.getTextColor());
            } catch (IllegalArgumentException e2) {
                this.crashHelper.recordHandledException(e2);
                colorUI2 = new ColorUI("1994D7");
            }
            ColorUI colorUI4 = colorUI2;
            Map<String, String> mapBuildDashboardCardAnalyticsMap = this.postPurchaseAnalyticsHelper.buildDashboardCardAnalyticsMap(primaryCTA.getText(), "com.disney.dashboard.module.lightninglaneoffer", null, "PrimaryCTA", "Lightning Lane Purchase", analyticsListValue, id);
            String strMapDeeplink = mapDeeplink(primaryCTA.getDeeplink(), multiPassDate, multiPassProductId);
            Text text7 = new Text(primaryCTA.getText(), (String) null, (TextStyle) null, (String) null, (ColorUI) null, colorUI4, 30, (DefaultConstructorMarker) null);
            Action.DeepLink deepLink = new Action.DeepLink(strMapDeeplink, (String) null, (Boolean) null, 6, (DefaultConstructorMarker) null);
            String backgroundColor = primaryCTA.getBackgroundColor();
            if (backgroundColor == null) {
                backgroundColor = "FFFFFF";
            }
            String str5 = backgroundColor;
            String borderColor = primaryCTA.getBorderColor();
            cta = new CTA(text7, deepLink, mapBuildDashboardCardAnalyticsMap, (String) null, (String) null, false, "0079BC", str5, borderColor == null ? "1994D7" : borderColor, "FFFFFF", "0079BC", "FFFFFF", "798E99", "445763", RecommenderGenieOfferCardColors.COLOR_DISNEY_BLACK, (DynamicAnalytics) null, (Set) null, 98360, (DefaultConstructorMarker) null);
        } else {
            cta = null;
        }
        RecommenderPostPurchaseBannerContent.PostPurchaseBannerCTA secondaryCTA = multiPassContent.getSecondaryCTA();
        if (secondaryCTA != null) {
            try {
                colorUI3 = new ColorUI(secondaryCTA.getTextColor());
            } catch (IllegalArgumentException e3) {
                this.crashHelper.recordHandledException(e3);
                colorUI3 = new ColorUI("1994D7");
            }
            cta2 = new CTA(new Text(secondaryCTA.getText(), (String) null, (TextStyle) null, (String) null, (ColorUI) null, colorUI3, 30, (DefaultConstructorMarker) null), new Action.DeepLink(mapDeeplink(secondaryCTA.getDeeplink(), multiPassDate, multiPassProductId), (String) null, (Boolean) null, 6, (DefaultConstructorMarker) null), this.postPurchaseAnalyticsHelper.buildDashboardCardAnalyticsMap(secondaryCTA.getText(), "com.disney.dashboard.module.lightninglaneoffer", null, "SecondaryCTA", "Lightning Lane Purchase", analyticsListValue, id), (String) null, (String) null, false, "0079BC", secondaryCTA.getBackgroundColor(), secondaryCTA.getBorderColor(), (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (DynamicAnalytics) null, (Set) null, 130616, (DefaultConstructorMarker) null);
        } else {
            cta2 = null;
        }
        String strCreateCardAccessibility = createCardAccessibility(multiPassContent.getImageAccessibility(), themedString2);
        TextWithAccessibility description = multiPassContent.getDescription();
        String str6 = (description == null || (text3 = description.getText()) == null) ? "" : text3;
        ColorUI colorUI5 = new ColorUI("00233C");
        TextWithAccessibility description2 = multiPassContent.getDescription();
        Text text8 = new Text(str6, description2 != null ? description2.getAccessibilityText() : null, (TextStyle) null, (String) null, (ColorUI) null, colorUI5, 28, (DefaultConstructorMarker) null);
        Text text9 = new Text(themedString == null ? "" : themedString, themedString2 == null ? "" : themedString2, (TextStyle) null, (String) null, (ColorUI) null, new ColorUI("00233C"), 28, (DefaultConstructorMarker) null);
        Text text10 = new Text(str, str2, (TextStyle) null, (String) null, (ColorUI) null, new ColorUI("00233C"), 28, (DefaultConstructorMarker) null);
        String image = multiPassContent.getImage();
        ImageType imageType = ImageType.STATIC;
        ImageDefinition imageDefinition = new ImageDefinition(image, imageType, (String) null, (Integer) null, (String) null, (String) null, (Integer) null, (String) null, (String) null, 0, (Bitmap) null, (String) null, 4092, (DefaultConstructorMarker) null);
        String backgroundImage = multiPassContent.getBackgroundImage();
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
        String str7 = "PrimaryCTA:" + ((cta == null || (text2 = cta.getText()) == null) ? null : text2.getText());
        if (cta2 != null && (text = cta2.getText()) != null) {
            text6 = text.getText();
        }
        return new RecommenderPostPurchasePassModule(text8, text9, text10, imageDefinition, colorUI, orientation, backgroundImage, imageType, strCreateCardAccessibility, null, null, "Dashboard", "Lightning Lane Purchase", "com.disney.dashboard.module.lightninglaneoffer", cta, null, null, null, str7, null, cta2, null, null, null, "SecondaryCTA:" + text6, null, 48989696, null);
    }

    /* JADX WARN: Code duplicated, block: B:24:0x005d  */
    private final RecommenderPostPurchasePassModule createPremierBanner(RecommenderPostPurchaseBannerContent premierPassContent, RecommenderPremierPassHomeBannerDisplayData premierResponse, String analyticsListValue) {
        String parkName;
        String str;
        String str2;
        ColorUI colorUI;
        ColorUI colorUI2;
        CTA cta;
        ColorUI colorUI3;
        CTA cta2;
        Text text;
        Text text2;
        String text3;
        String accessibilityText;
        String text4;
        String accessibilityText2;
        String text5;
        String str3 = (String) CollectionsKt.firstOrNull(premierResponse.getDatesWithPremierPass());
        RecommenderPremierPassHomeBannerDisplayData.RecommenderClosestPremierPass recommenderClosestPremierPass = (RecommenderPremierPassHomeBannerDisplayData.RecommenderClosestPremierPass) CollectionsKt.firstOrNull(premierResponse.getClosestPremierPasses());
        String text6 = null;
        String productId = recommenderClosestPremierPass != null ? recommenderClosestPremierPass.getProductId() : null;
        RecommenderPremierPassHomeBannerDisplayData.RecommenderClosestPremierPass recommenderClosestPremierPass2 = (RecommenderPremierPassHomeBannerDisplayData.RecommenderClosestPremierPass) CollectionsKt.firstOrNull(premierResponse.getClosestPremierPasses());
        RecommenderPremierPassHomeBannerDisplayData.ProductContentId productContentId = recommenderClosestPremierPass2 != null ? recommenderClosestPremierPass2.getProductContentId() : null;
        String formattedDate = str3 != null ? getFormattedDate(str3) : null;
        String strInvoke = this.getFacilityParkIDFromProductContentIdUseCase.invoke(productContentId != null ? productContentId.name() : null);
        if (strInvoke == null) {
            parkName = "";
        } else {
            ItineraryParkHeaderData itineraryParkHeader = this.recommenderThemer.getItineraryParkHeader(strInvoke);
            parkName = itineraryParkHeader != null ? itineraryParkHeader.getParkName() : null;
            if (parkName == null) {
                parkName = "";
            }
        }
        TextWithAccessibility subtitle = premierPassContent.getSubtitle();
        if (subtitle == null || (text5 = subtitle.getText()) == null) {
            str = null;
        } else {
            str = text5 + RecommenderConstants.SPACE + formattedDate;
        }
        TextWithAccessibility subtitle2 = premierPassContent.getSubtitle();
        if (subtitle2 == null || (accessibilityText2 = subtitle2.getAccessibilityText()) == null) {
            str2 = null;
        } else {
            str2 = accessibilityText2 + RecommenderConstants.SPACE + formattedDate;
        }
        TextWithAccessibility title = premierPassContent.getTitle();
        String themedString = (title == null || (text4 = title.getText()) == null) ? null : StringUtils.getThemedString(text4, MapsKt.mapOf(TuplesKt.to("park", parkName)), this.crashHelper, StringUtils.LEFT_BRACE, StringUtils.RIGHT_BRACE);
        TextWithAccessibility title2 = premierPassContent.getTitle();
        String themedString2 = (title2 == null || (accessibilityText = title2.getAccessibilityText()) == null) ? null : StringUtils.getThemedString(accessibilityText, MapsKt.mapOf(TuplesKt.to("park", parkName)), this.crashHelper, StringUtils.LEFT_BRACE, StringUtils.RIGHT_BRACE);
        try {
            colorUI = new ColorUI(premierPassContent.getBackgroundGradient());
        } catch (IllegalArgumentException e) {
            this.crashHelper.recordHandledException(e);
            colorUI = null;
        }
        String id = CardItem.Template.SHOWCASE_LARGE_VARIANT1.getId();
        RecommenderPostPurchaseBannerContent.PostPurchaseBannerCTA primaryCTA = premierPassContent.getPrimaryCTA();
        if (primaryCTA != null) {
            try {
                colorUI2 = new ColorUI(primaryCTA.getTextColor());
            } catch (IllegalArgumentException e2) {
                this.crashHelper.recordHandledException(e2);
                colorUI2 = new ColorUI("1994D7");
            }
            ColorUI colorUI4 = colorUI2;
            String strMapDeeplink = mapDeeplink(primaryCTA.getDeeplink(), str3, productId);
            Map<String, String> mapBuildDashboardCardAnalyticsMap = this.postPurchaseAnalyticsHelper.buildDashboardCardAnalyticsMap(primaryCTA.getText(), "com.disney.dashboard.module.lightninglaneoffer", null, "PrimaryCTA", "Lightning Lane Purchase", analyticsListValue, id);
            Text text7 = new Text(primaryCTA.getText(), (String) null, (TextStyle) null, (String) null, (ColorUI) null, colorUI4, 30, (DefaultConstructorMarker) null);
            Action.DeepLink deepLink = new Action.DeepLink(strMapDeeplink, (String) null, (Boolean) null, 6, (DefaultConstructorMarker) null);
            String backgroundColor = primaryCTA.getBackgroundColor();
            if (backgroundColor == null) {
                backgroundColor = "FFFFFF";
            }
            String str4 = backgroundColor;
            String borderColor = primaryCTA.getBorderColor();
            cta = new CTA(text7, deepLink, mapBuildDashboardCardAnalyticsMap, (String) null, (String) null, false, "0079BC", str4, borderColor == null ? "1994D7" : borderColor, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (DynamicAnalytics) null, (Set) null, 130616, (DefaultConstructorMarker) null);
        } else {
            cta = null;
        }
        RecommenderPostPurchaseBannerContent.PostPurchaseBannerCTA secondaryCTA = premierPassContent.getSecondaryCTA();
        if (secondaryCTA != null) {
            try {
                colorUI3 = new ColorUI(secondaryCTA.getTextColor());
            } catch (IllegalArgumentException e3) {
                this.crashHelper.recordHandledException(e3);
                colorUI3 = new ColorUI("1994D7");
            }
            cta2 = new CTA(new Text(secondaryCTA.getText(), (String) null, (TextStyle) null, (String) null, (ColorUI) null, colorUI3, 30, (DefaultConstructorMarker) null), new Action.DeepLink(mapDeeplink(secondaryCTA.getDeeplink(), str3, productId), (String) null, (Boolean) null, 6, (DefaultConstructorMarker) null), this.postPurchaseAnalyticsHelper.buildDashboardCardAnalyticsMap(secondaryCTA.getText(), "com.disney.dashboard.module.lightninglaneoffer", null, "SecondaryCTA", "Lightning Lane Purchase", analyticsListValue, id), (String) null, (String) null, false, "0079BC", secondaryCTA.getBackgroundColor(), secondaryCTA.getBorderColor(), (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (DynamicAnalytics) null, (Set) null, 130616, (DefaultConstructorMarker) null);
        } else {
            cta2 = null;
        }
        String strCreateCardAccessibility = createCardAccessibility(premierPassContent.getImageAccessibility(), themedString2);
        TextWithAccessibility description = premierPassContent.getDescription();
        Text text8 = new Text((description == null || (text3 = description.getText()) == null) ? "" : text3, (String) null, (TextStyle) null, (String) null, (ColorUI) null, new ColorUI("00233C"), 30, (DefaultConstructorMarker) null);
        Text text9 = new Text(themedString == null ? "" : themedString, themedString2, (TextStyle) null, (String) null, (ColorUI) null, new ColorUI("00233C"), 28, (DefaultConstructorMarker) null);
        Text text10 = new Text(str == null ? "" : str, str2, (TextStyle) null, (String) null, (ColorUI) null, new ColorUI("00233C"), 28, (DefaultConstructorMarker) null);
        String image = premierPassContent.getImage();
        ImageType imageType = ImageType.STATIC;
        ImageDefinition imageDefinition = new ImageDefinition(image, imageType, (String) null, (Integer) null, (String) null, (String) null, (Integer) null, (String) null, (String) null, 0, (Bitmap) null, (String) null, 4092, (DefaultConstructorMarker) null);
        String backgroundImage = premierPassContent.getBackgroundImage();
        ColorUI colorUI5 = colorUI;
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.LEFT_RIGHT;
        String str5 = "PrimaryCTA:" + ((cta == null || (text2 = cta.getText()) == null) ? null : text2.getText());
        if (cta2 != null && (text = cta2.getText()) != null) {
            text6 = text.getText();
        }
        return new RecommenderPostPurchasePassModule(text8, text9, text10, imageDefinition, colorUI5, orientation, backgroundImage, imageType, strCreateCardAccessibility, null, null, "Dashboard", "Lightning Lane Purchase", "com.disney.dashboard.module.lightninglaneoffer", cta, null, null, null, str5, null, cta2, null, null, null, "SecondaryCTA:" + text6, null, 48989696, null);
    }

    private final String getFormattedDate(String date) {
        Date serverDate$default = IDateTimeUtils.parseServerDate$default(this.dateTimeUtils, date, (String) null, 2, (Object) null);
        if (!this.time.L(serverDate$default.getTime())) {
            DateTimeUtils dateTimeUtils = this.dateTimeUtils;
            long time = serverDate$default.getTime();
            TimeZone timeZoneF = this.time.F();
            Intrinsics.checkNotNullExpressionValue(timeZoneF, "getTimeZone(...)");
            return dateTimeUtils.formatServerDate(time, RecommenderConstants.ITINERARY_PART_DAY_OF_WEEK_MONTH_DATE_DISPLAY_FORMAT, timeZoneF);
        }
        DateTimeUtils dateTimeUtils2 = this.dateTimeUtils;
        long time2 = serverDate$default.getTime();
        TimeZone timeZoneF2 = this.time.F();
        Intrinsics.checkNotNullExpressionValue(timeZoneF2, "getTimeZone(...)");
        String serverDate = dateTimeUtils2.formatServerDate(time2, RecommenderConstants.ITINERARY_DATE_SANS_YEAR_DISPLAY_FORMAT, timeZoneF2);
        return this.localizedTodayLabelProvider.get() + ", " + serverDate;
    }

    private final String mapDeeplink(String deepLink, String date, String productID) {
        Date dateServerTodayStart;
        String themedString = deepLink;
        if (StringsKt.contains$default(themedString, "date", false, 2, (Object) null)) {
            if (date == null || (dateServerTodayStart = IDateTimeUtils.parseServerDate$default(this.dateTimeUtils, date, (String) null, 2, (Object) null)) == null) {
                dateServerTodayStart = this.dateTimeUtils.serverTodayStart();
            }
            DateTimeUtils dateTimeUtils = this.dateTimeUtils;
            long time = dateServerTodayStart.getTime();
            TimeZone timeZoneF = this.time.F();
            Intrinsics.checkNotNullExpressionValue(timeZoneF, "getTimeZone(...)");
            themedString = StringUtils.getThemedString(themedString, MapsKt.mapOf(TuplesKt.to("date", IDateTimeUtils.formatServerDate$default(dateTimeUtils, time, (String) null, timeZoneF, 2, (Object) null))), this.crashHelper, StringUtils.LEFT_BRACE, StringUtils.RIGHT_BRACE);
        }
        return StringsKt.contains$default(themedString, RecommenderConstants.PRODUCT_ID, false, 2, (Object) null) ? StringUtils.getThemedString(themedString, MapsKt.mapOf(TuplesKt.to(RecommenderConstants.PRODUCT_ID, productID)), this.crashHelper, StringUtils.LEFT_BRACE, StringUtils.RIGHT_BRACE) : themedString;
    }

    @Nullable
    public final RecommenderPostPurchasePassesContainerModule getPostPurchaseContainer(@Nullable PremierCommonData.HomeScreenTitle homeScreenTitleContent, @Nullable RecommenderPostPurchaseBannerContent multiPassContent, @Nullable RecommenderPostPurchaseBannerContent premierPassContent, @Nullable RecommenderMultiPassHomeBannerDisplayData multiPassHomeBannerResponse, @Nullable RecommenderPremierPassHomeBannerDisplayData premierPassHomeBannerResponse) {
        String str;
        Text text;
        ColorUI colorUI;
        String str2;
        ArrayList arrayList = new ArrayList();
        if (multiPassHomeBannerResponse == null) {
            str = "";
        } else {
            if (this.parkAppConfiguration.isDLR()) {
                if (multiPassHomeBannerResponse.getLegacyHomeBannerDisplayData() != null) {
                    SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());
                    simpleDateFormat.setTimeZone(this.time.F());
                    str2 = simpleDateFormat.format(this.time.i().getTime());
                    if (multiPassContent == null && this.appVersionUtils.b(multiPassContent.getMinAppVersion(), false)) {
                        str = ((Object) "") + this.postPurchaseAnalyticsHelper.buildMultiPassAnalyticsListValue(str2);
                        MultiPassHomeBannerData multiPassHomeBannerDisplayData = multiPassHomeBannerResponse.getMultiPassHomeBannerDisplayData();
                        arrayList.add(createMultiPassBanner(multiPassContent, str2, multiPassHomeBannerDisplayData != null ? multiPassHomeBannerDisplayData.getProductContentId() : null, str));
                    }
                }
            } else if (multiPassHomeBannerResponse.getMultiPassHomeBannerDisplayData() != null) {
                str2 = (String) CollectionsKt.firstOrNull(multiPassHomeBannerResponse.getMultiPassHomeBannerDisplayData().getDates());
                if (multiPassContent == null) {
                }
            }
            str = "";
        }
        if (premierPassHomeBannerResponse != null) {
            boolean z = premierPassHomeBannerResponse.getMomentType() == RecommenderPremierPassHomeBannerDisplayData.MomentType.DAY_OF;
            if (!premierPassHomeBannerResponse.getClosestPremierPasses().isEmpty() && premierPassContent != null && this.appVersionUtils.b(premierPassContent.getMinAppVersion(), false)) {
                if (str.length() > 0) {
                    str = ((Object) str) + RecommenderConstants.COMMA;
                }
                str = ((Object) str) + this.postPurchaseAnalyticsHelper.buildPremierAnalyticsListValue(z);
                arrayList.add(createPremierBanner(premierPassContent, premierPassHomeBannerResponse, str));
            }
        }
        String str3 = str;
        if (arrayList.isEmpty()) {
            return null;
        }
        PremierCommonData.TextWithAccessibility title = homeScreenTitleContent != null ? homeScreenTitleContent.getTitle() : null;
        if (title != null) {
            String text2 = title.getText();
            text = new Text(text2 == null ? "" : text2, title.getAccessibility(), (TextStyle) null, (String) null, (ColorUI) null, new ColorUI("FFFFFF"), 28, (DefaultConstructorMarker) null);
        } else {
            text = null;
        }
        try {
            colorUI = new ColorUI(homeScreenTitleContent != null ? homeScreenTitleContent.getGradientColor() : null);
        } catch (IllegalArgumentException e) {
            this.crashHelper.recordHandledException(e);
            colorUI = null;
        }
        CardItem.Module module = CardItem.Module.PASSES_CONTAINER_MODULE;
        PremierCommonData.TextWithAccessibility textWithAccessibility = title;
        return new RecommenderPostPurchasePassesContainerModule(module, module.getId(), text, textWithAccessibility != null ? textWithAccessibility.getAccessibility() : null, null, colorUI, str3, arrayList, 16, null);
    }
}
