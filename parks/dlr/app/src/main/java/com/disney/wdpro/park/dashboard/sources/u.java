package com.disney.wdpro.park.dashboard.sources;

import android.content.Context;
import android.graphics.Bitmap;
import com.disney.wdpro.facility.model.CardCTA;
import com.disney.wdpro.facility.model.DynamicAnalytics;
import com.disney.wdpro.facility.model.FeaturedHappeningItem;
import com.disney.wdpro.facility.model.FeaturedHappeningModule;
import com.disney.wdpro.photopass_plus.activities.PhotoPassPlusActivityWDW;
import com.disney.wdpro.support.dashboard.Action;
import com.disney.wdpro.support.dashboard.CTA;
import com.disney.wdpro.support.dashboard.CardItem;
import com.disney.wdpro.support.dashboard.CardSource;
import com.disney.wdpro.support.dashboard.CardsWriter;
import com.disney.wdpro.support.dashboard.Constraints;
import com.disney.wdpro.support.dashboard.ImageDefinition;
import com.disney.wdpro.support.dashboard.ImageOrientation;
import com.disney.wdpro.support.dashboard.ImageType;
import com.disney.wdpro.support.dashboard.ShowcaseBaseCardItem;
import com.disney.wdpro.support.dashboard.ShowcaseItem;
import com.disney.wdpro.support.dashboard.ShowcaseLargeNCardItem;
import com.disney.wdpro.support.dashboard.Text;
import com.disney.wdpro.support.dashboard.TextStyle;
import com.disney.wdpro.support.flex.ColorUI;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ/\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r0\fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0017\u0010\u0018JG\u0010!\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r0 2\b\u0010\u0019\u001a\u0004\u0018\u00010\n2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u001a2\b\u0010\u001f\u001a\u0004\u0018\u00010\rH\u0007¢\u0006\u0004\b!\u0010\"J=\u0010#\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r0 2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u001a2\b\u0010\u001f\u001a\u0004\u0018\u00010\rH\u0007¢\u0006\u0004\b#\u0010$J=\u0010%\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r0 2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u001a2\b\u0010\u001f\u001a\u0004\u0018\u00010\rH\u0007¢\u0006\u0004\b%\u0010$R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010&R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010'R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010(¨\u0006)"}, d2 = {"Lcom/disney/wdpro/park/dashboard/sources/u;", "Lcom/disney/wdpro/support/dashboard/CardSource;", "Landroid/content/Context;", "context", "Lyn/o;", "featureHappeningRepository", "Lcom/disney/wdpro/park/analytics/f;", "analyticsUtil", "<init>", "(Landroid/content/Context;Lyn/o;Lcom/disney/wdpro/park/analytics/f;)V", "Lcom/disney/wdpro/facility/model/CardCTA;", "cardCTA", "", "", "analytics", "Lcom/disney/wdpro/support/dashboard/CTA;", "d", "(Lcom/disney/wdpro/facility/model/CardCTA;Ljava/util/Map;)Lcom/disney/wdpro/support/dashboard/CTA;", "Lcom/disney/wdpro/support/dashboard/CardsWriter;", "writer", "Lcom/disney/wdpro/support/dashboard/Constraints;", "newConstraints", "", "onRefreshRequested", "(Lcom/disney/wdpro/support/dashboard/CardsWriter;Lcom/disney/wdpro/support/dashboard/Constraints;)V", "cta", "", "index", "Lcom/disney/wdpro/facility/model/FeaturedHappeningItem;", "featureHappeningItem", "size", "buttonType", "", "a", "(Lcom/disney/wdpro/facility/model/CardCTA;ILcom/disney/wdpro/facility/model/FeaturedHappeningItem;ILjava/lang/String;)Ljava/util/Map;", "c", "(ILcom/disney/wdpro/facility/model/FeaturedHappeningItem;ILjava/lang/String;)Ljava/util/Map;", "b", "Landroid/content/Context;", "Lyn/o;", "Lcom/disney/wdpro/park/analytics/f;", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFeaturedHappeningsSource.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FeaturedHappeningsSource.kt\ncom/disney/wdpro/park/dashboard/sources/FeaturedHappeningsSource\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,133:1\n1573#2:134\n1604#2,4:135\n*S KotlinDebug\n*F\n+ 1 FeaturedHappeningsSource.kt\ncom/disney/wdpro/park/dashboard/sources/FeaturedHappeningsSource\n*L\n63#1:134\n63#1:135,4\n*E\n"})
public final class u implements CardSource {
    public static final int $stable = 8;

    @NotNull
    private final com.disney.wdpro.park.analytics.f analyticsUtil;

    @NotNull
    private final Context context;

    @NotNull
    private final yn.o featureHappeningRepository;

    @Inject
    public u(@NotNull Context context, @NotNull yn.o oVar, @NotNull com.disney.wdpro.park.analytics.f fVar) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(oVar, "featureHappeningRepository");
        Intrinsics.checkNotNullParameter(fVar, "analyticsUtil");
        this.context = context;
        this.featureHappeningRepository = oVar;
        this.analyticsUtil = fVar;
    }

    private final CTA d(CardCTA cardCTA, Map<String, String> analytics) {
        String deeplink;
        String text;
        if (cardCTA == null || (deeplink = cardCTA.getDeeplink()) == null || (text = cardCTA.getText()) == null) {
            return null;
        }
        return new CTA(new Text(text, (String) null, (TextStyle) null, (String) null, (ColorUI) null, (ColorUI) null, 62, (DefaultConstructorMarker) null), new Action.DeepLink(deeplink, (String) null, (Boolean) null, 6, (DefaultConstructorMarker) null), analytics, (String) null, (String) null, false, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (DynamicAnalytics) null, (Set) null, 131064, (DefaultConstructorMarker) null);
    }

    @NotNull
    public final Map<String, String> a(@Nullable CardCTA cta, int index, @NotNull FeaturedHappeningItem featureHappeningItem, int size, @Nullable String buttonType) {
        Intrinsics.checkNotNullParameter(featureHappeningItem, "featureHappeningItem");
        Map<String, String> mapI = com.disney.wdpro.park.analytics.f.i(this.analyticsUtil, cta != null ? cta.getText() : null, featureHappeningItem.getTitle(), featureHappeningItem.getImageUrl(), CardItem.Module.FEATURED_HAPPENINGS, buttonType, null, null, null, 224, null);
        mapI.put(com.disney.wdpro.park.analytics.a.IMAGEORDER, (index + 1) + ":" + size);
        return mapI;
    }

    @NotNull
    public final Map<String, String> b(int index, @NotNull FeaturedHappeningItem featureHappeningItem, int size, @Nullable String buttonType) {
        String title;
        List featuredHappeningItems;
        Intrinsics.checkNotNullParameter(featureHappeningItem, "featureHappeningItem");
        int i = index + 1;
        int i2 = i >= size ? 0 : i;
        FeaturedHappeningModule featuredHappeningModuleA = this.featureHappeningRepository.a();
        FeaturedHappeningItem featuredHappeningItem = (featuredHappeningModuleA == null || (featuredHappeningItems = featuredHappeningModuleA.getFeaturedHappeningItems()) == null) ? null : (FeaturedHappeningItem) CollectionsKt.getOrNull(featuredHappeningItems, i2);
        Map<String, String> mapI = com.disney.wdpro.park.analytics.f.i(this.analyticsUtil, null, featureHappeningItem.getTitle(), featureHappeningItem.getImageUrl(), CardItem.Module.FEATURED_HAPPENINGS, buttonType, null, null, null, 224, null);
        mapI.put("action", com.disney.wdpro.park.analytics.a.ACTION_FEATURED_HAPPENINGS_SWIPE);
        mapI.remove(com.disney.wdpro.park.analytics.a.LINK_TYPE);
        if (featuredHappeningItem == null || (title = featuredHappeningItem.getTitle()) == null) {
            title = "";
        }
        mapI.put("screen.variant", title);
        mapI.put(com.disney.wdpro.park.analytics.a.IMAGEORDER, i + ":" + size);
        return mapI;
    }

    @NotNull
    public final Map<String, String> c(int index, @NotNull FeaturedHappeningItem featureHappeningItem, int size, @Nullable String buttonType) {
        Intrinsics.checkNotNullParameter(featureHappeningItem, "featureHappeningItem");
        Map<String, String> mapI = com.disney.wdpro.park.analytics.f.i(this.analyticsUtil, "", featureHappeningItem.getTitle(), featureHappeningItem.getImageUrl(), CardItem.Module.FEATURED_HAPPENINGS, buttonType, null, null, null, 224, null);
        mapI.put(com.disney.wdpro.park.analytics.a.IMAGEORDER, (index + 1) + ":" + size);
        return mapI;
    }

    @NotNull
    public /* bridge */ String getMinAppVersion(@NotNull Constraints constraints) {
        return super.getMinAppVersion(constraints);
    }

    public void onRefreshRequested(@NotNull CardsWriter writer, @NotNull Constraints newConstraints) {
        List featuredHappeningItems;
        String title;
        String analyticsListValue;
        String analyticsListValue2;
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(newConstraints, "newConstraints");
        FeaturedHappeningModule featuredHappeningModuleA = this.featureHappeningRepository.a();
        if (featuredHappeningModuleA == null || (featuredHappeningItems = featuredHappeningModuleA.getFeaturedHappeningItems()) == null) {
            writer.delete(CardItem.Module.FEATURED_HAPPENINGS);
            return;
        }
        int size = featuredHappeningItems.size();
        if (size == 0) {
            writer.delete(CardItem.Module.FEATURED_HAPPENINGS);
            return;
        }
        int i = 0;
        if (size == 1) {
            CardItem.Module module = CardItem.Module.FEATURED_HAPPENINGS;
            Text text = new Text("Feature Happenings", (String) null, (TextStyle) null, (String) null, (ColorUI) null, (ColorUI) null, 62, (DefaultConstructorMarker) null);
            FeaturedHappeningModule featuredHappeningModuleA2 = this.featureHappeningRepository.a();
            String str = (featuredHappeningModuleA2 == null || (analyticsListValue = featuredHappeningModuleA2.getAnalyticsListValue()) == null) ? com.disney.wdpro.park.analytics.a.UNDEFINED : analyticsListValue;
            CardCTA primaryCTA = ((FeaturedHappeningItem) CollectionsKt.first(featuredHappeningItems)).getPrimaryCTA();
            CardCTA primaryCTA2 = ((FeaturedHappeningItem) CollectionsKt.first(featuredHappeningItems)).getPrimaryCTA();
            Object objFirst = CollectionsKt.first(featuredHappeningItems);
            Intrinsics.checkNotNullExpressionValue(objFirst, "first(...)");
            CTA ctaD = d(primaryCTA, a(primaryCTA2, 0, (FeaturedHappeningItem) objFirst, 1, com.disney.wdpro.park.analytics.a.PRIMARY_BUTTON_ID));
            CardCTA secondaryCTA = ((FeaturedHappeningItem) CollectionsKt.first(featuredHappeningItems)).getSecondaryCTA();
            CardCTA secondaryCTA2 = ((FeaturedHappeningItem) CollectionsKt.first(featuredHappeningItems)).getSecondaryCTA();
            Object objFirst2 = CollectionsKt.first(featuredHappeningItems);
            Intrinsics.checkNotNullExpressionValue(objFirst2, "first(...)");
            CTA ctaD2 = d(secondaryCTA, a(secondaryCTA2, 0, (FeaturedHappeningItem) objFirst2, 1, com.disney.wdpro.park.analytics.a.SECONDARY_BUTTON_ID));
            CardCTA cardCTA = ((FeaturedHappeningItem) CollectionsKt.first(featuredHappeningItems)).getCardCTA();
            Object objFirst3 = CollectionsKt.first(featuredHappeningItems);
            Intrinsics.checkNotNullExpressionValue(objFirst3, "first(...)");
            CTA ctaD3 = d(cardCTA, c(0, (FeaturedHappeningItem) objFirst3, 1, com.disney.wdpro.park.analytics.a.LINK_TYPE_CONTENT));
            FeaturedHappeningItem featuredHappeningItem = (FeaturedHappeningItem) CollectionsKt.firstOrNull(featuredHappeningItems);
            Text text2 = new Text((featuredHappeningItem == null || (title = featuredHappeningItem.getTitle()) == null) ? "" : title, (String) null, (TextStyle) null, (String) null, (ColorUI) null, (ColorUI) null, 62, (DefaultConstructorMarker) null);
            FeaturedHappeningItem featuredHappeningItem2 = (FeaturedHappeningItem) CollectionsKt.firstOrNull(featuredHappeningItems);
            writer.upsert(new ShowcaseBaseCardItem(module, (String) null, (String) null, text, str, ctaD, ctaD2, ctaD3, new ImageDefinition(featuredHappeningItem2 != null ? featuredHappeningItem2.getImageUrl() : null, (ImageType) null, (String) null, (Integer) null, (String) null, (String) null, (Integer) null, (String) null, (String) null, 0, (Bitmap) null, (String) null, 4094, (DefaultConstructorMarker) null), text2, (Text) null, (Text) null, (ImageOrientation) null, (Map) null, (CardItem.Feature) null, 31750, (DefaultConstructorMarker) null));
            return;
        }
        CardItem.Module module2 = CardItem.Module.FEATURED_HAPPENINGS;
        FeaturedHappeningModule featuredHappeningModuleA3 = this.featureHappeningRepository.a();
        String str2 = (featuredHappeningModuleA3 == null || (analyticsListValue2 = featuredHappeningModuleA3.getAnalyticsListValue()) == null) ? com.disney.wdpro.park.analytics.a.UNDEFINED : analyticsListValue2;
        List list = featuredHappeningItems;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator it = list.iterator();
        while (true) {
            int i2 = i;
            if (!it.hasNext()) {
                writer.upsert(new ShowcaseLargeNCardItem(module2, (String) null, (String) null, (Text) null, 0L, str2, arrayList, (CardItem.Feature) null, PhotoPassPlusActivityWDW.MEMORYMAKER_PENDED_ORDER, (DefaultConstructorMarker) null));
                return;
            }
            Object next = it.next();
            i = i2 + 1;
            if (i2 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            FeaturedHappeningItem featuredHappeningItem3 = (FeaturedHappeningItem) next;
            CardCTA primaryCTA3 = featuredHappeningItem3.getPrimaryCTA();
            CardCTA primaryCTA4 = featuredHappeningItem3.getPrimaryCTA();
            Intrinsics.checkNotNull(featuredHappeningItem3);
            CTA ctaD4 = d(primaryCTA3, a(primaryCTA4, i2, featuredHappeningItem3, featuredHappeningItems.size(), com.disney.wdpro.park.analytics.a.PRIMARY_BUTTON_ID));
            CTA ctaD5 = d(featuredHappeningItem3.getSecondaryCTA(), a(featuredHappeningItem3.getSecondaryCTA(), i2, featuredHappeningItem3, featuredHappeningItems.size(), com.disney.wdpro.park.analytics.a.SECONDARY_BUTTON_ID));
            CTA ctaD6 = d(featuredHappeningItem3.getCardCTA(), c(i2, featuredHappeningItem3, featuredHappeningItems.size(), com.disney.wdpro.park.analytics.a.LINK_TYPE_CONTENT));
            String title2 = featuredHappeningItem3.getTitle();
            arrayList.add(new ShowcaseItem(ctaD4, ctaD5, ctaD6, (String) null, new ImageDefinition(featuredHappeningItem3.getImageUrl(), (ImageType) null, (String) null, (Integer) null, (String) null, (String) null, (Integer) null, (String) null, (String) null, 0, (Bitmap) null, (String) null, 4094, (DefaultConstructorMarker) null), new Text(title2 == null ? "" : title2, (String) null, (TextStyle) null, (String) null, (ColorUI) null, (ColorUI) null, 62, (DefaultConstructorMarker) null), (Text) null, false, b(i2, featuredHappeningItem3, featuredHappeningItems.size(), com.disney.wdpro.park.analytics.a.ACTION_FEATURED_HAPPENINGS_SWIPE), (String) null, 712, (DefaultConstructorMarker) null));
        }
    }

    public /* bridge */ void onStopRefresh() {
        super.onStopRefresh();
    }
}
