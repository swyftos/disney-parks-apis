package com.snap.camerakit.internal;

import com.venuenext.vncoredata.utils.Utils;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class rg3 {
    public static String a() {
        t4.j jVarD = t4.j.d();
        vc0.i(jVarD, "getAdjustedDefault()");
        ArrayList arrayList = new ArrayList();
        int iG = jVarD.g();
        for (int i = 0; i < iG; i++) {
            Locale localeC = jVarD.c(i);
            if (localeC != null) {
                arrayList.add(localeC);
            }
        }
        ArrayList<String> arrayList2 = new ArrayList(arrayList.size());
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((Locale) it.next()).toLanguageTag());
        }
        y56 y56Var = new y56(Float.valueOf(1.0f), Utils.Str.EMPTY_STRING);
        for (String str : arrayList2) {
            float fFloatValue = ((Number) y56Var.a).floatValue();
            String str2 = (String) y56Var.b;
            if (fFloatValue < 1.0f) {
                str = str2 + ", " + str + ";q=" + new BigDecimal(String.valueOf(fFloatValue)).setScale(1, RoundingMode.UP).floatValue();
            }
            y56Var = new y56(Float.valueOf(Math.max(0.0f, fFloatValue - 0.1f)), str);
        }
        return (String) y56Var.b;
    }
}
