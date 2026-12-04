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

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
public class ScrollingPagerIndicator extends View {
    private int a;
    private final int b;
    private final int c;
    private final int d;
    private final int e;
    private int f;
    private int g;
    private int h;
    private float i;
    private float j;
    private float k;
    private SparseArray<Float> l;
    private int m;
    private final Paint n;
    private final ArgbEvaluator o;
    private int p;
    private int q;
    private boolean r;
    private Runnable s;
    private b<?> t;
    private boolean u;

    class a implements Runnable {
        final /* synthetic */ Object a;
        final /* synthetic */ b b;

        a(Object obj, b bVar) {
            this.a = obj;
            this.b = bVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            ScrollingPagerIndicator.this.m = -1;
            ScrollingPagerIndicator.this.c(this.a, this.b);
        }
    }

    public interface b<T> {
        void a();

        void b(ScrollingPagerIndicator scrollingPagerIndicator, T t);
    }

    public ScrollingPagerIndicator(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private void b(float f, int i) {
        int i2 = this.m;
        int i3 = this.f;
        if (i2 <= i3) {
            this.i = 0.0f;
            return;
        }
        if (this.r || i2 <= i3) {
            this.i = (g(this.a / 2) + (this.e * f)) - (this.j / 2.0f);
            return;
        }
        this.i = (g(i) + (this.e * f)) - (this.j / 2.0f);
        int i4 = this.f / 2;
        float fG = g((getDotCount() - 1) - i4);
        if (this.i + (this.j / 2.0f) < g(i4)) {
            this.i = g(i4) - (this.j / 2.0f);
            return;
        }
        float f2 = this.i;
        float f3 = this.j;
        if (f2 + (f3 / 2.0f) > fG) {
            this.i = fG - (f3 / 2.0f);
        }
    }

    private int e(float f) {
        return ((Integer) this.o.evaluate(f, Integer.valueOf(this.p), Integer.valueOf(this.q))).intValue();
    }

    private float g(int i) {
        return this.k + (i * this.e);
    }

    private int getDotCount() {
        return (!this.r || this.m <= this.f) ? this.m : this.a;
    }

    private float h(int i) {
        Float f = this.l.get(i);
        if (f != null) {
            return f.floatValue();
        }
        return 0.0f;
    }

    private void i(int i) {
        if (this.m == i && this.u) {
            return;
        }
        this.m = i;
        this.u = true;
        this.l = new SparseArray<>();
        if (i < this.g) {
            requestLayout();
            invalidate();
        } else {
            this.k = (!this.r || this.m <= this.f) ? this.d / 2 : 0.0f;
            this.j = ((this.f - 1) * this.e) + this.d;
            requestLayout();
            invalidate();
        }
    }

    private void l(int i, float f) {
        if (this.l == null || getDotCount() == 0) {
            return;
        }
        m(i, 1.0f - Math.abs(f));
    }

    private void m(int i, float f) {
        if (f == 0.0f) {
            this.l.remove(i);
        } else {
            this.l.put(i, Float.valueOf(f));
        }
    }

    private void n(int i) {
        if (!this.r || this.m < this.f) {
            this.l.clear();
            this.l.put(i, Float.valueOf(1.0f));
            invalidate();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <T> void c(T t, b<T> bVar) {
        f();
        bVar.b(this, t);
        this.t = bVar;
        this.s = new a(t, bVar);
    }

    public void d(RecyclerView recyclerView) {
        c(recyclerView, new ru.tinkoff.scrollingpagerindicator.a());
    }

    public void f() {
        b<?> bVar = this.t;
        if (bVar != null) {
            bVar.a();
            this.t = null;
            this.s = null;
        }
        this.u = false;
    }

    public int getDotColor() {
        return this.p;
    }

    public int getOrientation() {
        return this.h;
    }

    public int getSelectedDotColor() {
        return this.q;
    }

    public int getVisibleDotCount() {
        return this.f;
    }

    public int getVisibleDotThreshold() {
        return this.g;
    }

    public void j(int i, float f) {
        int i2;
        if (f < 0.0f || f > 1.0f) {
            throw new IllegalArgumentException("Offset must be [0, 1]");
        }
        if (i < 0 || (i != 0 && i >= this.m)) {
            throw new IndexOutOfBoundsException("page must be [0, adapter.getItemCount())");
        }
        if (!this.r || ((i2 = this.m) <= this.f && i2 > 1)) {
            this.l.clear();
            if (this.h == 0) {
                l(i, f);
                int i3 = this.m;
                if (i < i3 - 1) {
                    l(i + 1, 1.0f - f);
                } else if (i3 > 1) {
                    l(0, 1.0f - f);
                }
            } else {
                l(i - 1, f);
                l(i, 1.0f - f);
            }
            invalidate();
        }
        if (this.h == 0) {
            b(f, i);
        } else {
            b(f, i - 1);
        }
        invalidate();
    }

    public void k() {
        Runnable runnable = this.s;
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
        int i;
        int dotCount = getDotCount();
        if (dotCount < this.g) {
            return;
        }
        int i2 = this.e;
        int i3 = this.d;
        float f = (((i3 - this.c) / 2) + i2) * 0.7f;
        float f2 = i3 / 2;
        float f3 = i2 * 0.85714287f;
        float f4 = this.i;
        int i4 = ((int) (f4 - this.k)) / i2;
        int iG = (((int) ((f4 + this.j) - g(i4))) / this.e) + i4;
        if (i4 == 0 && iG + 1 > dotCount) {
            iG = dotCount - 1;
        }
        while (i4 <= iG) {
            float fG = g(i4);
            float f5 = this.i;
            if (fG >= f5) {
                float f6 = this.j;
                if (fG < f5 + f6) {
                    if (!this.r || this.m <= this.f) {
                        fH = h(i4);
                    } else {
                        float f7 = f5 + (f6 / 2.0f);
                        if (fG < f7 - f3 || fG > f7) {
                            fH = (fG <= f7 || fG >= f7 + f3) ? 0.0f : 1.0f - ((fG - f7) / f3);
                        } else {
                            fH = ((fG - f7) + f3) / f3;
                        }
                    }
                    int i5 = this.c;
                    float f8 = i5 + ((this.d - i5) * fH);
                    if (this.m > this.f) {
                        float f10 = (this.r || !(i4 == 0 || i4 == dotCount + (-1))) ? f : f2;
                        int width = getWidth();
                        if (this.h == 1) {
                            width = getHeight();
                        }
                        float f11 = this.i;
                        if (fG - f11 < f10) {
                            float f12 = ((fG - f11) * f8) / f10;
                            i = this.b;
                            if (f12 <= i) {
                                f8 = i;
                            } else if (f12 < f8) {
                                f8 = f12;
                            }
                        } else {
                            float f13 = width;
                            if (fG - f11 > f13 - f10) {
                                float f14 = ((((-fG) + f11) + f13) * f8) / f10;
                                i = this.b;
                                if (f14 <= i) {
                                    f8 = i;
                                } else if (f14 < f8) {
                                    f8 = f14;
                                }
                            }
                        }
                    }
                    this.n.setColor(e(fH));
                    if (this.h == 0) {
                        canvas.drawCircle(fG - this.i, getMeasuredHeight() / 2, f8 / 2.0f, this.n);
                    } else {
                        canvas.drawCircle(getMeasuredWidth() / 2, fG - this.i, f8 / 2.0f, this.n);
                    }
                }
            }
            i4++;
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0037 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:15:0x0039  */
    /* JADX WARN: Code duplicated, block: B:16:0x003b  */
    /* JADX WARN: Code duplicated, block: B:27:0x006f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:28:0x0071  */
    /* JADX WARN: Code duplicated, block: B:29:0x0073  */
    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        int i3;
        int i4;
        int size;
        int mode;
        int size2;
        int i5;
        int i6;
        int i7;
        int mode2;
        int i8;
        if (this.h == 0) {
            if (isInEditMode()) {
                i6 = (this.f - 1) * this.e;
                i7 = this.d;
            } else {
                int i10 = this.m;
                if (i10 >= this.f) {
                    size2 = (int) this.j;
                } else {
                    i6 = (i10 - 1) * this.e;
                    i7 = this.d;
                }
                mode2 = View.MeasureSpec.getMode(i2);
                size = View.MeasureSpec.getSize(i2);
                i8 = this.d;
                if (mode2 != Integer.MIN_VALUE) {
                    size = Math.min(i8, size);
                } else if (mode2 != 1073741824) {
                    size = i8;
                }
            }
            size2 = i6 + i7;
            mode2 = View.MeasureSpec.getMode(i2);
            size = View.MeasureSpec.getSize(i2);
            i8 = this.d;
            if (mode2 != Integer.MIN_VALUE) {
                size = Math.min(i8, size);
            } else if (mode2 != 1073741824) {
                size = i8;
            }
        } else {
            if (isInEditMode()) {
                i3 = (this.f - 1) * this.e;
                i4 = this.d;
            } else {
                int i11 = this.m;
                if (i11 >= this.f) {
                    size = (int) this.j;
                } else {
                    i3 = (i11 - 1) * this.e;
                    i4 = this.d;
                }
                mode = View.MeasureSpec.getMode(i);
                size2 = View.MeasureSpec.getSize(i);
                i5 = this.d;
                if (mode != Integer.MIN_VALUE) {
                    size2 = Math.min(i5, size2);
                } else if (mode != 1073741824) {
                    size2 = i5;
                }
            }
            size = i3 + i4;
            mode = View.MeasureSpec.getMode(i);
            size2 = View.MeasureSpec.getSize(i);
            i5 = this.d;
            if (mode != Integer.MIN_VALUE) {
                size2 = Math.min(i5, size2);
            } else if (mode != 1073741824) {
                size2 = i5;
            }
        }
        setMeasuredDimension(size2, size);
    }

    public void setCurrentPosition(int i) {
        if (i != 0 && (i < 0 || i >= this.m)) {
            throw new IndexOutOfBoundsException("Position must be [0, adapter.getItemCount()]");
        }
        if (this.m == 0) {
            return;
        }
        b(0.0f, i);
        n(i);
    }

    public void setDotColor(int i) {
        this.p = i;
        invalidate();
    }

    public void setDotCount(int i) {
        i(i);
    }

    public void setLooped(boolean z) {
        this.r = z;
        k();
        invalidate();
    }

    public void setOrientation(int i) {
        this.h = i;
        if (this.s != null) {
            k();
        } else {
            requestLayout();
        }
    }

    public void setSelectedDotColor(int i) {
        this.q = i;
        invalidate();
    }

    public void setVisibleDotCount(int i) {
        if (i % 2 == 0) {
            throw new IllegalArgumentException("visibleDotCount must be odd");
        }
        this.f = i;
        this.a = i + 2;
        if (this.s != null) {
            k();
        } else {
            requestLayout();
        }
    }

    public void setVisibleDotThreshold(int i) {
        this.g = i;
        if (this.s != null) {
            k();
        } else {
            requestLayout();
        }
    }

    public ScrollingPagerIndicator(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.o = new ArgbEvaluator();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.ScrollingPagerIndicator, i, R$style.ScrollingPagerIndicator);
        int color = typedArrayObtainStyledAttributes.getColor(R$styleable.ScrollingPagerIndicator_spi_dotColor, 0);
        this.p = color;
        this.q = typedArrayObtainStyledAttributes.getColor(R$styleable.ScrollingPagerIndicator_spi_dotSelectedColor, color);
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.ScrollingPagerIndicator_spi_dotSize, 0);
        this.c = dimensionPixelSize;
        this.d = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.ScrollingPagerIndicator_spi_dotSelectedSize, 0);
        int dimensionPixelSize2 = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.ScrollingPagerIndicator_spi_dotMinimumSize, -1);
        this.b = dimensionPixelSize2 <= dimensionPixelSize ? dimensionPixelSize2 : -1;
        this.e = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.ScrollingPagerIndicator_spi_dotSpacing, 0) + dimensionPixelSize;
        this.r = typedArrayObtainStyledAttributes.getBoolean(R$styleable.ScrollingPagerIndicator_spi_looped, false);
        int i2 = typedArrayObtainStyledAttributes.getInt(R$styleable.ScrollingPagerIndicator_spi_visibleDotCount, 0);
        setVisibleDotCount(i2);
        this.g = typedArrayObtainStyledAttributes.getInt(R$styleable.ScrollingPagerIndicator_spi_visibleDotThreshold, 2);
        this.h = typedArrayObtainStyledAttributes.getInt(R$styleable.ScrollingPagerIndicator_spi_orientation, 0);
        typedArrayObtainStyledAttributes.recycle();
        Paint paint = new Paint();
        this.n = paint;
        paint.setAntiAlias(true);
        if (isInEditMode()) {
            setDotCount(i2);
            j(i2 / 2, 0.0f);
        }
    }
}
