package com.disney.wdpro.facilityui.views;

import bl0.b;
import bp.l;
import com.disney.wdpro.commons.config.LiveConfigurations;
import com.disney.wdpro.commons.x;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public final class a implements b<ParkHoursHeader> {
    public static void a(ParkHoursHeader parkHoursHeader, so.a aVar) {
        parkHoursHeader.disneyLocale = aVar;
    }

    public static void b(ParkHoursHeader parkHoursHeader, l lVar) {
        parkHoursHeader.glueTextUtil = lVar;
    }

    public static void c(ParkHoursHeader parkHoursHeader, LiveConfigurations liveConfigurations) {
        parkHoursHeader.liveConfigurations = liveConfigurations;
    }

    public static void d(ParkHoursHeader parkHoursHeader, x xVar) {
        parkHoursHeader.time = xVar;
    }
}
