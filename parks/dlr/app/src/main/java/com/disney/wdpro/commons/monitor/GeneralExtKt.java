package com.disney.wdpro.commons.monitor;

import android.location.Location;
import com.disney.wdpro.commons.n;
import com.disney.wdpro.dinecheckin.CheckInConstantsKt;
import com.disney.wdpro.dinecheckin.checkin.view.CheckInCollapsibleSectionHeader;
import com.disney.wdpro.dinecheckin.services.checkin.model.CheckInSettings;
import com.disney.wdpro.dinecheckin.services.checkin.model.WalkUpSettings;
import com.disney.wdpro.facility.model.WaitTimeInfo;
import com.disney.wdpro.facility.model.WaitTimeStatus;
import com.disney.wdpro.fnb.commons.geolocation.model.Coordinates;
import com.google.common.base.p;
import dq.a;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ro.x;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0002\b\u0005\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a-\u0010\f\u001a\u00020\u000b*\u00020\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\f\u0010\r\u001a%\u0010\f\u001a\u00020\u000b*\u00020\u000e2\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\f\u0010\u000f\u001a\u001b\u0010\u0012\u001a\u00020\u000b*\u0004\u0018\u00010\u00102\u0006\u0010\u0011\u001a\u00020\t¢\u0006\u0004\b\u0012\u0010\u0013\u001a%\u0010\u0016\u001a\u0004\u0018\u00010\u0010*\u0004\u0018\u00010\u00142\u0006\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\t¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u001d\u0010\u0018\u001a\u0004\u0018\u00010\u0010*\u0004\u0018\u00010\u00142\u0006\u0010\u0011\u001a\u00020\t¢\u0006\u0004\b\u0018\u0010\u0019\u001a#\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u001a*\u0004\u0018\u00010\u00142\u0006\u0010\u0011\u001a\u00020\t¢\u0006\u0004\b\u001b\u0010\u001c\u001a/\u0010 \u001a\u00020\u000b*\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001d¢\u0006\u0004\b \u0010!\u001a%\u0010#\u001a\u00020\"*\u00020\u00072\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001d¢\u0006\u0004\b#\u0010$\u001a\u0011\u0010&\u001a\u00020\u000b*\u00020%¢\u0006\u0004\b&\u0010'\u001a\u0013\u0010(\u001a\u00020\u000b*\u0004\u0018\u00010\t¢\u0006\u0004\b(\u0010)¨\u0006*"}, d2 = {"Lcom/disney/wdpro/commons/n;", "", "buildRequesterId", "(Lcom/disney/wdpro/commons/n;)Ljava/lang/String;", "Lcom/disney/wdpro/dinecheckin/services/checkin/model/CheckInSettings;", "Lro/x;", "finderItem", "Landroid/location/Location;", "lastKnownLocation", "", "distanceInMeters", "", "isWithinAllowedDistance", "(Lcom/disney/wdpro/dinecheckin/services/checkin/model/CheckInSettings;Lro/x;Landroid/location/Location;I)Z", "Lcom/disney/wdpro/dinecheckin/services/checkin/model/WalkUpSettings;", "(Lcom/disney/wdpro/dinecheckin/services/checkin/model/WalkUpSettings;Lro/x;Landroid/location/Location;)Z", "Lcom/disney/wdpro/facility/model/WaitTimeStatus;", "maxWaitTimeInMinutes", "isValidWaitTime", "(Lcom/disney/wdpro/facility/model/WaitTimeStatus;I)Z", "Lcom/disney/wdpro/facility/model/WaitTimeInfo;", "partySize", "waitTimeForPartySize", "(Lcom/disney/wdpro/facility/model/WaitTimeInfo;II)Lcom/disney/wdpro/facility/model/WaitTimeStatus;", "minWaitTime", "(Lcom/disney/wdpro/facility/model/WaitTimeInfo;I)Lcom/disney/wdpro/facility/model/WaitTimeStatus;", "", "validWaitTimes", "(Lcom/disney/wdpro/facility/model/WaitTimeInfo;I)Ljava/util/List;", "", "latitude", "longitude", "areLocationsWithinDistance", "(ILandroid/location/Location;Ljava/lang/Double;Ljava/lang/Double;)Z", "", "distanceBetween", "(Landroid/location/Location;Ljava/lang/Double;Ljava/lang/Double;)F", "", "isPreciseLocationEnabled", "([I)Z", "isValidPartySize", "(Ljava/lang/Integer;)Z", "dinecheckin_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nGeneralExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GeneralExt.kt\ncom/disney/wdpro/dinecheckin/ext/GeneralExtKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,130:1\n295#2,2:131\n2423#2,14:133\n774#2:147\n865#2,2:148\n*S KotlinDebug\n*F\n+ 1 GeneralExt.kt\ncom/disney/wdpro/dinecheckin/ext/GeneralExtKt\n*L\n72#1:131,2\n76#1:133,14\n83#1:147\n83#1:148,2\n*E\n"})
public final class GeneralExtKt {
    public static final boolean areLocationsWithinDistance(int i, @Nullable Location location, @Nullable Double d, @Nullable Double d2) {
        return (location == null || d == null || d2 == null || distanceBetween(location, d, d2) > ((float) i)) ? false : true;
    }

    @NotNull
    public static final String buildRequesterId(@NotNull n nVar) {
        Intrinsics.checkNotNullParameter(nVar, "<this>");
        return nVar.h() + CheckInConstantsKt.REQUEST_ID_ANDROID + nVar.f();
    }

    public static final float distanceBetween(@NotNull Location location, @Nullable Double d, @Nullable Double d2) {
        Intrinsics.checkNotNullParameter(location, "<this>");
        if (d != null && d2 != null) {
            float[] fArr = new float[3];
            Location.distanceBetween(d.doubleValue(), d2.doubleValue(), location.getLatitude(), location.getLongitude(), fArr);
            Float fFirstOrNull = ArraysKt.firstOrNull(fArr);
            if (fFirstOrNull != null) {
                return fFirstOrNull.floatValue();
            }
        }
        return CheckInCollapsibleSectionHeader.MASK_ACTIVE_OR_COMPLETE_ALPHA;
    }

    public static final boolean isPreciseLocationEnabled(@NotNull int[] iArr) {
        Intrinsics.checkNotNullParameter(iArr, "<this>");
        return !ArraysKt.contains(iArr, -1);
    }

    public static final boolean isValidPartySize(@Nullable Integer num) {
        return num != null && num.intValue() > 0;
    }

    public static final boolean isValidWaitTime(@Nullable WaitTimeStatus waitTimeStatus, int i) {
        return waitTimeStatus != null && waitTimeStatus.getPartySize().d() && waitTimeStatus.getStatus().d() && waitTimeStatus.getWaitMinutes().d() && Intrinsics.areEqual(waitTimeStatus.getStatus().c(), "Operating") && ((Number) waitTimeStatus.getWaitMinutes().c()).intValue() >= 5 && ((Number) waitTimeStatus.getWaitMinutes().c()).intValue() <= i;
    }

    public static final boolean isWithinAllowedDistance(@NotNull CheckInSettings checkInSettings, @Nullable x xVar, @Nullable Location location, int i) {
        Intrinsics.checkNotNullParameter(checkInSettings, "<this>");
        Coordinates locationCoordinates = checkInSettings.getLocationCoordinates();
        if (locationCoordinates == null) {
            locationCoordinates = xVar != null ? FinderExtKt.getLocationCoordinates(xVar) : null;
        }
        Coordinates coordinatesF = location != null ? a.f(location) : null;
        if (coordinatesF != null) {
            return a.e(locationCoordinates, coordinatesF, Integer.valueOf(i));
        }
        return false;
    }

    @Nullable
    public static final WaitTimeStatus minWaitTime(@Nullable WaitTimeInfo waitTimeInfo, int i) {
        List<WaitTimeStatus> listValidWaitTimes = validWaitTimes(waitTimeInfo, i);
        Object next = null;
        if (listValidWaitTimes == null) {
            return null;
        }
        Iterator<T> it = listValidWaitTimes.iterator();
        if (it.hasNext()) {
            next = it.next();
            if (it.hasNext()) {
                Integer num = (Integer) ((WaitTimeStatus) next).getWaitMinutes().c();
                do {
                    Object next2 = it.next();
                    Integer num2 = (Integer) ((WaitTimeStatus) next2).getWaitMinutes().c();
                    if (num.compareTo(num2) > 0) {
                        next = next2;
                        num = num2;
                    }
                } while (it.hasNext());
            }
        }
        return (WaitTimeStatus) next;
    }

    @Nullable
    public static final List<WaitTimeStatus> validWaitTimes(@Nullable WaitTimeInfo waitTimeInfo, int i) {
        Collection collection;
        if (waitTimeInfo == null || !waitTimeInfo.getStatuses().d() || (collection = (Collection) waitTimeInfo.getStatuses().c()) == null || collection.isEmpty()) {
            return null;
        }
        Object objC = waitTimeInfo.getStatuses().c();
        Intrinsics.checkNotNullExpressionValue(objC, "get(...)");
        ArrayList arrayList = new ArrayList();
        for (Object obj : (Iterable) objC) {
            if (isValidWaitTime((WaitTimeStatus) obj, i)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    @Nullable
    public static final WaitTimeStatus waitTimeForPartySize(@Nullable WaitTimeInfo waitTimeInfo, int i, int i2) {
        Integer num;
        List<WaitTimeStatus> listValidWaitTimes = validWaitTimes(waitTimeInfo, i2);
        Object obj = null;
        if (listValidWaitTimes == null) {
            return null;
        }
        for (Object obj2 : listValidWaitTimes) {
            p partySize = ((WaitTimeStatus) obj2).getPartySize();
            if (partySize != null && (num = (Integer) partySize.c()) != null && num.intValue() == i) {
                obj = obj2;
                break;
            }
        }
        return (WaitTimeStatus) obj;
    }

    public static final boolean isWithinAllowedDistance(@NotNull WalkUpSettings walkUpSettings, @Nullable x xVar, @Nullable Location location) {
        Intrinsics.checkNotNullParameter(walkUpSettings, "<this>");
        Coordinates locationCoordinates = walkUpSettings.getLocationCoordinates();
        if (locationCoordinates == null) {
            locationCoordinates = xVar != null ? FinderExtKt.getLocationCoordinates(xVar) : null;
        }
        Coordinates coordinatesF = location != null ? a.f(location) : null;
        if (coordinatesF != null) {
            return a.e(locationCoordinates, coordinatesF, Integer.valueOf(walkUpSettings.getDistanceInMeters()));
        }
        return false;
    }
}
