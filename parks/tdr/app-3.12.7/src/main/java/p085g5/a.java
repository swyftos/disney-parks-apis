package p085g5;

import android.content.Context;
import android.graphics.Color;
import com.google.android.material.R$attr;
import p015b0.e;
import p151l5.b;

/* JADX INFO: compiled from: ElevationOverlayProvider.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int f33621f = (int) Math.round(5.1000000000000005d);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f33622a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f33623b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f33624c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f33625d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final float f33626e;

    public a(Context context) {
        this(b.b(context, R$attr.elevationOverlayEnabled, false), p046d5.a.b(context, R$attr.elevationOverlayColor, 0), p046d5.a.b(context, R$attr.elevationOverlayAccentColor, 0), p046d5.a.b(context, R$attr.colorSurface, 0), context.getResources().getDisplayMetrics().density);
    }

    private boolean e(int i10) {
        return e.j(i10, 255) == this.f33625d;
    }

    public float a(float f10) {
        float f11 = this.f33626e;
        if (f11 <= 0.0f || f10 <= 0.0f) {
            return 0.0f;
        }
        return Math.min(((((float) Math.log1p(f10 / f11)) * 4.5f) + 2.0f) / 100.0f, 1.0f);
    }

    public int b(int i10, float f10) {
        int i11;
        float fA = a(f10);
        int iAlpha = Color.alpha(i10);
        int iH = p046d5.a.h(e.j(i10, 255), this.f33623b, fA);
        if (fA > 0.0f && (i11 = this.f33624c) != 0) {
            iH = p046d5.a.g(iH, e.j(i11, f33621f));
        }
        return e.j(iH, iAlpha);
    }

    public int c(int i10, float f10) {
        return (this.f33622a && e(i10)) ? b(i10, f10) : i10;
    }

    public boolean d() {
        return this.f33622a;
    }

    public a(boolean z10, int i10, int i11, int i12, float f10) {
        this.f33622a = z10;
        this.f33623b = i10;
        this.f33624c = i11;
        this.f33625d = i12;
        this.f33626e = f10;
    }
}
