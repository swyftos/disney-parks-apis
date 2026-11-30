package com.disney.wdpro.facilityui.util;

import com.disney.wdpro.facilityui.fragments.FacilityTypeSelectorFragment;
import com.disney.wdpro.facilityui.model.FinderItem;
import com.disney.wdpro.facilityui.model.FinderItemSorter;
import com.google.common.collect.Ordering;
import java.util.Comparator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005H\u0016¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/facilityui/util/DistanceSort;", "Lcom/disney/wdpro/facilityui/model/FinderItemSorter;", "<init>", "()V", "sort", "", "Lcom/disney/wdpro/facilityui/model/FinderItem;", FacilityTypeSelectorFragment.ITEMS_ARGS, "facility-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class DistanceSort implements FinderItemSorter {
    /* JADX INFO: Access modifiers changed from: private */
    public static final int sort$lambda$0(FinderItem finderItem, FinderItem finderItem2) {
        return ((int) finderItem.getLineDistance().doubleValue()) - ((int) finderItem2.getLineDistance().doubleValue());
    }

    @Override // com.disney.wdpro.facilityui.model.FinderItemSorter
    public List<FinderItem> sort(List<FinderItem> items) {
        List<FinderItem> listSortedCopy = Ordering.from(new Comparator() { // from class: com.disney.wdpro.facilityui.util.DistanceSort$$ExternalSyntheticLambda0
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return DistanceSort.sort$lambda$0((FinderItem) obj, (FinderItem) obj2);
            }
        }).sortedCopy(items);
        Intrinsics.checkNotNullExpressionValue(listSortedCopy, "sortedCopy(...)");
        return listSortedCopy;
    }
}
