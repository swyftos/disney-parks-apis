package com.google.android.material.internal;

import android.R;
import android.annotation.TargetApi;
import android.content.Context;
import android.view.Window;
import n0.e0;
import n0.g0;

/* JADX INFO: compiled from: EdgeToEdgeUtils.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class d {
    public static void a(Window window, boolean z, Integer num, Integer num2) {
        boolean z2 = num == null || num.intValue() == 0;
        boolean z3 = num2 == null || num2.intValue() == 0;
        if (z2 || z3) {
            int iB = p010e5.a.b(window.getContext(), R.attr.colorBackground, -16777216);
            if (z2) {
                num = Integer.valueOf(iB);
            }
            if (z3) {
                num2 = Integer.valueOf(iB);
            }
        }
        e0.b(window, !z);
        int iC = c(window.getContext(), z);
        int iB2 = b(window.getContext(), z);
        window.setStatusBarColor(iC);
        window.setNavigationBarColor(iB2);
        boolean zD = d(iC, p010e5.a.f(num.intValue()));
        boolean zD2 = d(iB2, p010e5.a.f(num2.intValue()));
        g0 g0VarA = e0.a(window, window.getDecorView());
        if (g0VarA != null) {
            g0VarA.b(zD);
            g0VarA.a(zD2);
        }
    }

    @TargetApi(21)
    private static int b(Context context, boolean z) {
        if (z) {
            return 0;
        }
        return p010e5.a.b(context, R.attr.navigationBarColor, -16777216);
    }

    @TargetApi(21)
    private static int c(Context context, boolean z) {
        if (z) {
            return 0;
        }
        return p010e5.a.b(context, R.attr.statusBarColor, -16777216);
    }

    private static boolean d(int i, boolean z) {
        if (p010e5.a.f(i)) {
            return true;
        }
        return i == 0 && z;
    }
}
