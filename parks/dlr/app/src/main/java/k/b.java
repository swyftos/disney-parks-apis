package k;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
public class b extends Drawable {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final float f17230m = (float) Math.toRadians(45.0d);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Paint f17231a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float f17232b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f17233c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f17234d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f17235e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f17236f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Path f17237g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f17238h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f17239i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private float f17240j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private float f17241k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f17242l;

    private static float a(float f6, float f7, float f8) {
        return f6 + ((f7 - f6) * f8);
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Rect bounds = getBounds();
        int i6 = this.f17242l;
        boolean z5 = false;
        if (i6 != 0 && (i6 == 1 || (i6 == 3 ? n4.a.f(this) == 0 : n4.a.f(this) == 1))) {
            z5 = true;
        }
        float f6 = this.f17232b;
        float fA = a(this.f17233c, (float) Math.sqrt(f6 * f6 * 2.0f), this.f17240j);
        float fA2 = a(this.f17233c, this.f17234d, this.f17240j);
        float fRound = Math.round(a(0.0f, this.f17241k, this.f17240j));
        float fA3 = a(0.0f, f17230m, this.f17240j);
        float fA4 = a(z5 ? 0.0f : -180.0f, z5 ? 180.0f : 0.0f, this.f17240j);
        double d6 = fA;
        double d7 = fA3;
        boolean z6 = z5;
        float fRound2 = Math.round(Math.cos(d7) * d6);
        float fRound3 = Math.round(d6 * Math.sin(d7));
        this.f17237g.rewind();
        float fA5 = a(this.f17235e + this.f17231a.getStrokeWidth(), -this.f17241k, this.f17240j);
        float f7 = (-fA2) / 2.0f;
        this.f17237g.moveTo(f7 + fRound, 0.0f);
        this.f17237g.rLineTo(fA2 - (fRound * 2.0f), 0.0f);
        this.f17237g.moveTo(f7, fA5);
        this.f17237g.rLineTo(fRound2, fRound3);
        this.f17237g.moveTo(f7, -fA5);
        this.f17237g.rLineTo(fRound2, -fRound3);
        this.f17237g.close();
        canvas.save();
        float strokeWidth = this.f17231a.getStrokeWidth();
        float fHeight = bounds.height() - (3.0f * strokeWidth);
        float f8 = this.f17235e;
        canvas.translate(bounds.centerX(), ((((int) (fHeight - (f8 * 2.0f))) / 4) * 2) + (strokeWidth * 1.5f) + f8);
        if (this.f17236f) {
            canvas.rotate(fA4 * (this.f17239i ^ z6 ? -1 : 1));
        } else if (z6) {
            canvas.rotate(180.0f);
        }
        canvas.drawPath(this.f17237g, this.f17231a);
        canvas.restore();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.f17238h;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.f17238h;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i6) {
        if (i6 != this.f17231a.getAlpha()) {
            this.f17231a.setAlpha(i6);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f17231a.setColorFilter(colorFilter);
        invalidateSelf();
    }

    public void setProgress(float f6) {
        if (this.f17240j != f6) {
            this.f17240j = f6;
            invalidateSelf();
        }
    }
}
