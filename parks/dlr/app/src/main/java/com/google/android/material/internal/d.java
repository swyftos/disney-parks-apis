package com.google.android.material.internal;

import android.R;
import android.content.Context;
import android.view.Window;
import androidx.core.view.f1;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
public class d {
    public static void a(Window window, boolean z, Integer num, Integer num2) {
        boolean z2 = num == null || num.intValue() == 0;
        boolean z3 = num2 == null || num2.intValue() == 0;
        if (z2 || z3) {
            int iB = o90.a.b(window.getContext(), R.attr.colorBackground, -16777216);
            if (z2) {
                num = Integer.valueOf(iB);
            }
            if (z3) {
                num2 = Integer.valueOf(iB);
            }
        }
        f1.c(window, !z);
        int iC = c(window.getContext(), z);
        int iB2 = b(window.getContext(), z);
        window.setStatusBarColor(iC);
        window.setNavigationBarColor(iB2);
        f(window, d(iC, o90.a.h(num.intValue())));
        e(window, d(iB2, o90.a.h(num2.intValue())));
    }

    private static int b(Context context, boolean z) {
        if (z) {
            return 0;
        }
        return o90.a.b(context, R.attr.navigationBarColor, -16777216);
    }

    private static int c(Context context, boolean z) {
        if (z) {
            return 0;
        }
        return o90.a.b(context, R.attr.statusBarColor, -16777216);
    }

    private static boolean d(int i, boolean z) {
        if (o90.a.h(i)) {
            return true;
        }
        return i == 0 && z;
    }

    public static void e(Window window, boolean z) {
        f1.b(window, window.getDecorView()).c(z);
    }

    public static void f(Window window, boolean z) {
        f1.b(window, window.getDecorView()).d(z);
    }
}
