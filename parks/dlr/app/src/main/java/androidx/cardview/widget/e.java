package androidx.cardview.widget;

import android.graphics.drawable.Drawable;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
class e extends Drawable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final double f2511a = Math.cos(Math.toRadians(45.0d));

    static float a(float f6, float f7, boolean z5) {
        return z5 ? (float) (((double) f6) + ((1.0d - f2511a) * ((double) f7))) : f6;
    }

    static float b(float f6, float f7, boolean z5) {
        return z5 ? (float) (((double) (f6 * 1.5f)) + ((1.0d - f2511a) * ((double) f7))) : f6 * 1.5f;
    }
}
