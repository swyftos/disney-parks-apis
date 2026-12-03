package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.View;
import android.widget.FrameLayout;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class ContentFrameLayout extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private TypedValue f6627a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private TypedValue f6628b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private TypedValue f6629c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private TypedValue f6630d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private TypedValue f6631e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private TypedValue f6632f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Rect f6633g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private a f6634h;

    public interface a {
        void a();

        void onDetachedFromWindow();
    }

    public ContentFrameLayout(Context context) {
        this(context, null);
    }

    public void a(int i5, int i6, int i7, int i8) {
        this.f6633g.set(i5, i6, i7, i8);
        if (Ta.Q.P(this)) {
            requestLayout();
        }
    }

    public TypedValue getFixedHeightMajor() {
        if (this.f6631e == null) {
            this.f6631e = new TypedValue();
        }
        return this.f6631e;
    }

    public TypedValue getFixedHeightMinor() {
        if (this.f6632f == null) {
            this.f6632f = new TypedValue();
        }
        return this.f6632f;
    }

    public TypedValue getFixedWidthMajor() {
        if (this.f6629c == null) {
            this.f6629c = new TypedValue();
        }
        return this.f6629c;
    }

    public TypedValue getFixedWidthMinor() {
        if (this.f6630d == null) {
            this.f6630d = new TypedValue();
        }
        return this.f6630d;
    }

    public TypedValue getMinWidthMajor() {
        if (this.f6627a == null) {
            this.f6627a = new TypedValue();
        }
        return this.f6627a;
    }

    public TypedValue getMinWidthMinor() {
        if (this.f6628b == null) {
            this.f6628b = new TypedValue();
        }
        return this.f6628b;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        a aVar = this.f6634h;
        if (aVar != null) {
            aVar.a();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        a aVar = this.f6634h;
        if (aVar != null) {
            aVar.onDetachedFromWindow();
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x004a  */
    /* JADX WARN: Code duplicated, block: B:22:0x0060  */
    /* JADX WARN: Code duplicated, block: B:37:0x0086  */
    /* JADX WARN: Code duplicated, block: B:54:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:56:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:57:0x00db  */
    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i5, int i6) {
        boolean z4;
        int i7;
        int i8;
        float fraction;
        int i9;
        int i10;
        float fraction2;
        int i11;
        int i12;
        float fraction3;
        DisplayMetrics displayMetrics = getContext().getResources().getDisplayMetrics();
        boolean z5 = true;
        boolean z6 = displayMetrics.widthPixels < displayMetrics.heightPixels;
        int mode = View.MeasureSpec.getMode(i5);
        int mode2 = View.MeasureSpec.getMode(i6);
        if (mode != Integer.MIN_VALUE) {
            z4 = false;
        } else {
            TypedValue typedValue = z6 ? this.f6630d : this.f6629c;
            if (typedValue == null || (i11 = typedValue.type) == 0) {
                z4 = false;
            } else {
                if (i11 == 5) {
                    fraction3 = typedValue.getDimension(displayMetrics);
                } else {
                    if (i11 == 6) {
                        int i13 = displayMetrics.widthPixels;
                        fraction3 = typedValue.getFraction(i13, i13);
                    } else {
                        i12 = 0;
                    }
                    if (i12 > 0) {
                        Rect rect = this.f6633g;
                        i5 = View.MeasureSpec.makeMeasureSpec(Math.min(i12 - (rect.left + rect.right), View.MeasureSpec.getSize(i5)), 1073741824);
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                }
                i12 = (int) fraction3;
                if (i12 > 0) {
                    Rect rect2 = this.f6633g;
                    i5 = View.MeasureSpec.makeMeasureSpec(Math.min(i12 - (rect2.left + rect2.right), View.MeasureSpec.getSize(i5)), 1073741824);
                    z4 = true;
                } else {
                    z4 = false;
                }
            }
        }
        if (mode2 == Integer.MIN_VALUE) {
            TypedValue typedValue2 = z6 ? this.f6631e : this.f6632f;
            if (typedValue2 != null && (i9 = typedValue2.type) != 0) {
                if (i9 == 5) {
                    fraction2 = typedValue2.getDimension(displayMetrics);
                } else {
                    if (i9 == 6) {
                        int i14 = displayMetrics.heightPixels;
                        fraction2 = typedValue2.getFraction(i14, i14);
                    } else {
                        i10 = 0;
                    }
                    if (i10 > 0) {
                        Rect rect3 = this.f6633g;
                        i6 = View.MeasureSpec.makeMeasureSpec(Math.min(i10 - (rect3.top + rect3.bottom), View.MeasureSpec.getSize(i6)), 1073741824);
                    }
                }
                i10 = (int) fraction2;
                if (i10 > 0) {
                    Rect rect4 = this.f6633g;
                    i6 = View.MeasureSpec.makeMeasureSpec(Math.min(i10 - (rect4.top + rect4.bottom), View.MeasureSpec.getSize(i6)), 1073741824);
                }
            }
        }
        super.onMeasure(i5, i6);
        int measuredWidth = getMeasuredWidth();
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredWidth, 1073741824);
        if (z4 || mode != Integer.MIN_VALUE) {
            z5 = false;
        } else {
            TypedValue typedValue3 = z6 ? this.f6628b : this.f6627a;
            if (typedValue3 == null || (i7 = typedValue3.type) == 0) {
                z5 = false;
            } else {
                if (i7 == 5) {
                    fraction = typedValue3.getDimension(displayMetrics);
                } else {
                    if (i7 == 6) {
                        int i15 = displayMetrics.widthPixels;
                        fraction = typedValue3.getFraction(i15, i15);
                    } else {
                        i8 = 0;
                    }
                    if (i8 > 0) {
                        Rect rect5 = this.f6633g;
                        i8 -= rect5.left + rect5.right;
                    }
                    if (measuredWidth < i8) {
                        iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i8, 1073741824);
                    } else {
                        z5 = false;
                    }
                }
                i8 = (int) fraction;
                if (i8 > 0) {
                    Rect rect6 = this.f6633g;
                    i8 -= rect6.left + rect6.right;
                }
                if (measuredWidth < i8) {
                    iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i8, 1073741824);
                } else {
                    z5 = false;
                }
            }
        }
        if (z5) {
            super.onMeasure(iMakeMeasureSpec, i6);
        }
    }

    public void setAttachListener(a aVar) {
        this.f6634h = aVar;
    }

    public ContentFrameLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ContentFrameLayout(Context context, AttributeSet attributeSet, int i5) {
        super(context, attributeSet, i5);
        this.f6633g = new Rect();
    }
}
