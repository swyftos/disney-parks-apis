package com.disney.wdpro.ma.orion.ui.genie_intro.analytics.maps;

import com.disney.wdpro.ma.services.commons.ListExtensionsKt;
import com.disney.wdpro.ma.support.analytics.MAAnalyticsProductString;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0007\n\u0002\u0010$\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\rJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0003J#\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/genie_intro/analytics/maps/OrionGeniePlusEligibleAttractionsContextMap;", "", "searchDate", "", "experienceIds", "", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "getSearchDate", "()Ljava/lang/String;", "getExperienceIds", "()Ljava/util/List;", "build", "", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionGeniePlusEligibleAttractionsContextMap.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionGeniePlusEligibleAttractionsContextMap.kt\ncom/disney/wdpro/ma/orion/ui/genie_intro/analytics/maps/OrionGeniePlusEligibleAttractionsContextMap\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,38:1\n1563#2:39\n1634#2,3:40\n*S KotlinDebug\n*F\n+ 1 OrionGeniePlusEligibleAttractionsContextMap.kt\ncom/disney/wdpro/ma/orion/ui/genie_intro/analytics/maps/OrionGeniePlusEligibleAttractionsContextMap\n*L\n20#1:39\n20#1:40,3\n*E\n"})
public final /* data */ class OrionGeniePlusEligibleAttractionsContextMap {
    public static final int $stable = 8;

    @NotNull
    private final List<String> experienceIds;

    @NotNull
    private final String searchDate;

    public OrionGeniePlusEligibleAttractionsContextMap(@NotNull String str, @NotNull List<String> list) {
        Intrinsics.checkNotNullParameter(str, "searchDate");
        Intrinsics.checkNotNullParameter(list, "experienceIds");
        this.searchDate = str;
        this.experienceIds = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ OrionGeniePlusEligibleAttractionsContextMap copy$default(OrionGeniePlusEligibleAttractionsContextMap orionGeniePlusEligibleAttractionsContextMap, String str, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = orionGeniePlusEligibleAttractionsContextMap.searchDate;
        }
        if ((i & 2) != 0) {
            list = orionGeniePlusEligibleAttractionsContextMap.experienceIds;
        }
        return orionGeniePlusEligibleAttractionsContextMap.copy(str, list);
    }

    @NotNull
    public final Map<String, String> build() {
        List<String> list = this.experienceIds;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(MAAnalyticsProductString.Companion.createProductString$default(MAAnalyticsProductString.Companion, "gplus", (String) it.next(), 0, "0.00", (Function1) null, 16, (Object) null) + ";;");
        }
        return MapsKt.mapOf(new Pair[]{TuplesKt.to("store", "Experience"), TuplesKt.to("search.windowdays", "0"), TuplesKt.to("search.date", this.searchDate), TuplesKt.to("&&products", ListExtensionsKt.joinWithCommas(arrayList)), TuplesKt.to("flow.name", "Genie_Plus_Purchase")});
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getSearchDate() {
        return this.searchDate;
    }

    @NotNull
    public final List<String> component2() {
        return this.experienceIds;
    }

    @NotNull
    public final OrionGeniePlusEligibleAttractionsContextMap copy(@NotNull String searchDate, @NotNull List<String> experienceIds) {
        Intrinsics.checkNotNullParameter(searchDate, "searchDate");
        Intrinsics.checkNotNullParameter(experienceIds, "experienceIds");
        return new OrionGeniePlusEligibleAttractionsContextMap(searchDate, experienceIds);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrionGeniePlusEligibleAttractionsContextMap)) {
            return false;
        }
        OrionGeniePlusEligibleAttractionsContextMap orionGeniePlusEligibleAttractionsContextMap = (OrionGeniePlusEligibleAttractionsContextMap) other;
        return Intrinsics.areEqual(this.searchDate, orionGeniePlusEligibleAttractionsContextMap.searchDate) && Intrinsics.areEqual(this.experienceIds, orionGeniePlusEligibleAttractionsContextMap.experienceIds);
    }

    @NotNull
    public final List<String> getExperienceIds() {
        return this.experienceIds;
    }

    @NotNull
    public final String getSearchDate() {
        return this.searchDate;
    }

    public int hashCode() {
        return (this.searchDate.hashCode() * 31) + this.experienceIds.hashCode();
    }

    @NotNull
    public String toString() {
        return "OrionGeniePlusEligibleAttractionsContextMap(searchDate=" + this.searchDate + ", experienceIds=" + this.experienceIds + ")";
    }
}
