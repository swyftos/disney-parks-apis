package com.disney.wdpro.park.dashboard.sources;

import android.graphics.Bitmap;
import com.disney.wdpro.facility.model.DoubleCardModule;
import com.disney.wdpro.facility.model.DynamicAnalytics;
import com.disney.wdpro.park.n1;
import com.disney.wdpro.support.dashboard.Action;
import com.disney.wdpro.support.dashboard.CTA;
import com.disney.wdpro.support.dashboard.CardItem;
import com.disney.wdpro.support.dashboard.CardsWriter;
import com.disney.wdpro.support.dashboard.Constraints;
import com.disney.wdpro.support.dashboard.DoubleCardCardItem;
import com.disney.wdpro.support.dashboard.ImageDefinition;
import com.disney.wdpro.support.dashboard.ImageType;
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
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Singleton
@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\b\u0007\u0018\u0000 12\u00020\u0001:\u0001\u001cB3\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\b\u0001\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ'\u0010\u0014\u001a\u00020\u00132\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J)\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0017\u001a\u00020\u00162\b\u0010\u0018\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJA\u0010#\u001a\u0004\u0018\u00010\"2\u0006\u0010\u0017\u001a\u00020\u00162\b\u0010\u0018\u001a\u0004\u0018\u00010\u00112\b\u0010\u001e\u001a\u0004\u0018\u00010\u00112\b\u0010\u001f\u001a\u0004\u0018\u00010\u00112\b\u0010!\u001a\u0004\u0018\u00010 H\u0002¢\u0006\u0004\b#\u0010$J\u001f\u0010*\u001a\u00020)2\u0006\u0010&\u001a\u00020%2\u0006\u0010(\u001a\u00020'H\u0016¢\u0006\u0004\b*\u0010+R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010,R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010-R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010.R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010/R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u00100¨\u00062"}, d2 = {"Lcom/disney/wdpro/park/dashboard/sources/r;", "Lcom/disney/wdpro/park/dashboard/sources/t;", "Lcom/disney/wdpro/park/braze/c;", "brazeHelper", "Lyn/a0;", "repository", "Lcom/disney/wdpro/commons/utils/a;", "appVersionUtils", "Lcom/disney/wdpro/park/analytics/f;", "analyticsUtil", "Lcom/disney/wdpro/park/dashboard/h;", "dashboardCache", "<init>", "(Lcom/disney/wdpro/park/braze/c;Lyn/a0;Lcom/disney/wdpro/commons/utils/a;Lcom/disney/wdpro/park/analytics/f;Lcom/disney/wdpro/park/dashboard/h;)V", "Lcom/disney/wdpro/facility/model/DoubleCardModule;", "module", "", "", "brazeCardIds", "", "c", "(Lcom/disney/wdpro/facility/model/DoubleCardModule;Ljava/util/List;)Z", "", "index", "dynamicModuleId", "Lcom/disney/wdpro/facility/model/DoubleCardModule$Card;", "card", "Lcom/disney/wdpro/support/dashboard/DoubleCardCardItem$Card;", "a", "(ILjava/lang/String;Lcom/disney/wdpro/facility/model/DoubleCardModule$Card;)Lcom/disney/wdpro/support/dashboard/DoubleCardCardItem$Card;", "title", "imageRef", "Lcom/disney/wdpro/facility/model/CTA;", "cta", "Lcom/disney/wdpro/support/dashboard/CTA;", "b", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/facility/model/CTA;)Lcom/disney/wdpro/support/dashboard/CTA;", "Lcom/disney/wdpro/support/dashboard/CardsWriter;", "writer", "Lcom/disney/wdpro/support/dashboard/Constraints;", "newConstraints", "", "onRefreshRequested", "(Lcom/disney/wdpro/support/dashboard/CardsWriter;Lcom/disney/wdpro/support/dashboard/Constraints;)V", "Lcom/disney/wdpro/park/braze/c;", "Lyn/a0;", "Lcom/disney/wdpro/commons/utils/a;", "Lcom/disney/wdpro/park/analytics/f;", "Lcom/disney/wdpro/park/dashboard/h;", "Companion", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDoubleCardSource.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DoubleCardSource.kt\ncom/disney/wdpro/park/dashboard/sources/DoubleCardSource\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,97:1\n774#2:98\n865#2,2:99\n1617#2,9:101\n1869#2:110\n1870#2:112\n1626#2:113\n1869#2,2:114\n1#3:111\n1#3:116\n*S KotlinDebug\n*F\n+ 1 DoubleCardSource.kt\ncom/disney/wdpro/park/dashboard/sources/DoubleCardSource\n*L\n47#1:98\n47#1:99,2\n49#1:101,9\n49#1:110\n49#1:112\n49#1:113\n50#1:114,2\n49#1:111\n*E\n"})
public final class r extends t {
    private static final int CARDS_PER_MODULE = 2;

    @NotNull
    private final com.disney.wdpro.park.analytics.f analyticsUtil;

    @NotNull
    private final com.disney.wdpro.commons.utils.a appVersionUtils;

    @NotNull
    private final com.disney.wdpro.park.braze.c brazeHelper;

    @NotNull
    private final com.disney.wdpro.park.dashboard.h dashboardCache;

    @NotNull
    private final yn.a0 repository;
    public static final int $stable = 8;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public r(@NotNull com.disney.wdpro.park.braze.c cVar, @NotNull yn.a0 a0Var, @NotNull com.disney.wdpro.commons.utils.a aVar, @NotNull com.disney.wdpro.park.analytics.f fVar, @Named(n1.DASHBOARD_CACHE) @NotNull com.disney.wdpro.park.dashboard.h hVar) {
        super(hVar);
        Intrinsics.checkNotNullParameter(cVar, "brazeHelper");
        Intrinsics.checkNotNullParameter(a0Var, "repository");
        Intrinsics.checkNotNullParameter(aVar, "appVersionUtils");
        Intrinsics.checkNotNullParameter(fVar, "analyticsUtil");
        Intrinsics.checkNotNullParameter(hVar, "dashboardCache");
        this.brazeHelper = cVar;
        this.repository = a0Var;
        this.appVersionUtils = aVar;
        this.analyticsUtil = fVar;
        this.dashboardCache = hVar;
    }

    private final DoubleCardCardItem.Card a(int index, String dynamicModuleId, DoubleCardModule.Card card) {
        String title = card.getTitle();
        return new DoubleCardCardItem.Card(title != null ? new Text(title, (String) null, (TextStyle) null, (String) null, (ColorUI) null, (ColorUI) null, 62, (DefaultConstructorMarker) null) : null, new ImageDefinition(card.getImage(), (ImageType) null, (String) null, (Integer) null, (String) null, (String) null, (Integer) null, (String) null, (String) null, 0, (Bitmap) null, (String) null, 4094, (DefaultConstructorMarker) null), b(index, dynamicModuleId, card.getTitle(), card.getImage(), card.getModuleCta()), card.getBackgroundColor(), card.getTextColor());
    }

    private final CTA b(int index, String dynamicModuleId, String title, String imageRef, com.disney.wdpro.facility.model.CTA cta) {
        String deeplink;
        if (cta == null || (deeplink = cta.getDeeplink()) == null || StringsKt.isBlank(deeplink)) {
            return null;
        }
        Map mapJ = com.disney.wdpro.park.analytics.f.j(this.analyticsUtil, cta.getText(), title, imageRef, dynamicModuleId, com.disney.wdpro.park.analytics.a.LINK_TYPE_CONTENT, null, null, null, 224, null);
        mapJ.put(com.disney.wdpro.park.analytics.a.IMAGEORDER, (index + 1) + ":2");
        String text = cta.getText();
        Text text2 = text != null ? new Text(text, (String) null, (TextStyle) null, (String) null, (ColorUI) null, (ColorUI) null, 62, (DefaultConstructorMarker) null) : new Text("", (String) null, (TextStyle) null, (String) null, (ColorUI) null, (ColorUI) null, 62, (DefaultConstructorMarker) null);
        String deeplink2 = cta.getDeeplink();
        Intrinsics.checkNotNullExpressionValue(deeplink2, "getDeeplink(...)");
        return new CTA(text2, new Action.DeepLink(deeplink2, (String) null, (Boolean) null, 6, (DefaultConstructorMarker) null), mapJ, (String) null, (String) null, false, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (String) null, (DynamicAnalytics) null, (Set) null, 131064, (DefaultConstructorMarker) null);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0017  */
    /* JADX WARN: Code duplicated, block: B:13:0x0023  */
    /* JADX WARN: Code duplicated, block: B:15:0x0039 A[RETURN] */
    private final boolean c(DoubleCardModule module, List<String> brazeCardIds) {
        List cards;
        if (module != null) {
            if (!module.isVisibleToAll()) {
                String id = module.getId();
                if (id != null ? brazeCardIds.contains(id) : false) {
                    if (this.appVersionUtils.b(module.getMinAppVersion(), false)) {
                        cards = module.getCards();
                        Intrinsics.checkNotNullExpressionValue(cards, "getCards(...)");
                        if (CollectionsKt.filterNotNull(cards).size() >= 2) {
                            return true;
                        }
                    }
                }
            } else if (this.appVersionUtils.b(module.getMinAppVersion(), false)) {
                cards = module.getCards();
                Intrinsics.checkNotNullExpressionValue(cards, "getCards(...)");
                if (CollectionsKt.filterNotNull(cards).size() >= 2) {
                    return true;
                }
            }
        }
        return false;
    }

    public void onRefreshRequested(@NotNull CardsWriter writer, @NotNull Constraints newConstraints) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(newConstraints, "newConstraints");
        List<String> listC = this.brazeHelper.c();
        List listA = this.repository.a();
        Intrinsics.checkNotNullExpressionValue(listA, "getDoubleCardModules(...)");
        ArrayList<DoubleCardModule> arrayList = new ArrayList();
        for (Object obj : listA) {
            if (c((DoubleCardModule) obj, listC)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            String moduleOrderingId = ((DoubleCardModule) it.next()).getModuleOrderingId();
            if (moduleOrderingId != null) {
                arrayList2.add(moduleOrderingId);
            }
        }
        deleteCardItemsByGroupId(writer, arrayList2);
        for (DoubleCardModule doubleCardModule : arrayList) {
            List cards = doubleCardModule.getCards();
            Intrinsics.checkNotNullExpressionValue(cards, "getCards(...)");
            List listFilterNotNull = CollectionsKt.filterNotNull(cards);
            CardItem.Module module = CardItem.Module.DYNAMIC_ID;
            String moduleOrderingId2 = doubleCardModule.getModuleOrderingId();
            if (moduleOrderingId2 == null) {
                moduleOrderingId2 = "";
            }
            String str = moduleOrderingId2;
            String strSourceGroupId = sourceGroupId();
            List listListOfNotNull = CollectionsKt.listOfNotNull(new DoubleCardCardItem.Card[]{a(0, doubleCardModule.getModuleOrderingId(), (DoubleCardModule.Card) listFilterNotNull.get(0)), a(1, doubleCardModule.getModuleOrderingId(), (DoubleCardModule.Card) listFilterNotNull.get(1))});
            String analyticsListValue = doubleCardModule.getAnalyticsListValue();
            if (analyticsListValue == null) {
                analyticsListValue = com.disney.wdpro.park.analytics.a.UNDEFINED;
            }
            writer.upsert(new DoubleCardCardItem(module, str, strSourceGroupId, (Text) null, analyticsListValue, listListOfNotNull, (CardItem.Feature) null, 72, (DefaultConstructorMarker) null));
        }
    }
}
