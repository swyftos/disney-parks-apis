package com.disney.wdpro.park.dashboard.sources;

import android.graphics.Bitmap;
import com.disney.wdpro.facility.model.DashboardConfiguration;
import com.disney.wdpro.facility.model.DynamicAnalytics;
import com.disney.wdpro.recommender.core.manager.dashboard.modules.passes.pre_purchase.RecommenderPrePurchasePassBannerDataModel;
import com.disney.wdpro.recommender.core.manager.dashboard.modules.passes.pre_purchase.RecommenderPrePurchasePassBannerListener;
import com.disney.wdpro.recommender.core.manager.dashboard.modules.passes.pre_purchase.RecommenderPrePurchasePassBannerProvider;
import com.disney.wdpro.recommender.core.manager.dashboard.modules.passes.pre_purchase.RecommenderPrePurchasePassBannerResult;
import com.disney.wdpro.support.dashboard.Action;
import com.disney.wdpro.support.dashboard.CTA;
import com.disney.wdpro.support.dashboard.CardItem;
import com.disney.wdpro.support.dashboard.CardSource;
import com.disney.wdpro.support.dashboard.CardsWriter;
import com.disney.wdpro.support.dashboard.Constraints;
import com.disney.wdpro.support.dashboard.ImageDefinition;
import com.disney.wdpro.support.dashboard.ImageType;
import com.disney.wdpro.support.dashboard.MultiSinglePassBannerCardItem;
import com.disney.wdpro.support.dashboard.Text;
import com.disney.wdpro.support.dashboard.TextStyle;
import com.disney.wdpro.support.flex.ColorUI;
import java.util.Map;
import java.util.Set;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes22.dex */
@Singleton
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u0000 02\u00020\u0001:\u00011B)\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u0011\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0014\u0010\u0015JW\u0010\u001f\u001a\u0004\u0018\u00010\u00192\b\u0010\u0017\u001a\u0004\u0018\u00010\u00162\b\u0010\u0018\u001a\u0004\u0018\u00010\u00162\b\u0010\u001a\u001a\u0004\u0018\u00010\u00192\b\u0010\u001b\u001a\u0004\u0018\u00010\u00162\b\u0010\u001c\u001a\u0004\u0018\u00010\u00162\b\u0010\u001d\u001a\u0004\u0018\u00010\u00162\b\u0010\u001e\u001a\u0004\u0018\u00010\u0016H\u0002¢\u0006\u0004\b\u001f\u0010 Ja\u0010#\u001a\u0004\u0018\u00010\u00192\b\u0010\u0017\u001a\u0004\u0018\u00010\u00162\b\u0010\u0018\u001a\u0004\u0018\u00010\u00162\b\u0010\"\u001a\u0004\u0018\u00010!2\b\u0010\u001a\u001a\u0004\u0018\u00010\u00192\b\u0010\u001b\u001a\u0004\u0018\u00010\u00162\b\u0010\u001c\u001a\u0004\u0018\u00010\u00162\b\u0010\u001d\u001a\u0004\u0018\u00010\u00162\b\u0010\u001e\u001a\u0004\u0018\u00010\u0016H\u0002¢\u0006\u0004\b#\u0010$J#\u0010&\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00160%2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b&\u0010'J\u001f\u0010*\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\f2\u0006\u0010)\u001a\u00020(H\u0016¢\u0006\u0004\b*\u0010+R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010,R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010-R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010.R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010/¨\u00062"}, d2 = {"Lcom/disney/wdpro/park/dashboard/sources/c0;", "Lcom/disney/wdpro/support/dashboard/CardSource;", "Lcom/disney/wdpro/park/analytics/f;", "analyticsUtil", "Lcom/disney/wdpro/recommender/core/manager/dashboard/modules/passes/pre_purchase/RecommenderPrePurchasePassBannerProvider;", "recommenderProvider", "Loo/g;", "dashboardRepository", "Lcom/disney/wdpro/commons/utils/a;", "appVersionUtils", "<init>", "(Lcom/disney/wdpro/park/analytics/f;Lcom/disney/wdpro/recommender/core/manager/dashboard/modules/passes/pre_purchase/RecommenderPrePurchasePassBannerProvider;Loo/g;Lcom/disney/wdpro/commons/utils/a;)V", "Lcom/disney/wdpro/support/dashboard/CardsWriter;", "writer", "Lcom/disney/wdpro/recommender/core/manager/dashboard/modules/passes/pre_purchase/RecommenderPrePurchasePassBannerDataModel;", "moduleModel", "", "f", "(Lcom/disney/wdpro/support/dashboard/CardsWriter;Lcom/disney/wdpro/recommender/core/manager/dashboard/modules/passes/pre_purchase/RecommenderPrePurchasePassBannerDataModel;)V", "Lcom/disney/wdpro/support/dashboard/CardItem;", "c", "(Lcom/disney/wdpro/recommender/core/manager/dashboard/modules/passes/pre_purchase/RecommenderPrePurchasePassBannerDataModel;)Lcom/disney/wdpro/support/dashboard/CardItem;", "", com.disney.wdpro.park.analytics.a.TEMPLATE, "title", "Lcom/disney/wdpro/support/dashboard/CTA;", "cardCTA", "buttonType", "dynamicModuleId", "analyticsPageDetailName", "analyticsListValue", "d", "(Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/support/dashboard/CTA;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/disney/wdpro/support/dashboard/CTA;", "Lcom/disney/wdpro/support/dashboard/ImageDefinition;", "imageRef", "b", "(Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/support/dashboard/ImageDefinition;Lcom/disney/wdpro/support/dashboard/CTA;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/disney/wdpro/support/dashboard/CTA;", "", "e", "(Lcom/disney/wdpro/recommender/core/manager/dashboard/modules/passes/pre_purchase/RecommenderPrePurchasePassBannerDataModel;)Ljava/util/Map;", "Lcom/disney/wdpro/support/dashboard/Constraints;", "newConstraints", "onRefreshRequested", "(Lcom/disney/wdpro/support/dashboard/CardsWriter;Lcom/disney/wdpro/support/dashboard/Constraints;)V", "Lcom/disney/wdpro/park/analytics/f;", "Lcom/disney/wdpro/recommender/core/manager/dashboard/modules/passes/pre_purchase/RecommenderPrePurchasePassBannerProvider;", "Loo/g;", "Lcom/disney/wdpro/commons/utils/a;", "Companion", "a", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class c0 implements CardSource {

    @NotNull
    private static final String MAX_VERSION_CONFIG = "multiSinglePassDataSourceMaxAppVersion";

    @NotNull
    private static final String MIN_VERSION_CONFIG = "multiSinglePassDataSourceMinAppVersion";

    @NotNull
    private final com.disney.wdpro.park.analytics.f analyticsUtil;

    @NotNull
    private final com.disney.wdpro.commons.utils.a appVersionUtils;

    @NotNull
    private final oo.g dashboardRepository;

    @NotNull
    private final RecommenderPrePurchasePassBannerProvider recommenderProvider;
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001d\u0010\u0006\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"com/disney/wdpro/park/dashboard/sources/c0$b", "Lcom/disney/wdpro/recommender/core/manager/dashboard/modules/passes/pre_purchase/RecommenderPrePurchasePassBannerListener;", "Lcom/disney/wdpro/commons/t;", "Lcom/disney/wdpro/recommender/core/manager/dashboard/modules/passes/pre_purchase/RecommenderPrePurchasePassBannerResult;", "result", "", "onChange", "(Lcom/disney/wdpro/commons/t;)V", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nMultiSinglePassBannerSource.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MultiSinglePassBannerSource.kt\ncom/disney/wdpro/park/dashboard/sources/MultiSinglePassBannerSource$onRefreshRequested$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,238:1\n1#2:239\n*E\n"})
    public static final class b implements RecommenderPrePurchasePassBannerListener {
        final /* synthetic */ CardsWriter $writer;
        final /* synthetic */ c0 this$0;

        b(CardsWriter cardsWriter, c0 c0Var) {
            this.$writer = cardsWriter;
            this.this$0 = c0Var;
        }

        public void onChange(com.disney.wdpro.commons.t<RecommenderPrePurchasePassBannerResult> result) {
            Intrinsics.checkNotNullParameter(result, "result");
            if (!result.isSuccess() || result.getPayload() == null || !((RecommenderPrePurchasePassBannerResult) result.getPayload()).getSuccess()) {
                this.$writer.delete(CardItem.Module.MULTI_SINGLE_PASS_BANNER);
                return;
            }
            RecommenderPrePurchasePassBannerDataModel dataModel = ((RecommenderPrePurchasePassBannerResult) result.getPayload()).getDataModel();
            c0 c0Var = this.this$0;
            CardsWriter cardsWriter = this.$writer;
            if (dataModel != null) {
                c0Var.f(cardsWriter, dataModel);
            }
        }
    }

    @Inject
    public c0(@NotNull com.disney.wdpro.park.analytics.f fVar, @NotNull RecommenderPrePurchasePassBannerProvider recommenderPrePurchasePassBannerProvider, @NotNull oo.g gVar, @NotNull com.disney.wdpro.commons.utils.a aVar) {
        Intrinsics.checkNotNullParameter(fVar, "analyticsUtil");
        Intrinsics.checkNotNullParameter(recommenderPrePurchasePassBannerProvider, "recommenderProvider");
        Intrinsics.checkNotNullParameter(gVar, "dashboardRepository");
        Intrinsics.checkNotNullParameter(aVar, "appVersionUtils");
        this.analyticsUtil = fVar;
        this.recommenderProvider = recommenderPrePurchasePassBannerProvider;
        this.dashboardRepository = gVar;
        this.appVersionUtils = aVar;
    }

    private final CTA b(String templateType, String title, ImageDefinition imageRef, CTA cardCTA, String buttonType, String dynamicModuleId, String analyticsPageDetailName, String analyticsListValue) {
        String url = new Action.DeepLink(String.valueOf(cardCTA != null ? cardCTA.getAction() : null), (String) null, (Boolean) null, 6, (DefaultConstructorMarker) null).getUrl();
        if (cardCTA == null || url == null || StringsKt.isBlank(url)) {
            return null;
        }
        return new CTA(new Text(cardCTA.getText().getText(), (String) null, (TextStyle) null, (String) null, (ColorUI) null, (ColorUI) null, 62, (DefaultConstructorMarker) null), new Action.DeepLink(url, (String) null, (Boolean) null, 6, (DefaultConstructorMarker) null), this.analyticsUtil.g(cardCTA.getText().getText(), title, imageRef != null ? imageRef.getImageRef() : null, dynamicModuleId, buttonType, templateType, analyticsPageDetailName, analyticsListValue), (String) null, (String) null, false, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (DynamicAnalytics) null, (Set) null, 131064, (DefaultConstructorMarker) null);
    }

    private final CardItem c(RecommenderPrePurchasePassBannerDataModel moduleModel) {
        String str;
        String moduleDetailName;
        String moduleDetailName2;
        String moduleDetailName3;
        ColorUI colorUI;
        Map analytics;
        Map analytics2;
        Map analytics3;
        Map analytics4;
        Map analytics5;
        String str2;
        Map analytics6;
        String str3;
        CardItem.Module module = CardItem.Module.MULTI_SINGLE_PASS_BANNER;
        String id = module.getId();
        String id2 = CardItem.Template.SHOWCASE_LARGE_VARIANT1.getId();
        CTA moduleCTA = moduleModel.getModuleCTA();
        String str4 = (moduleCTA == null || (analytics6 = moduleCTA.getAnalytics()) == null || (str3 = (String) analytics6.get(com.disney.wdpro.park.analytics.a.LINK_TYPE)) == null) ? com.disney.wdpro.park.analytics.a.UNDEFINED : str3;
        CTA primaryCTA = moduleModel.getPrimaryCTA();
        String str5 = (primaryCTA == null || (analytics5 = primaryCTA.getAnalytics()) == null || (str2 = (String) analytics5.get(com.disney.wdpro.park.analytics.a.LINK_TYPE)) == null) ? com.disney.wdpro.park.analytics.a.UNDEFINED : str2;
        CTA secondaryCTA = moduleModel.getSecondaryCTA();
        if (secondaryCTA == null || (analytics4 = secondaryCTA.getAnalytics()) == null || (str = (String) analytics4.get(com.disney.wdpro.park.analytics.a.LINK_TYPE)) == null) {
            str = com.disney.wdpro.park.analytics.a.UNDEFINED;
        }
        CTA primaryCTA2 = moduleModel.getPrimaryCTA();
        if (primaryCTA2 == null || (analytics3 = primaryCTA2.getAnalytics()) == null || (moduleDetailName = (String) analytics3.get(com.disney.wdpro.park.analytics.a.PAGE_DETAILNAME)) == null) {
            moduleDetailName = moduleModel.getModuleDetailName();
        }
        CTA secondaryCTA2 = moduleModel.getSecondaryCTA();
        if (secondaryCTA2 == null || (analytics2 = secondaryCTA2.getAnalytics()) == null || (moduleDetailName2 = (String) analytics2.get(com.disney.wdpro.park.analytics.a.PAGE_DETAILNAME)) == null) {
            moduleDetailName2 = moduleModel.getModuleDetailName();
        }
        String str6 = moduleDetailName2;
        CTA moduleCTA2 = moduleModel.getModuleCTA();
        if (moduleCTA2 == null || (analytics = moduleCTA2.getAnalytics()) == null || (moduleDetailName3 = (String) analytics.get(com.disney.wdpro.park.analytics.a.PAGE_DETAILNAME)) == null) {
            moduleDetailName3 = moduleModel.getModuleDetailName();
        }
        String str7 = moduleDetailName3;
        String analyticsListValue = moduleModel.getAnalyticsListValue();
        String str8 = analyticsListValue == null ? com.disney.wdpro.park.analytics.a.UNDEFINED : analyticsListValue;
        ImageDefinition imageTitleURL = moduleModel.getImageTitleURL();
        String imageRef = imageTitleURL != null ? imageTitleURL.getImageRef() : null;
        ImageType imageType = ImageType.STATIC;
        ImageDefinition imageTitleURL2 = moduleModel.getImageTitleURL();
        ImageDefinition imageDefinition = new ImageDefinition(imageRef, imageType, (String) null, (Integer) null, (String) null, (String) null, (Integer) null, imageTitleURL2 != null ? imageTitleURL2.getAccessibilityText() : null, (String) null, 0, (Bitmap) null, (String) null, 3964, (DefaultConstructorMarker) null);
        Text description = moduleModel.getDescription();
        String strValueOf = String.valueOf(description != null ? description.getText() : null);
        Text description2 = moduleModel.getDescription();
        if (description2 == null || (colorUI = description2.getTextColor()) == null) {
            colorUI = new ColorUI("000000");
        }
        Text text = new Text(strValueOf, (String) null, (TextStyle) null, (String) null, (ColorUI) null, colorUI, 30, (DefaultConstructorMarker) null);
        Text description3 = moduleModel.getDescription();
        String accessibilityText = description3 != null ? description3.getAccessibilityText() : null;
        ColorUI backgroundGradient = moduleModel.getBackgroundGradient();
        ImageDefinition backgroundImageURL = moduleModel.getBackgroundImageURL();
        return new MultiSinglePassBannerCardItem(module, id, (String) null, (Text) null, str8, imageDefinition, text, accessibilityText, backgroundGradient, new ImageDefinition(backgroundImageURL != null ? backgroundImageURL.getImageRef() : null, imageType, (String) null, (Integer) null, (String) null, (String) null, (Integer) null, (String) null, (String) null, 0, (Bitmap) null, (String) null, 4092, (DefaultConstructorMarker) null), d(id2, moduleModel.getPageDetailName(), moduleModel.getPrimaryCTA(), str5, id, moduleDetailName, moduleModel.getAnalyticsListValue()), d(id2, moduleModel.getPageDetailName(), moduleModel.getSecondaryCTA(), str, id, str6, moduleModel.getAnalyticsListValue()), b(id2, moduleModel.getPageDetailName(), moduleModel.getBackgroundImageURL(), moduleModel.getModuleCTA(), str4, str7, str7, moduleModel.getAnalyticsListValue()), e(moduleModel), (CardItem.Feature) null, 16396, (DefaultConstructorMarker) null);
    }

    private final CTA d(String templateType, String title, CTA cardCTA, String buttonType, String dynamicModuleId, String analyticsPageDetailName, String analyticsListValue) {
        Text text;
        String text2 = (cardCTA == null || (text = cardCTA.getText()) == null) ? null : text.getText();
        Action action = cardCTA != null ? cardCTA.getAction() : null;
        Action.DeepLink deepLink = action instanceof Action.DeepLink ? (Action.DeepLink) action : null;
        String url = deepLink != null ? deepLink.getUrl() : null;
        Map<String, String> mapG = this.analyticsUtil.g(text2, title, null, dynamicModuleId, buttonType, templateType, analyticsPageDetailName, analyticsListValue);
        if (text2 == null || url == null || StringsKt.isBlank(url)) {
            return null;
        }
        Text text3 = new Text(text2, cardCTA.getText().getAccessibilityText(), (TextStyle) null, (String) null, (ColorUI) null, (ColorUI) null, 60, (DefaultConstructorMarker) null);
        Action action2 = cardCTA.getAction();
        String defaultColorHex = cardCTA.getDefaultColorHex();
        String str = defaultColorHex == null ? "0079BC" : defaultColorHex;
        String defaultBackgroundColorHex = cardCTA.getDefaultBackgroundColorHex();
        if (defaultBackgroundColorHex == null) {
            defaultBackgroundColorHex = "00000000";
        }
        String str2 = defaultBackgroundColorHex;
        String defaultBorderColorHex = cardCTA.getDefaultBorderColorHex();
        String str3 = defaultBorderColorHex == null ? "0079BC" : defaultBorderColorHex;
        String activeColorHex = cardCTA.getActiveColorHex();
        String str4 = activeColorHex == null ? "FFFFFF" : activeColorHex;
        String activeBackgroundColorHex = cardCTA.getActiveBackgroundColorHex();
        String str5 = activeBackgroundColorHex == null ? "083C5D" : activeBackgroundColorHex;
        String activeBorderColorHex = cardCTA.getActiveBorderColorHex();
        String str6 = activeBorderColorHex == null ? "083C5D" : activeBorderColorHex;
        String disabledColorHex = cardCTA.getDisabledColorHex();
        String str7 = disabledColorHex == null ? "B7E4F7" : disabledColorHex;
        String disabledBackgroundColorHex = cardCTA.getDisabledBackgroundColorHex();
        String str8 = disabledBackgroundColorHex == null ? "FFFFFF" : disabledBackgroundColorHex;
        String disabledBorderColorHex = cardCTA.getDisabledBorderColorHex();
        return new CTA(text3, action2, mapG, (String) null, (String) null, false, str, str2, str3, str4, str5, str6, str7, str8, disabledBorderColorHex == null ? "B7E4F7" : disabledBorderColorHex, (DynamicAnalytics) null, (Set) null, 98360, (DefaultConstructorMarker) null);
    }

    private final Map<String, String> e(RecommenderPrePurchasePassBannerDataModel moduleModel) {
        String str;
        String str2;
        Map analytics;
        Map analytics2;
        CTA primaryCTA = moduleModel.getPrimaryCTA();
        if (primaryCTA == null || (analytics2 = primaryCTA.getAnalytics()) == null || (str = (String) analytics2.get("action")) == null) {
            str = com.disney.wdpro.park.analytics.a.MULTI_SINGLE_PASS_BANNER;
        }
        Pair pair = TuplesKt.to("action", str);
        CTA primaryCTA2 = moduleModel.getPrimaryCTA();
        if (primaryCTA2 == null || (analytics = primaryCTA2.getAnalytics()) == null || (str2 = (String) analytics.get("link.category")) == null) {
            str2 = "Dashboard";
        }
        return MapsKt.mapOf(new Pair[]{pair, TuplesKt.to("link.category", str2)});
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void f(CardsWriter writer, RecommenderPrePurchasePassBannerDataModel moduleModel) {
        writer.upsert(c(moduleModel));
    }

    @NotNull
    public /* bridge */ String getMinAppVersion(@NotNull Constraints constraints) {
        return super.getMinAppVersion(constraints);
    }

    public void onRefreshRequested(@NotNull CardsWriter writer, @NotNull Constraints newConstraints) {
        Map maxAppVersions;
        Map minAppVersions;
        DashboardConfiguration dashboardConfiguration;
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(newConstraints, "newConstraints");
        com.disney.wdpro.dash.g gVarC = this.dashboardRepository.c();
        String str = null;
        DashboardConfiguration.Configuration config = (gVarC == null || (dashboardConfiguration = (DashboardConfiguration) CollectionsKt.firstOrNull(gVarC)) == null) ? null : dashboardConfiguration.getConfig();
        String str2 = (config == null || (minAppVersions = config.getMinAppVersions()) == null) ? null : (String) minAppVersions.get(MIN_VERSION_CONFIG);
        if (config != null && (maxAppVersions = config.getMaxAppVersions()) != null) {
            str = (String) maxAppVersions.get(MAX_VERSION_CONFIG);
        }
        if (this.appVersionUtils.c(str2, str)) {
            this.recommenderProvider.getRecommenderPrePurchaseBannerDataModel(new b(writer, this));
        } else {
            writer.delete(CardItem.Module.MULTI_SINGLE_PASS_BANNER);
        }
    }

    public /* bridge */ void onStopRefresh() {
        super.onStopRefresh();
    }
}
