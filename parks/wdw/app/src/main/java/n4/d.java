package n4;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;

/* JADX INFO: loaded from: classes.dex */
public abstract class d extends Drawable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Bitmap f19398a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f19399b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final BitmapShader f19402e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private float f19404g;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f19408k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f19409l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f19410m;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f19400c = 119;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Paint f19401d = new Paint(3);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Matrix f19403f = new Matrix();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final Rect f19405h = new Rect();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final RectF f19406i = new RectF();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f19407j = true;

    d(Resources resources, Bitmap bitmap) {
        this.f19399b = 160;
        if (resources != null) {
            this.f19399b = resources.getDisplayMetrics().densityDpi;
        }
        this.f19398a = bitmap;
        if (bitmap != null) {
            a();
            Shader.TileMode tileMode = Shader.TileMode.CLAMP;
            this.f19402e = new BitmapShader(bitmap, tileMode, tileMode);
        } else {
            this.f19410m = -1;
            this.f19409l = -1;
            this.f19402e = null;
        }
    }

    private void a() {
        this.f19409l = this.f19398a.getScaledWidth(this.f19399b);
        this.f19410m = this.f19398a.getScaledHeight(this.f19399b);
    }

    private static boolean d(float f6) {
        return f6 > 0.05f;
    }

    private void g() {
        this.f19404g = Math.min(this.f19410m, this.f19409l) / 2;
    }

    public float b() {
        return this.f19404g;
    }

    abstract void c(int i6, int i7, int i8, Rect rect, Rect rect2);

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Bitmap bitmap = this.f19398a;
        if (bitmap == null) {
            return;
        }
        h();
        if (this.f19401d.getShader() == null) {
            canvas.drawBitmap(bitmap, (Rect) null, this.f19405h, this.f19401d);
            return;
        }
        RectF rectF = this.f19406i;
        float f6 = this.f19404g;
        canvas.drawRoundRect(rectF, f6, f6, this.f19401d);
    }

    public void e(boolean z5) {
        this.f19408k = z5;
        this.f19407j = true;
        if (!z5) {
            f(0.0f);
            return;
        }
        g();
        this.f19401d.setShader(this.f19402e);
        invalidateSelf();
    }

    public void f(float f6) {
        if (this.f19404g == f6) {
            return;
        }
        this.f19408k = false;
        if (d(f6)) {
            this.f19401d.setShader(this.f19402e);
        } else {
            this.f19401d.setShader(null);
        }
        this.f19404g = f6;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f19401d.getAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public ColorFilter getColorFilter() {
        return this.f19401d.getColorFilter();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.f19410m;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.f19409l;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        Bitmap bitmap;
        return (this.f19400c != 119 || this.f19408k || (bitmap = this.f19398a) == null || bitmap.hasAlpha() || this.f19401d.getAlpha() < 255 || d(this.f19404g)) ? -3 : -1;
    }

    void h() {
        d dVar;
        if (this.f19407j) {
            if (this.f19408k) {
                int iMin = Math.min(this.f19409l, this.f19410m);
                dVar = this;
                dVar.c(this.f19400c, iMin, iMin, getBounds(), this.f19405h);
                int iMin2 = Math.min(dVar.f19405h.width(), dVar.f19405h.height());
                dVar.f19405h.inset(Math.max(0, (dVar.f19405h.width() - iMin2) / 2), Math.max(0, (dVar.f19405h.height() - iMin2) / 2));
                dVar.f19404g = iMin2 * 0.5f;
            } else {
                dVar = this;
                dVar.c(dVar.f19400c, dVar.f19409l, dVar.f19410m, dVar.getBounds(), dVar.f19405h);
            }
            dVar.f19406i.set(dVar.f19405h);
            if (dVar.f19402e != null) {
                Matrix matrix = dVar.f19403f;
                RectF rectF = dVar.f19406i;
                matrix.setTranslate(rectF.left, rectF.top);
                dVar.f19403f.preScale(dVar.f19406i.width() / dVar.f19398a.getWidth(), dVar.f19406i.height() / dVar.f19398a.getHeight());
                dVar.f19402e.setLocalMatrix(dVar.f19403f);
                dVar.f19401d.setShader(dVar.f19402e);
            }
            dVar.f19407j = false;
        }
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        if (this.f19408k) {
            g();
        }
        this.f19407j = true;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i6) {
        if (i6 != this.f19401d.getAlpha()) {
            this.f19401d.setAlpha(i6);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f19401d.setColorFilter(colorFilter);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setDither(boolean z5) {
        this.f19401d.setDither(z5);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setFilterBitmap(boolean z5) {
        this.f19401d.setFilterBitmap(z5);
        invalidateSelf();
    }
}
