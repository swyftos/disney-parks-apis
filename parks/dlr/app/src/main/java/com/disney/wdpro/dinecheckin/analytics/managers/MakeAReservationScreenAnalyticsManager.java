package com.disney.wdpro.dinecheckin.analytics.managers;

import com.disney.wdpro.dinecheckin.analytics.CheckInEventHelper;
import com.disney.wdpro.dinecheckin.walkup.search.adapter.WalkUpSearchResultDA;
import com.disney.wdpro.fnb.commons.util.y;
import ip.a;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ro.x;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J;\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\f\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u000f\u0010\u0010J#\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\b2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/dinecheckin/analytics/managers/MakeAReservationScreenAnalyticsManager;", "", "Lip/a;", "makeAReservationScreenAnalytics", "<init>", "(Lip/a;)V", "", "headerSection", "", "partySize", "Lro/x;", "finderItem", "waitTime", "ctaText", "", "trackModuleClickActionWalkUpListItem", "(Ljava/lang/String;ILro/x;Ljava/lang/Integer;Ljava/lang/String;)V", "", "Lcom/disney/wdpro/dinecheckin/walkup/search/adapter/WalkUpSearchResultDA$Model;", "restaurantsSearchResultDAModels", CheckInEventHelper.CHECK_IN_TRACK_STATE, "(ILjava/util/List;)V", "Lip/a;", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMakeAReservationScreenAnalyticsManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MakeAReservationScreenAnalyticsManager.kt\ncom/disney/wdpro/dinecheckin/analytics/managers/MakeAReservationScreenAnalyticsManager\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,62:1\n1563#2:63\n1634#2,3:64\n37#3,2:67\n*S KotlinDebug\n*F\n+ 1 MakeAReservationScreenAnalyticsManager.kt\ncom/disney/wdpro/dinecheckin/analytics/managers/MakeAReservationScreenAnalyticsManager\n*L\n53#1:63\n53#1:64,3\n58#1:67,2\n*E\n"})
public final class MakeAReservationScreenAnalyticsManager {
    public static final int $stable = a.$stable;

    @NotNull
    private final a makeAReservationScreenAnalytics;

    @Inject
    public MakeAReservationScreenAnalyticsManager(@NotNull a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "makeAReservationScreenAnalytics");
        this.makeAReservationScreenAnalytics = aVar;
    }

    public static /* synthetic */ void trackModuleClickActionWalkUpListItem$default(MakeAReservationScreenAnalyticsManager makeAReservationScreenAnalyticsManager, String str, int i, x xVar, Integer num, String str2, int i2, Object obj) {
        if ((i2 & 16) != 0) {
            str2 = null;
        }
        makeAReservationScreenAnalyticsManager.trackModuleClickActionWalkUpListItem(str, i, xVar, num, str2);
    }

    public final void trackModuleClickActionWalkUpListItem(@NotNull String headerSection, int partySize, @NotNull x finderItem, @Nullable Integer waitTime, @Nullable String ctaText) {
        Intrinsics.checkNotNullParameter(headerSection, "headerSection");
        Intrinsics.checkNotNullParameter(finderItem, "finderItem");
        a aVar = this.makeAReservationScreenAnalytics;
        String strE = y.e(finderItem.getId());
        String name = finderItem.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        aVar.e(new a.a(strE, partySize, new hp.a(headerSection, name), waitTime, ctaText));
    }

    public final void trackState(int partySize, @NotNull List<WalkUpSearchResultDA.Model> restaurantsSearchResultDAModels) {
        Intrinsics.checkNotNullParameter(restaurantsSearchResultDAModels, "restaurantsSearchResultDAModels");
        a aVar = this.makeAReservationScreenAnalytics;
        List<WalkUpSearchResultDA.Model> list = restaurantsSearchResultDAModels;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (WalkUpSearchResultDA.Model model : list) {
            String headerSection = model.getHeaderSection();
            String name = model.getFinderItem().getName();
            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
            arrayList.add(new hp.a(headerSection, name));
        }
        aVar.f(new a.b(partySize, (hp.a[]) arrayList.toArray(new hp.a[0])));
    }
}
