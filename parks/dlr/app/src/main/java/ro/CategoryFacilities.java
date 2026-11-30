package ro;

import com.disney.wdpro.facility.model.CategoryListItem;
import com.disney.wdpro.facility.model.Facility;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: ro.c, reason: from toString */
/* JADX INFO: loaded from: dlr-dex\classes35.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0004\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00070\u0004¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00048\u0006¢\u0006\f\n\u0004\b\b\u0010\u0019\u001a\u0004\b\u001c\u0010\u001bR\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00070\u00048\u0006¢\u0006\f\n\u0004\b\t\u0010\u0019\u001a\u0004\b\u001d\u0010\u001b¨\u0006\u001e"}, d2 = {"Lro/c;", "", "Lcom/disney/wdpro/facility/model/CategoryListItem;", "categoryListItem", "", "Lcom/disney/wdpro/facility/model/Facility$FacilityDataType;", "facilityDataTypes", "Lro/x;", "facilitiesForList", "facilitiesForMap", "<init>", "(Lcom/disney/wdpro/facility/model/CategoryListItem;Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/facility/model/CategoryListItem;", "a", "()Lcom/disney/wdpro/facility/model/CategoryListItem;", "Ljava/util/List;", "d", "()Ljava/util/List;", "b", "c", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class CategoryFacilities {

    @NotNull
    private final CategoryListItem categoryListItem;

    @NotNull
    private final List<x> facilitiesForList;

    @NotNull
    private final List<x> facilitiesForMap;

    @NotNull
    private final List<Facility.FacilityDataType> facilityDataTypes;

    /* JADX WARN: Multi-variable type inference failed */
    public CategoryFacilities(@NotNull CategoryListItem categoryListItem, @NotNull List<? extends Facility.FacilityDataType> list, @NotNull List<? extends x> list2, @NotNull List<? extends x> list3) {
        Intrinsics.checkNotNullParameter(categoryListItem, "categoryListItem");
        Intrinsics.checkNotNullParameter(list, "facilityDataTypes");
        Intrinsics.checkNotNullParameter(list2, "facilitiesForList");
        Intrinsics.checkNotNullParameter(list3, "facilitiesForMap");
        this.categoryListItem = categoryListItem;
        this.facilityDataTypes = list;
        this.facilitiesForList = list2;
        this.facilitiesForMap = list3;
    }

    @NotNull
    /* JADX INFO: renamed from: a, reason: from getter */
    public final CategoryListItem getCategoryListItem() {
        return this.categoryListItem;
    }

    @NotNull
    public final List<x> b() {
        return this.facilitiesForList;
    }

    @NotNull
    public final List<x> c() {
        return this.facilitiesForMap;
    }

    @NotNull
    public final List<Facility.FacilityDataType> d() {
        return this.facilityDataTypes;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CategoryFacilities)) {
            return false;
        }
        CategoryFacilities categoryFacilities = (CategoryFacilities) other;
        return Intrinsics.areEqual(this.categoryListItem, categoryFacilities.categoryListItem) && Intrinsics.areEqual(this.facilityDataTypes, categoryFacilities.facilityDataTypes) && Intrinsics.areEqual(this.facilitiesForList, categoryFacilities.facilitiesForList) && Intrinsics.areEqual(this.facilitiesForMap, categoryFacilities.facilitiesForMap);
    }

    public int hashCode() {
        return (((((this.categoryListItem.hashCode() * 31) + this.facilityDataTypes.hashCode()) * 31) + this.facilitiesForList.hashCode()) * 31) + this.facilitiesForMap.hashCode();
    }

    @NotNull
    public String toString() {
        return "CategoryFacilities(categoryListItem=" + this.categoryListItem + ", facilityDataTypes=" + this.facilityDataTypes + ", facilitiesForList=" + this.facilitiesForList + ", facilitiesForMap=" + this.facilitiesForMap + ")";
    }
}
