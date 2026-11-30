package com.disney.wdpro.park.dashboard.sources;

import android.graphics.Bitmap;
import com.disney.wdpro.facility.model.CardCTA;
import com.disney.wdpro.facility.model.DpaCardItem;
import com.disney.wdpro.facility.model.DpaCardModule;
import com.disney.wdpro.facility.model.DynamicAnalytics;
import com.disney.wdpro.mmdp.common.analytics.MmdpAnalyticsConstants;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.support.dashboard.Action;
import com.disney.wdpro.support.dashboard.CTA;
import com.disney.wdpro.support.dashboard.CardItem;
import com.disney.wdpro.support.dashboard.CardsWriter;
import com.disney.wdpro.support.dashboard.Constraints;
import com.disney.wdpro.support.dashboard.ImageDefinition;
import com.disney.wdpro.support.dashboard.ImageOrientation;
import com.disney.wdpro.support.dashboard.ImageType;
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
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\b\u0007\u0018\u0000 ,2\u00020\u0001:\u0001\u001aB+\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0001\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u001b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010JM\u0010\u001a\u001a\u0004\u0018\u00010\u00192\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\u0010\u0013\u001a\u0004\u0018\u00010\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u00112\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\b\u0010\u0017\u001a\u0004\u0018\u00010\u00112\b\u0010\u0018\u001a\u0004\u0018\u00010\u0011H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJM\u0010\u001d\u001a\u0004\u0018\u00010\u00192\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\u0010\u0013\u001a\u0004\u0018\u00010\u00112\b\u0010\u001c\u001a\u0004\u0018\u00010\u00112\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\b\u0010\u0017\u001a\u0004\u0018\u00010\u00112\b\u0010\u0018\u001a\u0004\u0018\u00010\u0011H\u0002¢\u0006\u0004\b\u001d\u0010\u001bJ%\u0010\u001f\u001a\u0010\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u001e2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001f\u0010 J\u001f\u0010&\u001a\u00020%2\u0006\u0010\"\u001a\u00020!2\u0006\u0010$\u001a\u00020#H\u0016¢\u0006\u0004\b&\u0010'R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010(R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010)R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010*R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010+¨\u0006-"}, d2 = {"Lcom/disney/wdpro/park/dashboard/sources/e;", "Lcom/disney/wdpro/park/dashboard/sources/r;", "Ljs/h;", "dpaRepository", "Lbp/a;", "appVersionUtils", "Lcom/disney/wdpro/park/analytics/f;", "analyticsUtil", "Lm10/h;", "dashboardCache", "<init>", "(Ljs/h;Lbp/a;Lcom/disney/wdpro/park/analytics/f;Lm10/h;)V", "Lcom/disney/wdpro/facility/model/DpaCardItem;", "dpaItem", "Lcom/disney/wdpro/support/dashboard/ShowcaseBaseCardItem;", "c", "(Lcom/disney/wdpro/facility/model/DpaCardItem;)Lcom/disney/wdpro/support/dashboard/ShowcaseBaseCardItem;", "", "templateType", "title", "imageRef", "Lcom/disney/wdpro/facility/model/CardCTA;", "cardCta", "buttonType", "dynamicModuleId", "Lcom/disney/wdpro/support/dashboard/CTA;", "a", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/facility/model/CardCTA;Ljava/lang/String;Ljava/lang/String;)Lcom/disney/wdpro/support/dashboard/CTA;", "cardImage", "b", "", "d", "(Lcom/disney/wdpro/facility/model/DpaCardItem;)Ljava/util/Map;", "Lcom/disney/wdpro/support/dashboard/CardsWriter;", "writer", "Lcom/disney/wdpro/support/dashboard/Constraints;", "newConstraints", "", "onRefreshRequested", "(Lcom/disney/wdpro/support/dashboard/CardsWriter;Lcom/disney/wdpro/support/dashboard/Constraints;)V", "Ljs/h;", "Lbp/a;", "Lcom/disney/wdpro/park/analytics/f;", "Lm10/h;", "Companion", "park-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDPAModuleSource.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DPAModuleSource.kt\ncom/disney/wdpro/park/dashboard/sources/DPAModuleSource\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,162:1\n774#2:163\n865#2,2:164\n1617#2,9:166\n1869#2:175\n1870#2:177\n1626#2:178\n1869#2,2:179\n1#3:176\n1#3:181\n*S KotlinDebug\n*F\n+ 1 DPAModuleSource.kt\ncom/disney/wdpro/park/dashboard/sources/DPAModuleSource\n*L\n36#1:163\n36#1:164,2\n42#1:166,9\n42#1:175\n42#1:177\n42#1:178\n43#1:179,2\n42#1:176\n*E\n"})
public final class e extends r {
    private final com.disney.wdpro.park.analytics.f analyticsUtil;
    private final bp.a appVersionUtils;
    private final m10.h dashboardCache;
    private final js.h dpaRepository;
    public static final int $stable = 8;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public e(js.h hVar, bp.a aVar, com.disney.wdpro.park.analytics.f fVar, @Named("DashboardCache") m10.h hVar2) {
        super(hVar2);
        Intrinsics.checkNotNullParameter(hVar, "dpaRepository");
        Intrinsics.checkNotNullParameter(aVar, "appVersionUtils");
        Intrinsics.checkNotNullParameter(fVar, "analyticsUtil");
        Intrinsics.checkNotNullParameter(hVar2, "dashboardCache");
        this.dpaRepository = hVar;
        this.appVersionUtils = aVar;
        this.analyticsUtil = fVar;
        this.dashboardCache = hVar2;
    }

    private final CTA a(String templateType, String title, String imageRef, CardCTA cardCta, String buttonType, String dynamicModuleId) {
        String deeplink;
        if (cardCta == null || (deeplink = cardCta.getDeeplink()) == null || StringsKt.isBlank(deeplink)) {
            return null;
        }
        Map mapL = com.disney.wdpro.park.analytics.f.l(this.analyticsUtil, cardCta.getText(), title, imageRef, dynamicModuleId, buttonType, templateType, null, null, 192, null);
        String text = cardCta.getText();
        if (text == null) {
            text = "";
        }
        Text text2 = new Text(text, (String) null, (TextStyle) null, (String) null, (ColorUI) null, (ColorUI) null, 62, (DefaultConstructorMarker) null);
        String deeplink2 = cardCta.getDeeplink();
        Intrinsics.checkNotNullExpressionValue(deeplink2, "getDeeplink(...)");
        return new CTA(text2, new Action.DeepLink(deeplink2, (String) null, (Boolean) null, 6, (DefaultConstructorMarker) null), mapL, (String) null, (String) null, false, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (DynamicAnalytics) null, (Set) null, 131064, (DefaultConstructorMarker) null);
    }

    private final CTA b(String templateType, String title, String cardImage, CardCTA cardCta, String buttonType, String dynamicModuleId) {
        String text = cardCta != null ? cardCta.getText() : null;
        String deeplink = cardCta != null ? cardCta.getDeeplink() : null;
        Map mapL = com.disney.wdpro.park.analytics.f.l(this.analyticsUtil, text, title, cardImage, dynamicModuleId, buttonType, templateType, null, null, 192, null);
        if (text == null || deeplink == null) {
            return null;
        }
        return new CTA(new Text(text, (String) null, (TextStyle) null, (String) null, (ColorUI) null, (ColorUI) null, 62, (DefaultConstructorMarker) null), new Action.DeepLink(deeplink, (String) null, (Boolean) null, 6, (DefaultConstructorMarker) null), mapL, (String) null, (String) null, false, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (DynamicAnalytics) null, (Set) null, 131064, (DefaultConstructorMarker) null);
    }

    private final ShowcaseBaseCardItem c(DpaCardItem dpaItem) {
        ImageDefinition imageDefinition;
        if (dpaItem == null) {
            return null;
        }
        String cardImage = dpaItem.getCardImage();
        String str = cardImage == null ? "" : cardImage;
        CardItem.Module module = CardItem.Module.DYNAMIC_ID;
        String cardGif = dpaItem.getCardGif();
        if ((cardGif != null ? Boolean.valueOf(StringsKt.isBlank(cardGif)) : null) == null) {
            imageDefinition = new ImageDefinition(str, (ImageType) null, (String) null, (Integer) null, (String) null, (String) null, (Integer) null, (String) null, (String) null, 0, (Bitmap) null, (String) null, 4094, (DefaultConstructorMarker) null);
        } else {
            imageDefinition = new ImageDefinition(dpaItem.getCardGif(), ImageType.GIF, (String) null, (Integer) null, (String) null, (String) null, (Integer) null, (String) null, str, 0, (Bitmap) null, (String) null, 3836, (DefaultConstructorMarker) null);
        }
        ImageDefinition imageDefinition2 = imageDefinition;
        String moduleOrderingId = dpaItem.getModuleOrderingId();
        String str2 = moduleOrderingId == null ? "" : moduleOrderingId;
        String templateId = dpaItem.getTemplateId();
        if (!Intrinsics.areEqual(templateId, CardItem.Template.SHOWCASE.getId()) && templateId != null) {
            return null;
        }
        String strSourceGroupId = sourceGroupId();
        Text text = new Text("Disney Premier Access", (String) null, (TextStyle) null, (String) null, (ColorUI) null, (ColorUI) null, 62, (DefaultConstructorMarker) null);
        String title = dpaItem.getTitle();
        Text text2 = title != null ? new Text(title, (String) null, (TextStyle) null, (String) null, (ColorUI) null, (ColorUI) null, 62, (DefaultConstructorMarker) null) : null;
        String subtitle = dpaItem.getSubtitle();
        Text text3 = subtitle != null ? new Text(subtitle, (String) null, (TextStyle) null, (String) null, (ColorUI) null, (ColorUI) null, 62, (DefaultConstructorMarker) null) : null;
        String analyticsListValue = dpaItem.getAnalyticsListValue();
        if (analyticsListValue == null) {
            analyticsListValue = "Undefined:Undefined:Undefined";
        }
        return new ShowcaseBaseCardItem(module, str2, strSourceGroupId, text, analyticsListValue, b(dpaItem.getTemplateId(), dpaItem.getTitle(), dpaItem.getCardImage(), dpaItem.getPrimaryCTA(), "PrimaryButton", dpaItem.getModuleOrderingId()), b(dpaItem.getTemplateId(), dpaItem.getTitle(), dpaItem.getCardImage(), dpaItem.getSecondaryCTA(), "SecondaryButton", dpaItem.getModuleOrderingId()), a(dpaItem.getTemplateId(), dpaItem.getTitle(), dpaItem.getCardImage(), dpaItem.getModuleCta(), "Content", dpaItem.getModuleOrderingId()), imageDefinition2, text2, text3, (Text) null, (ImageOrientation) null, d(dpaItem), (CardItem.Feature) null, 22528, (DefaultConstructorMarker) null);
    }

    private final Map<String, String> d(DpaCardItem dpaItem) {
        return MapsKt.mapOf(new Pair[]{TuplesKt.to("action", "content/dashboard"), TuplesKt.to(MmdpAnalyticsConstants.KEY_LINK_CATEGORY, "Dashboard")});
    }

    public void onRefreshRequested(CardsWriter writer, Constraints newConstraints) {
        ArrayList arrayList;
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(newConstraints, "newConstraints");
        DpaCardModule dpaCardModuleA = this.dpaRepository.a();
        ArrayList arrayList2 = null;
        List dpaCardItems = dpaCardModuleA != null ? dpaCardModuleA.getDpaCardItems() : null;
        if (dpaCardItems != null) {
            arrayList = new ArrayList();
            for (Object obj : dpaCardItems) {
                DpaCardItem dpaCardItem = (DpaCardItem) obj;
                if (dpaCardItem.getVisibletoall() && this.appVersionUtils.b(dpaCardItem.getMinAppVersion(), false)) {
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
                String moduleOrderingId = ((DpaCardItem) it.next()).getModuleOrderingId();
                if (moduleOrderingId != null) {
                    arrayList2.add(moduleOrderingId);
                }
            }
        }
        deleteCardItemsByGroupId(writer, arrayList2);
        if (arrayList != null) {
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                ShowcaseBaseCardItem showcaseBaseCardItemC = c((DpaCardItem) it2.next());
                if (showcaseBaseCardItemC != null) {
                    writer.upsert(showcaseBaseCardItemC);
                }
            }
        }
    }
}
