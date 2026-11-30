package androidx.cardview.widget;

import android.graphics.drawable.Drawable;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
class e extends Drawable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final double f2335a = Math.cos(Math.toRadians(45.0d));

    static float a(float f6, float f7, boolean z6) {
        return z6 ? (float) (((double) f6) + ((1.0d - f2335a) * ((double) f7))) : f6;
    }

    static float b(float f6, float f7, boolean z6) {
        return z6 ? (float) (((double) (f6 * 1.5f)) + ((1.0d - f2335a) * ((double) f7))) : f6 * 1.5f;
    }
}
