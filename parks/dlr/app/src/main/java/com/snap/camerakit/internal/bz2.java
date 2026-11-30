package com.snap.camerakit.internal;

import com.wdpr.ee.ra.rahybrid.WebViewLifecycleInfoProvider;
import java.util.GregorianCalendar;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class bz2 {
    public static int a(String str, int i, int i2, boolean z) {
        while (i < i2) {
            char cCharAt = str.charAt(i);
            if (((cCharAt < ' ' && cCharAt != '\t') || cCharAt >= 127 || ('0' <= cCharAt && cCharAt < ':') || (('a' <= cCharAt && cCharAt < '{') || (('A' <= cCharAt && cCharAt < '[') || cCharAt == ':'))) == (!z)) {
                return i;
            }
            i++;
        }
        return i2;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x00a6  */
    public static long b(int i, String str) {
        int iA = a(str, 0, i, false);
        Matcher matcher = v83.m.matcher(str);
        int i2 = -1;
        int i3 = -1;
        int i4 = -1;
        int iD = -1;
        int i5 = -1;
        int i6 = -1;
        while (iA < i) {
            int iA2 = a(str, iA + 1, i, true);
            matcher.region(iA, iA2);
            if (i3 == -1 && matcher.usePattern(v83.m).matches()) {
                String strGroup = matcher.group(1);
                vc0.i(strGroup, "matcher.group(1)");
                i3 = Integer.parseInt(strGroup);
                String strGroup2 = matcher.group(2);
                vc0.i(strGroup2, "matcher.group(2)");
                i5 = Integer.parseInt(strGroup2);
                String strGroup3 = matcher.group(3);
                vc0.i(strGroup3, "matcher.group(3)");
                i6 = Integer.parseInt(strGroup3);
            } else if (i4 == -1 && matcher.usePattern(v83.l).matches()) {
                String strGroup4 = matcher.group(1);
                vc0.i(strGroup4, "matcher.group(1)");
                i4 = Integer.parseInt(strGroup4);
            } else if (iD == -1) {
                Pattern pattern = v83.k;
                if (matcher.usePattern(pattern).matches()) {
                    String strGroup5 = matcher.group(1);
                    vc0.i(strGroup5, "matcher.group(1)");
                    Locale locale = Locale.US;
                    vc0.i(locale, "US");
                    String lowerCase = strGroup5.toLowerCase(locale);
                    vc0.i(lowerCase, "this as java.lang.String).toLowerCase(locale)");
                    String strPattern = pattern.pattern();
                    vc0.i(strPattern, "MONTH_PATTERN.pattern()");
                    iD = rn.d(strPattern, lowerCase, 0, false, 6) / 4;
                } else if (i2 != -1 && matcher.usePattern(v83.j).matches()) {
                    String strGroup6 = matcher.group(1);
                    vc0.i(strGroup6, "matcher.group(1)");
                    i2 = Integer.parseInt(strGroup6);
                }
            } else if (i2 != -1) {
            }
            iA = a(str, iA2 + 1, i, false);
        }
        if (70 <= i2 && i2 < 100) {
            i2 += 1900;
        }
        if (i2 >= 0 && i2 < 70) {
            i2 += WebViewLifecycleInfoProvider.LifecycleState.UNINITIALIZED;
        }
        if (i2 < 1601) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        if (iD == -1) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        if (1 > i4 || i4 >= 32) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        if (i3 < 0 || i3 >= 24) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        if (i5 < 0 || i5 >= 60) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        if (i6 < 0 || i6 >= 60) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        GregorianCalendar gregorianCalendar = new GregorianCalendar(bf3.d);
        gregorianCalendar.setLenient(false);
        gregorianCalendar.set(1, i2);
        gregorianCalendar.set(2, iD - 1);
        gregorianCalendar.set(5, i4);
        gregorianCalendar.set(11, i3);
        gregorianCalendar.set(12, i5);
        gregorianCalendar.set(13, i6);
        gregorianCalendar.set(14, 0);
        return gregorianCalendar.getTimeInMillis();
    }
}
