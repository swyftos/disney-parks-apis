package androidx.media3.ui;

import android.graphics.Color;

/* JADX INFO: renamed from: androidx.media3.ui.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: HtmlUtils.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class C0908c {
    public static String a(String str) {
        return "." + str + ",." + str + " *";
    }

    public static String b(int i5) {
        return N0.G.F("rgba(%d,%d,%d,%.3f)", Integer.valueOf(Color.red(i5)), Integer.valueOf(Color.green(i5)), Integer.valueOf(Color.blue(i5)), Double.valueOf(((double) Color.alpha(i5)) / 255.0d));
    }
}
