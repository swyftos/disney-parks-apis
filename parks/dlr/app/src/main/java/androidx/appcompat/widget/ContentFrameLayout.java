package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.View;
import android.widget.FrameLayout;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
public class ContentFrameLayout extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private TypedValue f1518a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private TypedValue f1519b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private TypedValue f1520c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private TypedValue f1521d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private TypedValue f1522e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private TypedValue f1523f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Rect f1524g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private a f1525h;

    public interface a {
        void a();

        void onDetachedFromWindow();
    }

    public ContentFrameLayout(Context context) {
        this(context, null);
    }

    public void a(int i6, int i7, int i8, int i9) {
        this.f1524g.set(i6, i7, i8, i9);
        if (isLaidOut()) {
            requestLayout();
        }
    }

    public TypedValue getFixedHeightMajor() {
        if (this.f1522e == null) {
            this.f1522e = new TypedValue();
        }
        return this.f1522e;
    }

    public TypedValue getFixedHeightMinor() {
        if (this.f1523f == null) {
            this.f1523f = new TypedValue();
        }
        return this.f1523f;
    }

    public TypedValue getFixedWidthMajor() {
        if (this.f1520c == null) {
            this.f1520c = new TypedValue();
        }
        return this.f1520c;
    }

    public TypedValue getFixedWidthMinor() {
        if (this.f1521d == null) {
            this.f1521d = new TypedValue();
        }
        return this.f1521d;
    }

    public TypedValue getMinWidthMajor() {
        if (this.f1518a == null) {
            this.f1518a = new TypedValue();
        }
        return this.f1518a;
    }

    public TypedValue getMinWidthMinor() {
        if (this.f1519b == null) {
            this.f1519b = new TypedValue();
        }
        return this.f1519b;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        a aVar = this.f1525h;
        if (aVar != null) {
            aVar.a();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        a aVar = this.f1525h;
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
    protected void onMeasure(int i6, int i7) {
        boolean z5;
        int i8;
        int i9;
        float fraction;
        int i10;
        int i11;
        float fraction2;
        int i12;
        int i13;
        float fraction3;
        DisplayMetrics displayMetrics = getContext().getResources().getDisplayMetrics();
        boolean z6 = true;
        boolean z7 = displayMetrics.widthPixels < displayMetrics.heightPixels;
        int mode = View.MeasureSpec.getMode(i6);
        int mode2 = View.MeasureSpec.getMode(i7);
        if (mode != Integer.MIN_VALUE) {
            z5 = false;
        } else {
            TypedValue typedValue = z7 ? this.f1521d : this.f1520c;
            if (typedValue == null || (i12 = typedValue.type) == 0) {
                z5 = false;
            } else {
                if (i12 == 5) {
                    fraction3 = typedValue.getDimension(displayMetrics);
                } else {
                    if (i12 == 6) {
                        int i14 = displayMetrics.widthPixels;
                        fraction3 = typedValue.getFraction(i14, i14);
                    } else {
                        i13 = 0;
                    }
                    if (i13 > 0) {
                        Rect rect = this.f1524g;
                        i6 = View.MeasureSpec.makeMeasureSpec(Math.min(i13 - (rect.left + rect.right), View.MeasureSpec.getSize(i6)), 1073741824);
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                }
                i13 = (int) fraction3;
                if (i13 > 0) {
                    Rect rect2 = this.f1524g;
                    i6 = View.MeasureSpec.makeMeasureSpec(Math.min(i13 - (rect2.left + rect2.right), View.MeasureSpec.getSize(i6)), 1073741824);
                    z5 = true;
                } else {
                    z5 = false;
                }
            }
        }
        if (mode2 == Integer.MIN_VALUE) {
            TypedValue typedValue2 = z7 ? this.f1522e : this.f1523f;
            if (typedValue2 != null && (i10 = typedValue2.type) != 0) {
                if (i10 == 5) {
                    fraction2 = typedValue2.getDimension(displayMetrics);
                } else {
                    if (i10 == 6) {
                        int i15 = displayMetrics.heightPixels;
                        fraction2 = typedValue2.getFraction(i15, i15);
                    } else {
                        i11 = 0;
                    }
                    if (i11 > 0) {
                        Rect rect3 = this.f1524g;
                        i7 = View.MeasureSpec.makeMeasureSpec(Math.min(i11 - (rect3.top + rect3.bottom), View.MeasureSpec.getSize(i7)), 1073741824);
                    }
                }
                i11 = (int) fraction2;
                if (i11 > 0) {
                    Rect rect4 = this.f1524g;
                    i7 = View.MeasureSpec.makeMeasureSpec(Math.min(i11 - (rect4.top + rect4.bottom), View.MeasureSpec.getSize(i7)), 1073741824);
                }
            }
        }
        super.onMeasure(i6, i7);
        int measuredWidth = getMeasuredWidth();
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredWidth, 1073741824);
        if (z5 || mode != Integer.MIN_VALUE) {
            z6 = false;
        } else {
            TypedValue typedValue3 = z7 ? this.f1519b : this.f1518a;
            if (typedValue3 == null || (i8 = typedValue3.type) == 0) {
                z6 = false;
            } else {
                if (i8 == 5) {
                    fraction = typedValue3.getDimension(displayMetrics);
                } else {
                    if (i8 == 6) {
                        int i16 = displayMetrics.widthPixels;
                        fraction = typedValue3.getFraction(i16, i16);
                    } else {
                        i9 = 0;
                    }
                    if (i9 > 0) {
                        Rect rect5 = this.f1524g;
                        i9 -= rect5.left + rect5.right;
                    }
                    if (measuredWidth < i9) {
                        iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i9, 1073741824);
                    } else {
                        z6 = false;
                    }
                }
                i9 = (int) fraction;
                if (i9 > 0) {
                    Rect rect6 = this.f1524g;
                    i9 -= rect6.left + rect6.right;
                }
                if (measuredWidth < i9) {
                    iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i9, 1073741824);
                } else {
                    z6 = false;
                }
            }
        }
        if (z6) {
            super.onMeasure(iMakeMeasureSpec, i7);
        }
    }

    public void setAttachListener(a aVar) {
        this.f1525h = aVar;
    }

    public ContentFrameLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ContentFrameLayout(Context context, AttributeSet attributeSet, int i6) {
        super(context, attributeSet, i6);
        this.f1524g = new Rect();
    }
}
