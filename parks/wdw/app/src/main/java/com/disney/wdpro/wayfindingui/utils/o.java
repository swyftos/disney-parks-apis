package com.disney.wdpro.wayfindingui.utils;

/* JADX INFO: loaded from: classes30.dex */
public final class o {
    static double a(com.disney.wdpro.commons.utils.p pVar, com.disney.wdpro.commons.utils.p pVar2) {
        return c(Math.toRadians(pVar.getLatitude()), Math.toRadians(pVar.getLongitude()), Math.toRadians(pVar2.getLatitude()), Math.toRadians(pVar2.getLongitude()));
    }

    public static double b(com.disney.wdpro.commons.utils.p pVar, com.disney.wdpro.commons.utils.p pVar2) {
        return a(pVar, pVar2) * 6371009.0d;
    }

    private static double c(double d, double d2, double d3, double d4) {
        return j.a(j.d(d, d3, d2 - d4));
    }
}
