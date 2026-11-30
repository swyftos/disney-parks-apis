package com.disney.wdpro.park.dashboard.sources;

import android.graphics.Bitmap;
import com.disney.wdpro.facility.model.Card;
import com.disney.wdpro.facility.model.CardCTA;
import com.disney.wdpro.facility.model.CardsListVariant;
import com.disney.wdpro.facility.model.DynamicAnalytics;
import com.disney.wdpro.facility.model.VideoModule;
import com.disney.wdpro.support.dashboard.Action;
import com.disney.wdpro.support.dashboard.CTA;
import com.disney.wdpro.support.dashboard.CardItem;
import com.disney.wdpro.support.dashboard.CardSource;
import com.disney.wdpro.support.dashboard.CardsWriter;
import com.disney.wdpro.support.dashboard.Constraints;
import com.disney.wdpro.support.dashboard.ImageDefinition;
import com.disney.wdpro.support.dashboard.ImageType;
import com.disney.wdpro.support.dashboard.MultiCardItem;
import com.disney.wdpro.support.dashboard.ShowcaseItem;
import com.disney.wdpro.support.dashboard.Text;
import com.disney.wdpro.support.dashboard.TextStyle;
import com.disney.wdpro.support.flex.ColorUI;
import com.fasterxml.jackson.databind.JsonNode;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Singleton
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 /2\u00020\u0001:\u0001$B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J+\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\n2\u0006\u0010\t\u001a\u00020\b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ-\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0006\u0010\t\u001a\u00020\b2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\u0010\u0012\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J'\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJc\u0010$\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0#2\b\u0010\u001c\u001a\u0004\u0018\u00010\b2\u0006\u0010\u001d\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010 \u001a\u00020\u001e2\b\b\u0002\u0010!\u001a\u00020\u00182\b\u0010\u0012\u001a\u0004\u0018\u00010\b2\b\u0010\"\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b$\u0010%J\u001f\u0010+\u001a\u00020*2\u0006\u0010'\u001a\u00020&2\u0006\u0010)\u001a\u00020(H\u0016¢\u0006\u0004\b+\u0010,R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010-R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010.¨\u00060"}, d2 = {"Lcom/disney/wdpro/park/dashboard/sources/e0;", "Lcom/disney/wdpro/support/dashboard/CardSource;", "Lyn/a0;", "repository", "Lcom/disney/wdpro/park/analytics/f;", "analyticsUtil", "<init>", "(Lyn/a0;Lcom/disney/wdpro/park/analytics/f;)V", "", "title", "", "Lcom/disney/wdpro/facility/model/Card;", "videoList", "Lcom/disney/wdpro/support/dashboard/ShowcaseItem;", "d", "(Ljava/lang/String;Ljava/util/List;)Ljava/util/List;", "Lcom/disney/wdpro/facility/model/CTA;", "cardCTA", "buttonType", "Lcom/disney/wdpro/support/dashboard/CTA;", "b", "(Ljava/lang/String;Lcom/disney/wdpro/facility/model/CTA;Ljava/lang/String;)Lcom/disney/wdpro/support/dashboard/CTA;", "Lcom/disney/wdpro/facility/model/VideoModule;", "videoModule", "", com.disney.wdpro.park.analytics.a.ON_PROPERTY, "c", "(Lcom/disney/wdpro/facility/model/VideoModule;Z)Ljava/util/List;", "ctaText", "videoCard", "", "index", "size", "isTile", "analyticsTitle", "", "a", "(Ljava/lang/String;Lcom/disney/wdpro/facility/model/Card;Ljava/lang/String;IIZLjava/lang/String;Ljava/lang/String;)Ljava/util/Map;", "Lcom/disney/wdpro/support/dashboard/CardsWriter;", "writer", "Lcom/disney/wdpro/support/dashboard/Constraints;", "newConstraints", "", "onRefreshRequested", "(Lcom/disney/wdpro/support/dashboard/CardsWriter;Lcom/disney/wdpro/support/dashboard/Constraints;)V", "Lyn/a0;", "Lcom/disney/wdpro/park/analytics/f;", "Companion", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMultiVideoSource.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MultiVideoSource.kt\ncom/disney/wdpro/park/dashboard/sources/MultiVideoSource\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,123:1\n1878#2,2:124\n1880#2:127\n1#3:126\n*S KotlinDebug\n*F\n+ 1 MultiVideoSource.kt\ncom/disney/wdpro/park/dashboard/sources/MultiVideoSource\n*L\n66#1:124,2\n66#1:127\n*E\n"})
public final class e0 implements CardSource {

    @NotNull
    public static final String EMPTY_STRING = "";

    @NotNull
    private final com.disney.wdpro.park.analytics.f analyticsUtil;

    @NotNull
    private final yn.a0 repository;
    public static final int $stable = 8;

    @Inject
    public e0(@NotNull yn.a0 a0Var, @NotNull com.disney.wdpro.park.analytics.f fVar) {
        Intrinsics.checkNotNullParameter(a0Var, "repository");
        Intrinsics.checkNotNullParameter(fVar, "analyticsUtil");
        this.repository = a0Var;
        this.analyticsUtil = fVar;
    }

    private final Map<String, String> a(String ctaText, Card videoCard, String title, int index, int size, boolean isTile, String buttonType, String analyticsTitle) {
        com.disney.wdpro.park.analytics.f fVar = this.analyticsUtil;
        String thumbnailGifUrl = videoCard.getThumbnailGifUrl();
        if (thumbnailGifUrl == null) {
            thumbnailGifUrl = videoCard.getThumbnailUrl();
        }
        Map<String, String> mapI = com.disney.wdpro.park.analytics.f.i(fVar, ctaText, title, thumbnailGifUrl, CardItem.Module.MULTI_VIDEO, buttonType, null, analyticsTitle == null ? "" : analyticsTitle, null, 128, null);
        if (!isTile) {
            mapI.put(com.disney.wdpro.park.analytics.a.LINK_TYPE, com.disney.wdpro.park.analytics.a.VIDEO_CONTENT_BUTTON_TEXT);
            return mapI;
        }
        mapI.put(com.disney.wdpro.park.analytics.a.LINK_TYPE, com.disney.wdpro.park.analytics.a.VIDEO_LINK_TYPE_TILE_AREA);
        mapI.put(com.disney.wdpro.park.analytics.a.IMAGEORDER, (index + 1) + ":" + size);
        return mapI;
    }

    private final CTA b(String title, com.disney.wdpro.facility.model.CTA cardCTA, String buttonType) {
        if (cardCTA == null) {
            return null;
        }
        Map mapI = com.disney.wdpro.park.analytics.f.i(this.analyticsUtil, cardCTA.getText(), title, "", CardItem.Module.MULTI_VIDEO, buttonType, null, null, null, 224, null);
        String text = cardCTA.getText();
        Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
        Text text2 = new Text(text, (String) null, (TextStyle) null, (String) null, (ColorUI) null, (ColorUI) null, 62, (DefaultConstructorMarker) null);
        String deeplink = cardCTA.getDeeplink();
        Intrinsics.checkNotNullExpressionValue(deeplink, "getDeeplink(...)");
        return new CTA(text2, new Action.DeepLink(deeplink, (String) null, (Boolean) null, 6, (DefaultConstructorMarker) null), mapI, (String) null, (String) null, false, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (DynamicAnalytics) null, (Set) null, 131064, (DefaultConstructorMarker) null);
    }

    private final List<Card> c(VideoModule videoModule, boolean onProperty) {
        List cards;
        CardsListVariant inPark = onProperty ? videoModule.getInPark() : videoModule.getOffPark();
        if (inPark == null || !inPark.getVisible().booleanValue() || (cards = inPark.getCards()) == null || cards.isEmpty()) {
            return null;
        }
        return inPark.getCards();
    }

    private final List<ShowcaseItem> d(String title, List<? extends Card> videoList) {
        ArrayList arrayList = new ArrayList();
        int i = 0;
        for (Object obj : videoList) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            Card card = (Card) obj;
            CardCTA ctas = card.getCtas();
            String cta = null;
            if (ctas != null) {
                Text text = new Text("", (String) null, (TextStyle) null, (String) null, (ColorUI) null, (ColorUI) null, 62, (DefaultConstructorMarker) null);
                String deeplink = ctas.getDeeplink();
                Intrinsics.checkNotNullExpressionValue(deeplink, "getDeeplink(...)");
                JsonNode content = ctas.getContent();
                cta = new CTA(text, new Action.DeepLink(deeplink, content != null ? content.toString() : null, (Boolean) null, 4, (DefaultConstructorMarker) null), a(ctas.getText(), card, title, i, videoList.size(), true, com.disney.wdpro.park.analytics.a.LINK_TYPE_CONTENT, card.getAnalyticsTitle()), (String) null, (String) null, false, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (DynamicAnalytics) null, (Set) null, 131064, (DefaultConstructorMarker) null);
            }
            com.disney.wdpro.park.analytics.f fVar = this.analyticsUtil;
            String thumbnailGifUrl = card.getThumbnailGifUrl();
            if (thumbnailGifUrl == null) {
                thumbnailGifUrl = card.getThumbnailUrl();
            }
            Map mapI = com.disney.wdpro.park.analytics.f.i(fVar, "", title, thumbnailGifUrl, CardItem.Module.MULTI_VIDEO, com.disney.wdpro.park.analytics.a.LINK_TYPE_CONTENT, card.getAnalyticsTitle(), null, null, 192, null);
            mapI.put("action", com.disney.wdpro.park.analytics.a.ACTION_MULTIVIDEO_SWIPE);
            mapI.put(com.disney.wdpro.park.analytics.a.IMAGEORDER, i2 + ":" + videoList.size());
            arrayList.add(new ShowcaseItem((CTA) null, (CTA) null, cta, (String) null, new ImageDefinition(card.getThumbnailGifUrl(), (ImageType) null, (String) null, (Integer) null, (String) null, (String) null, (Integer) null, (String) null, card.getThumbnailUrl(), 0, (Bitmap) null, (String) null, 3838, (DefaultConstructorMarker) null), new Text("", card.getAccessibilityTitle(), (TextStyle) null, (String) null, (ColorUI) null, (ColorUI) null, 60, (DefaultConstructorMarker) null), (Text) null, false, mapI, (String) null, 715, (DefaultConstructorMarker) null));
            i = i2;
        }
        return arrayList;
    }

    @NotNull
    public /* bridge */ String getMinAppVersion(@NotNull Constraints constraints) {
        return super.getMinAppVersion(constraints);
    }

    public void onRefreshRequested(@NotNull CardsWriter writer, @NotNull Constraints newConstraints) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(newConstraints, "newConstraints");
        VideoModule videoModuleC = this.repository.c();
        if (videoModuleC == null) {
            writer.delete(CardItem.Module.MULTI_VIDEO);
            return;
        }
        List<Card> listC = c(videoModuleC, newConstraints.getOnProperty());
        if (listC == null) {
            writer.delete(CardItem.Module.MULTI_VIDEO);
            Unit unit = Unit.INSTANCE;
            return;
        }
        String title = videoModuleC.getTitle();
        Intrinsics.checkNotNullExpressionValue(title, "getTitle(...)");
        Text text = new Text(title, (String) null, (TextStyle) null, (String) null, (ColorUI) null, (ColorUI) null, 62, (DefaultConstructorMarker) null);
        String subtitle = videoModuleC.getSubtitle();
        Intrinsics.checkNotNullExpressionValue(subtitle, "getSubtitle(...)");
        Text text2 = new Text(subtitle, (String) null, (TextStyle) null, (String) null, (ColorUI) null, (ColorUI) null, 62, (DefaultConstructorMarker) null);
        CardItem.Module module = CardItem.Module.MULTI_VIDEO;
        String analyticsListValue = videoModuleC.getAnalyticsListValue();
        String title2 = videoModuleC.getTitle();
        Intrinsics.checkNotNullExpressionValue(title2, "getTitle(...)");
        CTA ctaB = b(title2, videoModuleC.getPrimaryCta(), com.disney.wdpro.park.analytics.a.PRIMARY_BUTTON_ID);
        String title3 = videoModuleC.getTitle();
        Intrinsics.checkNotNullExpressionValue(title3, "getTitle(...)");
        CTA ctaB2 = b(title3, videoModuleC.getSecondaryCta(), com.disney.wdpro.park.analytics.a.SECONDARY_BUTTON_ID);
        String title4 = videoModuleC.getTitle();
        Intrinsics.checkNotNullExpressionValue(title4, "getTitle(...)");
        writer.upsert(new MultiCardItem(module, (String) null, (String) null, (Text) null, analyticsListValue, text, text2, ctaB, ctaB2, d(title4, listC), (String) null, (String) null, 3086, (DefaultConstructorMarker) null));
    }

    public /* bridge */ void onStopRefresh() {
        super.onStopRefresh();
    }
}
