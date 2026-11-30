package com.disney.wdpro.ma.orion.ui.pricing_segments.adapter.delegates.models;

import com.disney.wdpro.ma.orion.ui.common.models.OrionGuestModel;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u000b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\u001a\u0010\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002\u001a\u0010\u0010\u0004\u001a\u00020\u0005*\b\u0012\u0004\u0012\u00020\u00030\u0002¨\u0006\u0006"}, d2 = {"includesPrimaryGuest", "", "", "Lcom/disney/wdpro/ma/orion/ui/pricing_segments/adapter/delegates/models/MAPricingSegmentsSectionData;", "partySize", "", "orion-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMAPricingSegmentsSectionData.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MAPricingSegmentsSectionData.kt\ncom/disney/wdpro/ma/orion/ui/pricing_segments/adapter/delegates/models/MAPricingSegmentsSectionDataKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,24:1\n1761#2,2:25\n1761#2,3:27\n1763#2:30\n1374#2:31\n1460#2,5:32\n*S KotlinDebug\n*F\n+ 1 MAPricingSegmentsSectionData.kt\ncom/disney/wdpro/ma/orion/ui/pricing_segments/adapter/delegates/models/MAPricingSegmentsSectionDataKt\n*L\n14#1:25,2\n15#1:27,3\n14#1:30\n20#1:31\n20#1:32,5\n*E\n"})
public final class MAPricingSegmentsSectionDataKt {
    public static final boolean includesPrimaryGuest(@NotNull List<MAPricingSegmentsSectionData> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        List<MAPricingSegmentsSectionData> list2 = list;
        if ((list2 instanceof Collection) && list2.isEmpty()) {
            return false;
        }
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            List<OrionGuestModel> guests = ((MAPricingSegmentsSectionData) it.next()).getGuests();
            if (!(guests instanceof Collection) || !guests.isEmpty()) {
                Iterator<T> it2 = guests.iterator();
                while (it2.hasNext()) {
                    if (((OrionGuestModel) it2.next()).isAccountHolder()) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static final int partySize(@NotNull List<MAPricingSegmentsSectionData> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            CollectionsKt.addAll(arrayList, ((MAPricingSegmentsSectionData) it.next()).getGuests());
        }
        return arrayList.size();
    }
}
