package com.disney.wdpro.wayfindingui.dataModels;

import android.content.Context;
import android.location.Location;
import com.disney.wdpro.commons.utils.l;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.wayfindingui.utils.i;
import com.disney.wdpro.wayfindingui.utils.t;
import com.google.common.base.p;

/* JADX INFO: loaded from: classes30.dex */
public class a {
    private static Facility facility;
    private static String facilityName;

    public static void a(Context context, Location location, l lVar) {
        if (location != null) {
            facility = new Facility.Builder().name(f(context, lVar)).latitude(location.getLatitude()).type(Facility.FacilityDataType.DESTINATION).longitude(location.getLongitude()).build();
        } else {
            facility = null;
        }
    }

    public static void b(Context context, Facility facility2, l lVar) {
        if (i.b(facility)) {
            facility = new Facility.Builder().name(f(context, lVar)).latitude(facility2.getLatitude()).type(Facility.FacilityDataType.DESTINATION).longitude(facility2.getLongitude()).build();
        } else {
            facility = null;
        }
    }

    public static p<com.disney.wdpro.commons.utils.p> c() {
        return i.b(facility) ? p.e(t.a(facility)) : p.a();
    }

    public static Facility d(Context context, Location location, l lVar) {
        a(context, location, lVar);
        return facility;
    }

    public static Facility e(Context context, l lVar) {
        if (facility == null) {
            facility = new Facility.Builder().id(f(context, lVar)).name(facilityName).type(Facility.FacilityDataType.DESTINATION).build();
        }
        return facility;
    }

    private static String f(Context context, l lVar) {
        String strC = lVar.c(context.getResources().getString(r90.i.cb_current_location));
        facilityName = strC;
        return strC;
    }
}
