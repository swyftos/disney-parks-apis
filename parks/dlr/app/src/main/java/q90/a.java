package q90;

import android.content.Context;
import android.graphics.Color;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import i90.c;
import m4.d;
import v90.b;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
public class a {
    private static final int f = (int) Math.round(5.1000000000000005d);
    private final boolean a;
    private final int b;
    private final int c;
    private final int d;
    private final float e;

    public a(Context context) {
        this(b.b(context, c.q, false), o90.a.b(context, c.p, 0), o90.a.b(context, c.o, 0), o90.a.b(context, c.l, 0), context.getResources().getDisplayMetrics().density);
    }

    private boolean f(int i) {
        return d.l(i, 255) == this.d;
    }

    public float a(float f2) {
        float f3 = this.e;
        return (f3 <= BitmapDescriptorFactory.HUE_RED || f2 <= BitmapDescriptorFactory.HUE_RED) ? BitmapDescriptorFactory.HUE_RED : Math.min(((((float) Math.log1p(f2 / f3)) * 4.5f) + 2.0f) / 100.0f, 1.0f);
    }

    public int b(int i, float f2) {
        int i2;
        float fA = a(f2);
        int iAlpha = Color.alpha(i);
        int iJ = o90.a.j(d.l(i, 255), this.b, fA);
        if (fA > BitmapDescriptorFactory.HUE_RED && (i2 = this.c) != 0) {
            iJ = o90.a.i(iJ, d.l(i2, f));
        }
        return d.l(iJ, iAlpha);
    }

    public int c(int i, float f2) {
        return (this.a && f(i)) ? b(i, f2) : i;
    }

    public int d(float f2) {
        return c(this.d, f2);
    }

    public boolean e() {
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
