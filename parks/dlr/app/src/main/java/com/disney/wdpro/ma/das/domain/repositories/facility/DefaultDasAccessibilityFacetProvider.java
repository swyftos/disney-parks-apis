package com.disney.wdpro.ma.das.domain.repositories.facility;

import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \n2\u00020\u0001:\u0001\nB\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J(\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0018\u0010\u0007\u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u00050\bH\u0016¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/ma/das/domain/repositories/facility/DefaultDasAccessibilityFacetProvider;", "Lcom/disney/wdpro/ma/das/domain/repositories/facility/DasAccessibilityFacetProvider;", "<init>", "()V", "getAccessibilityDescriptions", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "facets", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "Lcom/disney/wdpro/ma/das/domain/repositories/facility/DasFacilityFacet;", "Companion", "ma-das-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDefaultDasAccessibilityFacetProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DefaultDasAccessibilityFacetProvider.kt\ncom/disney/wdpro/ma/das/domain/repositories/facility/DefaultDasAccessibilityFacetProvider\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,26:1\n1374#2:27\n1460#2,5:28\n1563#2:33\n1634#2,3:34\n774#2:37\n865#2,2:38\n*S KotlinDebug\n*F\n+ 1 DefaultDasAccessibilityFacetProvider.kt\ncom/disney/wdpro/ma/das/domain/repositories/facility/DefaultDasAccessibilityFacetProvider\n*L\n15#1:27\n15#1:28,5\n16#1:33\n16#1:34,3\n17#1:37\n17#1:38,2\n*E\n"})
public final class DefaultDasAccessibilityFacetProvider implements DasAccessibilityFacetProvider {

    @NotNull
    private static final Companion Companion = new Companion(null);

    @NotNull
    private static final List<String> ACCESSIBILITY_FACET_CATEGORIES = CollectionsKt.listOf(new String[]{"hearingandVisualDisability", "mobilityDisabilities"});

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/ma/das/domain/repositories/facility/DefaultDasAccessibilityFacetProvider$Companion;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "<init>", "()V", "ACCESSIBILITY_FACET_CATEGORIES", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "getACCESSIBILITY_FACET_CATEGORIES", "()Ljava/util/List;", "ma-das-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final List<String> getACCESSIBILITY_FACET_CATEGORIES() {
            return DefaultDasAccessibilityFacetProvider.ACCESSIBILITY_FACET_CATEGORIES;
        }

        private Companion() {
        }
    }

    @Inject
    public DefaultDasAccessibilityFacetProvider() {
    }

    @Override // com.disney.wdpro.ma.das.domain.repositories.facility.DasAccessibilityFacetProvider
    @NotNull
    public List<String> getAccessibilityDescriptions(@NotNull Map<String, ? extends List<DasFacilityFacet>> facets) {
        Intrinsics.checkNotNullParameter(facets, "facets");
        List<String> list = ACCESSIBILITY_FACET_CATEGORIES;
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            List<DasFacilityFacet> listEmptyList = facets.get((String) it.next());
            if (listEmptyList == null) {
                listEmptyList = CollectionsKt.emptyList();
            }
            CollectionsKt.addAll(arrayList, listEmptyList);
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            arrayList2.add(((DasFacilityFacet) it2.next()).getValue());
        }
        ArrayList arrayList3 = new ArrayList();
        for (Object obj : arrayList2) {
            if (!StringsKt.isBlank((String) obj)) {
                arrayList3.add(obj);
            }
        }
        return arrayList3;
    }
}
