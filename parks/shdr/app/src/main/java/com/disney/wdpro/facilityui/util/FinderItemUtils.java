package com.disney.wdpro.facilityui.util;

import android.content.Context;
import com.baidu.mapapi.model.LatLng;
import com.baidu.mapapi.utils.DistanceUtil;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.facility.model.FacilityFacet;
import com.disney.wdpro.facilityui.R;
import com.disney.wdpro.facilityui.business.FacilityLocationRule;
import com.disney.wdpro.facilityui.manager.FacetCategoryConfig;
import com.disney.wdpro.facilityui.model.FacetCategory;
import com.disney.wdpro.facilityui.model.FacilityFinderItem;
import com.disney.wdpro.facilityui.model.FacilityType;
import com.disney.wdpro.facilityui.model.FinderItem;
import com.disney.wdpro.support.util.LocationManager;
import com.google.common.collect.ArrayListMultimap;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007J\u0010\u0010\b\u001a\u00020\u00052\b\u0010\t\u001a\u0004\u0018\u00010\nJ\u001a\u0010\u000b\u001a\u00020\f2\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\r\u001a\u0004\u0018\u00010\u0007J\u0018\u0010\u000e\u001a\u00020\f2\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u000f\u001a\u00020\u0005J&\u0010\u0010\u001a\u00020\f2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u00122\u000e\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u0014J$\u0010\u0016\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0006\u001a\u00020\u00072\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00150\u0018J>\u0010\u0019\u001a\u0004\u0018\u00010\f2\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u001c\u001a\u00020\u001d2\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00150\u00182\b\b\u0002\u0010\u001e\u001a\u00020\u0005J \u0010\u001f\u001a\u0004\u0018\u00010\f2\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u001c\u001a\u00020\u001dJ$\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00070\u00142\u0006\u0010\u001a\u001a\u00020\u001b2\u000e\u0010!\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0014J\u001a\u0010\"\u001a\u0004\u0018\u00010#2\u000e\u0010!\u001a\n\u0012\u0004\u0012\u00020#\u0018\u00010\u0014H\u0002J\b\u0010$\u001a\u00020\u0005H\u0002J\u0010\u0010%\u001a\u00020\u00052\u0006\u0010&\u001a\u00020'H\u0002J(\u0010(\u001a\u00020\u00052\u0006\u0010&\u001a\u00020'2\u0016\b\u0002\u0010\u0017\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u0018H\u0002J(\u0010)\u001a\u00020\u00052\u0006\u0010&\u001a\u00020'2\u0016\b\u0002\u0010\u0017\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u0018H\u0002¨\u0006*"}, d2 = {"Lcom/disney/wdpro/facilityui/util/FinderItemUtils;", "", "<init>", "()V", "isMultiLocationFacility", "", "finderItem", "Lcom/disney/wdpro/facilityui/model/FinderItem;", "isPOIType", "facilityDataType", "Lcom/disney/wdpro/facility/model/Facility$FacilityDataType;", "getFinderItemTitle", "", "poiFinderItem", "getFacilityHeaderImage", "isSquareImage", "getDetailMapFacilityCardLabel", "facetCategoryConfig", "Lcom/disney/wdpro/facilityui/manager/FacetCategoryConfig;", "facetList", "", "Lcom/disney/wdpro/facility/model/FacilityFacet;", "getMainMapFacilityCardLabel", "facets", "Lcom/google/common/collect/ArrayListMultimap;", "getFacilityLocationLabel", "context", "Landroid/content/Context;", "facilityLocationRule", "Lcom/disney/wdpro/facilityui/business/FacilityLocationRule;", "isFinderType", "getLocationDescription", "relatedFacilitiesSort", "relatedFacilities", "findNearestPoiFacility", "Lcom/disney/wdpro/facility/model/Facility;", "hasValidUserLocation", "shouldShowLocation", "type", "Lcom/disney/wdpro/facilityui/model/FacilityType;", "shouldShowHeight", "shouldShowDinningFacet", "facility-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class FinderItemUtils {
    public static final FinderItemUtils INSTANCE = new FinderItemUtils();

    private FinderItemUtils() {
    }

    private final Facility findNearestPoiFacility(List<Facility> relatedFacilities) {
        List<Facility> list = relatedFacilities;
        Object next = null;
        if (list == null || list.isEmpty() || !hasValidUserLocation()) {
            if (list == null || list.isEmpty()) {
                return null;
            }
            return (Facility) CollectionsKt.first((List) relatedFacilities);
        }
        DistancesUtils distancesUtils = DistancesUtils.INSTANCE;
        LatLng latLng = new LatLng(distancesUtils.getUSER_LAT(), distancesUtils.getUSER_LNG());
        ArrayList arrayList = new ArrayList();
        for (Object obj : relatedFacilities) {
            Facility facility = (Facility) obj;
            if (FinderDistanceUtil.isValidLatLng(facility.getLatitude(), facility.getLongitude())) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        if (it.hasNext()) {
            next = it.next();
            if (it.hasNext()) {
                Facility facility2 = (Facility) next;
                double distance = DistanceUtil.getDistance(latLng, new LatLng(facility2.getLatitude(), facility2.getLongitude()));
                do {
                    Object next2 = it.next();
                    Facility facility3 = (Facility) next2;
                    double distance2 = DistanceUtil.getDistance(latLng, new LatLng(facility3.getLatitude(), facility3.getLongitude()));
                    if (Double.compare(distance, distance2) > 0) {
                        next = next2;
                        distance = distance2;
                    }
                } while (it.hasNext());
            }
        }
        return (Facility) next;
    }

    public static /* synthetic */ String getFacilityLocationLabel$default(FinderItemUtils finderItemUtils, Context context, FinderItem finderItem, FacilityLocationRule facilityLocationRule, ArrayListMultimap arrayListMultimap, boolean z, int i, Object obj) {
        if ((i & 16) != 0) {
            z = false;
        }
        return finderItemUtils.getFacilityLocationLabel(context, finderItem, facilityLocationRule, arrayListMultimap, z);
    }

    private final boolean hasValidUserLocation() {
        DistancesUtils distancesUtils = DistancesUtils.INSTANCE;
        return FinderDistanceUtil.isValidLatLng(distancesUtils.getUSER_LAT(), distancesUtils.getUSER_LNG());
    }

    private final boolean shouldShowDinningFacet(FacilityType type, ArrayListMultimap<String, FacilityFacet> facets) {
        return facets != null && type.getTitle() == R.string.facility_type_dining;
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ boolean shouldShowDinningFacet$default(FinderItemUtils finderItemUtils, FacilityType facilityType, ArrayListMultimap arrayListMultimap, int i, Object obj) {
        if ((i & 2) != 0) {
            arrayListMultimap = null;
        }
        return finderItemUtils.shouldShowDinningFacet(facilityType, arrayListMultimap);
    }

    private final boolean shouldShowHeight(FacilityType type, ArrayListMultimap<String, FacilityFacet> facets) {
        return facets != null && type.getTitle() == R.string.facility_type_attractions;
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ boolean shouldShowHeight$default(FinderItemUtils finderItemUtils, FacilityType facilityType, ArrayListMultimap arrayListMultimap, int i, Object obj) {
        if ((i & 2) != 0) {
            arrayListMultimap = null;
        }
        return finderItemUtils.shouldShowHeight(facilityType, arrayListMultimap);
    }

    private final boolean shouldShowLocation(FacilityType type) {
        return type.getTitle() == R.string.facility_type_restrooms || type.getTitle() == R.string.facility_type_photopass || !type.isGuestService();
    }

    public final String getDetailMapFacilityCardLabel(FinderItem finderItem, FacetCategoryConfig facetCategoryConfig, List<FacilityFacet> facetList) {
        String value;
        String value2;
        Intrinsics.checkNotNullParameter(finderItem, "finderItem");
        Intrinsics.checkNotNullParameter(facetCategoryConfig, "facetCategoryConfig");
        int title = finderItem.getFacilityType().getTitle();
        List<FacilityFacet> list = facetList;
        if (list != null && !list.isEmpty() && !isPOIType(finderItem.getType())) {
            if (title == R.string.facility_type_attractions) {
                List<FacilityFacet> listFilterByCategory = FacilityFacet.filterByCategory(facetList, facetCategoryConfig.getFacetValueByType(FacetCategory.FacetCategoryTypes.HEIGHT));
                Intrinsics.checkNotNull(listFilterByCategory);
                FacilityFacet facilityFacet = (FacilityFacet) CollectionsKt.firstOrNull((List) listFilterByCategory);
                return (facilityFacet == null || (value2 = facilityFacet.getValue()) == null) ? "" : value2;
            }
            if (title == R.string.facility_type_dining) {
                List<FacilityFacet> listFilterByCategory2 = FacilityFacet.filterByCategory(facetList, facetCategoryConfig.getFacetValueByType(FacetCategory.FacetCategoryTypes.CUISINE));
                Intrinsics.checkNotNull(listFilterByCategory2);
                FacilityFacet facilityFacet2 = (FacilityFacet) CollectionsKt.firstOrNull((List) listFilterByCategory2);
                if (facilityFacet2 != null && (value = facilityFacet2.getValue()) != null) {
                    return value;
                }
            }
        }
        return "";
    }

    public final String getFacilityHeaderImage(FinderItem finderItem, boolean isSquareImage) {
        String poiImageUrl;
        String largeImageUrl;
        String str = "";
        if (finderItem == null) {
            return "";
        }
        Facility facilityFindNearestPoiFacility = findNearestPoiFacility(finderItem.getRelatedFacilities());
        String poiImageUrl2 = null;
        if (isSquareImage) {
            if (facilityFindNearestPoiFacility != null) {
                poiImageUrl2 = facilityFindNearestPoiFacility.getPoiSquareImageUrl();
            }
        } else if (facilityFindNearestPoiFacility != null) {
            poiImageUrl2 = facilityFindNearestPoiFacility.getPoiImageUrl();
        }
        if (finderItem.hasMultilocation() && poiImageUrl2 != null && poiImageUrl2.length() != 0) {
            return poiImageUrl2;
        }
        if (!isSquareImage ? (poiImageUrl = finderItem.getPoiImageUrl()) == null : (poiImageUrl = finderItem.getPoiSquareImageUrl()) == null) {
            poiImageUrl = "";
        }
        if (!isSquareImage ? (largeImageUrl = finderItem.getLargeImageUrl()) != null : (largeImageUrl = finderItem.getSmallImageUrl()) != null) {
            str = largeImageUrl;
        }
        return poiImageUrl.length() == 0 ? str : poiImageUrl;
    }

    public final String getFacilityLocationLabel(Context context, FinderItem finderItem, FacilityLocationRule facilityLocationRule, ArrayListMultimap<String, FacilityFacet> facets, boolean isFinderType) {
        Object next;
        Object next2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(finderItem, "finderItem");
        Intrinsics.checkNotNullParameter(facilityLocationRule, "facilityLocationRule");
        Intrinsics.checkNotNullParameter(facets, "facets");
        FacilityType facilityType = finderItem.getFacilityType();
        Intrinsics.checkNotNull(facilityType);
        if (shouldShowHeight(facilityType, facets)) {
            List list = facets.get((Object) finderItem.getId());
            Intrinsics.checkNotNullExpressionValue(list, "get(...)");
            Iterator it = list.iterator();
            do {
                if (!it.hasNext()) {
                    next2 = null;
                    break;
                }
                next2 = it.next();
            } while (!StringsKt.equals(((FacilityFacet) next2).getCategory(), "HEIGHT", true));
            FacilityFacet facilityFacet = (FacilityFacet) next2;
            if (facilityFacet != null) {
                return facilityFacet.getValue();
            }
            return null;
        }
        if (!shouldShowDinningFacet(facilityType, facets)) {
            if (!shouldShowLocation(facilityType)) {
                return null;
            }
            if (isFinderType) {
                return getLocationDescription(context, finderItem, facilityLocationRule);
            }
            return isMultiLocationFacility(finderItem) ? finderItem.getMultiLocationLabel() : facilityLocationRule.getLocationString(finderItem);
        }
        List list2 = facets.get((Object) finderItem.getId());
        Intrinsics.checkNotNullExpressionValue(list2, "get(...)");
        Iterator it2 = list2.iterator();
        do {
            if (!it2.hasNext()) {
                next = null;
                break;
            }
            next = it2.next();
        } while (!StringsKt.equals(((FacilityFacet) next).getCategory(), "CUISINE", true));
        FacilityFacet facilityFacet2 = (FacilityFacet) next;
        if (facilityFacet2 != null) {
            return facilityFacet2.getValue();
        }
        return null;
    }

    public final String getFinderItemTitle(FinderItem finderItem, FinderItem poiFinderItem) {
        String name;
        String name2;
        if (poiFinderItem == null || (name2 = poiFinderItem.getName()) == null || name2.length() == 0) {
            return (finderItem == null || (name = finderItem.getName()) == null) ? "" : name;
        }
        String name3 = poiFinderItem.getName();
        Intrinsics.checkNotNullExpressionValue(name3, "getName(...)");
        return name3;
    }

    public final String getLocationDescription(Context context, FinderItem finderItem, FacilityLocationRule facilityLocationRule) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(finderItem, "finderItem");
        Intrinsics.checkNotNullParameter(facilityLocationRule, "facilityLocationRule");
        if (!isMultiLocationFacility(finderItem)) {
            return facilityLocationRule.getLocationString(finderItem);
        }
        if (FinderDistanceUtil.isLocationPermissionGranted(context) && LocationManager.INSTANCE.getInstance().getInPark()) {
            Facility facilityFindNearestPoiFacility = findNearestPoiFacility(finderItem.getRelatedFacilities());
            return facilityFindNearestPoiFacility != null ? facilityLocationRule.getLocationString(new FacilityFinderItem(facilityFindNearestPoiFacility, finderItem.getFacilityType())) : facilityLocationRule.getLocationString(finderItem);
        }
        String multiLocationLabel = finderItem.getMultiLocationLabel();
        return multiLocationLabel == null ? "" : multiLocationLabel;
    }

    public final String getMainMapFacilityCardLabel(FinderItem finderItem, ArrayListMultimap<String, FacilityFacet> facets) {
        Object next;
        Object next2;
        Intrinsics.checkNotNullParameter(finderItem, "finderItem");
        Intrinsics.checkNotNullParameter(facets, "facets");
        FacilityType facilityType = finderItem.getFacilityType();
        if (isPOIType(finderItem.getType())) {
            return "";
        }
        Intrinsics.checkNotNull(facilityType);
        if (shouldShowHeight(facilityType, facets)) {
            List list = facets.get((Object) finderItem.getId());
            Intrinsics.checkNotNullExpressionValue(list, "get(...)");
            Iterator it = list.iterator();
            do {
                if (!it.hasNext()) {
                    next2 = null;
                    break;
                }
                next2 = it.next();
            } while (!StringsKt.equals(((FacilityFacet) next2).getCategory(), "HEIGHT", true));
            FacilityFacet facilityFacet = (FacilityFacet) next2;
            if (facilityFacet != null) {
                return facilityFacet.getValue();
            }
            return null;
        }
        if (!shouldShowDinningFacet(facilityType, facets)) {
            return "";
        }
        List list2 = facets.get((Object) finderItem.getId());
        Intrinsics.checkNotNullExpressionValue(list2, "get(...)");
        Iterator it2 = list2.iterator();
        do {
            if (!it2.hasNext()) {
                next = null;
                break;
            }
            next = it2.next();
        } while (!StringsKt.equals(((FacilityFacet) next).getCategory(), "CUISINE", true));
        FacilityFacet facilityFacet2 = (FacilityFacet) next;
        if (facilityFacet2 != null) {
            return facilityFacet2.getValue();
        }
        return null;
    }

    public final boolean isMultiLocationFacility(FinderItem finderItem) {
        List<Facility> relatedFacilities;
        return (finderItem == null || !finderItem.hasMultilocation() || (relatedFacilities = finderItem.getRelatedFacilities()) == null || relatedFacilities.isEmpty()) ? false : true;
    }

    public final boolean isPOIType(Facility.FacilityDataType facilityDataType) {
        return facilityDataType == Facility.FacilityDataType.POINT_OF_INTEREST;
    }

    public final List<FinderItem> relatedFacilitiesSort(Context context, List<? extends FinderItem> relatedFacilities) {
        Intrinsics.checkNotNullParameter(context, "context");
        List<? extends FinderItem> list = relatedFacilities;
        if (list == null || list.isEmpty()) {
            return CollectionsKt.emptyList();
        }
        return FinderDistanceUtil.hasLocationPermissionAndEnteredPark(context) ? CollectionsKt.sortedWith(relatedFacilities, new Comparator() { // from class: com.disney.wdpro.facilityui.util.FinderItemUtils$relatedFacilitiesSort$$inlined$sortedBy$1
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                FinderItem finderItem = (FinderItem) t;
                FinderItem finderItem2 = (FinderItem) t2;
                return ComparisonsKt.compareValues(Double.valueOf(FinderDistanceUtil.getDistanceFromUser(new LatLng(finderItem.getLatitude(), finderItem.getLongitude()))), Double.valueOf(FinderDistanceUtil.getDistanceFromUser(new LatLng(finderItem2.getLatitude(), finderItem2.getLongitude()))));
            }
        }) : CollectionsKt.sortedWith(relatedFacilities, new Comparator() { // from class: com.disney.wdpro.facilityui.util.FinderItemUtils$relatedFacilitiesSort$$inlined$sortedBy$2
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues(((FinderItem) t).getId(), ((FinderItem) t2).getId());
            }
        });
    }
}
