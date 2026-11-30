package com.disney.wdpro.facilityui.manager;

import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.facility.model.FacilityFacet;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IndexedValue;
import kotlin.collections.MapsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.JvmName;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\u001a+\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000*\b\u0012\u0004\u0012\u00020\u00010\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a%\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0000*\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\n\u001a1\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000*\u00020\u000b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00020\u00002\b\b\u0002\u0010\u000e\u001a\u00020\rH\u0007¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"", "Lcom/disney/wdpro/facility/model/Facility;", "", "facetIds", "d", "(Ljava/util/List;Ljava/util/List;)Ljava/util/List;", "Lcom/disney/wdpro/facilityui/manager/m;", "facilityTypeContainer", "Lgp/v;", "e", "(Ljava/util/List;Lcom/disney/wdpro/facilityui/manager/m;)Ljava/util/List;", "Loo/m;", "ids", "", "includeAncestor", "b", "(Loo/m;Ljava/util/List;Z)Ljava/util/List;", "facility-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@JvmName(name = "FacilitiesUtils")
@SourceDebugExtension({"SMAP\nFacilitiesUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FacilitiesUtils.kt\ncom/disney/wdpro/facilityui/manager/FacilitiesUtils\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,49:1\n777#2:50\n873#2,2:51\n1586#2:53\n1661#2,3:54\n1205#2,2:57\n1282#2,4:59\n1068#2:63\n*S KotlinDebug\n*F\n+ 1 FacilitiesUtils.kt\ncom/disney/wdpro/facilityui/manager/FacilitiesUtils\n*L\n16#1:50\n16#1:51,2\n33#1:53\n33#1:54,3\n46#1:57,2\n46#1:59,4\n47#1:63\n*E\n"})
public final class l {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2\n+ 2 FacilitiesUtils.kt\ncom/disney/wdpro/facilityui/manager/FacilitiesUtils\n*L\n1#1,328:1\n47#2:329\n*E\n"})
    public static final class a<T> implements Comparator {
        final /* synthetic */ Map $orderById$inlined;

        public a(Map map) {
            this.$orderById$inlined = map;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return ComparisonsKt.compareValues((Integer) this.$orderById$inlined.get(((Facility) t).getId()), (Integer) this.$orderById$inlined.get(((Facility) t2).getId()));
        }
    }

    @JvmOverloads
    @NotNull
    public static final List<Facility> a(@NotNull oo.m mVar, @NotNull List<String> list) {
        Intrinsics.checkNotNullParameter(mVar, "<this>");
        Intrinsics.checkNotNullParameter(list, "ids");
        return c(mVar, list, false, 2, null);
    }

    @JvmOverloads
    @NotNull
    public static final List<Facility> b(@NotNull oo.m mVar, @NotNull List<String> list, boolean z) {
        Intrinsics.checkNotNullParameter(mVar, "<this>");
        Intrinsics.checkNotNullParameter(list, "ids");
        List<Facility> listC = mVar.c(list, z);
        Iterable<IndexedValue> iterableWithIndex = CollectionsKt.withIndex(list);
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(iterableWithIndex, 10)), 16));
        for (IndexedValue indexedValue : iterableWithIndex) {
            Pair pair = TuplesKt.to(indexedValue.getValue(), Integer.valueOf(indexedValue.getIndex()));
            linkedHashMap.put(pair.getFirst(), pair.getSecond());
        }
        Intrinsics.checkNotNull(listC);
        return CollectionsKt.sortedWith(listC, new a(linkedHashMap));
    }

    public static /* synthetic */ List c(oo.m mVar, List list, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return b(mVar, list, z);
    }

    @NotNull
    public static final List<Facility> d(@NotNull List<? extends Facility> list, @NotNull List<String> list2) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        Intrinsics.checkNotNullParameter(list2, "facetIds");
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            Iterator<FacilityFacet> it = ((Facility) obj).getFacets().iterator();
            while (it.hasNext()) {
                if (list2.contains(it.next().getFacetId())) {
                    arrayList.add(obj);
                    break;
                }
            }
        }
        return arrayList;
    }

    @NotNull
    public static final List<gp.v> e(@NotNull List<? extends Facility> list, @NotNull m mVar) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        Intrinsics.checkNotNullParameter(mVar, "facilityTypeContainer");
        List<? extends Facility> list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        for (Facility facility : list2) {
            arrayList.add(new gp.v(facility, mVar.d(facility)));
        }
        return arrayList;
    }
}
