package p019h5;

import android.content.Context;
import android.graphics.Color;
import c0.e;
import com.google.android.material.R$attr;
import p034m5.b;

/* JADX INFO: compiled from: ElevationOverlayProvider.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class a {
    private static final int f = (int) Math.round(5.1000000000000005d);
    private final boolean a;
    private final int b;
    private final int c;
    private final int d;
    private final float e;

    public a(Context context) {
        this(b.b(context, R$attr.elevationOverlayEnabled, false), p010e5.a.b(context, R$attr.elevationOverlayColor, 0), p010e5.a.b(context, R$attr.elevationOverlayAccentColor, 0), p010e5.a.b(context, R$attr.colorSurface, 0), context.getResources().getDisplayMetrics().density);
    }

    private boolean e(int i) {
        return e.j(i, 255) == this.d;
    }

    public float a(float f2) {
        float f3 = this.e;
        if (f3 <= 0.0f || f2 <= 0.0f) {
            return 0.0f;
        }
        return Math.min(((((float) Math.log1p(f2 / f3)) * 4.5f) + 2.0f) / 100.0f, 1.0f);
    }

    public int b(int i, float f2) {
        int i2;
        float fA = a(f2);
        int iAlpha = Color.alpha(i);
        int iH = p010e5.a.h(e.j(i, 255), this.b, fA);
        if (fA > 0.0f && (i2 = this.c) != 0) {
            iH = p010e5.a.g(iH, e.j(i2, f));
        }
        return e.j(iH, iAlpha);
    }

    public int c(int i, float f2) {
        return (this.a && e(i)) ? b(i, f2) : i;
    }

    public boolean d() {
        return this.a;
    }

    public a(boolean z, int i, int i2, int i3, float f2) {
        this.a = z;
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = f2;
    }
}
