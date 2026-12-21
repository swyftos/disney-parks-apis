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
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
class d extends Drawable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private float f17175a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final RectF f17177c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Rect f17178d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f17179e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private ColorStateList f17182h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private PorterDuffColorFilter f17183i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private ColorStateList f17184j;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f17180f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f17181g = true;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private PorterDuff.Mode f17185k = PorterDuff.Mode.SRC_IN;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Paint f17176b = new Paint(5);

    d(ColorStateList colorStateList, float f10) {
        this.f17175a = f10;
        e(colorStateList);
        this.f17177c = new RectF();
        this.f17178d = new Rect();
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
        this.f17182h = colorStateList;
        this.f17176b.setColor(colorStateList.getColorForState(getState(), this.f17182h.getDefaultColor()));
    }

    private void i(Rect rect) {
        if (rect == null) {
            rect = getBounds();
        }
        this.f17177c.set(rect.left, rect.top, rect.right, rect.bottom);
        this.f17178d.set(rect);
        if (this.f17180f) {
            this.f17178d.inset((int) Math.ceil(e.a(this.f17179e, this.f17175a, this.f17181g)), (int) Math.ceil(e.b(this.f17179e, this.f17175a, this.f17181g)));
            this.f17177c.set(this.f17178d);
        }
    }

    public ColorStateList b() {
        return this.f17182h;
    }

    float c() {
        return this.f17179e;
    }

    public float d() {
        return this.f17175a;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        boolean z10;
        Paint paint = this.f17176b;
        if (this.f17183i == null || paint.getColorFilter() != null) {
            z10 = false;
        } else {
            paint.setColorFilter(this.f17183i);
            z10 = true;
        }
        RectF rectF = this.f17177c;
        float f10 = this.f17175a;
        canvas.drawRoundRect(rectF, f10, f10, paint);
        if (z10) {
            paint.setColorFilter(null);
        }
    }

    public void f(ColorStateList colorStateList) {
        e(colorStateList);
        invalidateSelf();
    }

    void g(float f10, boolean z10, boolean z11) {
        if (f10 == this.f17179e && this.f17180f == z10 && this.f17181g == z11) {
            return;
        }
        this.f17179e = f10;
        this.f17180f = z10;
        this.f17181g = z11;
        i(null);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void getOutline(Outline outline) {
        outline.setRoundRect(this.f17178d, this.f17175a);
    }

    void h(float f10) {
        if (f10 == this.f17175a) {
            return;
        }
        this.f17175a = f10;
        i(null);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        ColorStateList colorStateList = this.f17184j;
        if (colorStateList != null && colorStateList.isStateful()) {
            return true;
        }
        ColorStateList colorStateList2 = this.f17182h;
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
        ColorStateList colorStateList = this.f17182h;
        int colorForState = colorStateList.getColorForState(iArr, colorStateList.getDefaultColor());
        boolean z10 = colorForState != this.f17176b.getColor();
        if (z10) {
            this.f17176b.setColor(colorForState);
        }
        ColorStateList colorStateList2 = this.f17184j;
        if (colorStateList2 == null || (mode = this.f17185k) == null) {
            return z10;
        }
        this.f17183i = a(colorStateList2, mode);
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i10) {
        this.f17176b.setAlpha(i10);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f17176b.setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        this.f17184j = colorStateList;
        this.f17183i = a(colorStateList, this.f17185k);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff.Mode mode) {
        this.f17185k = mode;
        this.f17183i = a(this.f17184j, mode);
        invalidateSelf();
    }
}
