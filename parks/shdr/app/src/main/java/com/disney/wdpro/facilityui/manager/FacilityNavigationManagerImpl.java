package com.disney.wdpro.facilityui.manager;

import android.content.Context;
import com.baidu.mapapi.model.LatLng;
import com.disney.wdpro.commons.Time;
import com.disney.wdpro.facility.dao.FacilityDAO;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.facility.model.Schedule;
import com.disney.wdpro.facilityui.util.DistancesUtils;
import com.disney.wdpro.facilityui.util.FinderDistanceUtil;
import com.disney.wdpro.facilityui.util.MapTypeEnum;
import com.disney.wdpro.profile_ui.utils.Constants;
import com.disney.wdpro.support.acp.ACPUtils;
import com.disney.wdpro.support.acp.model.navigation.NavigationCoordinate;
import com.disney.wdpro.support.acp.model.navigation.NavigationLocationItem;
import com.disney.wdpro.support.acp.model.navigation.NavigationRouteItem;
import com.disney.wdpro.support.acp.model.navigation.OperatingTime;
import com.disney.wdpro.support.acp.model.navigation.OperatingTimeEnum;
import com.disney.wdpro.support.acp.model.navigation.RouteTime;
import com.disney.wdpro.support.util.LocationManager;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B1\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ&\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0014H\u0016J\u001e\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0016J\u0010\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000fH\u0002J\u0010\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000fH\u0002J\u0018\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u0014H\u0002J\u001a\u0010\u001c\u001a\u00020\u001a2\b\u0010\u001d\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0015\u001a\u00020\u0014H\u0002J\u0010\u0010\u001e\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u0010H\u0002J \u0010\u001f\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0014H\u0002J&\u0010 \u001a\u00020\u001a2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00140\u000f2\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0014H\u0002J\u0019\u0010\"\u001a\u0004\u0018\u00010#2\b\u0010$\u001a\u0004\u0018\u00010#H\u0002¢\u0006\u0002\u0010%J\u000f\u0010&\u001a\u0004\u0018\u00010#H\u0016¢\u0006\u0002\u0010'J\u0018\u0010(\u001a\n\u0012\u0004\u0012\u00020*\u0018\u00010)2\u0006\u0010+\u001a\u00020\u0014H\u0016J\b\u0010,\u001a\u00020-H\u0016J\b\u0010.\u001a\u00020\u001aH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006/"}, d2 = {"Lcom/disney/wdpro/facilityui/manager/FacilityNavigationManagerImpl;", "Lcom/disney/wdpro/facilityui/manager/FacilityNavigationManager;", "context", "Landroid/content/Context;", "time", "Lcom/disney/wdpro/commons/Time;", "acpUtils", "Lcom/disney/wdpro/support/acp/ACPUtils;", "facilityDAO", "Lcom/disney/wdpro/facility/dao/FacilityDAO;", "facilityUIManager", "Lcom/disney/wdpro/facilityui/manager/FacilityUIManager;", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/commons/Time;Lcom/disney/wdpro/support/acp/ACPUtils;Lcom/disney/wdpro/facility/dao/FacilityDAO;Lcom/disney/wdpro/facilityui/manager/FacilityUIManager;)V", "getBlockRoutes", "", "Lcom/disney/wdpro/support/acp/model/navigation/NavigationRouteItem;", "mapTypeEnum", "Lcom/disney/wdpro/facilityui/util/MapTypeEnum;", "mapStartFacilityId", "", "mapFacilityId", "getValidRoutes", "getValidAcpList", "getValidAcpBlockList", "isParadeNeedShow", "", "routeItem", "isParadeFacility", "routeItemFacilityId", "isParadeGoing", "isRouteBlocking", "inFacilityFromPOI", "impactedFacilities", "updateTimestamp", "", "timestamp", "(Ljava/lang/Long;)Ljava/lang/Long;", "getNextRefreshTime", "()Ljava/lang/Long;", "getFuzzySuggestionList", "", "Lcom/disney/wdpro/support/acp/model/navigation/NavigationLocationItem;", "query", "getCurrentLocation", "Lcom/baidu/mapapi/model/LatLng;", "isInPark", "facility-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class FacilityNavigationManagerImpl implements FacilityNavigationManager {
    private final ACPUtils acpUtils;
    private final Context context;
    private final FacilityDAO facilityDAO;
    private final FacilityUIManager facilityUIManager;
    private final Time time;

    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[MapTypeEnum.values().length];
            try {
                iArr[MapTypeEnum.DETAIL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[MapTypeEnum.NAVIGATION.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[MapTypeEnum.MAIN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Inject
    public FacilityNavigationManagerImpl(Context context, Time time, ACPUtils acpUtils, FacilityDAO facilityDAO, FacilityUIManager facilityUIManager) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(time, "time");
        Intrinsics.checkNotNullParameter(acpUtils, "acpUtils");
        Intrinsics.checkNotNullParameter(facilityDAO, "facilityDAO");
        Intrinsics.checkNotNullParameter(facilityUIManager, "facilityUIManager");
        this.context = context;
        this.time = time;
        this.acpUtils = acpUtils;
        this.facilityDAO = facilityDAO;
        this.facilityUIManager = facilityUIManager;
    }

    private final List<NavigationRouteItem> getValidAcpBlockList() {
        List<NavigationRouteItem> navigationBlockRouteList = this.acpUtils.getNavigationBlockRouteList();
        if (navigationBlockRouteList == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : navigationBlockRouteList) {
            if (!((NavigationRouteItem) obj).getRouteToggleOff()) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    private final List<NavigationRouteItem> getValidAcpList() {
        List<NavigationRouteItem> navigationRouteList = this.acpUtils.getNavigationRouteList();
        if (navigationRouteList == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : navigationRouteList) {
            if (!((NavigationRouteItem) obj).getRouteToggleOff()) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    private final boolean inFacilityFromPOI(List<String> impactedFacilities, String mapStartFacilityId, String mapFacilityId) {
        String type = Facility.FacilityDataType.POINT_OF_INTEREST.getType();
        Intrinsics.checkNotNull(type);
        if (!StringsKt.contains$default((CharSequence) mapStartFacilityId, (CharSequence) type, false, 2, (Object) null) && !StringsKt.contains$default((CharSequence) mapFacilityId, (CharSequence) type, false, 2, (Object) null)) {
            return false;
        }
        for (String str : impactedFacilities) {
            if (!StringsKt.split$default((CharSequence) str, new String[]{Constants.SEMICOLON_STRING}, false, 0, 6, (Object) null).isEmpty()) {
                String str2 = (String) StringsKt.split$default((CharSequence) str, new String[]{Constants.SEMICOLON_STRING}, false, 0, 6, (Object) null).get(0);
                String str3 = mapStartFacilityId;
                if (Intrinsics.areEqual(str2, StringsKt.split$default((CharSequence) str3, new String[]{Constants.SEMICOLON_STRING}, false, 0, 6, (Object) null).get(0))) {
                    return true;
                }
                String str4 = mapFacilityId;
                if (Intrinsics.areEqual(str2, StringsKt.split$default((CharSequence) str4, new String[]{Constants.SEMICOLON_STRING}, false, 0, 6, (Object) null).get(0))) {
                    return true;
                }
                mapStartFacilityId = str3;
                mapFacilityId = str4;
            }
        }
        return false;
    }

    private final boolean isParadeFacility(String routeItemFacilityId, String mapFacilityId) {
        ArrayList arrayList;
        List<Facility> listFindRelatedFacilities = this.facilityDAO.findRelatedFacilities(routeItemFacilityId);
        if (listFindRelatedFacilities != null) {
            List<Facility> list = listFindRelatedFacilities;
            arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((Facility) it.next()).getId());
            }
        } else {
            arrayList = null;
        }
        return Intrinsics.areEqual(routeItemFacilityId, mapFacilityId) || (arrayList != null && arrayList.contains(mapFacilityId));
    }

    private final boolean isParadeGoing(NavigationRouteItem routeItem) {
        Boolean boolValueOf;
        String str = this.time.getServiceDateFormatter().format(Time.getNow());
        long time = Time.getNow().getTime();
        List<Schedule> listFindByFacilityIdAndDate = this.facilityUIManager.findByFacilityIdAndDate(routeItem.getFacilityId(), str);
        if (listFindByFacilityIdAndDate != null) {
            for (Schedule schedule : listFindByFacilityIdAndDate) {
                RouteTime time2 = routeItem.getTime();
                if (time2 != null) {
                    long j = 60;
                    long j2 = 1000;
                    boolValueOf = Boolean.valueOf(time >= schedule.getStartDate() - ((time2.getTimeBeforeStart() * j) * j2) && time < schedule.getStartDate() + (((time2.getDuration() + time2.getTimeAfterEnd()) * j) * j2));
                } else {
                    boolValueOf = null;
                }
                if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
                    return true;
                }
            }
        }
        return false;
    }

    private final boolean isParadeNeedShow(NavigationRouteItem routeItem, String mapFacilityId) {
        return isParadeFacility(routeItem.getFacilityId(), mapFacilityId) && routeItem.getNeedShowOnDetailMap();
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0068  */
    private final boolean isRouteBlocking(NavigationRouteItem routeItem, String mapStartFacilityId, String mapFacilityId) {
        boolean zIsParadeGoing;
        Date endTime;
        Date startTime;
        if (routeItem.getOperatingTimeEnum() == OperatingTimeEnum.KEY_MANUAL_INPUT) {
            long time = Time.getNow().getTime();
            OperatingTime operatingTime = routeItem.getOperatingTime();
            Long lValueOf = null;
            Long lUpdateTimestamp = updateTimestamp((operatingTime == null || (startTime = operatingTime.getStartTime()) == null) ? null : Long.valueOf(startTime.getTime()));
            OperatingTime operatingTime2 = routeItem.getOperatingTime();
            if (operatingTime2 != null && (endTime = operatingTime2.getEndTime()) != null) {
                lValueOf = Long.valueOf(endTime.getTime());
            }
            Long lUpdateTimestamp2 = updateTimestamp(lValueOf);
            if (lUpdateTimestamp == null || lUpdateTimestamp2 == null || time < lUpdateTimestamp.longValue() || time > lUpdateTimestamp2.longValue()) {
                zIsParadeGoing = false;
            } else {
                zIsParadeGoing = true;
            }
        } else if (routeItem.getOperatingTimeEnum() == OperatingTimeEnum.KEY_OP_SHEET_SCHEDULE) {
            zIsParadeGoing = isParadeGoing(routeItem);
        } else {
            zIsParadeGoing = false;
        }
        List<String> impactedFacilities = routeItem.getImpactedFacilities();
        return zIsParadeGoing && (impactedFacilities != null && (inFacilityFromPOI(impactedFacilities, mapStartFacilityId, mapFacilityId) || impactedFacilities.contains(mapStartFacilityId) || impactedFacilities.contains(mapFacilityId)));
    }

    private final Long updateTimestamp(Long timestamp) {
        if (timestamp == null) {
            return null;
        }
        Calendar calendar = Calendar.getInstance();
        Calendar calendar2 = Calendar.getInstance();
        calendar2.setTimeInMillis(timestamp.longValue());
        calendar2.set(1, calendar.get(1));
        calendar2.set(2, calendar.get(2));
        calendar2.set(5, calendar.get(5));
        return Long.valueOf(calendar2.getTimeInMillis());
    }

    @Override // com.disney.wdpro.facilityui.manager.FacilityNavigationManager
    public List<NavigationRouteItem> getBlockRoutes(MapTypeEnum mapTypeEnum, String mapStartFacilityId, String mapFacilityId) {
        Intrinsics.checkNotNullParameter(mapTypeEnum, "mapTypeEnum");
        Intrinsics.checkNotNullParameter(mapStartFacilityId, "mapStartFacilityId");
        Intrinsics.checkNotNullParameter(mapFacilityId, "mapFacilityId");
        List<NavigationRouteItem> listEmptyList = CollectionsKt.emptyList();
        List<NavigationRouteItem> validAcpBlockList = getValidAcpBlockList();
        List<NavigationRouteItem> list = validAcpBlockList;
        if (list == null || list.isEmpty()) {
            return listEmptyList;
        }
        int i = WhenMappings.$EnumSwitchMapping$0[mapTypeEnum.ordinal()];
        if (i != 1 && i != 2) {
            return listEmptyList;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : validAcpBlockList) {
            if (isRouteBlocking((NavigationRouteItem) obj, mapStartFacilityId, mapFacilityId)) {
                arrayList.add(obj);
            }
        }
        return CollectionsKt.toMutableList((Collection) arrayList);
    }

    @Override // com.disney.wdpro.facilityui.manager.FacilityNavigationManager
    public LatLng getCurrentLocation() {
        DistancesUtils distancesUtils = DistancesUtils.INSTANCE;
        return new LatLng(distancesUtils.getUSER_LAT(), distancesUtils.getUSER_LNG());
    }

    @Override // com.disney.wdpro.facilityui.manager.FacilityNavigationManager
    public List<NavigationLocationItem> getFuzzySuggestionList(String query) {
        String name;
        Intrinsics.checkNotNullParameter(query, "query");
        List<NavigationLocationItem> navigationLocationList = this.acpUtils.getNavigationLocationList();
        if (navigationLocationList == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : navigationLocationList) {
            NavigationLocationItem navigationLocationItem = (NavigationLocationItem) obj;
            if (Intrinsics.areEqual(navigationLocationItem.getToggleOff(), Boolean.FALSE)) {
                NavigationCoordinate coordinate = navigationLocationItem.getCoordinate();
                if ((coordinate != null ? coordinate.getLatitude() : null) != null) {
                    NavigationCoordinate coordinate2 = navigationLocationItem.getCoordinate();
                    if ((coordinate2 != null ? coordinate2.getLongitude() : null) != null && (name = navigationLocationItem.getName()) != null && StringsKt.contains((CharSequence) name, (CharSequence) query, true)) {
                        arrayList.add(obj);
                    }
                }
            }
        }
        return CollectionsKt.toMutableList((Collection) arrayList);
    }

    @Override // com.disney.wdpro.facilityui.manager.FacilityNavigationManager
    public Long getNextRefreshTime() {
        Iterator it;
        FacilityNavigationManagerImpl facilityNavigationManagerImpl = this;
        List<NavigationRouteItem> validAcpList = facilityNavigationManagerImpl.getValidAcpList();
        List<NavigationRouteItem> list = validAcpList;
        if (list == null || list.isEmpty()) {
            return null;
        }
        String str = facilityNavigationManagerImpl.time.getServiceDateFormatter().format(Time.getNow());
        long time = Time.getNow().getTime();
        ArrayList arrayList = new ArrayList();
        Iterator it2 = validAcpList.iterator();
        while (it2.hasNext()) {
            NavigationRouteItem navigationRouteItem = (NavigationRouteItem) it2.next();
            List<Schedule> listFindByFacilityIdAndDate = facilityNavigationManagerImpl.facilityUIManager.findByFacilityIdAndDate(navigationRouteItem.getFacilityId(), str);
            if (listFindByFacilityIdAndDate != null) {
                for (Schedule schedule : listFindByFacilityIdAndDate) {
                    RouteTime time2 = navigationRouteItem.getTime();
                    if (time2 != null) {
                        long j = 60;
                        it = it2;
                        long j2 = 1000;
                        long startDate = schedule.getStartDate() - ((time2.getTimeBeforeStart() * j) * j2);
                        long startDate2 = schedule.getStartDate() + ((time2.getDuration() + time2.getTimeAfterEnd()) * j * j2);
                        if (startDate > time) {
                            arrayList.add(Long.valueOf(startDate));
                        }
                        if (startDate2 > time) {
                            arrayList.add(Long.valueOf(startDate2));
                        }
                    } else {
                        it = it2;
                    }
                    it2 = it;
                }
            }
            facilityNavigationManagerImpl = this;
            it2 = it2;
        }
        return (Long) CollectionsKt.minOrNull(arrayList);
    }

    @Override // com.disney.wdpro.facilityui.manager.FacilityNavigationManager
    public List<NavigationRouteItem> getValidRoutes(MapTypeEnum mapTypeEnum, String mapFacilityId) {
        Intrinsics.checkNotNullParameter(mapTypeEnum, "mapTypeEnum");
        Intrinsics.checkNotNullParameter(mapFacilityId, "mapFacilityId");
        List<NavigationRouteItem> listEmptyList = CollectionsKt.emptyList();
        List<NavigationRouteItem> validAcpList = getValidAcpList();
        List<NavigationRouteItem> list = validAcpList;
        if (list == null || list.isEmpty()) {
            return listEmptyList;
        }
        int i = WhenMappings.$EnumSwitchMapping$0[mapTypeEnum.ordinal()];
        if (i == 1 || i == 2) {
            ArrayList<NavigationRouteItem> arrayList = new ArrayList();
            for (Object obj : validAcpList) {
                NavigationRouteItem navigationRouteItem = (NavigationRouteItem) obj;
                if (isParadeGoing(navigationRouteItem) || isParadeNeedShow(navigationRouteItem, mapFacilityId)) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
            for (NavigationRouteItem navigationRouteItem2 : arrayList) {
                navigationRouteItem2.setParadeGoing(isParadeGoing(navigationRouteItem2));
                navigationRouteItem2.setDisplayImage(navigationRouteItem2.getIsParadeGoing() ? navigationRouteItem2.getInTimeRouteImage() : navigationRouteItem2.getRouteImage());
                arrayList2.add(navigationRouteItem2);
            }
            return CollectionsKt.toMutableList((Collection) arrayList2);
        }
        if (i != 3) {
            throw new NoWhenBranchMatchedException();
        }
        ArrayList<NavigationRouteItem> arrayList3 = new ArrayList();
        for (Object obj2 : validAcpList) {
            if (isParadeGoing((NavigationRouteItem) obj2)) {
                arrayList3.add(obj2);
            }
        }
        ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList3, 10));
        for (NavigationRouteItem navigationRouteItem3 : arrayList3) {
            navigationRouteItem3.setParadeGoing(true);
            navigationRouteItem3.setDisplayImage(navigationRouteItem3.getInTimeRouteImage());
            arrayList4.add(navigationRouteItem3);
        }
        return CollectionsKt.toMutableList((Collection) arrayList4);
    }

    @Override // com.disney.wdpro.facilityui.manager.FacilityNavigationManager
    public boolean isInPark() {
        return FinderDistanceUtil.isLocationPermissionGranted(this.context) && LocationManager.INSTANCE.getInstance().getInPark();
    }
}
