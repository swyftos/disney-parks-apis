package com.snap.camerakit.internal;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class vx {
    public static final Pattern c = Pattern.compile("^ [0-9a-fA-F]{8} ([0-9a-fA-F]{8}) ([0-9a-fA-F]{8})");
    public int a = -1;
    public int b = -1;

    public final void a(jt3 jt3Var) {
        int i = 0;
        while (true) {
            et3[] et3VarArr = jt3Var.a;
            if (i >= et3VarArr.length) {
                return;
            }
            et3 et3Var = et3VarArr[i];
            if (et3Var instanceof l20) {
                l20 l20Var = (l20) et3Var;
                if ("iTunSMPB".equals(l20Var.c) && b(l20Var.d)) {
                    return;
                }
            } else if (et3Var instanceof fv2) {
                fv2 fv2Var = (fv2) et3Var;
                if ("com.apple.iTunes".equals(fv2Var.b) && "iTunSMPB".equals(fv2Var.c) && b(fv2Var.d)) {
                    return;
                }
            } else {
                continue;
            }
            i++;
        }
    }

    public final boolean b(String str) {
        Matcher matcher = c.matcher(str);
        if (!matcher.find()) {
            return false;
        }
        try {
            String strGroup = matcher.group(1);
            int i = up3.a;
            int i2 = Integer.parseInt(strGroup, 16);
            int i3 = Integer.parseInt(matcher.group(2), 16);
            if (i2 <= 0 && i3 <= 0) {
                return false;
            }
            this.a = i2;
            this.b = i3;
            return true;
        } catch (NumberFormatException unused) {
            return false;
        }
    }
}
