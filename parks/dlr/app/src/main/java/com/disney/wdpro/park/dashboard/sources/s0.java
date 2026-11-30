package com.disney.wdpro.park.dashboard.sources;

import android.graphics.Bitmap;
import com.disney.wdpro.facility.model.CardCTA;
import com.disney.wdpro.facility.model.DynamicAnalytics;
import com.disney.wdpro.facility.model.SingleVideoItem;
import com.disney.wdpro.facility.model.SingleVideoModule;
import com.disney.wdpro.park.n1;
import com.disney.wdpro.support.dashboard.Action;
import com.disney.wdpro.support.dashboard.CTA;
import com.disney.wdpro.support.dashboard.CardItem;
import com.disney.wdpro.support.dashboard.CardsWriter;
import com.disney.wdpro.support.dashboard.Constraints;
import com.disney.wdpro.support.dashboard.ImageDefinition;
import com.disney.wdpro.support.dashboard.ImageOrientation;
import com.disney.wdpro.support.dashboard.ImageType;
import com.disney.wdpro.support.dashboard.ShowcaseBannerCardItem;
import com.disney.wdpro.support.dashboard.ShowcaseBaseCardItem;
import com.disney.wdpro.support.dashboard.Text;
import com.disney.wdpro.support.dashboard.TextStyle;
import com.disney.wdpro.support.flex.ColorUI;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.inject.Inject;
import javax.inject.Named;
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

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Singleton
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\b\u0004\b\u0007\u0018\u0000 32\u00020\u0001:\u0001\u001fB3\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\b\u0001\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u001b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012JM\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\u0010\u0015\u001a\u0004\u0018\u00010\u00132\b\u0010\u0016\u001a\u0004\u0018\u00010\u00132\b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\b\u0010\u0019\u001a\u0004\u0018\u00010\u00132\b\u0010\u001a\u001a\u0004\u0018\u00010\u0013H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJM\u0010\u001f\u001a\u0004\u0018\u00010\u001b2\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\u0010\u0015\u001a\u0004\u0018\u00010\u00132\b\u0010\u001e\u001a\u0004\u0018\u00010\u00132\b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\b\u0010\u0019\u001a\u0004\u0018\u00010\u00132\b\u0010\u001a\u001a\u0004\u0018\u00010\u0013H\u0002¢\u0006\u0004\b\u001f\u0010\u001dJ%\u0010\"\u001a\u0010\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u0013\u0018\u00010!2\u0006\u0010 \u001a\u00020\u000eH\u0002¢\u0006\u0004\b\"\u0010#J\u001f\u0010)\u001a\u00020(2\u0006\u0010%\u001a\u00020$2\u0006\u0010'\u001a\u00020&H\u0016¢\u0006\u0004\b)\u0010*R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010+R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010,R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010-R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010.R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010/R\u001a\u00101\u001a\b\u0012\u0004\u0012\u00020\u0013008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102¨\u00064"}, d2 = {"Lcom/disney/wdpro/park/dashboard/sources/s0;", "Lcom/disney/wdpro/park/dashboard/sources/t;", "Lcom/disney/wdpro/park/helpers/p;", "segmentationHelper", "Lyn/a0;", "repository", "Lcom/disney/wdpro/commons/utils/a;", "appVersionUtils", "Lcom/disney/wdpro/park/analytics/f;", "analyticsUtil", "Lcom/disney/wdpro/park/dashboard/h;", "dashboardCache", "<init>", "(Lcom/disney/wdpro/park/helpers/p;Lyn/a0;Lcom/disney/wdpro/commons/utils/a;Lcom/disney/wdpro/park/analytics/f;Lcom/disney/wdpro/park/dashboard/h;)V", "Lcom/disney/wdpro/facility/model/SingleVideoItem;", "videoItem", "Lcom/disney/wdpro/support/dashboard/CardItem;", "c", "(Lcom/disney/wdpro/facility/model/SingleVideoItem;)Lcom/disney/wdpro/support/dashboard/CardItem;", "", com.disney.wdpro.park.analytics.a.TEMPLATE, "title", "cardImage", "Lcom/disney/wdpro/facility/model/CardCTA;", "cardCta", "buttonType", "dynamicModuleId", "Lcom/disney/wdpro/support/dashboard/CTA;", "b", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/facility/model/CardCTA;Ljava/lang/String;Ljava/lang/String;)Lcom/disney/wdpro/support/dashboard/CTA;", "imageRef", "a", "singleVideoItem", "", "d", "(Lcom/disney/wdpro/facility/model/SingleVideoItem;)Ljava/util/Map;", "Lcom/disney/wdpro/support/dashboard/CardsWriter;", "writer", "Lcom/disney/wdpro/support/dashboard/Constraints;", "newConstraints", "", "onRefreshRequested", "(Lcom/disney/wdpro/support/dashboard/CardsWriter;Lcom/disney/wdpro/support/dashboard/Constraints;)V", "Lcom/disney/wdpro/park/helpers/p;", "Lyn/a0;", "Lcom/disney/wdpro/commons/utils/a;", "Lcom/disney/wdpro/park/analytics/f;", "Lcom/disney/wdpro/park/dashboard/h;", "", "supportedTemplateIds", "Ljava/util/List;", "Companion", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nVideoSource.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VideoSource.kt\ncom/disney/wdpro/park/dashboard/sources/VideoSource\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,151:1\n1563#2:152\n1634#2,3:153\n774#2:156\n865#2:157\n866#2:159\n1617#2,9:160\n1869#2:169\n1870#2:171\n1626#2:172\n1869#2,2:173\n1#3:158\n1#3:170\n*S KotlinDebug\n*F\n+ 1 VideoSource.kt\ncom/disney/wdpro/park/dashboard/sources/VideoSource\n*L\n54#1:152\n54#1:153,3\n62#1:156\n62#1:157\n62#1:159\n68#1:160,9\n68#1:169\n68#1:171\n68#1:172\n69#1:173,2\n68#1:170\n*E\n"})
public final class s0 extends t {
    public static final int DEFAULT_LOOPS_COUNT = 3;

    @NotNull
    private static final String EMPTY_STRING = "";

    @NotNull
    private final com.disney.wdpro.park.analytics.f analyticsUtil;

    @NotNull
    private final com.disney.wdpro.commons.utils.a appVersionUtils;

    @NotNull
    private final com.disney.wdpro.park.dashboard.h dashboardCache;

    @NotNull
    private final yn.a0 repository;

    @NotNull
    private final com.disney.wdpro.park.helpers.p segmentationHelper;

    @NotNull
    private final List<String> supportedTemplateIds;
    public static final int $stable = 8;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public s0(@NotNull com.disney.wdpro.park.helpers.p pVar, @NotNull yn.a0 a0Var, @NotNull com.disney.wdpro.commons.utils.a aVar, @NotNull com.disney.wdpro.park.analytics.f fVar, @Named(n1.DASHBOARD_CACHE) @NotNull com.disney.wdpro.park.dashboard.h hVar) {
        super(hVar);
        Intrinsics.checkNotNullParameter(pVar, "segmentationHelper");
        Intrinsics.checkNotNullParameter(a0Var, "repository");
        Intrinsics.checkNotNullParameter(aVar, "appVersionUtils");
        Intrinsics.checkNotNullParameter(fVar, "analyticsUtil");
        Intrinsics.checkNotNullParameter(hVar, "dashboardCache");
        this.segmentationHelper = pVar;
        this.repository = a0Var;
        this.appVersionUtils = aVar;
        this.analyticsUtil = fVar;
        this.dashboardCache = hVar;
        List listListOf = CollectionsKt.listOf(new CardItem.Template[]{CardItem.Template.SHOWCASE, CardItem.Template.SHOWCASE_BANNER});
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listListOf, 10));
        Iterator it = listListOf.iterator();
        while (it.hasNext()) {
            arrayList.add(((CardItem.Template) it.next()).getId());
        }
        this.supportedTemplateIds = arrayList;
    }

    private final CTA a(String templateType, String title, String imageRef, CardCTA cardCta, String buttonType, String dynamicModuleId) {
        String deeplink;
        if (cardCta == null || (deeplink = cardCta.getDeeplink()) == null || StringsKt.isBlank(deeplink)) {
            return null;
        }
        Map mapJ = com.disney.wdpro.park.analytics.f.j(this.analyticsUtil, cardCta.getText(), title, imageRef, dynamicModuleId, buttonType, templateType, null, null, 192, null);
        String text = cardCta.getText();
        if (text == null) {
            text = "";
        }
        Text text2 = new Text(text, (String) null, (TextStyle) null, (String) null, (ColorUI) null, (ColorUI) null, 62, (DefaultConstructorMarker) null);
        String deeplink2 = cardCta.getDeeplink();
        Intrinsics.checkNotNullExpressionValue(deeplink2, "getDeeplink(...)");
        return new CTA(text2, new Action.DeepLink(deeplink2, (String) null, (Boolean) null, 6, (DefaultConstructorMarker) null), mapJ, (String) null, (String) null, false, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (DynamicAnalytics) null, (Set) null, 131064, (DefaultConstructorMarker) null);
    }

    private final CTA b(String templateType, String title, String cardImage, CardCTA cardCta, String buttonType, String dynamicModuleId) {
        String text = cardCta != null ? cardCta.getText() : null;
        String deeplink = cardCta != null ? cardCta.getDeeplink() : null;
        Map mapJ = com.disney.wdpro.park.analytics.f.j(this.analyticsUtil, text, title, cardImage, dynamicModuleId, buttonType, templateType, null, null, 192, null);
        if (text == null || deeplink == null) {
            return null;
        }
        return new CTA(new Text(text, (String) null, (TextStyle) null, (String) null, (ColorUI) null, (ColorUI) null, 62, (DefaultConstructorMarker) null), new Action.DeepLink(deeplink, (String) null, (Boolean) null, 6, (DefaultConstructorMarker) null), mapJ, (String) null, (String) null, false, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (DynamicAnalytics) null, (Set) null, 131064, (DefaultConstructorMarker) null);
    }

    private final CardItem c(SingleVideoItem videoItem) {
        ImageDefinition imageDefinition;
        if (videoItem == null) {
            return null;
        }
        String cardImage = videoItem.getCardImage();
        String str = cardImage == null ? "" : cardImage;
        CardItem.Module module = CardItem.Module.DYNAMIC_ID;
        String cardGif = videoItem.getCardGif();
        if ((cardGif != null ? Boolean.valueOf(StringsKt.isBlank(cardGif)) : null) == null) {
            imageDefinition = new ImageDefinition(str, (ImageType) null, (String) null, (Integer) null, (String) null, (String) null, (Integer) null, (String) null, (String) null, 0, (Bitmap) null, (String) null, 4094, (DefaultConstructorMarker) null);
        } else {
            String str2 = str;
            String cardGif2 = videoItem.getCardGif();
            ImageType imageType = ImageType.GIF;
            Integer loops = videoItem.getLoops();
            imageDefinition = new ImageDefinition(cardGif2, imageType, (String) null, (Integer) null, (String) null, (String) null, (Integer) null, (String) null, str2, loops != null ? loops.intValue() : 3, (Bitmap) null, (String) null, 3324, (DefaultConstructorMarker) null);
        }
        ImageDefinition imageDefinition2 = imageDefinition;
        String moduleOrderingId = videoItem.getModuleOrderingId();
        String str3 = moduleOrderingId == null ? "" : moduleOrderingId;
        String templateId = videoItem.getTemplateId();
        if (Intrinsics.areEqual(templateId, CardItem.Template.SHOWCASE_BANNER.getId())) {
            String strSourceGroupId = sourceGroupId();
            String title = videoItem.getTitle();
            Text text = title != null ? new Text(title, (String) null, (TextStyle) null, (String) null, (ColorUI) null, (ColorUI) null, 62, (DefaultConstructorMarker) null) : null;
            String subtitle = videoItem.getSubtitle();
            Text text2 = subtitle != null ? new Text(subtitle, (String) null, (TextStyle) null, (String) null, (ColorUI) null, (ColorUI) null, 62, (DefaultConstructorMarker) null) : null;
            String analyticsListValue = videoItem.getAnalyticsListValue();
            return new ShowcaseBannerCardItem(module, str3, strSourceGroupId, (Text) null, analyticsListValue == null ? com.disney.wdpro.park.analytics.a.UNDEFINED : analyticsListValue, text, text2, (String) null, (String) null, false, videoItem.getBackgroundColor(), new ImageDefinition(videoItem.getCardImage(), (ImageType) null, (String) null, (Integer) null, (String) null, (String) null, (Integer) null, videoItem.getAccessibilityCopy(), (String) null, 0, (Bitmap) null, (String) null, 3966, (DefaultConstructorMarker) null), b(videoItem.getTemplateId(), videoItem.getTitle(), videoItem.getCardImage(), videoItem.getPrimaryCTA(), com.disney.wdpro.park.analytics.a.PRIMARY_BUTTON_ID, videoItem.getModuleOrderingId()), b(videoItem.getTemplateId(), videoItem.getTitle(), videoItem.getCardImage(), videoItem.getSecondaryCTA(), com.disney.wdpro.park.analytics.a.SECONDARY_BUTTON_ID, videoItem.getModuleOrderingId()), a(videoItem.getTemplateId(), videoItem.getTitle(), videoItem.getCardImage(), videoItem.getModuleCta(), com.disney.wdpro.park.analytics.a.LINK_TYPE_CONTENT, videoItem.getModuleOrderingId()), videoItem.isDarkMode(), d(videoItem), (CardItem.Feature) null, 131976, (DefaultConstructorMarker) null);
        }
        if (!Intrinsics.areEqual(templateId, CardItem.Template.SHOWCASE.getId()) && templateId != null) {
            return null;
        }
        String strSourceGroupId2 = sourceGroupId();
        Text text3 = new Text("Multi Single Video", (String) null, (TextStyle) null, (String) null, (ColorUI) null, (ColorUI) null, 62, (DefaultConstructorMarker) null);
        String title2 = videoItem.getTitle();
        Text text4 = title2 != null ? new Text(title2, (String) null, (TextStyle) null, (String) null, (ColorUI) null, (ColorUI) null, 62, (DefaultConstructorMarker) null) : null;
        String subtitle2 = videoItem.getSubtitle();
        Text text5 = subtitle2 != null ? new Text(subtitle2, (String) null, (TextStyle) null, (String) null, (ColorUI) null, (ColorUI) null, 62, (DefaultConstructorMarker) null) : null;
        String analyticsListValue2 = videoItem.getAnalyticsListValue();
        return new ShowcaseBaseCardItem(module, str3, strSourceGroupId2, text3, analyticsListValue2 == null ? com.disney.wdpro.park.analytics.a.UNDEFINED : analyticsListValue2, b(videoItem.getTemplateId(), videoItem.getTitle(), videoItem.getCardImage(), videoItem.getPrimaryCTA(), com.disney.wdpro.park.analytics.a.PRIMARY_BUTTON_ID, videoItem.getModuleOrderingId()), b(videoItem.getTemplateId(), videoItem.getTitle(), videoItem.getCardImage(), videoItem.getSecondaryCTA(), com.disney.wdpro.park.analytics.a.SECONDARY_BUTTON_ID, videoItem.getModuleOrderingId()), a(videoItem.getTemplateId(), videoItem.getTitle(), videoItem.getCardImage(), videoItem.getModuleCta(), com.disney.wdpro.park.analytics.a.LINK_TYPE_CONTENT, videoItem.getModuleOrderingId()), imageDefinition2, text4, text5, (Text) null, (ImageOrientation) null, d(videoItem), (CardItem.Feature) null, 22528, (DefaultConstructorMarker) null);
    }

    private final Map<String, String> d(SingleVideoItem singleVideoItem) {
        return MapsKt.mapOf(new Pair[]{TuplesKt.to("action", "ModuleClick"), TuplesKt.to("link.category", "Dashboard")});
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0056  */
    public void onRefreshRequested(@NotNull CardsWriter writer, @NotNull Constraints newConstraints) {
        ArrayList arrayList;
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(newConstraints, "newConstraints");
        List<String> listD = this.segmentationHelper.d(com.disney.wdpro.park.helpers.p.a.BRAZE_DASHBOARD, com.disney.wdpro.park.helpers.p.a.PROFILE_AFFILIATIONS);
        SingleVideoModule singleVideoModuleB = this.repository.b();
        ArrayList arrayList2 = null;
        List singleVideoItems = singleVideoModuleB != null ? singleVideoModuleB.getSingleVideoItems() : null;
        if (singleVideoItems != null) {
            arrayList = new ArrayList();
            for (Object obj : singleVideoItems) {
                SingleVideoItem singleVideoItem = (SingleVideoItem) obj;
                boolean z = false;
                if (!singleVideoItem.getVisibletoall()) {
                    String id = singleVideoItem.getId();
                    if (id != null ? listD.contains(id) : false) {
                        if (this.appVersionUtils.b(singleVideoItem.getMinAppVersion(), false)) {
                            z = true;
                        }
                    }
                } else if (this.appVersionUtils.b(singleVideoItem.getMinAppVersion(), false) && (CollectionsKt.contains(this.supportedTemplateIds, singleVideoItem.getTemplateId()) || singleVideoItem.getTemplateId() == null)) {
                    z = true;
                }
                if (z) {
                    arrayList.add(obj);
                }
            }
        } else {
            arrayList = null;
        }
        if (arrayList != null) {
            arrayList2 = new ArrayList();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                String moduleOrderingId = ((SingleVideoItem) it.next()).getModuleOrderingId();
                if (moduleOrderingId != null) {
                    arrayList2.add(moduleOrderingId);
                }
            }
        }
        deleteCardItemsByGroupId(writer, arrayList2);
        if (arrayList != null) {
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                CardItem cardItemC = c((SingleVideoItem) it2.next());
                if (cardItemC != null) {
                    writer.upsert(cardItemC);
                }
            }
        }
    }
}
