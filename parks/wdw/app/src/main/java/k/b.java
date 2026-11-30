package k;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;

/* JADX INFO: loaded from: classes.dex */
public class b extends Drawable {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final float f16585m = (float) Math.toRadians(45.0d);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Paint f16586a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float f16587b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f16588c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f16589d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f16590e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f16591f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Path f16592g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f16593h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f16594i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private float f16595j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private float f16596k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f16597l;

    private static float a(float f6, float f7, float f8) {
        return f6 + ((f7 - f6) * f8);
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Rect bounds = getBounds();
        int i6 = this.f16597l;
        boolean z5 = false;
        if (i6 != 0 && (i6 == 1 || (i6 == 3 ? n4.a.f(this) == 0 : n4.a.f(this) == 1))) {
            z5 = true;
        }
        float f6 = this.f16587b;
        float fA = a(this.f16588c, (float) Math.sqrt(f6 * f6 * 2.0f), this.f16595j);
        float fA2 = a(this.f16588c, this.f16589d, this.f16595j);
        float fRound = Math.round(a(0.0f, this.f16596k, this.f16595j));
        float fA3 = a(0.0f, f16585m, this.f16595j);
        float fA4 = a(z5 ? 0.0f : -180.0f, z5 ? 180.0f : 0.0f, this.f16595j);
        double d6 = fA;
        double d7 = fA3;
        boolean z6 = z5;
        float fRound2 = Math.round(Math.cos(d7) * d6);
        float fRound3 = Math.round(d6 * Math.sin(d7));
        this.f16592g.rewind();
        float fA5 = a(this.f16590e + this.f16586a.getStrokeWidth(), -this.f16596k, this.f16595j);
        float f7 = (-fA2) / 2.0f;
        this.f16592g.moveTo(f7 + fRound, 0.0f);
        this.f16592g.rLineTo(fA2 - (fRound * 2.0f), 0.0f);
        this.f16592g.moveTo(f7, fA5);
        this.f16592g.rLineTo(fRound2, fRound3);
        this.f16592g.moveTo(f7, -fA5);
        this.f16592g.rLineTo(fRound2, -fRound3);
        this.f16592g.close();
        canvas.save();
        float strokeWidth = this.f16586a.getStrokeWidth();
        float fHeight = bounds.height() - (3.0f * strokeWidth);
        float f8 = this.f16590e;
        canvas.translate(bounds.centerX(), ((((int) (fHeight - (f8 * 2.0f))) / 4) * 2) + (strokeWidth * 1.5f) + f8);
        if (this.f16591f) {
            canvas.rotate(fA4 * (this.f16594i ^ z6 ? -1 : 1));
        } else if (z6) {
            canvas.rotate(180.0f);
        }
        canvas.drawPath(this.f16592g, this.f16586a);
        canvas.restore();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.f16593h;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.f16593h;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i6) {
        if (i6 != this.f16586a.getAlpha()) {
            this.f16586a.setAlpha(i6);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f16586a.setColorFilter(colorFilter);
        invalidateSelf();
    }

    public void setProgress(float f6) {
        if (this.f16595j != f6) {
            this.f16595j = f6;
            invalidateSelf();
        }
    }
}
