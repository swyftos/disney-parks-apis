package com.disney.wdpro.dine.mvvm.common.model;

import android.location.Location;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ro.x;

/* JADX INFO: renamed from: com.disney.wdpro.dine.mvvm.common.ext.CheckInExtensionsKt, reason: from Kotlin metadata */
/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\u001a%\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u00012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007\u001a%\u0010\u0006\u001a\u00020\u0005*\u0004\u0018\u00010\u00012\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0006\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/dinecheckin/services/checkin/model/CheckInStatusResponse;", "Lro/x;", "finderItem", "Landroid/location/Location;", "lastKnownLocation", "", "isWithinAllowedDistance", "(Lcom/disney/wdpro/dinecheckin/services/checkin/model/CheckInStatusResponse;Lro/x;Landroid/location/Location;)Z", "", "distanceInMeters", "(Lro/x;Landroid/location/Location;I)Z", "dine-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class CheckInStatusResponse {
    public static final boolean isWithinAllowedDistance(@NotNull com.disney.wdpro.dinecheckin.services.checkin.model.CheckInStatusResponse checkInStatusResponse, @Nullable x xVar, @Nullable Location location) {
        Intrinsics.checkNotNullParameter(checkInStatusResponse, "<this>");
        return isWithinAllowedDistance(xVar, location, checkInStatusResponse.getCheckinDetails().getDistanceInMeters());
    }

    public static final boolean isWithinAllowedDistance(@Nullable x xVar, @Nullable Location location, int i) {
        if (location != null && xVar != null) {
            float[] fArr = new float[3];
            Location.distanceBetween(location.getLatitude(), location.getLongitude(), xVar.getLatitude(), xVar.getLongitude(), fArr);
            if (fArr[0] <= i) {
                return true;
            }
        }
        return false;
    }
}
