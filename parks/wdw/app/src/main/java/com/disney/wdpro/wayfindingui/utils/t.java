package com.disney.wdpro.wayfindingui.utils;

import android.location.Location;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.virtualqueue.core.VirtualQueueConstants;

/* JADX INFO: loaded from: classes30.dex */
public final class t {
    public static com.disney.wdpro.commons.utils.p a(Facility facility) {
        return new com.disney.wdpro.commons.utils.p(facility.getLatitude(), facility.getLongitude());
    }

    public static String b(com.disney.wdpro.commons.utils.p pVar) {
        return Double.toString(pVar.getLatitude()) + VirtualQueueConstants.COMMA + Double.toString(pVar.getLongitude());
    }

    public static com.disney.wdpro.commons.utils.p c(Location location) {
        if (location == null) {
            return null;
        }
        return new com.disney.wdpro.commons.utils.p(location.getLatitude(), location.getLongitude());
    }
}
