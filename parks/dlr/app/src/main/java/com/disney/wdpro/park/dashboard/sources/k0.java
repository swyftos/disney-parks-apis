package com.disney.wdpro.park.dashboard.sources;

import android.graphics.Bitmap;
import com.disney.wdpro.facility.model.DynamicAnalytics;
import com.disney.wdpro.recommender.core.manager.dashboard.GenieBigMediaPosition;
import com.disney.wdpro.recommender.core.manager.dashboard.GenieDashboardCellCardItemDescription;
import com.disney.wdpro.recommender.core.manager.dashboard.RecommenderGenieCardDataModel;
import com.disney.wdpro.recommender.core.manager.dashboard.RecommenderGenieNextPlanDashboardListener;
import com.disney.wdpro.recommender.core.manager.dashboard.RecommenderGenieNextPlanDashboardProvider;
import com.disney.wdpro.recommender.core.manager.dashboard.RecommenderGenieNextPlanDataModel;
import com.disney.wdpro.recommender.core.manager.dashboard.RecommenderGenieNextPlanDataRefreshResult;
import com.disney.wdpro.support.dashboard.Action;
import com.disney.wdpro.support.dashboard.BigMediaPosition;
import com.disney.wdpro.support.dashboard.CTA;
import com.disney.wdpro.support.dashboard.CardItem;
import com.disney.wdpro.support.dashboard.CardSource;
import com.disney.wdpro.support.dashboard.CardsWriter;
import com.disney.wdpro.support.dashboard.Constraints;
import com.disney.wdpro.support.dashboard.DescriptionDef;
import com.disney.wdpro.support.dashboard.ImageDefinition;
import com.disney.wdpro.support.dashboard.ImageType;
import com.disney.wdpro.support.dashboard.RecommendarCardFooter;
import com.disney.wdpro.support.dashboard.RecommendarCardIconText;
import com.disney.wdpro.support.dashboard.RecommenderCardType;
import com.disney.wdpro.support.dashboard.RecommenderCellCardItem;
import com.disney.wdpro.support.dashboard.Text;
import com.disney.wdpro.support.dashboard.TextStyle;
import com.disney.wdpro.support.dashboard.VerticalModuleDashboardCardItem;
import com.disney.wdpro.support.flex.ColorUI;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Singleton
@Metadata(d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010$\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J'\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u00142\u000e\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u0014H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J%\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u000b\u001a\u00020\n2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00110\u001aH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u001f\u0010 \u001a\n\u0012\u0004\u0012\u00020\u001f\u0018\u00010\u00142\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b \u0010!J'\u0010&\u001a\u0004\u0018\u00010%2\b\u0010#\u001a\u0004\u0018\u00010\"2\n\b\u0002\u0010$\u001a\u0004\u0018\u00010\"H\u0002¢\u0006\u0004\b&\u0010'J\u0087\u0001\u00104\u001a\u0004\u0018\u0001032\b\u0010(\u001a\u0004\u0018\u00010\"2\n\b\u0002\u0010)\u001a\u0004\u0018\u00010\"2\b\u0010*\u001a\u0004\u0018\u00010\"2\b\u0010+\u001a\u0004\u0018\u00010\"2\u0014\u0010-\u001a\u0010\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020\"\u0018\u00010,2\b\u0010.\u001a\u0004\u0018\u00010\"2\u0006\u0010/\u001a\u00020\"2\n\b\u0002\u00100\u001a\u0004\u0018\u00010\"2\n\b\u0002\u00101\u001a\u0004\u0018\u00010\"2\n\b\u0002\u00102\u001a\u0004\u0018\u00010\"H\u0002¢\u0006\u0004\b4\u00105J\u0087\u0001\u00107\u001a\u0004\u0018\u0001032\b\u00106\u001a\u0004\u0018\u00010\"2\n\b\u0002\u0010)\u001a\u0004\u0018\u00010\"2\b\u0010*\u001a\u0004\u0018\u00010\"2\b\u0010+\u001a\u0004\u0018\u00010\"2\u0014\u0010-\u001a\u0010\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020\"\u0018\u00010,2\b\u0010.\u001a\u0004\u0018\u00010\"2\u0006\u0010/\u001a\u00020\"2\n\b\u0002\u00100\u001a\u0004\u0018\u00010\"2\n\b\u0002\u00101\u001a\u0004\u0018\u00010\"2\n\b\u0002\u00102\u001a\u0004\u0018\u00010\"H\u0002¢\u0006\u0004\b7\u00105J\u001b\u00108\u001a\u0004\u0018\u00010\"2\b\u0010#\u001a\u0004\u0018\u00010\"H\u0002¢\u0006\u0004\b8\u00109J\u001f\u0010<\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010;\u001a\u00020:H\u0016¢\u0006\u0004\b<\u0010=R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010>R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010?¨\u0006@"}, d2 = {"Lcom/disney/wdpro/park/dashboard/sources/k0;", "Lcom/disney/wdpro/support/dashboard/CardSource;", "Lcom/disney/wdpro/park/analytics/f;", "analyticsUtil", "Lcom/disney/wdpro/recommender/core/manager/dashboard/RecommenderGenieNextPlanDashboardProvider;", "recommenderProvider", "<init>", "(Lcom/disney/wdpro/park/analytics/f;Lcom/disney/wdpro/recommender/core/manager/dashboard/RecommenderGenieNextPlanDashboardProvider;)V", "Lcom/disney/wdpro/support/dashboard/CardsWriter;", "writer", "Lcom/disney/wdpro/recommender/core/manager/dashboard/RecommenderGenieNextPlanDataModel;", "moduleModel", "", "m", "(Lcom/disney/wdpro/support/dashboard/CardsWriter;Lcom/disney/wdpro/recommender/core/manager/dashboard/RecommenderGenieNextPlanDataModel;)V", "Lcom/disney/wdpro/recommender/core/manager/dashboard/RecommenderGenieCardDataModel;", "cellModel", "Lcom/disney/wdpro/support/dashboard/RecommenderCellCardItem;", "b", "(Lcom/disney/wdpro/recommender/core/manager/dashboard/RecommenderGenieCardDataModel;)Lcom/disney/wdpro/support/dashboard/RecommenderCellCardItem;", "", "Lcom/disney/wdpro/recommender/core/manager/dashboard/GenieDashboardCellCardItemDescription;", "descriptions", "Lcom/disney/wdpro/support/dashboard/DescriptionDef;", "e", "(Ljava/util/List;)Ljava/util/List;", "", "cardItems", "Lcom/disney/wdpro/support/dashboard/VerticalModuleDashboardCardItem;", "k", "(Lcom/disney/wdpro/recommender/core/manager/dashboard/RecommenderGenieNextPlanDataModel;Ljava/util/List;)Lcom/disney/wdpro/support/dashboard/VerticalModuleDashboardCardItem;", "Lcom/disney/wdpro/support/dashboard/RecommendarCardFooter;", "f", "(Lcom/disney/wdpro/recommender/core/manager/dashboard/RecommenderGenieCardDataModel;)Ljava/util/List;", "", "url", "imageType", "Lcom/disney/wdpro/support/dashboard/ImageDefinition;", "g", "(Ljava/lang/String;Ljava/lang/String;)Lcom/disney/wdpro/support/dashboard/ImageDefinition;", "ctaTitle", "moduleTitle", "accessibilityText", "deepLink", "", "analyticsData", "buttonType", "moduleId", "analyticsList", "imageRef", "customAnalytic", "Lcom/disney/wdpro/support/dashboard/CTA;", "c", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/disney/wdpro/support/dashboard/CTA;", "ctaText", "i", "l", "(Ljava/lang/String;)Ljava/lang/String;", "Lcom/disney/wdpro/support/dashboard/Constraints;", "newConstraints", "onRefreshRequested", "(Lcom/disney/wdpro/support/dashboard/CardsWriter;Lcom/disney/wdpro/support/dashboard/Constraints;)V", "Lcom/disney/wdpro/park/analytics/f;", "Lcom/disney/wdpro/recommender/core/manager/dashboard/RecommenderGenieNextPlanDashboardProvider;", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRecommenderSource.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RecommenderSource.kt\ncom/disney/wdpro/park/dashboard/sources/RecommenderSource\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,254:1\n1869#2,2:255\n1869#2,2:258\n1#3:257\n*S KotlinDebug\n*F\n+ 1 RecommenderSource.kt\ncom/disney/wdpro/park/dashboard/sources/RecommenderSource\n*L\n67#1:255,2\n128#1:258,2\n*E\n"})
public final class k0 implements CardSource {
    public static final int $stable = 8;

    @NotNull
    private final com.disney.wdpro.park.analytics.f analyticsUtil;

    @NotNull
    private final RecommenderGenieNextPlanDashboardProvider recommenderProvider;

    @Metadata(d1 = {"\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001d\u0010\u0006\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"com/disney/wdpro/park/dashboard/sources/k0$a", "Lcom/disney/wdpro/recommender/core/manager/dashboard/RecommenderGenieNextPlanDashboardListener;", "Lcom/disney/wdpro/commons/t;", "Lcom/disney/wdpro/recommender/core/manager/dashboard/RecommenderGenieNextPlanDataRefreshResult;", "result", "", "onChange", "(Lcom/disney/wdpro/commons/t;)V", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a implements RecommenderGenieNextPlanDashboardListener {
        final /* synthetic */ CardsWriter $writer;
        final /* synthetic */ k0 this$0;

        a(CardsWriter cardsWriter, k0 k0Var) {
            this.$writer = cardsWriter;
            this.this$0 = k0Var;
        }

        public void onChange(com.disney.wdpro.commons.t<RecommenderGenieNextPlanDataRefreshResult> result) {
            List cards;
            Intrinsics.checkNotNullParameter(result, "result");
            if (!result.isSuccess() || result.getPayload() == null || !((RecommenderGenieNextPlanDataRefreshResult) result.getPayload()).getSuccess() || (cards = ((RecommenderGenieNextPlanDataRefreshResult) result.getPayload()).getDataModel().getCards()) == null || cards.isEmpty()) {
                this.$writer.delete(CardItem.Module.VERTICAL_MODULE);
            } else {
                this.this$0.m(this.$writer, ((RecommenderGenieNextPlanDataRefreshResult) result.getPayload()).getDataModel());
            }
        }
    }

    @Inject
    public k0(@NotNull com.disney.wdpro.park.analytics.f fVar, @NotNull RecommenderGenieNextPlanDashboardProvider recommenderGenieNextPlanDashboardProvider) {
        Intrinsics.checkNotNullParameter(fVar, "analyticsUtil");
        Intrinsics.checkNotNullParameter(recommenderGenieNextPlanDashboardProvider, "recommenderProvider");
        this.analyticsUtil = fVar;
        this.recommenderProvider = recommenderGenieNextPlanDashboardProvider;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0117  */
    private final RecommenderCellCardItem b(RecommenderGenieCardDataModel cellModel) {
        BigMediaPosition bigMediaPositionValueOf;
        String strName;
        String header = cellModel.getHeader();
        String headerIcon = cellModel.getHeaderIcon();
        String title = cellModel.getTitle();
        if (title == null) {
            title = "";
        }
        String str = title;
        String subtitle = cellModel.getSubtitle();
        ImageDefinition imageDefinitionG = g(cellModel.getThumbnailUrl(), cellModel.getThumbnailType());
        ImageDefinition imageDefinitionG2 = g(cellModel.getBackgroundImageUrl(), cellModel.getBackgroundImageType());
        String minAppVersion = cellModel.getMinAppVersion();
        CTA ctaD = d(this, cellModel.getPrimaryCTATitle(), cellModel.getTitle(), cellModel.getPrimaryCTAAccessibility(), cellModel.getPrimaryCTADeeplink(), cellModel.getPrimaryCTAAnalyticsData(), com.disney.wdpro.park.analytics.a.PRIMARY_BUTTON_ID, cellModel.getCardId(), l(cellModel.getThumbnailUrl()), null, null, 768, null);
        CTA ctaD2 = d(this, cellModel.getSecondaryCTATitle(), cellModel.getTitle(), cellModel.getSecondaryCTAAccessibility(), cellModel.getSecondaryCTADeeplink(), cellModel.getSecondaryCTAAnalyticsData(), com.disney.wdpro.park.analytics.a.SECONDARY_BUTTON_ID, cellModel.getCardId(), l(cellModel.getThumbnailUrl()), null, null, 768, null);
        List<DescriptionDef> listE = e(cellModel.getDescription());
        List rABullets = cellModel.getRABullets();
        if (rABullets == null) {
            rABullets = CollectionsKt.emptyList();
        }
        List list = rABullets;
        CTA ctaJ = j(this, "", cellModel.getTitle(), "", cellModel.getModuleDeepLink(), cellModel.getModuleDeeplinkAnalyticsData(), com.disney.wdpro.park.analytics.a.LINK_TYPE_CONTENT, cellModel.getCardId(), l(cellModel.getThumbnailUrl()), null, null, 768, null);
        String sectionTitle = cellModel.getSectionTitle();
        String backgroundGradientStart = cellModel.getBackgroundGradientStart();
        String backgroundGradientEnd = cellModel.getBackgroundGradientEnd();
        List barGradientColors = cellModel.getBarGradientColors();
        RecommenderCardType recommenderCardTypeValueOf = RecommenderCardType.valueOf(cellModel.getCardType().name());
        ImageDefinition imageDefinitionG3 = g(cellModel.getBigMediaUrl(), cellModel.getBigMediaType());
        GenieBigMediaPosition bigMediaPosition = cellModel.getBigMediaPosition();
        if (bigMediaPosition == null || (strName = bigMediaPosition.name()) == null) {
            bigMediaPositionValueOf = null;
        } else {
            Locale locale = Locale.getDefault();
            Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
            String upperCase = strName.toUpperCase(locale);
            Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
            if (upperCase != null) {
                bigMediaPositionValueOf = BigMediaPosition.valueOf(upperCase);
            } else {
                bigMediaPositionValueOf = null;
            }
        }
        Float bigMediaRatio = cellModel.getBigMediaRatio();
        String analyticsListValue = cellModel.getAnalyticsListValue();
        String planAccessibility = cellModel.getPlanAccessibility();
        return new RecommenderCellCardItem(header, headerIcon, str, subtitle, listE, list, f(cellModel), backgroundGradientStart, backgroundGradientEnd, barGradientColors, imageDefinitionG2, imageDefinitionG, imageDefinitionG3, bigMediaRatio, bigMediaPositionValueOf, ctaD, ctaD2, minAppVersion, ctaJ, sectionTitle, analyticsListValue, recommenderCardTypeValueOf, cellModel.getSectionTitleAccessibility(), planAccessibility, cellModel.getDynamicModuleId(), true, new RecommendarCardIconText(cellModel.getSectionFooterIcon(), cellModel.getSectionFooterIconBackgroundColor(), cellModel.getSectionFooterIconColor(), cellModel.getSectionFooterText()));
    }

    private final CTA c(String ctaTitle, String moduleTitle, String accessibilityText, String deepLink, Map<String, String> analyticsData, String buttonType, String moduleId, String analyticsList, String imageRef, String customAnalytic) {
        if (ctaTitle == null || StringsKt.isBlank(ctaTitle)) {
            return null;
        }
        return i(ctaTitle, moduleTitle, accessibilityText, deepLink, analyticsData, buttonType, moduleId, analyticsList, imageRef, customAnalytic);
    }

    static /* synthetic */ CTA d(k0 k0Var, String str, String str2, String str3, String str4, Map map, String str5, String str6, String str7, String str8, String str9, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = null;
        }
        if ((i & 128) != 0) {
            str7 = null;
        }
        if ((i & 256) != 0) {
            str8 = null;
        }
        if ((i & 512) != 0) {
            str9 = str;
        }
        return k0Var.c(str, str2, str3, str4, map, str5, str6, str7, str8, str9);
    }

    private final List<DescriptionDef> e(List<GenieDashboardCellCardItemDescription> descriptions) {
        ArrayList arrayList = new ArrayList();
        if (descriptions != null) {
            for (GenieDashboardCellCardItemDescription genieDashboardCellCardItemDescription : descriptions) {
                arrayList.add(new DescriptionDef(genieDashboardCellCardItemDescription.getTitle(), genieDashboardCellCardItemDescription.getSubtitle(), genieDashboardCellCardItemDescription.getAccessibility()));
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return arrayList;
    }

    private final List<RecommendarCardFooter> f(RecommenderGenieCardDataModel cellModel) {
        return CollectionsKt.listOf(new RecommendarCardFooter(cellModel.getFooterDescription(), cellModel.getFooterDescriptionIcon(), cellModel.getFooterCTABackgroundColor(), (CTA) null, d(this, cellModel.getFooterCTATitle(), cellModel.getTitle(), cellModel.getFooterCTAAccessibility(), cellModel.getFooterCTADeeplink(), cellModel.getFooterCTAAnalyticsData(), com.disney.wdpro.park.analytics.a.PRIMARY_BUTTON_ID, cellModel.getCardId(), l(cellModel.getThumbnailUrl()), null, null, 768, null), cellModel.getFooterDescriptionIconBackgroundColor(), cellModel.getFooterDescriptionIconColor(), 8, (DefaultConstructorMarker) null));
    }

    private final ImageDefinition g(String url, String imageType) {
        if (url == null || StringsKt.isBlank(url)) {
            return null;
        }
        return imageType != null ? new ImageDefinition(url, ImageType.valueOf(imageType), (String) null, (Integer) null, (String) null, (String) null, (Integer) null, (String) null, (String) null, 0, (Bitmap) null, (String) null, 4092, (DefaultConstructorMarker) null) : new ImageDefinition(url, (ImageType) null, (String) null, (Integer) null, (String) null, (String) null, (Integer) null, (String) null, (String) null, 0, (Bitmap) null, (String) null, 4094, (DefaultConstructorMarker) null);
    }

    static /* synthetic */ ImageDefinition h(k0 k0Var, String str, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = null;
        }
        return k0Var.g(str, str2);
    }

    private final CTA i(String ctaText, String moduleTitle, String accessibilityText, String deepLink, Map<String, String> analyticsData, String buttonType, String moduleId, String analyticsList, String imageRef, String customAnalytic) {
        if (deepLink == null || StringsKt.isBlank(deepLink)) {
            return null;
        }
        Map mapJ = com.disney.wdpro.park.analytics.f.j(this.analyticsUtil, customAnalytic, analyticsList, imageRef, moduleId, buttonType, null, moduleTitle, null, 128, null);
        Set of = SetsKt.setOf("s.list1");
        if (analyticsData != null) {
            mapJ.putAll(analyticsData);
        }
        return new CTA(new Text(ctaText == null ? "" : ctaText, accessibilityText, (TextStyle) null, (String) null, (ColorUI) null, (ColorUI) null, 60, (DefaultConstructorMarker) null), new Action.DeepLink(deepLink, (String) null, (Boolean) null, 6, (DefaultConstructorMarker) null), mapJ, (String) null, (String) null, false, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (DynamicAnalytics) null, of, 65528, (DefaultConstructorMarker) null);
    }

    static /* synthetic */ CTA j(k0 k0Var, String str, String str2, String str3, String str4, Map map, String str5, String str6, String str7, String str8, String str9, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = null;
        }
        if ((i & 128) != 0) {
            str7 = null;
        }
        if ((i & 256) != 0) {
            str8 = null;
        }
        if ((i & 512) != 0) {
            str9 = str;
        }
        return k0Var.i(str, str2, str3, str4, map, str5, str6, str7, str8, str9);
    }

    private final VerticalModuleDashboardCardItem k(RecommenderGenieNextPlanDataModel moduleModel, List<RecommenderCellCardItem> cardItems) {
        CardItem.Module module = CardItem.Module.VERTICAL_MODULE;
        String title = moduleModel.getTitle();
        String titleAccessibility = moduleModel.getTitleAccessibility();
        String subtitle = moduleModel.getSubtitle();
        String subtitleAccessibility = moduleModel.getSubtitleAccessibility();
        long jCurrentTimeMillis = System.currentTimeMillis();
        CTA ctaD = d(this, moduleModel.getSecondaryCTATitle(), moduleModel.getTitle(), moduleModel.getSecondaryCTAAccessibilty(), moduleModel.getSecondaryCTADeeplink(), moduleModel.getSecondaryCTAAnalyticsData(), com.disney.wdpro.park.analytics.a.ADDITIONAL_CTA, module.getId(), moduleModel.getCardStateAnalytics(), null, com.disney.wdpro.park.analytics.a.MY_GENIE_DAY, 256, null);
        ImageDefinition imageDefinitionH = h(this, moduleModel.getTopBackgroundImageUrl(), null, 2, null);
        ImageDefinition imageDefinitionH2 = h(this, moduleModel.getMiddleBackgroundImageUrl(), null, 2, null);
        ImageDefinition imageDefinitionH3 = h(this, moduleModel.getBottomBackgroundImageUrl(), null, 2, null);
        Boolean darkMode = moduleModel.getDarkMode();
        return new VerticalModuleDashboardCardItem(title, subtitle, cardItems, moduleModel.getBackgroundGradientStart(), moduleModel.getBackgroundGradientEnd(), imageDefinitionH, imageDefinitionH2, imageDefinitionH3, ctaD, moduleModel.getMinAppVersion(), darkMode != null ? darkMode.booleanValue() : false, module, (String) null, (String) null, (Text) null, jCurrentTimeMillis, (CardItem.Feature) null, moduleModel.getCardStateAnalytics(), titleAccessibility, subtitleAccessibility, moduleModel.getAnalyticsListData(), 94208, (DefaultConstructorMarker) null);
    }

    private final String l(String url) {
        if (url == null) {
            return null;
        }
        String strSubstring = url.substring(StringsKt.lastIndexOf$default(url, "/", 0, false, 6, (Object) null) + 1);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return strSubstring;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void m(CardsWriter writer, RecommenderGenieNextPlanDataModel moduleModel) {
        List cards = moduleModel.getCards();
        ArrayList arrayList = new ArrayList();
        Iterator it = cards.iterator();
        while (it.hasNext()) {
            arrayList.add(b((RecommenderGenieCardDataModel) it.next()));
        }
        writer.upsert(k(moduleModel, arrayList));
    }

    @NotNull
    public /* bridge */ String getMinAppVersion(@NotNull Constraints constraints) {
        return super.getMinAppVersion(constraints);
    }

    public void onRefreshRequested(@NotNull CardsWriter writer, @NotNull Constraints newConstraints) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(newConstraints, "newConstraints");
        this.recommenderProvider.setUseMockData(false);
        this.recommenderProvider.getRecommenderGenieNextPlanDataModel(new a(writer, this));
    }

    public /* bridge */ void onStopRefresh() {
        super.onStopRefresh();
    }
}
