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
import androidx.viewpager.widget.ViewPager;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class ScrollingPagerIndicator extends View {
    private Runnable attachRunnable;
    private final ArgbEvaluator colorEvaluator;
    private PagerAttacher<?> currentAttacher;
    private int dotColor;
    private boolean dotCountInitialized;
    private final int dotNormalSize;
    private SparseArray<Float> dotScale;
    private final int dotSelectedSize;
    private float firstDotOffset;
    private int infiniteDotCount;
    private int itemCount;
    private boolean looped;
    private final Paint paint;
    private int selectedDotColor;
    private final int spaceBetweenDotCenters;
    private int visibleDotCount;
    private int visibleDotThreshold;
    private float visibleFramePosition;
    private float visibleFrameWidth;

    public interface PagerAttacher<T> {
        void attachToPager(ScrollingPagerIndicator scrollingPagerIndicator, T t);

        void detachFromPager();
    }

    public ScrollingPagerIndicator(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ScrollingPagerIndicator(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.colorEvaluator = new ArgbEvaluator();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.ScrollingPagerIndicator, i, R$style.ScrollingPagerIndicator);
        int color = typedArrayObtainStyledAttributes.getColor(R$styleable.ScrollingPagerIndicator_spi_dotColor, 0);
        this.dotColor = color;
        this.selectedDotColor = typedArrayObtainStyledAttributes.getColor(R$styleable.ScrollingPagerIndicator_spi_dotSelectedColor, color);
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.ScrollingPagerIndicator_spi_dotSize, 0);
        this.dotNormalSize = dimensionPixelSize;
        this.dotSelectedSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.ScrollingPagerIndicator_spi_dotSelectedSize, 0);
        this.spaceBetweenDotCenters = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.ScrollingPagerIndicator_spi_dotSpacing, 0) + dimensionPixelSize;
        this.looped = typedArrayObtainStyledAttributes.getBoolean(R$styleable.ScrollingPagerIndicator_spi_looped, false);
        int i2 = typedArrayObtainStyledAttributes.getInt(R$styleable.ScrollingPagerIndicator_spi_visibleDotCount, 0);
        setVisibleDotCount(i2);
        this.visibleDotThreshold = typedArrayObtainStyledAttributes.getInt(R$styleable.ScrollingPagerIndicator_spi_visibleDotThreshold, 2);
        typedArrayObtainStyledAttributes.recycle();
        Paint paint = new Paint();
        this.paint = paint;
        paint.setAntiAlias(true);
        if (isInEditMode()) {
            setDotCount(i2);
            onPageScrolled(i2 / 2, 0.0f);
        }
    }

    public void setLooped(boolean z) {
        this.looped = z;
        reattach();
        invalidate();
    }

    public int getDotColor() {
        return this.dotColor;
    }

    public void setDotColor(int i) {
        this.dotColor = i;
        invalidate();
    }

    public int getSelectedDotColor() {
        return this.selectedDotColor;
    }

    public void setSelectedDotColor(int i) {
        this.selectedDotColor = i;
        invalidate();
    }

    public int getVisibleDotCount() {
        return this.visibleDotCount;
    }

    public void setVisibleDotCount(int i) {
        if (i % 2 == 0) {
            throw new IllegalArgumentException("visibleDotCount must be odd");
        }
        this.visibleDotCount = i;
        this.infiniteDotCount = i + 2;
        if (this.attachRunnable != null) {
            reattach();
        } else {
            requestLayout();
        }
    }

    public int getVisibleDotThreshold() {
        return this.visibleDotThreshold;
    }

    public void setVisibleDotThreshold(int i) {
        this.visibleDotThreshold = i;
        if (this.attachRunnable != null) {
            reattach();
        } else {
            requestLayout();
        }
    }

    public void attachToPager(ViewPager viewPager) {
        attachToPager(viewPager, new ViewPagerAttacher());
    }

    public void attachToRecyclerView(RecyclerView recyclerView) {
        attachToPager(recyclerView, new RecyclerViewAttacher());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <T> void attachToPager(final T t, final PagerAttacher<T> pagerAttacher) {
        detachFromPager();
        pagerAttacher.attachToPager(this, t);
        this.currentAttacher = pagerAttacher;
        this.attachRunnable = new Runnable() { // from class: ru.tinkoff.scrollingpagerindicator.ScrollingPagerIndicator.1
            @Override // java.lang.Runnable
            public void run() {
                ScrollingPagerIndicator.this.itemCount = -1;
                ScrollingPagerIndicator.this.attachToPager(t, pagerAttacher);
            }
        };
    }

    public void detachFromPager() {
        PagerAttacher<?> pagerAttacher = this.currentAttacher;
        if (pagerAttacher != null) {
            pagerAttacher.detachFromPager();
            this.currentAttacher = null;
            this.attachRunnable = null;
        }
        this.dotCountInitialized = false;
    }

    public void reattach() {
        Runnable runnable = this.attachRunnable;
        if (runnable != null) {
            runnable.run();
            invalidate();
        }
    }

    public void onPageScrolled(int i, float f) {
        int i2;
        if (f < 0.0f || f > 1.0f) {
            throw new IllegalArgumentException("Offset must be [0, 1]");
        }
        if (i < 0 || (i != 0 && i >= this.itemCount)) {
            throw new IndexOutOfBoundsException("page must be [0, adapter.getItemCount())");
        }
        if (!this.looped || ((i2 = this.itemCount) <= this.visibleDotCount && i2 > 1)) {
            this.dotScale.clear();
            scaleDotByOffset(i, f);
            int i3 = this.itemCount;
            if (i < i3 - 1) {
                scaleDotByOffset(i + 1, 1.0f - f);
            } else if (i3 > 1) {
                scaleDotByOffset(0, 1.0f - f);
            }
            invalidate();
        }
        adjustFramePosition(f, i);
        invalidate();
    }

    public void setDotCount(int i) {
        initDots(i);
    }

    public void setCurrentPosition(int i) {
        if (i != 0 && (i < 0 || i >= this.itemCount)) {
            throw new IndexOutOfBoundsException("Position must be [0, adapter.getItemCount()]");
        }
        if (this.itemCount == 0) {
            return;
        }
        adjustFramePosition(0.0f, i);
        updateScaleInIdleState(i);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0031  */
    /* JADX WARN: Code duplicated, block: B:14:0x0035  */
    /* JADX WARN: Code duplicated, block: B:15:0x0037  */
    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        int i3;
        int i4;
        int i5;
        int mode;
        int size;
        int i6;
        if (isInEditMode()) {
            i3 = (this.visibleDotCount - 1) * this.spaceBetweenDotCenters;
            i4 = this.dotSelectedSize;
        } else {
            int i7 = this.itemCount;
            if (i7 >= this.visibleDotCount) {
                i5 = (int) this.visibleFrameWidth;
            } else {
                i3 = (i7 - 1) * this.spaceBetweenDotCenters;
                i4 = this.dotSelectedSize;
            }
            mode = View.MeasureSpec.getMode(i2);
            size = View.MeasureSpec.getSize(i2);
            i6 = this.dotSelectedSize;
            if (mode != Integer.MIN_VALUE) {
                size = Math.min(i6, size);
            } else if (mode != 1073741824) {
                size = i6;
            }
            setMeasuredDimension(i5, size);
        }
        i5 = i3 + i4;
        mode = View.MeasureSpec.getMode(i2);
        size = View.MeasureSpec.getSize(i2);
        i6 = this.dotSelectedSize;
        if (mode != Integer.MIN_VALUE) {
            size = Math.min(i6, size);
        } else if (mode != 1073741824) {
            size = i6;
        }
        setMeasuredDimension(i5, size);
    }

    /* JADX WARN: Code duplicated, block: B:49:0x00d1 A[PHI: r11
  0x00d1: PHI (r11v11 float) = (r11v10 float), (r11v14 float) binds: [B:48:0x00cf, B:43:0x00b2] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        float dotScaleAt;
        float width;
        int dotCount = getDotCount();
        if (dotCount < this.visibleDotThreshold) {
            return;
        }
        int i = this.spaceBetweenDotCenters;
        int i2 = this.dotSelectedSize;
        float f = (((i2 - this.dotNormalSize) / 2) + i) * 0.7f;
        float f2 = i2 / 2;
        float f3 = i * 0.85714287f;
        float f4 = this.visibleFramePosition;
        int i3 = ((int) (f4 - this.firstDotOffset)) / i;
        int dotOffsetAt = (((int) ((f4 + this.visibleFrameWidth) - getDotOffsetAt(i3))) / this.spaceBetweenDotCenters) + i3;
        if (i3 == 0 && dotOffsetAt + 1 > dotCount) {
            dotOffsetAt = dotCount - 1;
        }
        while (i3 <= dotOffsetAt) {
            float dotOffsetAt2 = getDotOffsetAt(i3);
            float f5 = this.visibleFramePosition;
            if (dotOffsetAt2 >= f5) {
                float f6 = this.visibleFrameWidth;
                if (dotOffsetAt2 < f5 + f6) {
                    if (!this.looped || this.itemCount <= this.visibleDotCount) {
                        dotScaleAt = getDotScaleAt(i3);
                    } else {
                        float f7 = f5 + (f6 / 2.0f);
                        if (dotOffsetAt2 < f7 - f3 || dotOffsetAt2 > f7) {
                            dotScaleAt = (dotOffsetAt2 <= f7 || dotOffsetAt2 >= f7 + f3) ? 0.0f : 1.0f - ((dotOffsetAt2 - f7) / f3);
                        } else {
                            dotScaleAt = ((dotOffsetAt2 - f7) + f3) / f3;
                        }
                    }
                    int i4 = this.dotNormalSize;
                    float f8 = i4 + ((this.dotSelectedSize - i4) * dotScaleAt);
                    if (this.itemCount > this.visibleDotCount) {
                        float f9 = (this.looped || !(i3 == 0 || i3 == dotCount + (-1))) ? f : f2;
                        float f10 = this.visibleFramePosition;
                        if (dotOffsetAt2 - f10 < f9) {
                            width = ((dotOffsetAt2 - f10) * f8) / f9;
                            if (width < f8) {
                                f8 = width;
                            }
                        } else if (dotOffsetAt2 - f10 > canvas.getWidth() - f9) {
                            width = ((((-dotOffsetAt2) + this.visibleFramePosition) + canvas.getWidth()) * f8) / f9;
                            if (width < f8) {
                                f8 = width;
                            }
                        }
                    }
                    this.paint.setColor(calculateDotColor(dotScaleAt));
                    canvas.drawCircle(dotOffsetAt2 - this.visibleFramePosition, getMeasuredHeight() / 2, f8 / 2.0f, this.paint);
                }
            }
            i3++;
        }
    }

    private int calculateDotColor(float f) {
        return ((Integer) this.colorEvaluator.evaluate(f, Integer.valueOf(this.dotColor), Integer.valueOf(this.selectedDotColor))).intValue();
    }

    private void updateScaleInIdleState(int i) {
        if (!this.looped || this.itemCount < this.visibleDotCount) {
            this.dotScale.clear();
            this.dotScale.put(i, Float.valueOf(1.0f));
            invalidate();
        }
    }

    private void initDots(int i) {
        if (this.itemCount == i && this.dotCountInitialized) {
            return;
        }
        this.itemCount = i;
        this.dotCountInitialized = true;
        this.dotScale = new SparseArray<>();
        if (i < this.visibleDotThreshold) {
            requestLayout();
            invalidate();
        } else {
            this.firstDotOffset = (!this.looped || this.itemCount <= this.visibleDotCount) ? this.dotSelectedSize / 2 : 0.0f;
            this.visibleFrameWidth = ((this.visibleDotCount - 1) * this.spaceBetweenDotCenters) + this.dotSelectedSize;
            requestLayout();
            invalidate();
        }
    }

    private int getDotCount() {
        if (this.looped && this.itemCount > this.visibleDotCount) {
            return this.infiniteDotCount;
        }
        return this.itemCount;
    }

    private void adjustFramePosition(float f, int i) {
        int i2 = this.itemCount;
        int i3 = this.visibleDotCount;
        if (i2 <= i3) {
            this.visibleFramePosition = 0.0f;
            return;
        }
        if (!this.looped && i2 > i3) {
            this.visibleFramePosition = (getDotOffsetAt(i) + (this.spaceBetweenDotCenters * f)) - (this.visibleFrameWidth / 2.0f);
            int i4 = this.visibleDotCount / 2;
            float dotOffsetAt = getDotOffsetAt((getDotCount() - 1) - i4);
            if (this.visibleFramePosition + (this.visibleFrameWidth / 2.0f) < getDotOffsetAt(i4)) {
                this.visibleFramePosition = getDotOffsetAt(i4) - (this.visibleFrameWidth / 2.0f);
                return;
            }
            float f2 = this.visibleFramePosition;
            float f3 = this.visibleFrameWidth;
            if (f2 + (f3 / 2.0f) > dotOffsetAt) {
                this.visibleFramePosition = dotOffsetAt - (f3 / 2.0f);
                return;
            }
            return;
        }
        this.visibleFramePosition = (getDotOffsetAt(this.infiniteDotCount / 2) + (this.spaceBetweenDotCenters * f)) - (this.visibleFrameWidth / 2.0f);
    }

    private void scaleDotByOffset(int i, float f) {
        if (this.dotScale == null || getDotCount() == 0) {
            return;
        }
        setDotScaleAt(i, 1.0f - Math.abs(f));
    }

    private float getDotOffsetAt(int i) {
        return this.firstDotOffset + (i * this.spaceBetweenDotCenters);
    }

    private float getDotScaleAt(int i) {
        Float f = this.dotScale.get(i);
        if (f != null) {
            return f.floatValue();
        }
        return 0.0f;
    }

    private void setDotScaleAt(int i, float f) {
        if (f == 0.0f) {
            this.dotScale.remove(i);
        } else {
            this.dotScale.put(i, Float.valueOf(f));
        }
    }
}
