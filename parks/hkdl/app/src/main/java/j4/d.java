package j4;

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
import com.baidu.location.BDLocation;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public abstract class d extends Drawable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Bitmap f18692a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f18693b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final BitmapShader f18696e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private float f18698g;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f18702k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f18703l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f18704m;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f18694c = 119;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Paint f18695d = new Paint(3);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Matrix f18697f = new Matrix();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final Rect f18699h = new Rect();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final RectF f18700i = new RectF();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f18701j = true;

    d(Resources resources, Bitmap bitmap) {
        this.f18693b = BDLocation.TypeCoarseLocation;
        if (resources != null) {
            this.f18693b = resources.getDisplayMetrics().densityDpi;
        }
        this.f18692a = bitmap;
        if (bitmap != null) {
            a();
            Shader.TileMode tileMode = Shader.TileMode.CLAMP;
            this.f18696e = new BitmapShader(bitmap, tileMode, tileMode);
        } else {
            this.f18704m = -1;
            this.f18703l = -1;
            this.f18696e = null;
        }
    }

    private void a() {
        this.f18703l = this.f18692a.getScaledWidth(this.f18693b);
        this.f18704m = this.f18692a.getScaledHeight(this.f18693b);
    }

    private static boolean d(float f6) {
        return f6 > 0.05f;
    }

    private void g() {
        this.f18698g = Math.min(this.f18704m, this.f18703l) / 2;
    }

    public float b() {
        return this.f18698g;
    }

    abstract void c(int i6, int i7, int i8, Rect rect, Rect rect2);

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Bitmap bitmap = this.f18692a;
        if (bitmap == null) {
            return;
        }
        h();
        if (this.f18695d.getShader() == null) {
            canvas.drawBitmap(bitmap, (Rect) null, this.f18699h, this.f18695d);
            return;
        }
        RectF rectF = this.f18700i;
        float f6 = this.f18698g;
        canvas.drawRoundRect(rectF, f6, f6, this.f18695d);
    }

    public void e(boolean z6) {
        this.f18702k = z6;
        this.f18701j = true;
        if (!z6) {
            f(0.0f);
            return;
        }
        g();
        this.f18695d.setShader(this.f18696e);
        invalidateSelf();
    }

    public void f(float f6) {
        if (this.f18698g == f6) {
            return;
        }
        this.f18702k = false;
        if (d(f6)) {
            this.f18695d.setShader(this.f18696e);
        } else {
            this.f18695d.setShader(null);
        }
        this.f18698g = f6;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f18695d.getAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public ColorFilter getColorFilter() {
        return this.f18695d.getColorFilter();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.f18704m;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.f18703l;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        Bitmap bitmap;
        return (this.f18694c != 119 || this.f18702k || (bitmap = this.f18692a) == null || bitmap.hasAlpha() || this.f18695d.getAlpha() < 255 || d(this.f18698g)) ? -3 : -1;
    }

    void h() {
        d dVar;
        if (this.f18701j) {
            if (this.f18702k) {
                int iMin = Math.min(this.f18703l, this.f18704m);
                dVar = this;
                dVar.c(this.f18694c, iMin, iMin, getBounds(), this.f18699h);
                int iMin2 = Math.min(dVar.f18699h.width(), dVar.f18699h.height());
                dVar.f18699h.inset(Math.max(0, (dVar.f18699h.width() - iMin2) / 2), Math.max(0, (dVar.f18699h.height() - iMin2) / 2));
                dVar.f18698g = iMin2 * 0.5f;
            } else {
                dVar = this;
                dVar.c(dVar.f18694c, dVar.f18703l, dVar.f18704m, dVar.getBounds(), dVar.f18699h);
            }
            dVar.f18700i.set(dVar.f18699h);
            if (dVar.f18696e != null) {
                Matrix matrix = dVar.f18697f;
                RectF rectF = dVar.f18700i;
                matrix.setTranslate(rectF.left, rectF.top);
                dVar.f18697f.preScale(dVar.f18700i.width() / dVar.f18692a.getWidth(), dVar.f18700i.height() / dVar.f18692a.getHeight());
                dVar.f18696e.setLocalMatrix(dVar.f18697f);
                dVar.f18695d.setShader(dVar.f18696e);
            }
            dVar.f18701j = false;
        }
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        if (this.f18702k) {
            g();
        }
        this.f18701j = true;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i6) {
        if (i6 != this.f18695d.getAlpha()) {
            this.f18695d.setAlpha(i6);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f18695d.setColorFilter(colorFilter);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setDither(boolean z6) {
        this.f18695d.setDither(z6);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setFilterBitmap(boolean z6) {
        this.f18695d.setFilterBitmap(z6);
        invalidateSelf();
    }
}
