package com.disney.wdpro.wayfindingui.utils;

import com.google.common.collect.q1;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes30.dex */
public final class m {
    private static final double FEET_TO_METER = 0.3048d;

    public static double a(float f) {
        return ((double) f) * FEET_TO_METER;
    }

    public static List<com.disney.wdpro.wayfinding.model.d> b(List<com.disney.wdpro.wayfinding.model.a> list) {
        ArrayList arrayList = new ArrayList();
        for (com.disney.wdpro.wayfinding.model.a aVar : list) {
            if (aVar.c()) {
                arrayList.addAll(d(aVar.b()));
            }
        }
        return arrayList;
    }

    public static boolean c(com.disney.wdpro.wayfinding.model.d dVar, com.disney.wdpro.wayfinding.model.d dVar2) {
        return dVar.d().equals(dVar2.d());
    }

    public static List<com.disney.wdpro.wayfinding.model.d> d(List<com.disney.wdpro.wayfinding.model.d> list) {
        ArrayList arrayListI = q1.i();
        for (com.disney.wdpro.wayfinding.model.d dVar : list) {
            if (dVar.f() <= (dVar.m().equals(com.disney.wdpro.wayfinding.model.f.WALKING.toString()) ? 35 : 99)) {
                arrayListI.add(dVar);
            }
        }
        return arrayListI;
    }
}
