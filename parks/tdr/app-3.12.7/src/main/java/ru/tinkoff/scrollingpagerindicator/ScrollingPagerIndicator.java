package ru.tinkoff.scrollingpagerindicator;

import android.animation.ArgbEvaluator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
public class ScrollingPagerIndicator extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f51210a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f51211b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f51212c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f51213d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f51214e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f51215f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f51216g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f51217h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private float f51218i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private float f51219j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private float f51220k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private SparseArray<Float> f51221l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f51222m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final Paint f51223n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final ArgbEvaluator f51224o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f51225p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f51226q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f51227r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private Runnable f51228s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private b<?> f51229t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f51230u;

    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Object f51231a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ b f51232b;

        a(Object obj, b bVar) {
            this.f51231a = obj;
            this.f51232b = bVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            ScrollingPagerIndicator.this.f51222m = -1;
            ScrollingPagerIndicator.this.c(this.f51231a, this.f51232b);
        }
    }

    public interface b<T> {
        void a();

        void b(ScrollingPagerIndicator scrollingPagerIndicator, T t10);
    }

    public ScrollingPagerIndicator(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private void b(float f10, int i10) {
        int i11 = this.f51222m;
        int i12 = this.f51215f;
        if (i11 <= i12) {
            this.f51218i = 0.0f;
            return;
        }
        if (this.f51227r || i11 <= i12) {
            this.f51218i = (g(this.f51210a / 2) + (this.f51214e * f10)) - (this.f51219j / 2.0f);
            return;
        }
        this.f51218i = (g(i10) + (this.f51214e * f10)) - (this.f51219j / 2.0f);
        int i13 = this.f51215f / 2;
        float fG = g((getDotCount() - 1) - i13);
        if (this.f51218i + (this.f51219j / 2.0f) < g(i13)) {
            this.f51218i = g(i13) - (this.f51219j / 2.0f);
            return;
        }
        float f11 = this.f51218i;
        float f12 = this.f51219j;
        if (f11 + (f12 / 2.0f) > fG) {
            this.f51218i = fG - (f12 / 2.0f);
        }
    }

    private int e(float f10) {
        return ((Integer) this.f51224o.evaluate(f10, Integer.valueOf(this.f51225p), Integer.valueOf(this.f51226q))).intValue();
    }

    private float g(int i10) {
        return this.f51220k + (i10 * this.f51214e);
    }

    private int getDotCount() {
        return (!this.f51227r || this.f51222m <= this.f51215f) ? this.f51222m : this.f51210a;
    }

    private float h(int i10) {
        Float f10 = this.f51221l.get(i10);
        if (f10 != null) {
            return f10.floatValue();
        }
        return 0.0f;
    }

    private void i(int i10) {
        if (this.f51222m == i10 && this.f51230u) {
            return;
        }
        this.f51222m = i10;
        this.f51230u = true;
        this.f51221l = new SparseArray<>();
        if (i10 < this.f51216g) {
            requestLayout();
            invalidate();
        } else {
            this.f51220k = (!this.f51227r || this.f51222m <= this.f51215f) ? this.f51213d / 2 : 0.0f;
            this.f51219j = ((this.f51215f - 1) * this.f51214e) + this.f51213d;
            requestLayout();
            invalidate();
        }
    }

    private void l(int i10, float f10) {
        if (this.f51221l == null || getDotCount() == 0) {
            return;
        }
        m(i10, 1.0f - Math.abs(f10));
    }

    private void m(int i10, float f10) {
        if (f10 == 0.0f) {
            this.f51221l.remove(i10);
        } else {
            this.f51221l.put(i10, Float.valueOf(f10));
        }
    }

    private void n(int i10) {
        if (!this.f51227r || this.f51222m < this.f51215f) {
            this.f51221l.clear();
            this.f51221l.put(i10, Float.valueOf(1.0f));
            invalidate();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <T> void c(T t10, b<T> bVar) {
        f();
        bVar.b(this, t10);
        this.f51229t = bVar;
        this.f51228s = new a(t10, bVar);
    }

    public void d(RecyclerView recyclerView) {
        c(recyclerView, new ru.tinkoff.scrollingpagerindicator.a());
    }

    public void f() {
        b<?> bVar = this.f51229t;
        if (bVar != null) {
            bVar.a();
            this.f51229t = null;
            this.f51228s = null;
        }
        this.f51230u = false;
    }

    public int getDotColor() {
        return this.f51225p;
    }

    public int getOrientation() {
        return this.f51217h;
    }

    public int getSelectedDotColor() {
        return this.f51226q;
    }

    public int getVisibleDotCount() {
        return this.f51215f;
    }

    public int getVisibleDotThreshold() {
        return this.f51216g;
    }

    public void j(int i10, float f10) {
        int i11;
        if (f10 < 0.0f || f10 > 1.0f) {
            throw new IllegalArgumentException("Offset must be [0, 1]");
        }
        if (i10 < 0 || (i10 != 0 && i10 >= this.f51222m)) {
            throw new IndexOutOfBoundsException("page must be [0, adapter.getItemCount())");
        }
        if (!this.f51227r || ((i11 = this.f51222m) <= this.f51215f && i11 > 1)) {
            this.f51221l.clear();
            if (this.f51217h == 0) {
                l(i10, f10);
                int i12 = this.f51222m;
                if (i10 < i12 - 1) {
                    l(i10 + 1, 1.0f - f10);
                } else if (i12 > 1) {
                    l(0, 1.0f - f10);
                }
            } else {
                l(i10 - 1, f10);
                l(i10, 1.0f - f10);
            }
            invalidate();
        }
        if (this.f51217h == 0) {
            b(f10, i10);
        } else {
            b(f10, i10 - 1);
        }
        invalidate();
    }

    public void k() {
        Runnable runnable = this.f51228s;
        if (runnable != null) {
            runnable.run();
            invalidate();
        }
    }

    /* JADX WARN: Code duplicated, block: B:55:0x00e4 A[PHI: r10
  0x00e4: PHI (r10v15 int) = (r10v13 int), (r10v16 int) binds: [B:54:0x00e2, B:46:0x00c6] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        float fH;
        int i10;
        int dotCount = getDotCount();
        if (dotCount < this.f51216g) {
            return;
        }
        int i11 = this.f51214e;
        int i12 = this.f51213d;
        float f10 = (((i12 - this.f51212c) / 2) + i11) * 0.7f;
        float f11 = i12 / 2;
        float f12 = i11 * 0.85714287f;
        float f13 = this.f51218i;
        int i13 = ((int) (f13 - this.f51220k)) / i11;
        int iG = (((int) ((f13 + this.f51219j) - g(i13))) / this.f51214e) + i13;
        if (i13 == 0 && iG + 1 > dotCount) {
            iG = dotCount - 1;
        }
        while (i13 <= iG) {
            float fG = g(i13);
            float f14 = this.f51218i;
            if (fG >= f14) {
                float f15 = this.f51219j;
                if (fG < f14 + f15) {
                    if (!this.f51227r || this.f51222m <= this.f51215f) {
                        fH = h(i13);
                    } else {
                        float f16 = f14 + (f15 / 2.0f);
                        if (fG < f16 - f12 || fG > f16) {
                            fH = (fG <= f16 || fG >= f16 + f12) ? 0.0f : 1.0f - ((fG - f16) / f12);
                        } else {
                            fH = ((fG - f16) + f12) / f12;
                        }
                    }
                    int i14 = this.f51212c;
                    float f17 = i14 + ((this.f51213d - i14) * fH);
                    if (this.f51222m > this.f51215f) {
                        float f18 = (this.f51227r || !(i13 == 0 || i13 == dotCount + (-1))) ? f10 : f11;
                        int width = getWidth();
                        if (this.f51217h == 1) {
                            width = getHeight();
                        }
                        float f19 = this.f51218i;
                        if (fG - f19 < f18) {
                            float f20 = ((fG - f19) * f17) / f18;
                            i10 = this.f51211b;
                            if (f20 <= i10) {
                                f17 = i10;
                            } else if (f20 < f17) {
                                f17 = f20;
                            }
                        } else {
                            float f21 = width;
                            if (fG - f19 > f21 - f18) {
                                float f22 = ((((-fG) + f19) + f21) * f17) / f18;
                                i10 = this.f51211b;
                                if (f22 <= i10) {
                                    f17 = i10;
                                } else if (f22 < f17) {
                                    f17 = f22;
                                }
                            }
                        }
                    }
                    this.f51223n.setColor(e(fH));
                    if (this.f51217h == 0) {
                        canvas.drawCircle(fG - this.f51218i, getMeasuredHeight() / 2, f17 / 2.0f, this.f51223n);
                    } else {
                        canvas.drawCircle(getMeasuredWidth() / 2, fG - this.f51218i, f17 / 2.0f, this.f51223n);
                    }
                }
            }
            i13++;
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0037 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:15:0x0039  */
    /* JADX WARN: Code duplicated, block: B:16:0x003b  */
    /* JADX WARN: Code duplicated, block: B:27:0x006f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:28:0x0071  */
    /* JADX WARN: Code duplicated, block: B:29:0x0073  */
    @Override // android.view.View
    protected void onMeasure(int i10, int i11) {
        int i12;
        int i13;
        int size;
        int mode;
        int size2;
        int i14;
        int i15;
        int i16;
        int mode2;
        int i17;
        if (this.f51217h == 0) {
            if (isInEditMode()) {
                i15 = (this.f51215f - 1) * this.f51214e;
                i16 = this.f51213d;
            } else {
                int i18 = this.f51222m;
                if (i18 >= this.f51215f) {
                    size2 = (int) this.f51219j;
                } else {
                    i15 = (i18 - 1) * this.f51214e;
                    i16 = this.f51213d;
                }
                mode2 = View.MeasureSpec.getMode(i11);
                size = View.MeasureSpec.getSize(i11);
                i17 = this.f51213d;
                if (mode2 != Integer.MIN_VALUE) {
                    size = Math.min(i17, size);
                } else if (mode2 != 1073741824) {
                    size = i17;
                }
            }
            size2 = i15 + i16;
            mode2 = View.MeasureSpec.getMode(i11);
            size = View.MeasureSpec.getSize(i11);
            i17 = this.f51213d;
            if (mode2 != Integer.MIN_VALUE) {
                size = Math.min(i17, size);
            } else if (mode2 != 1073741824) {
                size = i17;
            }
        } else {
            if (isInEditMode()) {
                i12 = (this.f51215f - 1) * this.f51214e;
                i13 = this.f51213d;
            } else {
                int i19 = this.f51222m;
                if (i19 >= this.f51215f) {
                    size = (int) this.f51219j;
                } else {
                    i12 = (i19 - 1) * this.f51214e;
                    i13 = this.f51213d;
                }
                mode = View.MeasureSpec.getMode(i10);
                size2 = View.MeasureSpec.getSize(i10);
                i14 = this.f51213d;
                if (mode != Integer.MIN_VALUE) {
                    size2 = Math.min(i14, size2);
                } else if (mode != 1073741824) {
                    size2 = i14;
                }
            }
            size = i12 + i13;
            mode = View.MeasureSpec.getMode(i10);
            size2 = View.MeasureSpec.getSize(i10);
            i14 = this.f51213d;
            if (mode != Integer.MIN_VALUE) {
                size2 = Math.min(i14, size2);
            } else if (mode != 1073741824) {
                size2 = i14;
            }
        }
        setMeasuredDimension(size2, size);
    }

    public void setCurrentPosition(int i10) {
        if (i10 != 0 && (i10 < 0 || i10 >= this.f51222m)) {
            throw new IndexOutOfBoundsException("Position must be [0, adapter.getItemCount()]");
        }
        if (this.f51222m == 0) {
            return;
        }
        b(0.0f, i10);
        n(i10);
    }

    public void setDotColor(int i10) {
        this.f51225p = i10;
        invalidate();
    }

    public void setDotCount(int i10) {
        i(i10);
    }

    public void setLooped(boolean z10) {
        this.f51227r = z10;
        k();
        invalidate();
    }

    public void setOrientation(int i10) {
        this.f51217h = i10;
        if (this.f51228s != null) {
            k();
        } else {
            requestLayout();
        }
    }

    public void setSelectedDotColor(int i10) {
        this.f51226q = i10;
        invalidate();
    }

    public void setVisibleDotCount(int i10) {
        if (i10 % 2 == 0) {
            throw new IllegalArgumentException("visibleDotCount must be odd");
        }
        this.f51215f = i10;
        this.f51210a = i10 + 2;
        if (this.f51228s != null) {
            k();
        } else {
            requestLayout();
        }
    }

    public void setVisibleDotThreshold(int i10) {
        this.f51216g = i10;
        if (this.f51228s != null) {
            k();
        } else {
            requestLayout();
        }
    }

    public ScrollingPagerIndicator(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f51224o = new ArgbEvaluator();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.ScrollingPagerIndicator, i10, R$style.ScrollingPagerIndicator);
        int color = typedArrayObtainStyledAttributes.getColor(R$styleable.ScrollingPagerIndicator_spi_dotColor, 0);
        this.f51225p = color;
        this.f51226q = typedArrayObtainStyledAttributes.getColor(R$styleable.ScrollingPagerIndicator_spi_dotSelectedColor, color);
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.ScrollingPagerIndicator_spi_dotSize, 0);
        this.f51212c = dimensionPixelSize;
        this.f51213d = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.ScrollingPagerIndicator_spi_dotSelectedSize, 0);
        int dimensionPixelSize2 = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.ScrollingPagerIndicator_spi_dotMinimumSize, -1);
        this.f51211b = dimensionPixelSize2 <= dimensionPixelSize ? dimensionPixelSize2 : -1;
        this.f51214e = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.ScrollingPagerIndicator_spi_dotSpacing, 0) + dimensionPixelSize;
        this.f51227r = typedArrayObtainStyledAttributes.getBoolean(R$styleable.ScrollingPagerIndicator_spi_looped, false);
        int i11 = typedArrayObtainStyledAttributes.getInt(R$styleable.ScrollingPagerIndicator_spi_visibleDotCount, 0);
        setVisibleDotCount(i11);
        this.f51216g = typedArrayObtainStyledAttributes.getInt(R$styleable.ScrollingPagerIndicator_spi_visibleDotThreshold, 2);
        this.f51217h = typedArrayObtainStyledAttributes.getInt(R$styleable.ScrollingPagerIndicator_spi_orientation, 0);
        typedArrayObtainStyledAttributes.recycle();
        Paint paint = new Paint();
        this.f51223n = paint;
        paint.setAntiAlias(true);
        if (isInEditMode()) {
            setDotCount(i11);
            j(i11 / 2, 0.0f);
        }
    }
}
