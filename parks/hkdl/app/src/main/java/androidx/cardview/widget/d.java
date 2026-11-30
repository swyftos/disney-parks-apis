package androidx.cardview.widget;

import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
class d extends Drawable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private float f2324a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final RectF f2326c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Rect f2327d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f2328e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private ColorStateList f2331h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private PorterDuffColorFilter f2332i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private ColorStateList f2333j;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f2329f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f2330g = true;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private PorterDuff.Mode f2334k = PorterDuff.Mode.SRC_IN;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Paint f2325b = new Paint(5);

    d(ColorStateList colorStateList, float f6) {
        this.f2324a = f6;
        e(colorStateList);
        this.f2326c = new RectF();
        this.f2327d = new Rect();
    }

    private PorterDuffColorFilter a(ColorStateList colorStateList, PorterDuff.Mode mode) {
        if (colorStateList == null || mode == null) {
            return null;
        }
        return new PorterDuffColorFilter(colorStateList.getColorForState(getState(), 0), mode);
    }

    private void e(ColorStateList colorStateList) {
        if (colorStateList == null) {
            colorStateList = ColorStateList.valueOf(0);
        }
        this.f2331h = colorStateList;
        this.f2325b.setColor(colorStateList.getColorForState(getState(), this.f2331h.getDefaultColor()));
    }

    private void i(Rect rect) {
        if (rect == null) {
            rect = getBounds();
        }
        this.f2326c.set(rect.left, rect.top, rect.right, rect.bottom);
        this.f2327d.set(rect);
        if (this.f2329f) {
            this.f2327d.inset((int) Math.ceil(e.a(this.f2328e, this.f2324a, this.f2330g)), (int) Math.ceil(e.b(this.f2328e, this.f2324a, this.f2330g)));
            this.f2326c.set(this.f2327d);
        }
    }

    public ColorStateList b() {
        return this.f2331h;
    }

    float c() {
        return this.f2328e;
    }

    public float d() {
        return this.f2324a;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        boolean z6;
        Paint paint = this.f2325b;
        if (this.f2332i == null || paint.getColorFilter() != null) {
            z6 = false;
        } else {
            paint.setColorFilter(this.f2332i);
            z6 = true;
        }
        RectF rectF = this.f2326c;
        float f6 = this.f2324a;
        canvas.drawRoundRect(rectF, f6, f6, paint);
        if (z6) {
            paint.setColorFilter(null);
        }
    }

    public void f(ColorStateList colorStateList) {
        e(colorStateList);
        invalidateSelf();
    }

    void g(float f6, boolean z6, boolean z7) {
        if (f6 == this.f2328e && this.f2329f == z6 && this.f2330g == z7) {
            return;
        }
        this.f2328e = f6;
        this.f2329f = z6;
        this.f2330g = z7;
        i(null);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void getOutline(Outline outline) {
        outline.setRoundRect(this.f2327d, this.f2324a);
    }

    void h(float f6) {
        if (f6 == this.f2324a) {
            return;
        }
        this.f2324a = f6;
        i(null);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        ColorStateList colorStateList = this.f2333j;
        if (colorStateList != null && colorStateList.isStateful()) {
            return true;
        }
        ColorStateList colorStateList2 = this.f2331h;
        return (colorStateList2 != null && colorStateList2.isStateful()) || super.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        i(rect);
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onStateChange(int[] iArr) {
        PorterDuff.Mode mode;
        ColorStateList colorStateList = this.f2331h;
        int colorForState = colorStateList.getColorForState(iArr, colorStateList.getDefaultColor());
        boolean z6 = colorForState != this.f2325b.getColor();
        if (z6) {
            this.f2325b.setColor(colorForState);
        }
        ColorStateList colorStateList2 = this.f2333j;
        if (colorStateList2 == null || (mode = this.f2334k) == null) {
            return z6;
        }
        this.f2332i = a(colorStateList2, mode);
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i6) {
        this.f2325b.setAlpha(i6);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f2325b.setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        this.f2333j = colorStateList;
        this.f2332i = a(colorStateList, this.f2334k);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff.Mode mode) {
        this.f2334k = mode;
        this.f2332i = a(this.f2333j, mode);
        invalidateSelf();
    }
}
