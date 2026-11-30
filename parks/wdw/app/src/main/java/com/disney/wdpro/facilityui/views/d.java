package com.disney.wdpro.facilityui.views;

import com.disney.wdpro.commons.config.LiveConfigurations;
import com.disney.wdpro.commons.utils.l;
import com.disney.wdpro.commons.x;
import jm0.j;

/* JADX INFO: loaded from: classes3.dex */
public final class d implements im0.b<ParkHoursHeader> {
    private final j<com.disney.wdpro.commons.i18n.a> disneyLocaleProvider;
    private final j<l> glueTextUtilProvider;
    private final j<LiveConfigurations> liveConfigurationsProvider;
    private final j<x> timeProvider;

    public static void a(ParkHoursHeader parkHoursHeader, com.disney.wdpro.commons.i18n.a aVar) {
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
