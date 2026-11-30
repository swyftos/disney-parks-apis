package com.snap.camerakit.internal;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.logging.Logger;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class m14 {
    public static final Logger a = Logger.getLogger(m14.class.getName());

    public static Object a(yx4 yx4Var) throws IOException {
        gt0.f("unexpected end of JSON", yx4Var.n0());
        switch (sq3.a[yx4Var.q().ordinal()]) {
            case 1:
                yx4Var.P();
                ArrayList arrayList = new ArrayList();
                while (yx4Var.n0()) {
                    arrayList.add(a(yx4Var));
                }
                gt0.f("Bad token: " + yx4Var.k0(), yx4Var.q() == u16.END_ARRAY);
                yx4Var.d0();
                return Collections.unmodifiableList(arrayList);
            case 2:
                yx4Var.Y();
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                while (yx4Var.n0()) {
                    linkedHashMap.put(yx4Var.A0(), a(yx4Var));
                }
                gt0.f("Bad token: " + yx4Var.k0(), yx4Var.q() == u16.END_OBJECT);
                yx4Var.j0();
                return Collections.unmodifiableMap(linkedHashMap);
            case 3:
                return yx4Var.b();
            case 4:
                return Double.valueOf(yx4Var.r0());
            case 5:
                return Boolean.valueOf(yx4Var.p0());
            case 6:
                yx4Var.J0();
                return null;
            default:
                throw new IllegalStateException("Bad token: " + yx4Var.k0());
        }
    }
}
