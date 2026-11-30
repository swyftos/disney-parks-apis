package com.disney.wdpro.park.dashboard.sources;

import com.disney.wdpro.facility.model.CardCTA;
import com.disney.wdpro.facility.model.DynamicAnalytics;
import com.disney.wdpro.recommender.core.manager.dashboard.modules.RecommenderDashboardModelDataModel;
import com.disney.wdpro.recommender.core.manager.dashboard.modules.genieplusoffer.RecommenderGenieOfferCardDataModelImpl;
import com.disney.wdpro.recommender.core.manager.dashboard.modules.genieplusoffer.RecommenderGenieOfferCardDataRefreshResult;
import com.disney.wdpro.recommender.core.manager.dashboard.modules.genieplusoffer.RecommenderGenieOfferCardListener;
import com.disney.wdpro.recommender.core.manager.dashboard.modules.genieplusoffer.RecommenderGenieOfferCardProvider;
import com.disney.wdpro.support.dashboard.Action;
import com.disney.wdpro.support.dashboard.CTA;
import com.disney.wdpro.support.dashboard.CardItem;
import com.disney.wdpro.support.dashboard.CardSource;
import com.disney.wdpro.support.dashboard.CardsWriter;
import com.disney.wdpro.support.dashboard.Constraints;
import com.disney.wdpro.support.dashboard.HomeScreenBannerCardItem;
import com.disney.wdpro.support.dashboard.ImageDefinition;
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
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Singleton
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0010\u0010\u0011JM\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\u0010\u0014\u001a\u0004\u0018\u00010\u00122\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\b\u0010\u0019\u001a\u0004\u0018\u00010\u00122\b\u0010\u001a\u001a\u0004\u0018\u00010\u0012H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJM\u0010\u001f\u001a\u0004\u0018\u00010\u001b2\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\u0010\u0014\u001a\u0004\u0018\u00010\u00122\b\u0010\u001e\u001a\u0004\u0018\u00010\u00152\b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\b\u0010\u0019\u001a\u0004\u0018\u00010\u00122\b\u0010\u001a\u001a\u0004\u0018\u00010\u0012H\u0002¢\u0006\u0004\b\u001f\u0010\u001dJ\u001b\u0010!\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00120 H\u0002¢\u0006\u0004\b!\u0010\"J\u001f\u0010%\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010$\u001a\u00020#H\u0016¢\u0006\u0004\b%\u0010&R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010'R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010(¨\u0006)"}, d2 = {"Lcom/disney/wdpro/park/dashboard/sources/i0;", "Lcom/disney/wdpro/support/dashboard/CardSource;", "Lcom/disney/wdpro/park/analytics/f;", "analyticsUtil", "Lcom/disney/wdpro/recommender/core/manager/dashboard/modules/genieplusoffer/RecommenderGenieOfferCardProvider;", "recommenderProvider", "<init>", "(Lcom/disney/wdpro/park/analytics/f;Lcom/disney/wdpro/recommender/core/manager/dashboard/modules/genieplusoffer/RecommenderGenieOfferCardProvider;)V", "Lcom/disney/wdpro/support/dashboard/CardsWriter;", "writer", "Lcom/disney/wdpro/recommender/core/manager/dashboard/modules/RecommenderDashboardModelDataModel;", "moduleModel", "", "f", "(Lcom/disney/wdpro/support/dashboard/CardsWriter;Lcom/disney/wdpro/recommender/core/manager/dashboard/modules/RecommenderDashboardModelDataModel;)V", "Lcom/disney/wdpro/support/dashboard/CardItem;", "c", "(Lcom/disney/wdpro/recommender/core/manager/dashboard/modules/RecommenderDashboardModelDataModel;)Lcom/disney/wdpro/support/dashboard/CardItem;", "", com.disney.wdpro.park.analytics.a.TEMPLATE, "title", "Lcom/disney/wdpro/support/dashboard/HomeScreenBannerCardItem$Background;", "cardImage", "Lcom/disney/wdpro/recommender/core/manager/dashboard/modules/genieplusoffer/RecommenderGenieOfferCardDataModelImpl$StyleAndCardCTA;", "styleAndCardCta", "buttonType", "dynamicModuleId", "Lcom/disney/wdpro/support/dashboard/CTA;", "d", "(Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/support/dashboard/HomeScreenBannerCardItem$Background;Lcom/disney/wdpro/recommender/core/manager/dashboard/modules/genieplusoffer/RecommenderGenieOfferCardDataModelImpl$StyleAndCardCTA;Ljava/lang/String;Ljava/lang/String;)Lcom/disney/wdpro/support/dashboard/CTA;", "imageRef", "b", "", "e", "()Ljava/util/Map;", "Lcom/disney/wdpro/support/dashboard/Constraints;", "newConstraints", "onRefreshRequested", "(Lcom/disney/wdpro/support/dashboard/CardsWriter;Lcom/disney/wdpro/support/dashboard/Constraints;)V", "Lcom/disney/wdpro/park/analytics/f;", "Lcom/disney/wdpro/recommender/core/manager/dashboard/modules/genieplusoffer/RecommenderGenieOfferCardProvider;", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRecommenderOfferSource.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RecommenderOfferSource.kt\ncom/disney/wdpro/park/dashboard/sources/RecommenderOfferSource\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,183:1\n1#2:184\n*E\n"})
public final class i0 implements CardSource {
    public static final int $stable = 8;

    @NotNull
    private final com.disney.wdpro.park.analytics.f analyticsUtil;

    @NotNull
    private final RecommenderGenieOfferCardProvider recommenderProvider;

    @Metadata(d1 = {"\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001d\u0010\u0006\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"com/disney/wdpro/park/dashboard/sources/i0$a", "Lcom/disney/wdpro/recommender/core/manager/dashboard/modules/genieplusoffer/RecommenderGenieOfferCardListener;", "Lcom/disney/wdpro/commons/t;", "Lcom/disney/wdpro/recommender/core/manager/dashboard/modules/genieplusoffer/RecommenderGenieOfferCardDataRefreshResult;", "result", "", "onChange", "(Lcom/disney/wdpro/commons/t;)V", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a implements RecommenderGenieOfferCardListener {
        final /* synthetic */ CardsWriter $writer;
        final /* synthetic */ i0 this$0;

        a(CardsWriter cardsWriter, i0 i0Var) {
            this.$writer = cardsWriter;
            this.this$0 = i0Var;
        }

        public void onChange(com.disney.wdpro.commons.t<RecommenderGenieOfferCardDataRefreshResult> result) {
            Intrinsics.checkNotNullParameter(result, "result");
            if (!result.isSuccess() || result.getPayload() == null || !((RecommenderGenieOfferCardDataRefreshResult) result.getPayload()).getSuccess()) {
                this.$writer.delete(CardItem.Module.RECOMMENDER_OFFER);
            } else {
                this.this$0.f(this.$writer, ((RecommenderGenieOfferCardDataRefreshResult) result.getPayload()).getDataModel());
            }
        }
    }

    @Inject
    public i0(@NotNull com.disney.wdpro.park.analytics.f fVar, @NotNull RecommenderGenieOfferCardProvider recommenderGenieOfferCardProvider) {
        Intrinsics.checkNotNullParameter(fVar, "analyticsUtil");
        Intrinsics.checkNotNullParameter(recommenderGenieOfferCardProvider, "recommenderProvider");
        this.analyticsUtil = fVar;
        this.recommenderProvider = recommenderGenieOfferCardProvider;
    }

    private final CTA b(String templateType, String title, HomeScreenBannerCardItem.Background imageRef, RecommenderGenieOfferCardDataModelImpl.StyleAndCardCTA styleAndCardCta, String buttonType, String dynamicModuleId) {
        String deeplink;
        ImageDefinition backgroundImage;
        CardCTA cardInfo = styleAndCardCta != null ? styleAndCardCta.getCardInfo() : null;
        if (cardInfo == null || (deeplink = cardInfo.getDeeplink()) == null || StringsKt.isBlank(deeplink)) {
            return null;
        }
        com.disney.wdpro.park.analytics.f fVar = this.analyticsUtil;
        String text = cardInfo.getText();
        String imageRef2 = (imageRef == null || (backgroundImage = imageRef.getBackgroundImage()) == null) ? null : backgroundImage.getImageRef();
        Map analytics = styleAndCardCta.getAnalytics();
        Map mapJ = com.disney.wdpro.park.analytics.f.j(fVar, text, title, imageRef2, dynamicModuleId, buttonType, templateType, analytics != null ? (String) analytics.get(com.disney.wdpro.park.analytics.a.PAGE_DETAILNAME) : null, null, 128, null);
        Map analytics2 = styleAndCardCta.getAnalytics();
        if (analytics2 != null) {
            mapJ.putAll(analytics2);
        }
        String text2 = cardInfo.getText();
        if (text2 == null) {
            text2 = "";
        }
        Text text3 = new Text(text2, (String) null, (TextStyle) null, (String) null, (ColorUI) null, (ColorUI) null, 62, (DefaultConstructorMarker) null);
        String deeplink2 = cardInfo.getDeeplink();
        Intrinsics.checkNotNullExpressionValue(deeplink2, "getDeeplink(...)");
        return new CTA(text3, new Action.DeepLink(deeplink2, (String) null, (Boolean) null, 6, (DefaultConstructorMarker) null), mapJ, (String) null, (String) null, false, styleAndCardCta.getTextColorHex(), (String) null, styleAndCardCta.getBorderColorHex(), (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (DynamicAnalytics) null, (Set) null, 130744, (DefaultConstructorMarker) null);
    }

    private final CardItem c(RecommenderDashboardModelDataModel moduleModel) {
        String moduleOrderingId = moduleModel.getModuleOrderingId();
        if (moduleOrderingId == null) {
            moduleOrderingId = "";
        }
        String str = moduleOrderingId;
        String id = CardItem.Template.HOME_SCREEN_BANNER.getId();
        CardItem.Module module = CardItem.Module.RECOMMENDER_OFFER;
        Text title = moduleModel.getTitle();
        Text subtitle = moduleModel.getSubtitle();
        String analyticsListValue = moduleModel.getAnalyticsListValue();
        if (analyticsListValue == null) {
            analyticsListValue = com.disney.wdpro.park.analytics.a.UNDEFINED;
        }
        String str2 = analyticsListValue;
        Text title2 = moduleModel.getTitle();
        CTA ctaB = b(id, title2 != null ? title2.getText() : null, moduleModel.getCardImage(), moduleModel.getModuleCTA(), com.disney.wdpro.park.analytics.a.LINK_TYPE_CONTENT, str);
        Text title3 = moduleModel.getTitle();
        CTA ctaD = d(id, title3 != null ? title3.getText() : null, moduleModel.getCardImage(), moduleModel.getPrimaryCTA(), com.disney.wdpro.park.analytics.a.PRIMARY_BUTTON_ID, str);
        Text title4 = moduleModel.getTitle();
        return new HomeScreenBannerCardItem(module, str, (String) null, (Text) null, str2, title, subtitle, (Text) null, moduleModel.getCardImage(), moduleModel.getCardLogo(), ctaD, d(id, title4 != null ? title4.getText() : null, moduleModel.getCardImage(), moduleModel.getSecondaryCTA(), com.disney.wdpro.park.analytics.a.SECONDARY_BUTTON_ID, str), ctaB, e(), (CardItem.Feature) null, 16396, (DefaultConstructorMarker) null);
    }

    private final CTA d(String templateType, String title, HomeScreenBannerCardItem.Background cardImage, RecommenderGenieOfferCardDataModelImpl.StyleAndCardCTA styleAndCardCta, String buttonType, String dynamicModuleId) {
        Map analytics;
        Map analytics2;
        ImageDefinition backgroundImage;
        CardCTA cardInfo = styleAndCardCta != null ? styleAndCardCta.getCardInfo() : null;
        String text = cardInfo != null ? cardInfo.getText() : null;
        String deeplink = cardInfo != null ? cardInfo.getDeeplink() : null;
        Map mapJ = com.disney.wdpro.park.analytics.f.j(this.analyticsUtil, text, title, (cardImage == null || (backgroundImage = cardImage.getBackgroundImage()) == null) ? null : backgroundImage.getImageRef(), dynamicModuleId, buttonType, templateType, (styleAndCardCta == null || (analytics2 = styleAndCardCta.getAnalytics()) == null) ? null : (String) analytics2.get(com.disney.wdpro.park.analytics.a.PAGE_DETAILNAME), null, 128, null);
        if (styleAndCardCta != null && (analytics = styleAndCardCta.getAnalytics()) != null) {
            mapJ.putAll(analytics);
        }
        if (text == null || deeplink == null) {
            return null;
        }
        return new CTA(new Text(text, (String) null, (TextStyle) null, (String) null, (ColorUI) null, (ColorUI) null, 62, (DefaultConstructorMarker) null), new Action.DeepLink(deeplink, (String) null, (Boolean) null, 6, (DefaultConstructorMarker) null), mapJ, (String) null, (String) null, false, styleAndCardCta.getTextColorHex(), (String) null, styleAndCardCta.getBorderColorHex(), (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (DynamicAnalytics) null, (Set) null, 130744, (DefaultConstructorMarker) null);
    }

    private final Map<String, String> e() {
        return MapsKt.mapOf(new Pair[]{TuplesKt.to("action", com.disney.wdpro.park.analytics.a.RECOMMENDER_OFFER), TuplesKt.to("link.category", "Dashboard")});
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void f(CardsWriter writer, RecommenderDashboardModelDataModel moduleModel) {
        CardItem cardItemC = c(moduleModel);
        if (cardItemC != null) {
            writer.upsert(cardItemC);
        }
    }

    @NotNull
    public /* bridge */ String getMinAppVersion(@NotNull Constraints constraints) {
        return super.getMinAppVersion(constraints);
    }

    public void onRefreshRequested(@NotNull CardsWriter writer, @NotNull Constraints newConstraints) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(newConstraints, "newConstraints");
        if (newConstraints.getAuthenticated()) {
            this.recommenderProvider.getRecommenderGenieOfferCardDataModel(new a(writer, this));
        }
    }

    public /* bridge */ void onStopRefresh() {
        super.onStopRefresh();
    }
}
