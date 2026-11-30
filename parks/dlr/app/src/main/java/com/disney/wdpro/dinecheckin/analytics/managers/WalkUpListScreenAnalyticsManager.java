package com.disney.wdpro.dinecheckin.analytics.managers;

import com.disney.wdpro.dinecheckin.analytics.CheckInEventHelper;
import com.disney.wdpro.dinecheckin.analytics.WalkUpAnalyticsHelper;
import com.disney.wdpro.dinecheckin.walkup.list.adapter.WalkUpListItemDA;
import com.disney.wdpro.fnb.commons.util.y;
import hp.a;
import ip.b;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005JM\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00062\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00062\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\r¢\u0006\u0004\b\u0010\u0010\u0011J+\u0010\u0014\u001a\u00020\u000f2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\r2\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\r¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/dinecheckin/analytics/managers/WalkUpListScreenAnalyticsManager;", "", "Lip/b;", "walkUpListScreenAnalytics", "<init>", "(Lip/b;)V", "", "headerSection", "restaurantId", "restaurantName", "", "waitTime", "ctaText", "", WalkUpAnalyticsHelper.WALK_UP_AFFILIATIONS, "", "trackModuleClickActionWalkUpListItem", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/util/List;)V", "Lcom/disney/wdpro/dinecheckin/walkup/list/adapter/WalkUpListItemDA$Model;", "restaurantsWalkUpListItemDAModels", CheckInEventHelper.CHECK_IN_TRACK_STATE, "(Ljava/util/List;Ljava/util/List;)V", "Lip/b;", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nWalkUpListScreenAnalyticsManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WalkUpListScreenAnalyticsManager.kt\ncom/disney/wdpro/dinecheckin/analytics/managers/WalkUpListScreenAnalyticsManager\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,59:1\n1#2:60\n1563#3:61\n1634#3,3:62\n37#4,2:65\n*S KotlinDebug\n*F\n+ 1 WalkUpListScreenAnalyticsManager.kt\ncom/disney/wdpro/dinecheckin/analytics/managers/WalkUpListScreenAnalyticsManager\n*L\n49#1:61\n49#1:62,3\n54#1:65,2\n*E\n"})
public final class WalkUpListScreenAnalyticsManager {
    public static final int $stable = b.$stable;

    @NotNull
    private final b walkUpListScreenAnalytics;

    @Inject
    public WalkUpListScreenAnalyticsManager(@NotNull b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "walkUpListScreenAnalytics");
        this.walkUpListScreenAnalytics = bVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void trackModuleClickActionWalkUpListItem$default(WalkUpListScreenAnalyticsManager walkUpListScreenAnalyticsManager, String str, String str2, String str3, Integer num, String str4, List list, int i, Object obj) {
        if ((i & 16) != 0) {
            str4 = null;
        }
        if ((i & 32) != 0) {
            list = null;
        }
        walkUpListScreenAnalyticsManager.trackModuleClickActionWalkUpListItem(str, str2, str3, num, str4, list);
    }

    public final void trackModuleClickActionWalkUpListItem(@NotNull String headerSection, @NotNull String restaurantId, @NotNull String restaurantName, @Nullable Integer waitTime, @Nullable String ctaText, @Nullable List<String> affiliations) {
        Intrinsics.checkNotNullParameter(headerSection, "headerSection");
        Intrinsics.checkNotNullParameter(restaurantId, "restaurantId");
        Intrinsics.checkNotNullParameter(restaurantName, "restaurantName");
        this.walkUpListScreenAnalytics.e(new b.a(y.e(restaurantId), new a(headerSection, restaurantName), waitTime, ctaText, affiliations != null ? WalkUpAnalyticsHelper.INSTANCE.formatUserAffiliations(affiliations) : null));
    }

    public final void trackState(@NotNull List<WalkUpListItemDA.Model> restaurantsWalkUpListItemDAModels, @Nullable List<String> affiliations) {
        Intrinsics.checkNotNullParameter(restaurantsWalkUpListItemDAModels, "restaurantsWalkUpListItemDAModels");
        b bVar = this.walkUpListScreenAnalytics;
        List<WalkUpListItemDA.Model> list = restaurantsWalkUpListItemDAModels;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (WalkUpListItemDA.Model model : list) {
            arrayList.add(new a(model.getHeaderSection(), model.getLocationName()));
        }
        bVar.f(new b.b((a[]) arrayList.toArray(new a[0]), WalkUpAnalyticsHelper.INSTANCE.formatUserAffiliations(affiliations)));
    }
}
