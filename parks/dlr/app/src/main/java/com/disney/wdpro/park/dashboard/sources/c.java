package com.disney.wdpro.park.dashboard.sources;

import android.graphics.Bitmap;
import android.graphics.drawable.GradientDrawable;
import com.disney.wdpro.facility.model.DynamicAnalytics;
import com.disney.wdpro.recommender.core.manager.dashboard.modules.passes.post_purchase.RecommenderPostPurchaseCardsModuleListener;
import com.disney.wdpro.recommender.core.manager.dashboard.modules.passes.post_purchase.RecommenderPostPurchaseCardsModuleProvider;
import com.disney.wdpro.recommender.core.manager.dashboard.modules.passes.post_purchase.RecommenderPostPurchaseCardsModuleResult;
import com.disney.wdpro.recommender.core.manager.dashboard.modules.passes.post_purchase.RecommenderPostPurchasePassModule;
import com.disney.wdpro.recommender.core.manager.dashboard.modules.passes.post_purchase.RecommenderPostPurchasePassesContainerModule;
import com.disney.wdpro.support.dashboard.Action;
import com.disney.wdpro.support.dashboard.CTA;
import com.disney.wdpro.support.dashboard.CardItem;
import com.disney.wdpro.support.dashboard.CardSource;
import com.disney.wdpro.support.dashboard.CardsWriter;
import com.disney.wdpro.support.dashboard.Constraints;
import com.disney.wdpro.support.dashboard.ImageDefinition;
import com.disney.wdpro.support.dashboard.ImageType;
import com.disney.wdpro.support.dashboard.PassesContainerModuleItem;
import com.disney.wdpro.support.dashboard.Text;
import com.disney.wdpro.support.dashboard.VerticalModuleSubCardItem;
import com.disney.wdpro.support.flex.ColorUI;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Predicate;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Singleton
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J5\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00192\u000e\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u00132\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u001b\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00160\u001dH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010\"\u001a\u00020!2\u0006\u0010 \u001a\u00020\nH\u0003¢\u0006\u0004\b\"\u0010#J\u001f\u0010&\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010%\u001a\u00020$H\u0016¢\u0006\u0004\b&\u0010'R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010(R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010)¨\u0006*"}, d2 = {"Lcom/disney/wdpro/park/dashboard/sources/c;", "Lcom/disney/wdpro/support/dashboard/CardSource;", "Lcom/disney/wdpro/park/analytics/f;", "analyticsUtil", "Lcom/disney/wdpro/recommender/core/manager/dashboard/modules/passes/post_purchase/RecommenderPostPurchaseCardsModuleProvider;", "postPurchaseProvider", "<init>", "(Lcom/disney/wdpro/park/analytics/f;Lcom/disney/wdpro/recommender/core/manager/dashboard/modules/passes/post_purchase/RecommenderPostPurchaseCardsModuleProvider;)V", "Lcom/disney/wdpro/support/dashboard/CardsWriter;", "writer", "Lcom/disney/wdpro/recommender/core/manager/dashboard/modules/passes/post_purchase/RecommenderPostPurchasePassesContainerModule;", "moduleModel", "", "k", "(Lcom/disney/wdpro/support/dashboard/CardsWriter;Lcom/disney/wdpro/recommender/core/manager/dashboard/modules/passes/post_purchase/RecommenderPostPurchasePassesContainerModule;)V", "model", "Lcom/disney/wdpro/support/dashboard/CardItem;", "e", "(Lcom/disney/wdpro/recommender/core/manager/dashboard/modules/passes/post_purchase/RecommenderPostPurchasePassesContainerModule;)Lcom/disney/wdpro/support/dashboard/CardItem;", "", "Lcom/disney/wdpro/recommender/core/manager/dashboard/modules/passes/post_purchase/RecommenderPostPurchasePassModule;", "modelCards", "", "dynamicModuleId", "analyticsListValue", "", "Lcom/disney/wdpro/support/dashboard/VerticalModuleSubCardItem;", "g", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;)Ljava/util/List;", "", "f", "()Ljava/util/Map;", "postPurchaseModel", "", "h", "(Lcom/disney/wdpro/recommender/core/manager/dashboard/modules/passes/post_purchase/RecommenderPostPurchasePassesContainerModule;)Z", "Lcom/disney/wdpro/support/dashboard/Constraints;", "newConstraints", "onRefreshRequested", "(Lcom/disney/wdpro/support/dashboard/CardsWriter;Lcom/disney/wdpro/support/dashboard/Constraints;)V", "Lcom/disney/wdpro/park/analytics/f;", "Lcom/disney/wdpro/recommender/core/manager/dashboard/modules/passes/post_purchase/RecommenderPostPurchaseCardsModuleProvider;", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCardPassesSource.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CardPassesSource.kt\ncom/disney/wdpro/park/dashboard/sources/CardPassesSource\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,168:1\n1563#2:169\n1634#2,3:170\n*S KotlinDebug\n*F\n+ 1 CardPassesSource.kt\ncom/disney/wdpro/park/dashboard/sources/CardPassesSource\n*L\n103#1:169\n103#1:170,3\n*E\n"})
public final class c implements CardSource {
    public static final int $stable = 8;

    @NotNull
    private final com.disney.wdpro.park.analytics.f analyticsUtil;

    @NotNull
    private final RecommenderPostPurchaseCardsModuleProvider postPurchaseProvider;

    @Metadata(d1 = {"\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001d\u0010\u0006\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"com/disney/wdpro/park/dashboard/sources/c$a", "Lcom/disney/wdpro/recommender/core/manager/dashboard/modules/passes/post_purchase/RecommenderPostPurchaseCardsModuleListener;", "Lcom/disney/wdpro/commons/t;", "Lcom/disney/wdpro/recommender/core/manager/dashboard/modules/passes/post_purchase/RecommenderPostPurchaseCardsModuleResult;", "result", "", "onChange", "(Lcom/disney/wdpro/commons/t;)V", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a implements RecommenderPostPurchaseCardsModuleListener {
        final /* synthetic */ CardsWriter $writer;
        final /* synthetic */ c this$0;

        a(CardsWriter cardsWriter, c cVar) {
            this.$writer = cardsWriter;
            this.this$0 = cVar;
        }

        public void onChange(com.disney.wdpro.commons.t<RecommenderPostPurchaseCardsModuleResult> result) {
            Intrinsics.checkNotNullParameter(result, "result");
            if (!result.isSuccess() || result.getPayload() == null || !((RecommenderPostPurchaseCardsModuleResult) result.getPayload()).getSuccess()) {
                this.$writer.delete(CardItem.Module.PASSES_CONTAINER_MODULE);
                return;
            }
            RecommenderPostPurchasePassesContainerModule dataModel = ((RecommenderPostPurchaseCardsModuleResult) result.getPayload()).getDataModel();
            if (dataModel != null) {
                c cVar = this.this$0;
                CardsWriter cardsWriter = this.$writer;
                if (cVar.h(dataModel)) {
                    cVar.k(cardsWriter, dataModel);
                } else {
                    cardsWriter.delete(CardItem.Module.PASSES_CONTAINER_MODULE);
                }
            }
        }
    }

    @Inject
    public c(@NotNull com.disney.wdpro.park.analytics.f fVar, @NotNull RecommenderPostPurchaseCardsModuleProvider recommenderPostPurchaseCardsModuleProvider) {
        Intrinsics.checkNotNullParameter(fVar, "analyticsUtil");
        Intrinsics.checkNotNullParameter(recommenderPostPurchaseCardsModuleProvider, "postPurchaseProvider");
        this.analyticsUtil = fVar;
        this.postPurchaseProvider = recommenderPostPurchaseCardsModuleProvider;
    }

    private final CardItem e(RecommenderPostPurchasePassesContainerModule model) {
        CardItem.Module module = CardItem.Module.PASSES_CONTAINER_MODULE;
        String id = module.getId();
        ColorUI backgroundGradient = model.getBackgroundGradient();
        Text title = model.getTitle();
        String iconURL = model.getIconURL();
        String titleAccessibility = model.getTitleAccessibility();
        String analyticsListValue = model.getAnalyticsListValue();
        if (analyticsListValue == null) {
            analyticsListValue = "";
        }
        String str = analyticsListValue;
        return new PassesContainerModuleItem(module, id, (String) null, (Text) null, str, title, titleAccessibility, iconURL, backgroundGradient, g(model.getCards(), id, str), f(), 12, (DefaultConstructorMarker) null);
    }

    private final Map<String, String> f() {
        return MapsKt.mapOf(new Pair[]{TuplesKt.to("action", com.disney.wdpro.park.analytics.a.CARD_PASSES_CONTAINER), TuplesKt.to("link.category", "Dashboard")});
    }

    private final List<VerticalModuleSubCardItem> g(List<RecommenderPostPurchasePassModule> modelCards, String dynamicModuleId, String analyticsListValue) {
        Text text;
        Text text2;
        Text text3;
        List listEmptyList = null;
        if (modelCards != null) {
            List<RecommenderPostPurchasePassModule> list = modelCards;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            for (RecommenderPostPurchasePassModule recommenderPostPurchasePassModule : list) {
                com.disney.wdpro.park.analytics.f fVar = this.analyticsUtil;
                CTA primaryCTA = recommenderPostPurchasePassModule.getPrimaryCTA();
                String text4 = (primaryCTA == null || (text3 = primaryCTA.getText()) == null) ? null : text3.getText();
                Text title = recommenderPostPurchasePassModule.getTitle();
                String text5 = title != null ? title.getText() : null;
                Text title2 = recommenderPostPurchasePassModule.getTitle();
                Map<String, String> mapG = fVar.g(text4, text5, null, dynamicModuleId, null, null, title2 != null ? title2.getText() : null, analyticsListValue);
                com.disney.wdpro.park.analytics.f fVar2 = this.analyticsUtil;
                CTA secondaryCTA = recommenderPostPurchasePassModule.getSecondaryCTA();
                String text6 = (secondaryCTA == null || (text2 = secondaryCTA.getText()) == null) ? null : text2.getText();
                Text title3 = recommenderPostPurchasePassModule.getTitle();
                String text7 = title3 != null ? title3.getText() : null;
                ImageDefinition image = recommenderPostPurchasePassModule.getImage();
                String imageRef = image != null ? image.getImageRef() : null;
                CTA secondaryCTA2 = recommenderPostPurchasePassModule.getSecondaryCTA();
                String text8 = (secondaryCTA2 == null || (text = secondaryCTA2.getText()) == null) ? null : text.getText();
                String contentId = recommenderPostPurchasePassModule.getContentId();
                Text title4 = recommenderPostPurchasePassModule.getTitle();
                Map<String, String> mapG2 = fVar2.g(text6, text7, imageRef, dynamicModuleId, text8, contentId, title4 != null ? title4.getText() : null, analyticsListValue);
                CTA primaryCTA2 = recommenderPostPurchasePassModule.getPrimaryCTA();
                CTA ctaCopy$default = primaryCTA2 != null ? CTA.copy$default(primaryCTA2, (Text) null, (Action) null, mapG, (String) null, (String) null, false, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (DynamicAnalytics) null, (Set) null, 131067, (Object) null) : null;
                CTA secondaryCTA3 = recommenderPostPurchasePassModule.getSecondaryCTA();
                CTA ctaCopy$default2 = secondaryCTA3 != null ? CTA.copy$default(secondaryCTA3, (Text) null, (Action) null, mapG2, (String) null, (String) null, false, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (DynamicAnalytics) null, (Set) null, 131067, (Object) null) : null;
                Text header = recommenderPostPurchasePassModule.getHeader();
                Text title5 = recommenderPostPurchasePassModule.getTitle();
                Text subtitle = recommenderPostPurchasePassModule.getSubtitle();
                String accessibility = recommenderPostPurchasePassModule.getAccessibility();
                ImageDefinition image2 = recommenderPostPurchasePassModule.getImage();
                ColorUI backgroundGradient = recommenderPostPurchasePassModule.getBackgroundGradient();
                GradientDrawable.Orientation backgroundGradientDirection = recommenderPostPurchasePassModule.getBackgroundGradientDirection();
                String backgroundImageUrl = recommenderPostPurchasePassModule.getBackgroundImageUrl();
                ImageType backgroundImageType = recommenderPostPurchasePassModule.getBackgroundImageType();
                if (backgroundImageType == null) {
                    backgroundImageType = ImageType.STATIC;
                }
                arrayList.add(new VerticalModuleSubCardItem(header, title5, subtitle, accessibility, backgroundGradient, backgroundGradientDirection, new ImageDefinition(backgroundImageUrl, backgroundImageType, (String) null, (Integer) null, (String) null, (String) null, (Integer) null, (String) null, (String) null, 0, (Bitmap) null, (String) null, 4092, (DefaultConstructorMarker) null), image2, ctaCopy$default, ctaCopy$default2, (Action.DeepLink) null, (String) null, (CTA) null, false, 15360, (DefaultConstructorMarker) null));
            }
            listEmptyList = arrayList;
        }
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        return CollectionsKt.toMutableList(listEmptyList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean h(RecommenderPostPurchasePassesContainerModule postPurchaseModel) {
        Text title = postPurchaseModel.getTitle();
        String text = title != null ? title.getText() : null;
        if (text != null && !StringsKt.isBlank(text)) {
            List cards = postPurchaseModel.getCards();
            if (cards != null) {
                final Function1 function1 = new Function1() { // from class: com.disney.wdpro.park.dashboard.sources.a
                    public final Object invoke(Object obj) {
                        return Boolean.valueOf(c.i((RecommenderPostPurchasePassModule) obj));
                    }
                };
                cards.removeIf(new Predicate() { // from class: com.disney.wdpro.park.dashboard.sources.b
                    @Override // java.util.function.Predicate
                    public final boolean test(Object obj) {
                        return c.j(function1, obj);
                    }
                });
            }
            List cards2 = postPurchaseModel.getCards();
            if (cards2 != null) {
                return !cards2.isEmpty();
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean i(RecommenderPostPurchasePassModule recommenderPostPurchasePassModule) {
        Intrinsics.checkNotNullParameter(recommenderPostPurchasePassModule, "it");
        Text title = recommenderPostPurchasePassModule.getTitle();
        String text = title != null ? title.getText() : null;
        return text == null || StringsKt.isBlank(text);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean j(Function1 function1, Object obj) {
        return ((Boolean) function1.invoke(obj)).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void k(CardsWriter writer, RecommenderPostPurchasePassesContainerModule moduleModel) {
        writer.upsert(e(moduleModel));
    }

    @NotNull
    public /* bridge */ String getMinAppVersion(@NotNull Constraints constraints) {
        return super.getMinAppVersion(constraints);
    }

    public void onRefreshRequested(@NotNull CardsWriter writer, @NotNull Constraints newConstraints) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(newConstraints, "newConstraints");
        this.postPurchaseProvider.getPostPurchaseCardsModuleDataModel(new a(writer, this));
    }

    public /* bridge */ void onStopRefresh() {
        super.onStopRefresh();
    }
}
