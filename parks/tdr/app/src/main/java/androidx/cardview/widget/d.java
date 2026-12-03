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

/* JADX INFO: compiled from: RoundRectDrawable.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
class d extends Drawable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private float f7823a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final RectF f7825c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Rect f7826d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f7827e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private ColorStateList f7830h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private PorterDuffColorFilter f7831i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private ColorStateList f7832j;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f7828f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f7829g = true;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private PorterDuff.Mode f7833k = PorterDuff.Mode.SRC_IN;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Paint f7824b = new Paint(5);

    d(ColorStateList colorStateList, float f5) {
        this.f7823a = f5;
        e(colorStateList);
        this.f7825c = new RectF();
        this.f7826d = new Rect();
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
        this.f7830h = colorStateList;
        this.f7824b.setColor(colorStateList.getColorForState(getState(), this.f7830h.getDefaultColor()));
    }

    private void i(Rect rect) {
        if (rect == null) {
            rect = getBounds();
        }
        this.f7825c.set(rect.left, rect.top, rect.right, rect.bottom);
        this.f7826d.set(rect);
        if (this.f7828f) {
            this.f7826d.inset((int) Math.ceil(e.a(this.f7827e, this.f7823a, this.f7829g)), (int) Math.ceil(e.b(this.f7827e, this.f7823a, this.f7829g)));
            this.f7825c.set(this.f7826d);
        }
    }

    public ColorStateList b() {
        return this.f7830h;
    }

    float c() {
        return this.f7827e;
    }

    public float d() {
        return this.f7823a;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        boolean z4;
        Paint paint = this.f7824b;
        if (this.f7831i == null || paint.getColorFilter() != null) {
            z4 = false;
        } else {
            paint.setColorFilter(this.f7831i);
            z4 = true;
        }
        RectF rectF = this.f7825c;
        float f5 = this.f7823a;
        canvas.drawRoundRect(rectF, f5, f5, paint);
        if (z4) {
            paint.setColorFilter(null);
        }
    }

    public void f(ColorStateList colorStateList) {
        e(colorStateList);
        invalidateSelf();
    }

    void g(float f5, boolean z4, boolean z5) {
        if (f5 == this.f7827e && this.f7828f == z4 && this.f7829g == z5) {
            return;
        }
        this.f7827e = f5;
        this.f7828f = z4;
        this.f7829g = z5;
        i(null);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void getOutline(Outline outline) {
        outline.setRoundRect(this.f7826d, this.f7823a);
    }

    void h(float f5) {
        if (f5 == this.f7823a) {
            return;
        }
        this.f7823a = f5;
        i(null);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        ColorStateList colorStateList = this.f7832j;
        if (colorStateList != null && colorStateList.isStateful()) {
            return true;
        }
        ColorStateList colorStateList2 = this.f7830h;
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
        ColorStateList colorStateList = this.f7830h;
        int colorForState = colorStateList.getColorForState(iArr, colorStateList.getDefaultColor());
        boolean z4 = colorForState != this.f7824b.getColor();
        if (z4) {
            this.f7824b.setColor(colorForState);
        }
        ColorStateList colorStateList2 = this.f7832j;
        if (colorStateList2 == null || (mode = this.f7833k) == null) {
            return z4;
        }
        this.f7831i = a(colorStateList2, mode);
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i5) {
        this.f7824b.setAlpha(i5);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f7824b.setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        this.f7832j = colorStateList;
        this.f7831i = a(colorStateList, this.f7833k);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff.Mode mode) {
        this.f7833k = mode;
        this.f7831i = a(this.f7832j, mode);
        invalidateSelf();
    }
}
