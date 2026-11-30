package com.disney.wdpro.fnb.commons.util;

import android.location.Location;
import com.disney.wdpro.facility.model.Facility;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\u001a%\u0010\u0006\u001a\u00020\u0005*\u0004\u0018\u00010\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0013\u0010\t\u001a\u00020\b*\u0004\u0018\u00010\u0000¢\u0006\u0004\b\t\u0010\n\"\u0014\u0010\u000b\u001a\u00020\b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/facility/model/Facility;", "Landroid/location/Location;", "lastKnownLocation", "", "distanceInMeters", "", "b", "(Lcom/disney/wdpro/facility/model/Facility;Landroid/location/Location;I)Z", "", "a", "(Lcom/disney/wdpro/facility/model/Facility;)Ljava/lang/String;", "EMPTY_SPACE", "Ljava/lang/String;", "android-fnb-commons_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class p {

    @NotNull
    private static final String EMPTY_SPACE = "";

    @NotNull
    public static final String a(@Nullable Facility facility) {
        String ancestorWaterPark;
        if (facility != null) {
            String ancestorThemePark = facility.getAncestorThemePark();
            if (ancestorThemePark == null || ancestorThemePark.length() == 0) {
                String ancestorResort = facility.getAncestorResort();
                if (ancestorResort == null || ancestorResort.length() == 0) {
                    String ancestorEntertainmentVenue = facility.getAncestorEntertainmentVenue();
                    if (ancestorEntertainmentVenue == null || ancestorEntertainmentVenue.length() == 0) {
                        String ancestorWaterPark2 = facility.getAncestorWaterPark();
                        ancestorWaterPark = (ancestorWaterPark2 == null || ancestorWaterPark2.length() == 0) ? "" : facility.getAncestorWaterPark();
                    } else {
                        ancestorWaterPark = facility.getAncestorEntertainmentVenue();
                    }
                } else {
                    ancestorWaterPark = facility.getAncestorResort();
                }
            } else {
                ancestorWaterPark = facility.getAncestorThemePark();
            }
            if (ancestorWaterPark != null) {
                return ancestorWaterPark;
            }
        }
        return "";
    }

    public static final boolean b(@Nullable Facility facility, @Nullable Location location, int i) {
        if (facility == null) {
            return false;
        }
        return u.f(location, facility.getLatitude(), facility.getLongitude(), Integer.valueOf(i));
    }
}
