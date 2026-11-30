package com.disney.wdpro.wayfindingui.utils;

import android.content.Context;
import com.disney.wdpro.facility.model.Facility;

/* JADX INFO: loaded from: classes30.dex */
public final class g {
    public static boolean a(Context context, Facility facility, com.disney.wdpro.commons.utils.l lVar) {
        return facility != null && facility.equals(com.disney.wdpro.wayfindingui.dataModels.a.e(context, lVar)) && i.b(com.disney.wdpro.wayfindingui.dataModels.a.e(context, lVar));
    }

    public static boolean b(Context context, String str) {
        if (str != null && !str.isEmpty()) {
            for (String str2 : context.getResources().getStringArray(r90.b.current_location_string_keys_array)) {
                if (str2.trim().toLowerCase().startsWith(str.trim().toLowerCase())) {
                    return true;
                }
            }
        }
        return false;
    }
}
