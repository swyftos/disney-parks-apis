package com.google.android.material.datepicker;

import android.content.Context;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;

/* JADX INFO: loaded from: hkdl-dex\classes15.dex */
class c {
    static String a(Context context, long j, boolean z, boolean z2, boolean z3) {
        String strD = d(j);
        if (z) {
            strD = String.format(context.getString(z90.k.y), strD);
        }
        if (z2) {
            return String.format(context.getString(z90.k.x), strD);
        }
        return z3 ? String.format(context.getString(z90.k.u), strD) : strD;
    }

    static String b(long j) {
        return c(j, Locale.getDefault());
    }

    static String c(long j, Locale locale) {
        return r.d(locale).format(new Date(j));
    }

    static String d(long j) {
        return i(j) ? b(j) : g(j);
    }

    static String e(Context context, int i) {
        return r.g().get(1) == i ? String.format(context.getString(z90.k.v), Integer.valueOf(i)) : String.format(context.getString(z90.k.w), Integer.valueOf(i));
    }

    static String f(long j) {
        return r.k(Locale.getDefault()).format(new Date(j));
    }

    static String g(long j) {
        return h(j, Locale.getDefault());
    }

    static String h(long j, Locale locale) {
        return r.l(locale).format(new Date(j));
    }

    private static boolean i(long j) {
        Calendar calendarG = r.g();
        Calendar calendarI = r.i();
        calendarI.setTimeInMillis(j);
        return calendarG.get(1) == calendarI.get(1);
    }
}
