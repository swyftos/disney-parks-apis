package com.disney.wdpro.facilityui.util;

import android.content.Context;
import com.disney.wdpro.facility.dao.FacilityDAO;
import com.disney.wdpro.facility.dto.FacilityCategoryDTO;
import com.disney.wdpro.facilityui.fragments.FacilityTypeSelectorFragment;
import com.disney.wdpro.facilityui.model.FinderItem;
import com.disney.wdpro.facilityui.model.FinderItemSorter;
import com.google.common.collect.Ordering;
import java.util.Comparator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u001e\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\u000e\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0013H\u0016R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001e\u0010\f\u001a\u00020\r8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/facilityui/util/WaitTimeReversalSort;", "Lcom/disney/wdpro/facilityui/model/FinderItemSorter;", "context", "Landroid/content/Context;", "category", "Lcom/disney/wdpro/facility/dto/FacilityCategoryDTO;", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/facility/dto/FacilityCategoryDTO;)V", "getCategory", "()Lcom/disney/wdpro/facility/dto/FacilityCategoryDTO;", "setCategory", "(Lcom/disney/wdpro/facility/dto/FacilityCategoryDTO;)V", "facilityDAO", "Lcom/disney/wdpro/facility/dao/FacilityDAO;", "getFacilityDAO", "()Lcom/disney/wdpro/facility/dao/FacilityDAO;", "setFacilityDAO", "(Lcom/disney/wdpro/facility/dao/FacilityDAO;)V", "sort", "", "Lcom/disney/wdpro/facilityui/model/FinderItem;", FacilityTypeSelectorFragment.ITEMS_ARGS, "facility-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class WaitTimeReversalSort implements FinderItemSorter {
    private FacilityCategoryDTO category;

    @Inject
    public FacilityDAO facilityDAO;

    public WaitTimeReversalSort(Context context, FacilityCategoryDTO category) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(category, "category");
        this.category = category;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int sort$lambda$0(FinderItem finderItem, FinderItem finderItem2) {
        if (finderItem.getWaitTimeOrder() == 1000 || finderItem2.getWaitTimeOrder() == 1000) {
            return 0;
        }
        return finderItem2.getWaitTimeOrder() - finderItem.getWaitTimeOrder();
    }

    public final FacilityCategoryDTO getCategory() {
        return this.category;
    }

    public final FacilityDAO getFacilityDAO() {
        FacilityDAO facilityDAO = this.facilityDAO;
        if (facilityDAO != null) {
            return facilityDAO;
        }
        Intrinsics.throwUninitializedPropertyAccessException("facilityDAO");
        return null;
    }

    public final void setCategory(FacilityCategoryDTO facilityCategoryDTO) {
        Intrinsics.checkNotNullParameter(facilityCategoryDTO, "<set-?>");
        this.category = facilityCategoryDTO;
    }

    public final void setFacilityDAO(FacilityDAO facilityDAO) {
        Intrinsics.checkNotNullParameter(facilityDAO, "<set-?>");
        this.facilityDAO = facilityDAO;
    }

    @Override // com.disney.wdpro.facilityui.model.FinderItemSorter
    public List<FinderItem> sort(List<FinderItem> items) {
        List<FinderItem> listSortedCopy = Ordering.from(new Comparator() { // from class: com.disney.wdpro.facilityui.util.WaitTimeReversalSort$$ExternalSyntheticLambda0
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return WaitTimeReversalSort.sort$lambda$0((FinderItem) obj, (FinderItem) obj2);
            }
        }).sortedCopy(items);
        Intrinsics.checkNotNullExpressionValue(listSortedCopy, "sortedCopy(...)");
        return listSortedCopy;
    }
}
