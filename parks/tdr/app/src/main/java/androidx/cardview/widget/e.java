package androidx.cardview.widget;

import android.graphics.drawable.Drawable;

/* JADX INFO: compiled from: RoundRectDrawableWithShadow.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
class e extends Drawable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final double f7834a = Math.cos(Math.toRadians(45.0d));

    static float a(float f5, float f6, boolean z4) {
        return z4 ? (float) (((double) f5) + ((1.0d - f7834a) * ((double) f6))) : f5;
    }

    static float b(float f5, float f6, boolean z4) {
        return z4 ? (float) (((double) (f5 * 1.5f)) + ((1.0d - f7834a) * ((double) f6))) : f5 * 1.5f;
    }
}
