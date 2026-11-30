package androidx.media3.ui;

import android.graphics.Color;
import z5.t0;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
final class b {
    public static String a(String str) {
        return "." + str + ",." + str + " *";
    }

    public static String b(int i) {
        return t0.G("rgba(%d,%d,%d,%.3f)", new Object[]{Integer.valueOf(Color.red(i)), Integer.valueOf(Color.green(i)), Integer.valueOf(Color.blue(i)), Double.valueOf(((double) Color.alpha(i)) / 255.0d)});
    }
}
