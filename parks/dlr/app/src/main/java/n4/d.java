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

/* JADX INFO: loaded from: dlr-dex\classes.dex */
public abstract class d extends Drawable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Bitmap f20053a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f20054b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final BitmapShader f20057e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private float f20059g;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f20063k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f20064l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f20065m;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f20055c = 119;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Paint f20056d = new Paint(3);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Matrix f20058f = new Matrix();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final Rect f20060h = new Rect();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final RectF f20061i = new RectF();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f20062j = true;

    d(Resources resources, Bitmap bitmap) {
        this.f20054b = 160;
        if (resources != null) {
            this.f20054b = resources.getDisplayMetrics().densityDpi;
        }
        this.f20053a = bitmap;
        if (bitmap != null) {
            a();
            Shader.TileMode tileMode = Shader.TileMode.CLAMP;
            this.f20057e = new BitmapShader(bitmap, tileMode, tileMode);
        } else {
            this.f20065m = -1;
            this.f20064l = -1;
            this.f20057e = null;
        }
    }

    private void a() {
        this.f20064l = this.f20053a.getScaledWidth(this.f20054b);
        this.f20065m = this.f20053a.getScaledHeight(this.f20054b);
    }

    private static boolean d(float f6) {
        return f6 > 0.05f;
    }

    private void g() {
        this.f20059g = Math.min(this.f20065m, this.f20064l) / 2;
    }

    public float b() {
        return this.f20059g;
    }

    abstract void c(int i6, int i7, int i8, Rect rect, Rect rect2);

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Bitmap bitmap = this.f20053a;
        if (bitmap == null) {
            return;
        }
        h();
        if (this.f20056d.getShader() == null) {
            canvas.drawBitmap(bitmap, (Rect) null, this.f20060h, this.f20056d);
            return;
        }
        RectF rectF = this.f20061i;
        float f6 = this.f20059g;
        canvas.drawRoundRect(rectF, f6, f6, this.f20056d);
    }

    public void e(boolean z5) {
        this.f20063k = z5;
        this.f20062j = true;
        if (!z5) {
            f(0.0f);
            return;
        }
        g();
        this.f20056d.setShader(this.f20057e);
        invalidateSelf();
    }

    public void f(float f6) {
        if (this.f20059g == f6) {
            return;
        }
        this.f20063k = false;
        if (d(f6)) {
            this.f20056d.setShader(this.f20057e);
        } else {
            this.f20056d.setShader(null);
        }
        this.f20059g = f6;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f20056d.getAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public ColorFilter getColorFilter() {
        return this.f20056d.getColorFilter();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.f20065m;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.f20064l;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        Bitmap bitmap;
        return (this.f20055c != 119 || this.f20063k || (bitmap = this.f20053a) == null || bitmap.hasAlpha() || this.f20056d.getAlpha() < 255 || d(this.f20059g)) ? -3 : -1;
    }

    void h() {
        d dVar;
        if (this.f20062j) {
            if (this.f20063k) {
                int iMin = Math.min(this.f20064l, this.f20065m);
                dVar = this;
                dVar.c(this.f20055c, iMin, iMin, getBounds(), this.f20060h);
                int iMin2 = Math.min(dVar.f20060h.width(), dVar.f20060h.height());
                dVar.f20060h.inset(Math.max(0, (dVar.f20060h.width() - iMin2) / 2), Math.max(0, (dVar.f20060h.height() - iMin2) / 2));
                dVar.f20059g = iMin2 * 0.5f;
            } else {
                dVar = this;
                dVar.c(dVar.f20055c, dVar.f20064l, dVar.f20065m, dVar.getBounds(), dVar.f20060h);
            }
            dVar.f20061i.set(dVar.f20060h);
            if (dVar.f20057e != null) {
                Matrix matrix = dVar.f20058f;
                RectF rectF = dVar.f20061i;
                matrix.setTranslate(rectF.left, rectF.top);
                dVar.f20058f.preScale(dVar.f20061i.width() / dVar.f20053a.getWidth(), dVar.f20061i.height() / dVar.f20053a.getHeight());
                dVar.f20057e.setLocalMatrix(dVar.f20058f);
                dVar.f20056d.setShader(dVar.f20057e);
            }
            dVar.f20062j = false;
        }
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        if (this.f20063k) {
            g();
        }
        this.f20062j = true;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i6) {
        if (i6 != this.f20056d.getAlpha()) {
            this.f20056d.setAlpha(i6);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f20056d.setColorFilter(colorFilter);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setDither(boolean z5) {
        this.f20056d.setDither(z5);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setFilterBitmap(boolean z5) {
        this.f20056d.setFilterBitmap(z5);
        invalidateSelf();
    }
}
