package so;

import com.disney.wdpro.facility.model.CategoryListItem;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.facility.model.extended_categories.ExtendedCategory;
import com.looksery.sdk.touch.Gestures;
import gp.x;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: so.c, reason: from toString */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b0\b\u0086\b\u0018\u00002\u00020\u0001B¥\u0001\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u0006\u0012\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0006\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0014\u0012\u0016\b\u0002\u0010\u0018\u001a\u0010\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ°\u0001\u0010\u001b\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u00062\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u00062\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0016\b\u0002\u0010\u0018\u001a\u0010\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u0016HÆ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010 \u001a\u00020\u001fHÖ\u0001¢\u0006\u0004\b \u0010!J\u001a\u0010$\u001a\u00020#2\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b$\u0010%R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R*\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u00100\u001a\u0004\b1\u00102\"\u0004\b3\u00104R(\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u00100\u001a\u0004\b5\u00102\"\u0004\b6\u00104R*\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u00100\u001a\u0004\b7\u00102\"\u0004\b8\u00104R$\u0010\r\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u00109\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=R$\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010>\u001a\u0004\b?\u0010@\"\u0004\bA\u0010BR$\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010C\u001a\u0004\bD\u0010E\"\u0004\bF\u0010GR$\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010H\u001a\u0004\bI\u0010J\"\u0004\bK\u0010LR\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0006¢\u0006\f\n\u0004\b\u0015\u0010M\u001a\u0004\bN\u0010OR%\u0010\u0018\u001a\u0010\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u00168\u0006¢\u0006\f\n\u0004\b\u0018\u0010P\u001a\u0004\bQ\u0010R¨\u0006S"}, d2 = {"Lso/c;", "", "Lcom/disney/wdpro/facility/model/CategoryListItem;", "categoryListItem", "Lgp/q;", com.disney.wdpro.facilityui.maps.d.FACILITY_FILTER, "", "Lcom/disney/wdpro/facility/model/Facility$FacilityDataType;", "facilityDataTypes", "Lgp/x;", "facilitiesForMap", "facilitiesForList", "Lcom/disney/wdpro/facilityui/event/e;", "charactersEvent", "Lcom/disney/wdpro/facilityui/event/i;", "waitTimesEvent", "Lcom/disney/wdpro/facilityui/event/g;", "schedulesEvent", "Lcom/disney/wdpro/facility/model/extended_categories/ExtendedCategory;", "extendedCategory", "Lso/a;", "versionError", "", "", "globalAnalyticsMap", "<init>", "(Lcom/disney/wdpro/facility/model/CategoryListItem;Lgp/q;Ljava/util/List;Ljava/util/List;Ljava/util/List;Lcom/disney/wdpro/facilityui/event/e;Lcom/disney/wdpro/facilityui/event/i;Lcom/disney/wdpro/facilityui/event/g;Lcom/disney/wdpro/facility/model/extended_categories/ExtendedCategory;Lso/a;Ljava/util/Map;)V", "a", "(Lcom/disney/wdpro/facility/model/CategoryListItem;Lgp/q;Ljava/util/List;Ljava/util/List;Ljava/util/List;Lcom/disney/wdpro/facilityui/event/e;Lcom/disney/wdpro/facilityui/event/i;Lcom/disney/wdpro/facilityui/event/g;Lcom/disney/wdpro/facility/model/extended_categories/ExtendedCategory;Lso/a;Ljava/util/Map;)Lso/c;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/facility/model/CategoryListItem;", "c", "()Lcom/disney/wdpro/facility/model/CategoryListItem;", "setCategoryListItem", "(Lcom/disney/wdpro/facility/model/CategoryListItem;)V", "Lgp/q;", "i", "()Lgp/q;", "setFacilityFilter", "(Lgp/q;)V", "Ljava/util/List;", "h", "()Ljava/util/List;", "setFacilityDataTypes", "(Ljava/util/List;)V", "g", "setFacilitiesForMap", "f", "setFacilitiesForList", "Lcom/disney/wdpro/facilityui/event/e;", "d", "()Lcom/disney/wdpro/facilityui/event/e;", "setCharactersEvent", "(Lcom/disney/wdpro/facilityui/event/e;)V", "Lcom/disney/wdpro/facilityui/event/i;", "m", "()Lcom/disney/wdpro/facilityui/event/i;", "o", "(Lcom/disney/wdpro/facilityui/event/i;)V", "Lcom/disney/wdpro/facilityui/event/g;", "k", "()Lcom/disney/wdpro/facilityui/event/g;", "n", "(Lcom/disney/wdpro/facilityui/event/g;)V", "Lcom/disney/wdpro/facility/model/extended_categories/ExtendedCategory;", "e", "()Lcom/disney/wdpro/facility/model/extended_categories/ExtendedCategory;", "setExtendedCategory", "(Lcom/disney/wdpro/facility/model/extended_categories/ExtendedCategory;)V", "Lso/a;", "l", "()Lso/a;", "Ljava/util/Map;", "j", "()Ljava/util/Map;", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class FinderData {

    @Nullable
    private CategoryListItem categoryListItem;

    @Nullable
    private com.disney.wdpro.facilityui.event.e charactersEvent;

    @Nullable
    private ExtendedCategory extendedCategory;

    @Nullable
    private List<? extends x> facilitiesForList;

    @NotNull
    private List<? extends x> facilitiesForMap;

    @Nullable
    private List<? extends Facility.FacilityDataType> facilityDataTypes;

    @Nullable
    private gp.q facilityFilter;

    @Nullable
    private final Map<String, String> globalAnalyticsMap;

    @Nullable
    private com.disney.wdpro.facilityui.event.g schedulesEvent;

    @Nullable
    private final a versionError;

    @Nullable
    private com.disney.wdpro.facilityui.event.i waitTimesEvent;

    public FinderData(@Nullable CategoryListItem categoryListItem, @Nullable gp.q qVar, @Nullable List<? extends Facility.FacilityDataType> list, @NotNull List<? extends x> list2, @Nullable List<? extends x> list3, @Nullable com.disney.wdpro.facilityui.event.e eVar, @Nullable com.disney.wdpro.facilityui.event.i iVar, @Nullable com.disney.wdpro.facilityui.event.g gVar, @Nullable ExtendedCategory extendedCategory, @Nullable a aVar, @Nullable Map<String, String> map) {
        Intrinsics.checkNotNullParameter(list2, "facilitiesForMap");
        this.categoryListItem = categoryListItem;
        this.facilityFilter = qVar;
        this.facilityDataTypes = list;
        this.facilitiesForMap = list2;
        this.facilitiesForList = list3;
        this.charactersEvent = eVar;
        this.waitTimesEvent = iVar;
        this.schedulesEvent = gVar;
        this.extendedCategory = extendedCategory;
        this.versionError = aVar;
        this.globalAnalyticsMap = map;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ FinderData b(FinderData finderData, CategoryListItem categoryListItem, gp.q qVar, List list, List list2, List list3, com.disney.wdpro.facilityui.event.e eVar, com.disney.wdpro.facilityui.event.i iVar, com.disney.wdpro.facilityui.event.g gVar, ExtendedCategory extendedCategory, a aVar, Map map, int i, Object obj) {
        if ((i & 1) != 0) {
            categoryListItem = finderData.categoryListItem;
        }
        if ((i & 2) != 0) {
            qVar = finderData.facilityFilter;
        }
        if ((i & 4) != 0) {
            list = finderData.facilityDataTypes;
        }
        if ((i & 8) != 0) {
            list2 = finderData.facilitiesForMap;
        }
        if ((i & 16) != 0) {
            list3 = finderData.facilitiesForList;
        }
        if ((i & 32) != 0) {
            eVar = finderData.charactersEvent;
        }
        if ((i & 64) != 0) {
            iVar = finderData.waitTimesEvent;
        }
        if ((i & Gestures.TYPE_LONG_PRESS) != 0) {
            gVar = finderData.schedulesEvent;
        }
        if ((i & 256) != 0) {
            extendedCategory = finderData.extendedCategory;
        }
        if ((i & 512) != 0) {
            aVar = finderData.versionError;
        }
        if ((i & 1024) != 0) {
            map = finderData.globalAnalyticsMap;
        }
        a aVar2 = aVar;
        Map map2 = map;
        com.disney.wdpro.facilityui.event.g gVar2 = gVar;
        ExtendedCategory extendedCategory2 = extendedCategory;
        com.disney.wdpro.facilityui.event.e eVar2 = eVar;
        com.disney.wdpro.facilityui.event.i iVar2 = iVar;
        List list4 = list3;
        List list5 = list;
        return finderData.a(categoryListItem, qVar, list5, list2, list4, eVar2, iVar2, gVar2, extendedCategory2, aVar2, map2);
    }

    @NotNull
    public final FinderData a(@Nullable CategoryListItem categoryListItem, @Nullable gp.q facilityFilter, @Nullable List<? extends Facility.FacilityDataType> facilityDataTypes, @NotNull List<? extends x> facilitiesForMap, @Nullable List<? extends x> facilitiesForList, @Nullable com.disney.wdpro.facilityui.event.e charactersEvent, @Nullable com.disney.wdpro.facilityui.event.i waitTimesEvent, @Nullable com.disney.wdpro.facilityui.event.g schedulesEvent, @Nullable ExtendedCategory extendedCategory, @Nullable a versionError, @Nullable Map<String, String> globalAnalyticsMap) {
        Intrinsics.checkNotNullParameter(facilitiesForMap, "facilitiesForMap");
        return new FinderData(categoryListItem, facilityFilter, facilityDataTypes, facilitiesForMap, facilitiesForList, charactersEvent, waitTimesEvent, schedulesEvent, extendedCategory, versionError, globalAnalyticsMap);
    }

    @Nullable
    /* JADX INFO: renamed from: c, reason: from getter */
    public final CategoryListItem getCategoryListItem() {
        return this.categoryListItem;
    }

    @Nullable
    /* JADX INFO: renamed from: d, reason: from getter */
    public final com.disney.wdpro.facilityui.event.e getCharactersEvent() {
        return this.charactersEvent;
    }

    @Nullable
    /* JADX INFO: renamed from: e, reason: from getter */
    public final ExtendedCategory getExtendedCategory() {
        return this.extendedCategory;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FinderData)) {
            return false;
        }
        FinderData finderData = (FinderData) other;
        return Intrinsics.areEqual(this.categoryListItem, finderData.categoryListItem) && Intrinsics.areEqual(this.facilityFilter, finderData.facilityFilter) && Intrinsics.areEqual(this.facilityDataTypes, finderData.facilityDataTypes) && Intrinsics.areEqual(this.facilitiesForMap, finderData.facilitiesForMap) && Intrinsics.areEqual(this.facilitiesForList, finderData.facilitiesForList) && Intrinsics.areEqual(this.charactersEvent, finderData.charactersEvent) && Intrinsics.areEqual(this.waitTimesEvent, finderData.waitTimesEvent) && Intrinsics.areEqual(this.schedulesEvent, finderData.schedulesEvent) && Intrinsics.areEqual(this.extendedCategory, finderData.extendedCategory) && Intrinsics.areEqual(this.versionError, finderData.versionError) && Intrinsics.areEqual(this.globalAnalyticsMap, finderData.globalAnalyticsMap);
    }

    @Nullable
    public final List<x> f() {
        return this.facilitiesForList;
    }

    @NotNull
    public final List<x> g() {
        return this.facilitiesForMap;
    }

    @Nullable
    public final List<Facility.FacilityDataType> h() {
        return this.facilityDataTypes;
    }

    public int hashCode() {
        CategoryListItem categoryListItem = this.categoryListItem;
        int iHashCode = (categoryListItem == null ? 0 : categoryListItem.hashCode()) * 31;
        gp.q qVar = this.facilityFilter;
        int iHashCode2 = (iHashCode + (qVar == null ? 0 : qVar.hashCode())) * 31;
        List<? extends Facility.FacilityDataType> list = this.facilityDataTypes;
        int iHashCode3 = (((iHashCode2 + (list == null ? 0 : list.hashCode())) * 31) + this.facilitiesForMap.hashCode()) * 31;
        List<? extends x> list2 = this.facilitiesForList;
        int iHashCode4 = (iHashCode3 + (list2 == null ? 0 : list2.hashCode())) * 31;
        com.disney.wdpro.facilityui.event.e eVar = this.charactersEvent;
        int iHashCode5 = (iHashCode4 + (eVar == null ? 0 : eVar.hashCode())) * 31;
        com.disney.wdpro.facilityui.event.i iVar = this.waitTimesEvent;
        int iHashCode6 = (iHashCode5 + (iVar == null ? 0 : iVar.hashCode())) * 31;
        com.disney.wdpro.facilityui.event.g gVar = this.schedulesEvent;
        int iHashCode7 = (iHashCode6 + (gVar == null ? 0 : gVar.hashCode())) * 31;
        ExtendedCategory extendedCategory = this.extendedCategory;
        int iHashCode8 = (iHashCode7 + (extendedCategory == null ? 0 : extendedCategory.hashCode())) * 31;
        a aVar = this.versionError;
        int iHashCode9 = (iHashCode8 + (aVar == null ? 0 : aVar.hashCode())) * 31;
        Map<String, String> map = this.globalAnalyticsMap;
        return iHashCode9 + (map != null ? map.hashCode() : 0);
    }

    @Nullable
    /* JADX INFO: renamed from: i, reason: from getter */
    public final gp.q getFacilityFilter() {
        return this.facilityFilter;
    }

    @Nullable
    public final Map<String, String> j() {
        return this.globalAnalyticsMap;
    }

    @Nullable
    /* JADX INFO: renamed from: k, reason: from getter */
    public final com.disney.wdpro.facilityui.event.g getSchedulesEvent() {
        return this.schedulesEvent;
    }

    @Nullable
    /* JADX INFO: renamed from: l, reason: from getter */
    public final a getVersionError() {
        return this.versionError;
    }

    @Nullable
    /* JADX INFO: renamed from: m, reason: from getter */
    public final com.disney.wdpro.facilityui.event.i getWaitTimesEvent() {
        return this.waitTimesEvent;
    }

    public final void n(@Nullable com.disney.wdpro.facilityui.event.g gVar) {
        this.schedulesEvent = gVar;
    }

    public final void o(@Nullable com.disney.wdpro.facilityui.event.i iVar) {
        this.waitTimesEvent = iVar;
    }

    @NotNull
    public String toString() {
        return "FinderData(categoryListItem=" + this.categoryListItem + ", facilityFilter=" + this.facilityFilter + ", facilityDataTypes=" + this.facilityDataTypes + ", facilitiesForMap=" + this.facilitiesForMap + ", facilitiesForList=" + this.facilitiesForList + ", charactersEvent=" + this.charactersEvent + ", waitTimesEvent=" + this.waitTimesEvent + ", schedulesEvent=" + this.schedulesEvent + ", extendedCategory=" + this.extendedCategory + ", versionError=" + this.versionError + ", globalAnalyticsMap=" + this.globalAnalyticsMap + ")";
    }

    public /* synthetic */ FinderData(CategoryListItem categoryListItem, gp.q qVar, List list, List list2, List list3, com.disney.wdpro.facilityui.event.e eVar, com.disney.wdpro.facilityui.event.i iVar, com.disney.wdpro.facilityui.event.g gVar, ExtendedCategory extendedCategory, a aVar, Map map, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : categoryListItem, (i & 2) != 0 ? null : qVar, (i & 4) != 0 ? null : list, list2, (i & 16) != 0 ? null : list3, (i & 32) != 0 ? null : eVar, (i & 64) != 0 ? null : iVar, (i & Gestures.TYPE_LONG_PRESS) != 0 ? null : gVar, (i & 256) != 0 ? null : extendedCategory, (i & 512) != 0 ? null : aVar, (i & 1024) != 0 ? null : map);
    }
}
