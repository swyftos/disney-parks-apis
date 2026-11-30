package com.disney.wdpro.recommender.core.manager.dashboard.modules.passes.pre_purchase.factory;

import android.graphics.Bitmap;
import com.disney.wdpro.facility.model.DynamicAnalytics;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import com.disney.wdpro.recommender.cms.passes.pre_purchase.RecommenderPrePurchaseBannerContent;
import com.disney.wdpro.recommender.core.analytics.itinerary.passes.RecommenderPrePurchaseAnalyticsHelper;
import com.disney.wdpro.recommender.core.manager.dashboard.modules.passes.pre_purchase.RecommenderPrePurchasePassBannerDataModel;
import com.disney.wdpro.support.dashboard.Action;
import com.disney.wdpro.support.dashboard.CTA;
import com.disney.wdpro.support.dashboard.ImageDefinition;
import com.disney.wdpro.support.dashboard.ImageType;
import com.disney.wdpro.support.dashboard.Text;
import com.disney.wdpro.support.dashboard.TextStyle;
import com.disney.wdpro.support.flex.ColorUI;
import java.util.Set;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ\u001c\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\r\u001a\u0004\u0018\u00010\u000bH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/recommender/core/manager/dashboard/modules/passes/pre_purchase/factory/RecommenderPrePurchasePassBannerFactory;", "", "prePurchaseAnalyticsHelper", "Lcom/disney/wdpro/recommender/core/analytics/itinerary/passes/RecommenderPrePurchaseAnalyticsHelper;", "<init>", "(Lcom/disney/wdpro/recommender/core/analytics/itinerary/passes/RecommenderPrePurchaseAnalyticsHelper;)V", "getBanner", "Lcom/disney/wdpro/recommender/core/manager/dashboard/modules/passes/pre_purchase/RecommenderPrePurchasePassBannerDataModel;", "content", "Lcom/disney/wdpro/recommender/cms/passes/pre_purchase/RecommenderPrePurchaseBannerContent;", "createModuleAccessibility", "", "imageAccessibility", "titleAccessibility", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRecommenderPrePurchasePassBannerFactory.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RecommenderPrePurchasePassBannerFactory.kt\ncom/disney/wdpro/recommender/core/manager/dashboard/modules/passes/pre_purchase/factory/RecommenderPrePurchasePassBannerFactory\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,106:1\n1#2:107\n*E\n"})
public final class RecommenderPrePurchasePassBannerFactory {
    public static final int $stable = 0;

    @NotNull
    private final RecommenderPrePurchaseAnalyticsHelper prePurchaseAnalyticsHelper;

    @Inject
    public RecommenderPrePurchasePassBannerFactory(@NotNull RecommenderPrePurchaseAnalyticsHelper recommenderPrePurchaseAnalyticsHelper) {
        Intrinsics.checkNotNullParameter(recommenderPrePurchaseAnalyticsHelper, "prePurchaseAnalyticsHelper");
        this.prePurchaseAnalyticsHelper = recommenderPrePurchaseAnalyticsHelper;
    }

    private final String createModuleAccessibility(String imageAccessibility, String titleAccessibility) {
        return CollectionsKt.joinToString$default(CollectionsKt.listOfNotNull(new String[]{imageAccessibility, titleAccessibility}), ", ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
    }

    @NotNull
    public final RecommenderPrePurchasePassBannerDataModel getBanner(@NotNull RecommenderPrePurchaseBannerContent content) {
        ColorUI colorUI;
        CTA cta;
        ColorUI colorUI2;
        CTA cta2;
        Intrinsics.checkNotNullParameter(content, "content");
        String image = content.getImage();
        ImageType imageType = ImageType.STATIC;
        ImageDefinition imageDefinition = new ImageDefinition(image, imageType, (String) null, (Integer) null, (String) null, (String) null, (Integer) null, content.getImageAccessibility(), (String) null, 0, (Bitmap) null, (String) null, 3964, (DefaultConstructorMarker) null);
        ImageDefinition imageDefinition2 = new ImageDefinition(content.getBackgroundImage(), imageType, (String) null, (Integer) null, (String) null, (String) null, (Integer) null, (String) null, (String) null, 0, (Bitmap) null, (String) null, 4092, (DefaultConstructorMarker) null);
        ColorUI colorUI3 = new ColorUI(content.getBackgroundGradient());
        TextWithAccessibility title = content.getTitle();
        Text text = title != null ? new Text(title.getText(), title.getAccessibilityText(), (TextStyle) null, (String) null, (ColorUI) null, (ColorUI) null, 60, (DefaultConstructorMarker) null) : null;
        String moduleAccessibility = content.getModuleAccessibility();
        if (moduleAccessibility == null) {
            String imageAccessibility = content.getImageAccessibility();
            TextWithAccessibility title2 = content.getTitle();
            moduleAccessibility = createModuleAccessibility(imageAccessibility, title2 != null ? title2.getAccessibilityText() : null);
        }
        String strBuildAnalyticsListValue = this.prePurchaseAnalyticsHelper.buildAnalyticsListValue();
        RecommenderPrePurchaseBannerContent.PrePurchaseBannerCTA primaryCTA = content.getPrimaryCTA();
        if (primaryCTA != null) {
            try {
                colorUI = new ColorUI(primaryCTA.getTextColor());
            } catch (IllegalArgumentException unused) {
                colorUI = null;
            }
            cta = new CTA(new Text(primaryCTA.getText(), (String) null, (TextStyle) null, (String) null, (ColorUI) null, colorUI, 30, (DefaultConstructorMarker) null), new Action.DeepLink(primaryCTA.getDeeplink(), (String) null, (Boolean) null, 6, (DefaultConstructorMarker) null), MapsKt.mapOf(new Pair[]{TuplesKt.to("link.type", "PrimaryCTA"), TuplesKt.to("page.detailname", "Lightning Lane Purchase"), TuplesKt.to("s.list1", strBuildAnalyticsListValue)}), (String) null, (String) null, false, (String) null, primaryCTA.getBackgroundColor(), primaryCTA.getBorderColor(), (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (DynamicAnalytics) null, (Set) null, 130680, (DefaultConstructorMarker) null);
        } else {
            cta = null;
        }
        RecommenderPrePurchaseBannerContent.PrePurchaseBannerCTA secondaryCTA = content.getSecondaryCTA();
        if (secondaryCTA != null) {
            try {
                colorUI2 = new ColorUI(secondaryCTA.getTextColor());
            } catch (IllegalArgumentException unused2) {
                colorUI2 = null;
            }
            cta2 = new CTA(new Text(secondaryCTA.getText(), (String) null, (TextStyle) null, (String) null, (ColorUI) null, colorUI2, 30, (DefaultConstructorMarker) null), new Action.DeepLink(secondaryCTA.getDeeplink(), (String) null, (Boolean) null, 6, (DefaultConstructorMarker) null), MapsKt.mapOf(new Pair[]{TuplesKt.to("link.type", "SecondaryCTA"), TuplesKt.to("page.detailname", "Lightning Lane Purchase"), TuplesKt.to("s.list1", strBuildAnalyticsListValue)}), (String) null, (String) null, false, (String) null, secondaryCTA.getBackgroundColor(), secondaryCTA.getBorderColor(), (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (DynamicAnalytics) null, (Set) null, 130680, (DefaultConstructorMarker) null);
        } else {
            cta2 = null;
        }
        return new RecommenderPrePurchasePassBannerDataModel(imageDefinition, imageDefinition2, colorUI3, text, moduleAccessibility, content.getModuleOrderingId(), strBuildAnalyticsListValue, cta, cta2, null, "Lightning Lane Purchase", "com.disney.dashboard.module.lightninglaneoffer");
    }
}
