package com.disney.wdpro.ticketsandpasses.utils;

/* JADX INFO: loaded from: classes29.dex */
public class DaysRemainingUtils {
    private static int INVALID_VALUE = -1;

    public static int getIntegerDaysRemaining(String str) {
        try {
            int i = Integer.parseInt(str);
            return i >= 0 ? i : INVALID_VALUE;
        } catch (NumberFormatException unused) {
            return INVALID_VALUE;
        }
    }
}
