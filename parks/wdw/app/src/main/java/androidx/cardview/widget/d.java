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

/* JADX INFO: loaded from: classes.dex */
class d extends Drawable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private float f2497a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final RectF f2499c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Rect f2500d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f2501e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private ColorStateList f2504h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private PorterDuffColorFilter f2505i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private ColorStateList f2506j;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f2502f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f2503g = true;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private PorterDuff.Mode f2507k = PorterDuff.Mode.SRC_IN;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Paint f2498b = new Paint(5);

    d(ColorStateList colorStateList, float f6) {
        this.f2497a = f6;
        e(colorStateList);
        this.f2499c = new RectF();
        this.f2500d = new Rect();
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
        this.f2504h = colorStateList;
        this.f2498b.setColor(colorStateList.getColorForState(getState(), this.f2504h.getDefaultColor()));
    }

    private void i(Rect rect) {
        if (rect == null) {
            rect = getBounds();
        }
        this.f2499c.set(rect.left, rect.top, rect.right, rect.bottom);
        this.f2500d.set(rect);
        if (this.f2502f) {
            this.f2500d.inset((int) Math.ceil(e.a(this.f2501e, this.f2497a, this.f2503g)), (int) Math.ceil(e.b(this.f2501e, this.f2497a, this.f2503g)));
            this.f2499c.set(this.f2500d);
        }
    }

    public ColorStateList b() {
        return this.f2504h;
    }

    float c() {
        return this.f2501e;
    }

    public float d() {
        return this.f2497a;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        boolean z5;
        Paint paint = this.f2498b;
        if (this.f2505i == null || paint.getColorFilter() != null) {
            z5 = false;
        } else {
            paint.setColorFilter(this.f2505i);
            z5 = true;
        }
        RectF rectF = this.f2499c;
        float f6 = this.f2497a;
        canvas.drawRoundRect(rectF, f6, f6, paint);
        if (z5) {
            paint.setColorFilter(null);
        }
    }

    public void f(ColorStateList colorStateList) {
        e(colorStateList);
        invalidateSelf();
    }

    void g(float f6, boolean z5, boolean z6) {
        if (f6 == this.f2501e && this.f2502f == z5 && this.f2503g == z6) {
            return;
        }
        this.f2501e = f6;
        this.f2502f = z5;
        this.f2503g = z6;
        i(null);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void getOutline(Outline outline) {
        outline.setRoundRect(this.f2500d, this.f2497a);
    }

    void h(float f6) {
        if (f6 == this.f2497a) {
            return;
        }
        this.f2497a = f6;
        i(null);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        ColorStateList colorStateList = this.f2506j;
        if (colorStateList != null && colorStateList.isStateful()) {
            return true;
        }
        ColorStateList colorStateList2 = this.f2504h;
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
        ColorStateList colorStateList = this.f2504h;
        int colorForState = colorStateList.getColorForState(iArr, colorStateList.getDefaultColor());
        boolean z5 = colorForState != this.f2498b.getColor();
        if (z5) {
            this.f2498b.setColor(colorForState);
        }
        ColorStateList colorStateList2 = this.f2506j;
        if (colorStateList2 == null || (mode = this.f2507k) == null) {
            return z5;
        }
        this.f2505i = a(colorStateList2, mode);
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i6) {
        this.f2498b.setAlpha(i6);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f2498b.setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        this.f2506j = colorStateList;
        this.f2505i = a(colorStateList, this.f2507k);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff.Mode mode) {
        this.f2507k = mode;
        this.f2505i = a(this.f2506j, mode);
        invalidateSelf();
    }
}
