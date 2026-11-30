package com.disney.wdpro.ma.orion.domain.repositories.guest.model;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J&\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003*\b\u0012\u0004\u0012\u00020\u00040\u00032\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0016¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/guest/model/OrionDiffPricingSegmentExtensions;", "", "filterBy", "", "Lcom/disney/wdpro/ma/orion/domain/repositories/guest/model/OrionSegment;", "selectedGuestIds", "", "", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionDiffPricingSegmentExtensions.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionDiffPricingSegmentExtensions.kt\ncom/disney/wdpro/ma/orion/domain/repositories/guest/model/OrionDiffPricingSegmentExtensions\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,23:1\n1617#2,9:24\n1869#2:33\n774#2:34\n865#2:35\n1761#2,3:36\n866#2:39\n1870#2:41\n1626#2:42\n1#3:40\n*S KotlinDebug\n*F\n+ 1 OrionDiffPricingSegmentExtensions.kt\ncom/disney/wdpro/ma/orion/domain/repositories/guest/model/OrionDiffPricingSegmentExtensions\n*L\n7#1:24,9\n7#1:33\n8#1:34\n8#1:35\n9#1:36,3\n8#1:39\n7#1:41\n7#1:42\n7#1:40\n*E\n"})
public interface OrionDiffPricingSegmentExtensions {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        @NotNull
        public static List<OrionSegment> filterBy(@NotNull OrionDiffPricingSegmentExtensions orionDiffPricingSegmentExtensions, @NotNull List<OrionSegment> list, @NotNull Set<String> set) {
            Intrinsics.checkNotNullParameter(list, "$receiver");
            Intrinsics.checkNotNullParameter(set, "selectedGuestIds");
            return OrionDiffPricingSegmentExtensions.super.filterBy(list, set);
        }
    }

    @NotNull
    default List<OrionSegment> filterBy(@NotNull List<OrionSegment> list, @NotNull Set<String> set) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        Intrinsics.checkNotNullParameter(set, "selectedGuestIds");
        ArrayList arrayList = new ArrayList();
        for (OrionSegment orionSegment : list) {
            List<OrionGuestModel> guests = orionSegment.getGuests();
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : guests) {
                OrionGuestModel orionGuestModel = (OrionGuestModel) obj;
                Set<String> set2 = set;
                if (!(set2 instanceof Collection) || !set2.isEmpty()) {
                    Iterator<T> it = set2.iterator();
                    while (it.hasNext()) {
                        if (Intrinsics.areEqual(orionGuestModel.getGuestId(), (String) it.next())) {
                            arrayList2.add(obj);
                            break;
                        }
                    }
                }
            }
            OrionSegment orionSegment2 = !arrayList2.isEmpty() ? new OrionSegment(orionSegment.getKey(), arrayList2) : null;
            if (orionSegment2 != null) {
                arrayList.add(orionSegment2);
            }
        }
        return arrayList;
    }
}
