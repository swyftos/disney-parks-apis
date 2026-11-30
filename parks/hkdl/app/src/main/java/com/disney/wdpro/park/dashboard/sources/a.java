package com.disney.wdpro.park.dashboard.sources;

import android.graphics.Bitmap;
import com.disney.wdpro.facility.model.Analytics;
import com.disney.wdpro.facility.model.CarouselCTAsModel;
import com.disney.wdpro.facility.model.CtasItem;
import com.disney.wdpro.facility.model.DynamicAnalytics;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.support.dashboard.Action;
import com.disney.wdpro.support.dashboard.CTA;
import com.disney.wdpro.support.dashboard.CardItem;
import com.disney.wdpro.support.dashboard.CardSource;
import com.disney.wdpro.support.dashboard.CardsWriter;
import com.disney.wdpro.support.dashboard.CarouselCTAsCardItem;
import com.disney.wdpro.support.dashboard.Constraints;
import com.disney.wdpro.support.dashboard.ImageDefinition;
import com.disney.wdpro.support.dashboard.ImageType;
import com.disney.wdpro.support.dashboard.ShowcaseItem;
import com.disney.wdpro.support.dashboard.Text;
import com.disney.wdpro.support.dashboard.TextStyle;
import com.disney.wdpro.support.flex.ColorUI;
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

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Singleton
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ-\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\n2\u000e\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\n2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0017R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0018R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0019¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/park/dashboard/sources/a;", "Lcom/disney/wdpro/support/dashboard/CardSource;", "Ljs/c;", "repository", "Lcom/disney/wdpro/park/analytics/f;", "analyticsUtil", "Lbp/a;", "appVersionUtils", "<init>", "(Ljs/c;Lcom/disney/wdpro/park/analytics/f;Lbp/a;)V", "", "Lcom/disney/wdpro/facility/model/CtasItem;", "ctasItems", "Lcom/disney/wdpro/support/dashboard/Constraints;", "newConstraints", "Lcom/disney/wdpro/support/dashboard/ShowcaseItem;", "a", "(Ljava/util/List;Lcom/disney/wdpro/support/dashboard/Constraints;)Ljava/util/List;", "Lcom/disney/wdpro/support/dashboard/CardsWriter;", "writer", "", "onRefreshRequested", "(Lcom/disney/wdpro/support/dashboard/CardsWriter;Lcom/disney/wdpro/support/dashboard/Constraints;)V", "Ljs/c;", "Lcom/disney/wdpro/park/analytics/f;", "Lbp/a;", "park-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCarouselCTAsDataSource.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CarouselCTAsDataSource.kt\ncom/disney/wdpro/park/dashboard/sources/CarouselCTAsDataSource\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,81:1\n1878#2,3:82\n*S KotlinDebug\n*F\n+ 1 CarouselCTAsDataSource.kt\ncom/disney/wdpro/park/dashboard/sources/CarouselCTAsDataSource\n*L\n53#1:82,3\n*E\n"})
public final class a implements CardSource {
    private final com.disney.wdpro.park.analytics.f analyticsUtil;
    private final bp.a appVersionUtils;
    private final js.c repository;

    @Inject
    public a(js.c cVar, com.disney.wdpro.park.analytics.f fVar, bp.a aVar) {
        Intrinsics.checkNotNullParameter(cVar, "repository");
        Intrinsics.checkNotNullParameter(fVar, "analyticsUtil");
        Intrinsics.checkNotNullParameter(aVar, "appVersionUtils");
        this.repository = cVar;
        this.analyticsUtil = fVar;
        this.appVersionUtils = aVar;
    }

    private final List<ShowcaseItem> a(List<CtasItem> ctasItems, Constraints newConstraints) {
        Analytics analytics;
        ArrayList arrayList = new ArrayList();
        int i = 0;
        for (Object obj : ctasItems) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            CtasItem ctasItem = (CtasItem) obj;
            String action = null;
            if (this.appVersionUtils.b(ctasItem != null ? ctasItem.getMinAppVersion() : null, false)) {
                String title = ctasItem != null ? ctasItem.getTitle() : null;
                Text text = new Text(title == null ? "" : title, (String) null, (TextStyle) null, (String) null, (ColorUI) null, (ColorUI) null, 62, (DefaultConstructorMarker) null);
                ImageDefinition imageDefinition = new ImageDefinition(ctasItem != null ? ctasItem.getIcon() : null, ImageType.PEPTASIA, (String) null, (Integer) null, (String) null, (String) null, (Integer) null, (String) null, (String) null, 0, (Bitmap) null, (String) null, 4092, (DefaultConstructorMarker) null);
                String title2 = ctasItem != null ? ctasItem.getTitle() : null;
                Text text2 = new Text(title2 == null ? "" : title2, (String) null, (TextStyle) null, (String) null, (ColorUI) null, (ColorUI) null, 62, (DefaultConstructorMarker) null);
                String deeplink = ctasItem != null ? ctasItem.getDeeplink() : null;
                Action.DeepLink deepLink = new Action.DeepLink(deeplink == null ? "" : deeplink, (String) null, (Boolean) null, 6, (DefaultConstructorMarker) null);
                String accessibilityTitle = ctasItem != null ? ctasItem.getAccessibilityTitle() : null;
                com.disney.wdpro.park.analytics.f fVar = this.analyticsUtil;
                String title3 = ctasItem != null ? ctasItem.getTitle() : null;
                String str = title3 == null ? "" : title3;
                String title4 = ctasItem != null ? ctasItem.getTitle() : null;
                String str2 = title4 == null ? "" : title4;
                CardItem.Module module = CardItem.Module.CAROUSEL_CTAS;
                if (ctasItem != null && (analytics = ctasItem.getAnalytics()) != null) {
                    action = analytics.getAction();
                }
                arrayList.add(new ShowcaseItem((CTA) null, (CTA) null, new CTA(text2, deepLink, com.disney.wdpro.park.analytics.f.g(fVar, str, str2, "", module, "Content", null, action, i2 + ":" + ctasItems.size(), 32, null), accessibilityTitle, (String) null, false, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (DynamicAnalytics) null, (Set) null, 131056, (DefaultConstructorMarker) null), (String) null, imageDefinition, text, (Text) null, false, (Map) null, (String) null, 971, (DefaultConstructorMarker) null));
            }
            i = i2;
        }
        return arrayList;
    }

    public /* bridge */ String getMinAppVersion(Constraints constraints) {
        return super.getMinAppVersion(constraints);
    }

    public void onRefreshRequested(CardsWriter writer, Constraints newConstraints) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(newConstraints, "newConstraints");
        CarouselCTAsModel carouselCTAsModelA = this.repository.a();
        if (carouselCTAsModelA == null) {
            writer.delete(CardItem.Module.CAROUSEL_CTAS);
            return;
        }
        List<CtasItem> ctas = carouselCTAsModelA.getCtas();
        if (ctas != null) {
            writer.upsert(new CarouselCTAsCardItem(CardItem.Module.CAROUSEL_CTAS, (String) null, (String) null, (Text) null, (String) null, (Text) null, (Text) null, (CTA) null, (CTA) null, a(ctas, newConstraints), (String) null, (String) null, 3582, (DefaultConstructorMarker) null));
        } else {
            writer.delete(CardItem.Module.CAROUSEL_CTAS);
            Unit unit = Unit.INSTANCE;
        }
    }

    public /* bridge */ void onStopRefresh() {
        super.onStopRefresh();
    }
}
