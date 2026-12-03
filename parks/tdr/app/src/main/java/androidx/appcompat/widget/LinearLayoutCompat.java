package androidx.appcompat.widget;

import Ta.C1309s;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.LinearLayout;
import androidx.appcompat.R$styleable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class LinearLayoutCompat extends ViewGroup {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f6713a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f6714b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f6715c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f6716d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f6717e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f6718f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private float f6719g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f6720h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int[] f6721i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int[] f6722j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private Drawable f6723k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f6724l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f6725m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f6726n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f6727o;

    public static class a extends LinearLayout.LayoutParams {
        public a(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        public a(int i5, int i6) {
            super(i5, i6);
        }

        public a(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
        }
    }

    public LinearLayoutCompat(Context context) {
        this(context, null);
    }

    private void A(View view, int i5, int i6, int i7, int i8) {
        view.layout(i5, i6, i7 + i5, i8 + i6);
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0036  */
    private void k(int i5, int i6) {
        LinearLayoutCompat linearLayoutCompat;
        int i7;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 1073741824);
        int i8 = 0;
        while (i8 < i5) {
            View viewS = this.s(i8);
            if (viewS.getVisibility() != 8) {
                a aVar = (a) viewS.getLayoutParams();
                if (((LinearLayout.LayoutParams) aVar).height == -1) {
                    int i9 = ((LinearLayout.LayoutParams) aVar).width;
                    ((LinearLayout.LayoutParams) aVar).width = viewS.getMeasuredWidth();
                    linearLayoutCompat = this;
                    i7 = i6;
                    linearLayoutCompat.measureChildWithMargins(viewS, i7, 0, iMakeMeasureSpec, 0);
                    ((LinearLayout.LayoutParams) aVar).width = i9;
                } else {
                    linearLayoutCompat = this;
                    i7 = i6;
                }
            } else {
                linearLayoutCompat = this;
                i7 = i6;
            }
            i8++;
            this = linearLayoutCompat;
            i6 = i7;
        }
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0036  */
    private void l(int i5, int i6) {
        LinearLayoutCompat linearLayoutCompat;
        int i7;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 1073741824);
        int i8 = 0;
        while (i8 < i5) {
            View viewS = this.s(i8);
            if (viewS.getVisibility() != 8) {
                a aVar = (a) viewS.getLayoutParams();
                if (((LinearLayout.LayoutParams) aVar).width == -1) {
                    int i9 = ((LinearLayout.LayoutParams) aVar).height;
                    ((LinearLayout.LayoutParams) aVar).height = viewS.getMeasuredHeight();
                    linearLayoutCompat = this;
                    i7 = i6;
                    linearLayoutCompat.measureChildWithMargins(viewS, iMakeMeasureSpec, 0, i7, 0);
                    ((LinearLayout.LayoutParams) aVar).height = i9;
                } else {
                    linearLayoutCompat = this;
                    i7 = i6;
                }
            } else {
                linearLayoutCompat = this;
                i7 = i6;
            }
            i8++;
            this = linearLayoutCompat;
            i6 = i7;
        }
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof a;
    }

    void g(Canvas canvas) {
        int right;
        int left;
        int i5;
        int virtualChildCount = getVirtualChildCount();
        boolean zB = f0.b(this);
        for (int i6 = 0; i6 < virtualChildCount; i6++) {
            View viewS = s(i6);
            if (viewS != null && viewS.getVisibility() != 8 && t(i6)) {
                a aVar = (a) viewS.getLayoutParams();
                j(canvas, zB ? viewS.getRight() + ((LinearLayout.LayoutParams) aVar).rightMargin : (viewS.getLeft() - ((LinearLayout.LayoutParams) aVar).leftMargin) - this.f6724l);
            }
        }
        if (t(virtualChildCount)) {
            View viewS2 = s(virtualChildCount - 1);
            if (viewS2 != null) {
                a aVar2 = (a) viewS2.getLayoutParams();
                if (zB) {
                    left = viewS2.getLeft() - ((LinearLayout.LayoutParams) aVar2).leftMargin;
                    i5 = this.f6724l;
                    right = left - i5;
                } else {
                    right = viewS2.getRight() + ((LinearLayout.LayoutParams) aVar2).rightMargin;
                }
            } else if (zB) {
                right = getPaddingLeft();
            } else {
                left = getWidth() - getPaddingRight();
                i5 = this.f6724l;
                right = left - i5;
            }
            j(canvas, right);
        }
    }

    @Override // android.view.View
    public int getBaseline() {
        int i5;
        if (this.f6714b < 0) {
            return super.getBaseline();
        }
        int childCount = getChildCount();
        int i6 = this.f6714b;
        if (childCount <= i6) {
            throw new RuntimeException("mBaselineAlignedChildIndex of LinearLayout set to an index that is out of bounds.");
        }
        View childAt = getChildAt(i6);
        int baseline = childAt.getBaseline();
        if (baseline == -1) {
            if (this.f6714b == 0) {
                return -1;
            }
            throw new RuntimeException("mBaselineAlignedChildIndex of LinearLayout points to a View that doesn't know how to get its baseline.");
        }
        int bottom = this.f6715c;
        if (this.f6716d == 1 && (i5 = this.f6717e & 112) != 48) {
            if (i5 == 16) {
                bottom += ((((getBottom() - getTop()) - getPaddingTop()) - getPaddingBottom()) - this.f6718f) / 2;
            } else if (i5 == 80) {
                bottom = ((getBottom() - getTop()) - getPaddingBottom()) - this.f6718f;
            }
        }
        return bottom + ((LinearLayout.LayoutParams) ((a) childAt.getLayoutParams())).topMargin + baseline;
    }

    public int getBaselineAlignedChildIndex() {
        return this.f6714b;
    }

    public Drawable getDividerDrawable() {
        return this.f6723k;
    }

    public int getDividerPadding() {
        return this.f6727o;
    }

    public int getDividerWidth() {
        return this.f6724l;
    }

    public int getGravity() {
        return this.f6717e;
    }

    public int getOrientation() {
        return this.f6716d;
    }

    public int getShowDividers() {
        return this.f6726n;
    }

    int getVirtualChildCount() {
        return getChildCount();
    }

    public float getWeightSum() {
        return this.f6719g;
    }

    void h(Canvas canvas) {
        int virtualChildCount = getVirtualChildCount();
        for (int i5 = 0; i5 < virtualChildCount; i5++) {
            View viewS = s(i5);
            if (viewS != null && viewS.getVisibility() != 8 && t(i5)) {
                i(canvas, (viewS.getTop() - ((LinearLayout.LayoutParams) ((a) viewS.getLayoutParams())).topMargin) - this.f6725m);
            }
        }
        if (t(virtualChildCount)) {
            View viewS2 = s(virtualChildCount - 1);
            i(canvas, viewS2 == null ? (getHeight() - getPaddingBottom()) - this.f6725m : viewS2.getBottom() + ((LinearLayout.LayoutParams) ((a) viewS2.getLayoutParams())).bottomMargin);
        }
    }

    void i(Canvas canvas, int i5) {
        this.f6723k.setBounds(getPaddingLeft() + this.f6727o, i5, (getWidth() - getPaddingRight()) - this.f6727o, this.f6725m + i5);
        this.f6723k.draw(canvas);
    }

    void j(Canvas canvas, int i5) {
        this.f6723k.setBounds(i5, getPaddingTop() + this.f6727o, this.f6724l + i5, (getHeight() - getPaddingBottom()) - this.f6727o);
        this.f6723k.draw(canvas);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public a generateDefaultLayoutParams() {
        int i5 = this.f6716d;
        if (i5 == 0) {
            return new a(-2, -2);
        }
        if (i5 == 1) {
            return new a(-1, -2);
        }
        return null;
    }

    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public a generateLayoutParams(AttributeSet attributeSet) {
        return new a(getContext(), attributeSet);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public a generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new a(layoutParams);
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        if (this.f6723k == null) {
            return;
        }
        if (this.f6716d == 1) {
            h(canvas);
        } else {
            g(canvas);
        }
    }

    @Override // android.view.View
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName("androidx.appcompat.widget.LinearLayoutCompat");
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("androidx.appcompat.widget.LinearLayoutCompat");
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z4, int i5, int i6, int i7, int i8) {
        if (this.f6716d == 1) {
            v(i5, i6, i7, i8);
        } else {
            u(i5, i6, i7, i8);
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i5, int i6) {
        if (this.f6716d == 1) {
            z(i5, i6);
        } else {
            x(i5, i6);
        }
    }

    int p(View view, int i5) {
        return 0;
    }

    int q(View view) {
        return 0;
    }

    int r(View view) {
        return 0;
    }

    View s(int i5) {
        return getChildAt(i5);
    }

    public void setBaselineAligned(boolean z4) {
        this.f6713a = z4;
    }

    public void setBaselineAlignedChildIndex(int i5) {
        if (i5 >= 0 && i5 < getChildCount()) {
            this.f6714b = i5;
            return;
        }
        throw new IllegalArgumentException("base aligned child index out of range (0, " + getChildCount() + ")");
    }

    public void setDividerDrawable(Drawable drawable) {
        if (drawable == this.f6723k) {
            return;
        }
        this.f6723k = drawable;
        if (drawable != null) {
            this.f6724l = drawable.getIntrinsicWidth();
            this.f6725m = drawable.getIntrinsicHeight();
        } else {
            this.f6724l = 0;
            this.f6725m = 0;
        }
        setWillNotDraw(drawable == null);
        requestLayout();
    }

    public void setDividerPadding(int i5) {
        this.f6727o = i5;
    }

    public void setGravity(int i5) {
        if (this.f6717e != i5) {
            if ((8388615 & i5) == 0) {
                i5 |= 8388611;
            }
            if ((i5 & 112) == 0) {
                i5 |= 48;
            }
            this.f6717e = i5;
            requestLayout();
        }
    }

    public void setHorizontalGravity(int i5) {
        int i6 = i5 & 8388615;
        int i7 = this.f6717e;
        if ((8388615 & i7) != i6) {
            this.f6717e = i6 | ((-8388616) & i7);
            requestLayout();
        }
    }

    public void setMeasureWithLargestChildEnabled(boolean z4) {
        this.f6720h = z4;
    }

    public void setOrientation(int i5) {
        if (this.f6716d != i5) {
            this.f6716d = i5;
            requestLayout();
        }
    }

    public void setShowDividers(int i5) {
        if (i5 != this.f6726n) {
            requestLayout();
        }
        this.f6726n = i5;
    }

    public void setVerticalGravity(int i5) {
        int i6 = i5 & 112;
        int i7 = this.f6717e;
        if ((i7 & 112) != i6) {
            this.f6717e = i6 | (i7 & (-113));
            requestLayout();
        }
    }

    public void setWeightSum(float f5) {
        this.f6719g = Math.max(0.0f, f5);
    }

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }

    protected boolean t(int i5) {
        if (i5 == 0) {
            return (this.f6726n & 1) != 0;
        }
        if (i5 == getChildCount()) {
            return (this.f6726n & 4) != 0;
        }
        if ((this.f6726n & 2) != 0) {
            for (int i6 = i5 - 1; i6 >= 0; i6--) {
                if (getChildAt(i6).getVisibility() != 8) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:32:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:34:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:36:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:37:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:39:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:41:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:43:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:44:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:47:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:48:0x0103  */
    void u(int i5, int i6, int i7, int i8) {
        int paddingLeft;
        int i9;
        int i10;
        char c5;
        char c6;
        int i11;
        int iP;
        int i12;
        int baseline;
        int i13;
        int i14;
        int i15;
        int measuredHeight;
        int i16;
        boolean zB = f0.b(this);
        int paddingTop = getPaddingTop();
        int i17 = i8 - i6;
        int paddingBottom = i17 - getPaddingBottom();
        int paddingBottom2 = (i17 - paddingTop) - getPaddingBottom();
        int virtualChildCount = getVirtualChildCount();
        int i18 = this.f6717e;
        int i19 = i18 & 112;
        boolean z4 = this.f6713a;
        int[] iArr = this.f6721i;
        int[] iArr2 = this.f6722j;
        int iB = C1309s.b(8388615 & i18, Ta.Q.y(this));
        char c7 = 2;
        char c8 = 1;
        if (iB != 1) {
            paddingLeft = iB != 5 ? getPaddingLeft() : ((getPaddingLeft() + i7) - i5) - this.f6718f;
        } else {
            paddingLeft = getPaddingLeft() + (((i7 - i5) - this.f6718f) / 2);
        }
        if (zB) {
            i9 = virtualChildCount - 1;
            i10 = -1;
        } else {
            i9 = 0;
            i10 = 1;
        }
        int i20 = 0;
        while (i20 < virtualChildCount) {
            int i21 = i9 + (i10 * i20);
            int i22 = i20;
            View viewS = s(i21);
            if (viewS == null) {
                paddingLeft += y(i21);
                iP = i22;
                i11 = paddingTop;
                c5 = c7;
                c6 = c8;
            } else {
                c5 = c7;
                c6 = c8;
                if (viewS.getVisibility() != 8) {
                    int measuredWidth = viewS.getMeasuredWidth();
                    int measuredHeight2 = viewS.getMeasuredHeight();
                    a aVar = (a) viewS.getLayoutParams();
                    int i23 = paddingLeft;
                    if (z4) {
                        i12 = measuredHeight2;
                        baseline = ((LinearLayout.LayoutParams) aVar).height != -1 ? viewS.getBaseline() : -1;
                        i13 = ((LinearLayout.LayoutParams) aVar).gravity;
                        if (i13 < 0) {
                            i13 = i19;
                        }
                        i14 = i13 & 112;
                        i11 = paddingTop;
                        if (i14 != 16) {
                            if (i14 != 48) {
                                i15 = i11 + ((LinearLayout.LayoutParams) aVar).topMargin;
                                if (baseline != -1) {
                                    i15 += iArr[c6] - baseline;
                                }
                            } else if (i14 != 80) {
                                i15 = i11;
                            } else {
                                i15 = (paddingBottom - i12) - ((LinearLayout.LayoutParams) aVar).bottomMargin;
                                if (baseline != -1) {
                                    measuredHeight = iArr2[c5] - (viewS.getMeasuredHeight() - baseline);
                                }
                            }
                            if (t(i21)) {
                                i16 = i23 + this.f6724l;
                            } else {
                                i16 = i23;
                            }
                            int i24 = ((LinearLayout.LayoutParams) aVar).leftMargin + i16;
                            A(viewS, q(viewS) + i24, i15, measuredWidth, i12);
                            int iR = i24 + ((LinearLayout.LayoutParams) aVar).rightMargin + measuredWidth + r(viewS);
                            iP = p(viewS, i21) + i22;
                            paddingLeft = iR;
                        } else {
                            i15 = i11 + ((paddingBottom2 - i12) / 2) + ((LinearLayout.LayoutParams) aVar).topMargin;
                            measuredHeight = ((LinearLayout.LayoutParams) aVar).bottomMargin;
                        }
                        i15 -= measuredHeight;
                        if (t(i21)) {
                            i16 = i23 + this.f6724l;
                        } else {
                            i16 = i23;
                        }
                        int i25 = ((LinearLayout.LayoutParams) aVar).leftMargin + i16;
                        A(viewS, q(viewS) + i25, i15, measuredWidth, i12);
                        int iR2 = i25 + ((LinearLayout.LayoutParams) aVar).rightMargin + measuredWidth + r(viewS);
                        iP = p(viewS, i21) + i22;
                        paddingLeft = iR2;
                    } else {
                        i12 = measuredHeight2;
                    }
                    i13 = ((LinearLayout.LayoutParams) aVar).gravity;
                    if (i13 < 0) {
                        i13 = i19;
                    }
                    i14 = i13 & 112;
                    i11 = paddingTop;
                    if (i14 != 16) {
                        if (i14 != 48) {
                            i15 = i11 + ((LinearLayout.LayoutParams) aVar).topMargin;
                            if (baseline != -1) {
                                i15 += iArr[c6] - baseline;
                            }
                        } else if (i14 != 80) {
                            i15 = i11;
                        } else {
                            i15 = (paddingBottom - i12) - ((LinearLayout.LayoutParams) aVar).bottomMargin;
                            if (baseline != -1) {
                                measuredHeight = iArr2[c5] - (viewS.getMeasuredHeight() - baseline);
                            }
                        }
                        if (t(i21)) {
                            i16 = i23 + this.f6724l;
                        } else {
                            i16 = i23;
                        }
                        int i26 = ((LinearLayout.LayoutParams) aVar).leftMargin + i16;
                        A(viewS, q(viewS) + i26, i15, measuredWidth, i12);
                        int iR3 = i26 + ((LinearLayout.LayoutParams) aVar).rightMargin + measuredWidth + r(viewS);
                        iP = p(viewS, i21) + i22;
                        paddingLeft = iR3;
                    } else {
                        i15 = i11 + ((paddingBottom2 - i12) / 2) + ((LinearLayout.LayoutParams) aVar).topMargin;
                        measuredHeight = ((LinearLayout.LayoutParams) aVar).bottomMargin;
                    }
                    i15 -= measuredHeight;
                    if (t(i21)) {
                        i16 = i23 + this.f6724l;
                    } else {
                        i16 = i23;
                    }
                    int i27 = ((LinearLayout.LayoutParams) aVar).leftMargin + i16;
                    A(viewS, q(viewS) + i27, i15, measuredWidth, i12);
                    int iR4 = i27 + ((LinearLayout.LayoutParams) aVar).rightMargin + measuredWidth + r(viewS);
                    iP = p(viewS, i21) + i22;
                    paddingLeft = iR4;
                } else {
                    i11 = paddingTop;
                    iP = i22;
                }
            }
            i20 = iP + 1;
            c7 = c5;
            c8 = c6;
            paddingTop = i11;
        }
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0099  */
    void v(int i5, int i6, int i7, int i8) {
        int paddingTop;
        int i9;
        int i10;
        int i11;
        LinearLayoutCompat linearLayoutCompat;
        int paddingLeft = getPaddingLeft();
        int i12 = i7 - i5;
        int paddingRight = i12 - getPaddingRight();
        int paddingRight2 = (i12 - paddingLeft) - getPaddingRight();
        int virtualChildCount = getVirtualChildCount();
        int i13 = this.f6717e;
        int i14 = i13 & 112;
        int i15 = i13 & 8388615;
        if (i14 != 16) {
            paddingTop = i14 != 80 ? getPaddingTop() : ((getPaddingTop() + i8) - i6) - this.f6718f;
        } else {
            paddingTop = getPaddingTop() + (((i8 - i6) - this.f6718f) / 2);
        }
        int iP = 0;
        while (iP < virtualChildCount) {
            View viewS = this.s(iP);
            if (viewS == null) {
                paddingTop += this.y(iP);
            } else {
                if (viewS.getVisibility() != 8) {
                    int measuredWidth = viewS.getMeasuredWidth();
                    int measuredHeight = viewS.getMeasuredHeight();
                    a aVar = (a) viewS.getLayoutParams();
                    int i16 = ((LinearLayout.LayoutParams) aVar).gravity;
                    if (i16 < 0) {
                        i16 = i15;
                    }
                    int iB = C1309s.b(i16, Ta.Q.y(this)) & 7;
                    if (iB != 1) {
                        if (iB != 5) {
                            i11 = ((LinearLayout.LayoutParams) aVar).leftMargin + paddingLeft;
                        } else {
                            i9 = paddingRight - measuredWidth;
                            i10 = ((LinearLayout.LayoutParams) aVar).rightMargin;
                        }
                        int i17 = i11;
                        if (this.t(iP)) {
                            paddingTop += this.f6725m;
                        }
                        int i18 = paddingTop + ((LinearLayout.LayoutParams) aVar).topMargin;
                        linearLayoutCompat = this;
                        linearLayoutCompat.A(viewS, i17, i18 + this.q(viewS), measuredWidth, measuredHeight);
                        paddingTop = i18 + measuredHeight + ((LinearLayout.LayoutParams) aVar).bottomMargin + linearLayoutCompat.r(viewS);
                        iP += linearLayoutCompat.p(viewS, iP);
                    } else {
                        i9 = ((paddingRight2 - measuredWidth) / 2) + paddingLeft + ((LinearLayout.LayoutParams) aVar).leftMargin;
                        i10 = ((LinearLayout.LayoutParams) aVar).rightMargin;
                    }
                    i11 = i9 - i10;
                    int i19 = i11;
                    if (this.t(iP)) {
                        paddingTop += this.f6725m;
                    }
                    int i110 = paddingTop + ((LinearLayout.LayoutParams) aVar).topMargin;
                    linearLayoutCompat = this;
                    linearLayoutCompat.A(viewS, i19, i110 + this.q(viewS), measuredWidth, measuredHeight);
                    paddingTop = i110 + measuredHeight + ((LinearLayout.LayoutParams) aVar).bottomMargin + linearLayoutCompat.r(viewS);
                    iP += linearLayoutCompat.p(viewS, iP);
                }
                iP++;
                this = linearLayoutCompat;
            }
            linearLayoutCompat = this;
            iP++;
            this = linearLayoutCompat;
        }
    }

    void w(View view, int i5, int i6, int i7, int i8, int i9) {
        measureChildWithMargins(view, i6, i7, i8, i9);
    }

    /* JADX WARN: Code duplicated, block: B:200:0x045e  */
    /* JADX WARN: Code duplicated, block: B:60:0x0182  */
    /* JADX WARN: Code duplicated, block: B:69:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:75:0x01d5  */
    /* JADX WARN: Code duplicated, block: B:78:0x01dd A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:79:0x01df  */
    /* JADX WARN: Code duplicated, block: B:81:0x01e6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:82:0x01e8  */
    void x(int i5, int i6) {
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int iMax;
        int i12;
        int iMax2;
        int i13;
        int baseline;
        int i14;
        int i15;
        byte b5;
        int i16;
        int i17;
        int[] iArr;
        int i18;
        boolean z4;
        int[] iArr2;
        View view;
        int i19;
        boolean z5;
        int i20;
        int measuredHeight;
        int baseline2;
        this.f6718f = 0;
        int virtualChildCount = getVirtualChildCount();
        int mode = View.MeasureSpec.getMode(i5);
        int mode2 = View.MeasureSpec.getMode(i6);
        if (this.f6721i == null || this.f6722j == null) {
            this.f6721i = new int[4];
            this.f6722j = new int[4];
        }
        int[] iArr3 = this.f6721i;
        int[] iArr4 = this.f6722j;
        iArr3[3] = -1;
        iArr3[2] = -1;
        iArr3[1] = -1;
        iArr3[0] = -1;
        iArr4[3] = -1;
        iArr4[2] = -1;
        iArr4[1] = -1;
        iArr4[0] = -1;
        boolean z6 = this.f6713a;
        boolean z7 = this.f6720h;
        int i21 = 1073741824;
        boolean z8 = mode == 1073741824;
        boolean z9 = z7;
        int iP = 0;
        int iMax3 = 0;
        int iMax4 = 0;
        boolean z10 = false;
        int iCombineMeasuredStates = 0;
        boolean z11 = false;
        boolean z12 = true;
        float f5 = 0.0f;
        int iMax5 = 0;
        int iMax6 = 0;
        while (true) {
            i7 = iMax3;
            if (iP >= virtualChildCount) {
                break;
            }
            boolean z13 = z6;
            View viewS = s(iP);
            if (viewS == null) {
                this.f6718f += y(iP);
            } else {
                if (viewS.getVisibility() == 8) {
                    iP += p(viewS, iP);
                } else {
                    if (t(iP)) {
                        this.f6718f += this.f6724l;
                    }
                    a aVar = (a) viewS.getLayoutParams();
                    float f6 = ((LinearLayout.LayoutParams) aVar).weight;
                    float f7 = f5 + f6;
                    if (mode == i21 && ((LinearLayout.LayoutParams) aVar).width == 0 && f6 > 0.0f) {
                        if (z8) {
                            this.f6718f += ((LinearLayout.LayoutParams) aVar).leftMargin + ((LinearLayout.LayoutParams) aVar).rightMargin;
                        } else {
                            int i22 = this.f6718f;
                            this.f6718f = Math.max(i22, ((LinearLayout.LayoutParams) aVar).leftMargin + i22 + ((LinearLayout.LayoutParams) aVar).rightMargin);
                        }
                        if (z13) {
                            int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
                            viewS.measure(iMakeMeasureSpec, iMakeMeasureSpec);
                            i17 = mode;
                            iArr = iArr3;
                            iArr2 = iArr4;
                            i18 = i7;
                            z4 = z9;
                            view = viewS;
                        } else {
                            i17 = mode;
                            iArr = iArr3;
                            iArr2 = iArr4;
                            z10 = true;
                            i18 = i7;
                            i19 = 1073741824;
                            z4 = z9;
                            view = viewS;
                        }
                        if (mode2 == i19 && ((LinearLayout.LayoutParams) aVar).height == -1) {
                            z5 = true;
                            z11 = true;
                        } else {
                            z5 = false;
                        }
                        i20 = ((LinearLayout.LayoutParams) aVar).topMargin + ((LinearLayout.LayoutParams) aVar).bottomMargin;
                        measuredHeight = view.getMeasuredHeight() + i20;
                        iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, view.getMeasuredState());
                        if (!z13 && (baseline2 = view.getBaseline()) != -1) {
                            int i23 = ((LinearLayout.LayoutParams) aVar).gravity;
                            if (i23 < 0) {
                                i23 = this.f6717e;
                            }
                            int i24 = (((i23 & 112) >> 4) & (-2)) >> 1;
                            iArr[i24] = Math.max(iArr[i24], baseline2);
                            iArr2[i24] = Math.max(iArr2[i24], measuredHeight - baseline2);
                        }
                        iMax3 = Math.max(i18, measuredHeight);
                        if (z12 || ((LinearLayout.LayoutParams) aVar).height != -1) {
                            z12 = false;
                        } else {
                            z12 = true;
                        }
                        if (((LinearLayout.LayoutParams) aVar).weight > 0.0f) {
                            if (z5) {
                                measuredHeight = i20;
                            }
                            iMax6 = Math.max(iMax6, measuredHeight);
                        } else {
                            if (z5 != 0) {
                                measuredHeight = i20;
                            }
                            iMax5 = Math.max(iMax5, measuredHeight);
                        }
                        iP += p(view, iP);
                        f5 = f7;
                    } else {
                        if (((LinearLayout.LayoutParams) aVar).width != 0 || f6 <= 0.0f) {
                            b5 = -2;
                            i16 = Integer.MIN_VALUE;
                        } else {
                            b5 = -2;
                            ((LinearLayout.LayoutParams) aVar).width = -2;
                            i16 = 0;
                        }
                        i17 = mode;
                        iArr = iArr3;
                        i18 = i7;
                        int i25 = i16;
                        z4 = z9;
                        iArr2 = iArr4;
                        w(viewS, iP, i5, f7 == 0.0f ? this.f6718f : 0, i6, 0);
                        view = viewS;
                        if (i25 != Integer.MIN_VALUE) {
                            ((LinearLayout.LayoutParams) aVar).width = i25;
                        }
                        int measuredWidth = view.getMeasuredWidth();
                        if (z8) {
                            this.f6718f += ((LinearLayout.LayoutParams) aVar).leftMargin + measuredWidth + ((LinearLayout.LayoutParams) aVar).rightMargin + r(view);
                        } else {
                            int i26 = this.f6718f;
                            this.f6718f = Math.max(i26, i26 + measuredWidth + ((LinearLayout.LayoutParams) aVar).leftMargin + ((LinearLayout.LayoutParams) aVar).rightMargin + r(view));
                        }
                        if (z4) {
                            iMax4 = Math.max(measuredWidth, iMax4);
                        }
                    }
                    i19 = 1073741824;
                    if (mode2 == i19) {
                        z5 = false;
                    } else {
                        z5 = false;
                    }
                    i20 = ((LinearLayout.LayoutParams) aVar).topMargin + ((LinearLayout.LayoutParams) aVar).bottomMargin;
                    measuredHeight = view.getMeasuredHeight() + i20;
                    iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, view.getMeasuredState());
                    if (!z13) {
                    }
                    iMax3 = Math.max(i18, measuredHeight);
                    if (z12) {
                        z12 = false;
                    } else {
                        z12 = false;
                    }
                    if (((LinearLayout.LayoutParams) aVar).weight > 0.0f) {
                        if (z5) {
                            measuredHeight = i20;
                        }
                        iMax6 = Math.max(iMax6, measuredHeight);
                    } else {
                        if (z5 != 0) {
                            measuredHeight = i20;
                        }
                        iMax5 = Math.max(iMax5, measuredHeight);
                    }
                    iP += p(view, iP);
                    f5 = f7;
                }
                iP++;
                z9 = z4;
                iArr4 = iArr2;
                z6 = z13;
                iArr3 = iArr;
                mode = i17;
                i21 = 1073741824;
            }
            i17 = mode;
            iArr = iArr3;
            iArr2 = iArr4;
            iMax3 = i7;
            z4 = z9;
            iP++;
            z9 = z4;
            iArr4 = iArr2;
            z6 = z13;
            iArr3 = iArr;
            mode = i17;
            i21 = 1073741824;
        }
        boolean z14 = z6;
        int i27 = mode;
        int[] iArr5 = iArr3;
        int[] iArr6 = iArr4;
        int i28 = iCombineMeasuredStates;
        boolean z15 = z9;
        if (this.f6718f > 0 && t(virtualChildCount)) {
            this.f6718f += this.f6724l;
        }
        int i29 = iArr5[1];
        int iMax7 = (i29 == -1 && iArr5[0] == -1 && iArr5[2] == -1 && iArr5[3] == -1) ? i7 : Math.max(i7, Math.max(iArr5[3], Math.max(iArr5[0], Math.max(i29, iArr5[2]))) + Math.max(iArr6[3], Math.max(iArr6[0], Math.max(iArr6[1], iArr6[2]))));
        if (z15) {
            i9 = i27;
            if (i9 == Integer.MIN_VALUE || i9 == 0) {
                this.f6718f = 0;
                int iP2 = 0;
                while (iP2 < virtualChildCount) {
                    View viewS2 = s(iP2);
                    if (viewS2 == null) {
                        this.f6718f += y(iP2);
                    } else {
                        if (viewS2.getVisibility() == 8) {
                            iP2 += p(viewS2, iP2);
                        } else {
                            a aVar2 = (a) viewS2.getLayoutParams();
                            if (z8) {
                                this.f6718f += ((LinearLayout.LayoutParams) aVar2).leftMargin + iMax4 + ((LinearLayout.LayoutParams) aVar2).rightMargin + r(viewS2);
                            } else {
                                iMax7 = iMax7;
                                int i30 = this.f6718f;
                                this.f6718f = Math.max(i30, i30 + iMax4 + ((LinearLayout.LayoutParams) aVar2).leftMargin + ((LinearLayout.LayoutParams) aVar2).rightMargin + r(viewS2));
                            }
                        }
                        iP2++;
                        iMax7 = iMax7;
                        f5 = f5;
                    }
                    iP2++;
                    iMax7 = iMax7;
                    f5 = f5;
                }
            }
            i8 = iMax7;
        } else {
            i8 = iMax7;
            i9 = i27;
        }
        float f8 = f5;
        int paddingLeft = this.f6718f + getPaddingLeft() + getPaddingRight();
        this.f6718f = paddingLeft;
        int iResolveSizeAndState = View.resolveSizeAndState(Math.max(paddingLeft, getSuggestedMinimumWidth()), i5, 0);
        int i31 = (16777215 & iResolveSizeAndState) - this.f6718f;
        if (z10 || (i31 != 0 && f8 > 0.0f)) {
            float f9 = this.f6719g;
            if (f9 > 0.0f) {
                f8 = f9;
            }
            iArr5[3] = -1;
            iArr5[2] = -1;
            iArr5[1] = -1;
            iArr5[0] = -1;
            iArr6[3] = -1;
            iArr6[2] = -1;
            iArr6[1] = -1;
            iArr6[0] = -1;
            this.f6718f = 0;
            int iCombineMeasuredStates2 = i28;
            int iMax8 = -1;
            int i32 = 0;
            while (i32 < virtualChildCount) {
                View viewS3 = s(i32);
                if (viewS3 == null || viewS3.getVisibility() == 8) {
                    iResolveSizeAndState = iResolveSizeAndState;
                } else {
                    a aVar3 = (a) viewS3.getLayoutParams();
                    float f10 = ((LinearLayout.LayoutParams) aVar3).weight;
                    if (f10 > 0.0f) {
                        int i33 = (int) ((i31 * f10) / f8);
                        f8 -= f10;
                        i31 -= i33;
                        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i6, getPaddingTop() + getPaddingBottom() + ((LinearLayout.LayoutParams) aVar3).topMargin + ((LinearLayout.LayoutParams) aVar3).bottomMargin, ((LinearLayout.LayoutParams) aVar3).height);
                        if (((LinearLayout.LayoutParams) aVar3).width == 0) {
                            i15 = 1073741824;
                            if (i9 == 1073741824) {
                                if (i33 <= 0) {
                                    i33 = 0;
                                }
                                viewS3.measure(View.MeasureSpec.makeMeasureSpec(i33, 1073741824), childMeasureSpec);
                            }
                            iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates2, viewS3.getMeasuredState() & (-16777216));
                        } else {
                            i15 = 1073741824;
                        }
                        int measuredWidth2 = viewS3.getMeasuredWidth() + i33;
                        if (measuredWidth2 < 0) {
                            measuredWidth2 = 0;
                        }
                        viewS3.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth2, i15), childMeasureSpec);
                        iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates2, viewS3.getMeasuredState() & (-16777216));
                    }
                    if (z8) {
                        this.f6718f += viewS3.getMeasuredWidth() + ((LinearLayout.LayoutParams) aVar3).leftMargin + ((LinearLayout.LayoutParams) aVar3).rightMargin + r(viewS3);
                    } else {
                        int i34 = this.f6718f;
                        this.f6718f = Math.max(i34, viewS3.getMeasuredWidth() + i34 + ((LinearLayout.LayoutParams) aVar3).leftMargin + ((LinearLayout.LayoutParams) aVar3).rightMargin + r(viewS3));
                    }
                    boolean z16 = mode2 != 1073741824 && ((LinearLayout.LayoutParams) aVar3).height == -1;
                    int i35 = ((LinearLayout.LayoutParams) aVar3).topMargin + ((LinearLayout.LayoutParams) aVar3).bottomMargin;
                    int measuredHeight2 = viewS3.getMeasuredHeight() + i35;
                    iMax8 = Math.max(iMax8, measuredHeight2);
                    if (!z16) {
                        i35 = measuredHeight2;
                    }
                    int iMax9 = Math.max(iMax5, i35);
                    if (z12) {
                        i13 = -1;
                        boolean z17 = ((LinearLayout.LayoutParams) aVar3).height == -1;
                        if (z14 && (baseline = viewS3.getBaseline()) != i13) {
                            i14 = ((LinearLayout.LayoutParams) aVar3).gravity;
                            if (i14 < 0) {
                                i14 = this.f6717e;
                            }
                            int i36 = (((i14 & 112) >> 4) & (-2)) >> 1;
                            iArr5[i36] = Math.max(iArr5[i36], baseline);
                            iArr6[i36] = Math.max(iArr6[i36], measuredHeight2 - baseline);
                        }
                        iMax5 = iMax9;
                        z12 = z17;
                    } else {
                        i13 = -1;
                    }
                    if (z14) {
                        i14 = ((LinearLayout.LayoutParams) aVar3).gravity;
                        if (i14 < 0) {
                            i14 = this.f6717e;
                        }
                        int i37 = (((i14 & 112) >> 4) & (-2)) >> 1;
                        iArr5[i37] = Math.max(iArr5[i37], baseline);
                        iArr6[i37] = Math.max(iArr6[i37], measuredHeight2 - baseline);
                    }
                    iMax5 = iMax9;
                    z12 = z17;
                }
                i32++;
                iResolveSizeAndState = iResolveSizeAndState;
            }
            i10 = iResolveSizeAndState;
            i11 = -16777216;
            this.f6718f += getPaddingLeft() + getPaddingRight();
            int i38 = iArr5[1];
            iMax = (i38 == -1 && iArr5[0] == -1 && iArr5[2] == -1 && iArr5[3] == -1) ? iMax8 : Math.max(iMax8, Math.max(iArr5[3], Math.max(iArr5[0], Math.max(i38, iArr5[2]))) + Math.max(iArr6[3], Math.max(iArr6[0], Math.max(iArr6[1], iArr6[2]))));
            i12 = iCombineMeasuredStates2;
            iMax2 = iMax5;
        } else {
            iMax2 = Math.max(iMax5, iMax6);
            if (z15 && i9 != 1073741824) {
                for (int i39 = 0; i39 < virtualChildCount; i39++) {
                    View viewS4 = s(i39);
                    if (viewS4 != null && viewS4.getVisibility() != 8 && ((LinearLayout.LayoutParams) ((a) viewS4.getLayoutParams())).weight > 0.0f) {
                        viewS4.measure(View.MeasureSpec.makeMeasureSpec(iMax4, 1073741824), View.MeasureSpec.makeMeasureSpec(viewS4.getMeasuredHeight(), 1073741824));
                    }
                }
            }
            i10 = iResolveSizeAndState;
            i12 = i28;
            iMax = i8;
            i11 = -16777216;
        }
        if (!z12 && mode2 != 1073741824) {
            iMax = iMax2;
        }
        setMeasuredDimension(i10 | (i12 & i11), View.resolveSizeAndState(Math.max(iMax + getPaddingTop() + getPaddingBottom(), getSuggestedMinimumHeight()), i6, i12 << 16));
        if (z11) {
            k(virtualChildCount, i5);
        }
    }

    int y(int i5) {
        return 0;
    }

    /* JADX WARN: Code duplicated, block: B:64:0x0158 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:66:0x015b  */
    /* JADX WARN: Code duplicated, block: B:68:0x0162 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:70:0x0165  */
    void z(int i5, int i6) {
        int i7;
        int iMax;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        boolean z4;
        int iMax2;
        View view;
        int iMax3;
        boolean z5;
        int iMax4;
        int i17;
        this.f6718f = 0;
        int virtualChildCount = getVirtualChildCount();
        int mode = View.MeasureSpec.getMode(i5);
        int mode2 = View.MeasureSpec.getMode(i6);
        int i18 = this.f6714b;
        boolean z6 = this.f6720h;
        int iP = 0;
        int i19 = 0;
        int i20 = 0;
        int i21 = 0;
        int i22 = 0;
        int iMax5 = 0;
        boolean z7 = false;
        boolean z8 = false;
        float f5 = 0.0f;
        boolean z9 = true;
        while (true) {
            int i23 = 8;
            if (iP >= virtualChildCount) {
                float f6 = f5;
                int i24 = i19;
                int i25 = virtualChildCount;
                int i26 = mode2;
                boolean z10 = z6;
                int i27 = i20;
                int iMax6 = i21;
                int iCombineMeasuredStates = i22;
                if (this.f6718f > 0) {
                    i7 = i25;
                    if (t(i7)) {
                        this.f6718f += this.f6725m;
                    }
                } else {
                    i7 = i25;
                }
                int i28 = i26;
                if (z10 && (i28 == Integer.MIN_VALUE || i28 == 0)) {
                    this.f6718f = 0;
                    int iP2 = 0;
                    while (iP2 < i7) {
                        View viewS = s(iP2);
                        if (viewS == null) {
                            this.f6718f += y(iP2);
                        } else if (viewS.getVisibility() == i23) {
                            iP2 += p(viewS, iP2);
                        } else {
                            a aVar = (a) viewS.getLayoutParams();
                            int i29 = this.f6718f;
                            this.f6718f = Math.max(i29, i29 + i27 + ((LinearLayout.LayoutParams) aVar).topMargin + ((LinearLayout.LayoutParams) aVar).bottomMargin + r(viewS));
                        }
                        iP2++;
                        i23 = 8;
                    }
                }
                int paddingTop = this.f6718f + getPaddingTop() + getPaddingBottom();
                this.f6718f = paddingTop;
                int iResolveSizeAndState = View.resolveSizeAndState(Math.max(paddingTop, getSuggestedMinimumHeight()), i6, 0);
                int i30 = (16777215 & iResolveSizeAndState) - this.f6718f;
                if (z7 || (i30 != 0 && f6 > 0.0f)) {
                    float f7 = this.f6719g;
                    if (f7 <= 0.0f) {
                        f7 = f6;
                    }
                    this.f6718f = 0;
                    float f8 = f7;
                    int i31 = i30;
                    int i32 = 0;
                    while (i32 < i7) {
                        View viewS2 = s(i32);
                        if (viewS2.getVisibility() == 8) {
                            i28 = i28;
                            i32 = i32;
                        } else {
                            a aVar2 = (a) viewS2.getLayoutParams();
                            float f9 = ((LinearLayout.LayoutParams) aVar2).weight;
                            if (f9 > 0.0f) {
                                int i33 = (int) ((i31 * f9) / f8);
                                f8 -= f9;
                                i31 -= i33;
                                int childMeasureSpec = ViewGroup.getChildMeasureSpec(i5, getPaddingLeft() + getPaddingRight() + ((LinearLayout.LayoutParams) aVar2).leftMargin + ((LinearLayout.LayoutParams) aVar2).rightMargin, ((LinearLayout.LayoutParams) aVar2).width);
                                if (((LinearLayout.LayoutParams) aVar2).height == 0) {
                                    i9 = 1073741824;
                                    if (i28 == 1073741824) {
                                        viewS2.measure(childMeasureSpec, View.MeasureSpec.makeMeasureSpec(i33 > 0 ? i33 : 0, 1073741824));
                                    }
                                    iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, viewS2.getMeasuredState() & (-256));
                                } else {
                                    i9 = 1073741824;
                                }
                                int measuredHeight = viewS2.getMeasuredHeight() + i33;
                                if (measuredHeight < 0) {
                                    measuredHeight = 0;
                                }
                                viewS2.measure(childMeasureSpec, View.MeasureSpec.makeMeasureSpec(measuredHeight, i9));
                                iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, viewS2.getMeasuredState() & (-256));
                            } else {
                                i28 = i28;
                            }
                            int i34 = ((LinearLayout.LayoutParams) aVar2).leftMargin + ((LinearLayout.LayoutParams) aVar2).rightMargin;
                            int measuredWidth = viewS2.getMeasuredWidth() + i34;
                            iMax6 = Math.max(iMax6, measuredWidth);
                            if (mode != 1073741824) {
                                i8 = -1;
                                if (((LinearLayout.LayoutParams) aVar2).width == -1) {
                                    measuredWidth = i34;
                                }
                            } else {
                                i8 = -1;
                            }
                            int iMax7 = Math.max(iMax5, measuredWidth);
                            boolean z11 = z9 && ((LinearLayout.LayoutParams) aVar2).width == i8;
                            int i35 = this.f6718f;
                            this.f6718f = Math.max(i35, i35 + viewS2.getMeasuredHeight() + ((LinearLayout.LayoutParams) aVar2).topMargin + ((LinearLayout.LayoutParams) aVar2).bottomMargin + r(viewS2));
                            iMax5 = iMax7;
                            z9 = z11;
                        }
                        i32++;
                        i28 = i28;
                    }
                    this.f6718f += getPaddingTop() + getPaddingBottom();
                    iMax = iMax5;
                } else {
                    iMax = Math.max(iMax5, i24);
                    if (z10 && i28 != 1073741824) {
                        for (int i36 = 0; i36 < i7; i36++) {
                            View viewS3 = s(i36);
                            if (viewS3 != null && viewS3.getVisibility() != 8 && ((LinearLayout.LayoutParams) ((a) viewS3.getLayoutParams())).weight > 0.0f) {
                                viewS3.measure(View.MeasureSpec.makeMeasureSpec(viewS3.getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(i27, 1073741824));
                            }
                        }
                    }
                }
                if (!z9 && mode != 1073741824) {
                    iMax6 = iMax;
                }
                setMeasuredDimension(View.resolveSizeAndState(Math.max(iMax6 + getPaddingLeft() + getPaddingRight(), getSuggestedMinimumWidth()), i5, iCombineMeasuredStates), iResolveSizeAndState);
                if (z8) {
                    l(i7, i6);
                    return;
                }
                return;
            }
            float f10 = f5;
            View viewS4 = s(iP);
            if (viewS4 == null) {
                this.f6718f += y(iP);
            } else {
                if (viewS4.getVisibility() == 8) {
                    iP += p(viewS4, iP);
                } else {
                    if (t(iP)) {
                        this.f6718f += this.f6725m;
                    }
                    a aVar3 = (a) viewS4.getLayoutParams();
                    float f11 = ((LinearLayout.LayoutParams) aVar3).weight;
                    float f12 = f10 + f11;
                    if (mode2 == 1073741824 && ((LinearLayout.LayoutParams) aVar3).height == 0 && f11 > 0.0f) {
                        int i37 = this.f6718f;
                        this.f6718f = Math.max(i37, ((LinearLayout.LayoutParams) aVar3).topMargin + i37 + ((LinearLayout.LayoutParams) aVar3).bottomMargin);
                        iMax2 = i19;
                        iMax3 = i20;
                        i13 = virtualChildCount;
                        i14 = mode2;
                        z7 = true;
                        view = viewS4;
                        i16 = i21;
                        i15 = i22;
                        z4 = z6;
                    } else {
                        if (((LinearLayout.LayoutParams) aVar3).height != 0 || f11 <= 0.0f) {
                            i10 = Integer.MIN_VALUE;
                        } else {
                            ((LinearLayout.LayoutParams) aVar3).height = -2;
                            i10 = 0;
                        }
                        if (f12 == 0.0f) {
                            int i38 = i22;
                            i12 = this.f6718f;
                            i11 = i38;
                        } else {
                            i11 = i22;
                            i12 = 0;
                        }
                        int i39 = i20;
                        i13 = virtualChildCount;
                        i14 = mode2;
                        i15 = i11;
                        i16 = i21;
                        z4 = z6;
                        iMax2 = i19;
                        w(viewS4, iP, i5, 0, i6, i12);
                        view = viewS4;
                        if (i10 != Integer.MIN_VALUE) {
                            ((LinearLayout.LayoutParams) aVar3).height = i10;
                        }
                        int measuredHeight2 = view.getMeasuredHeight();
                        int i40 = this.f6718f;
                        this.f6718f = Math.max(i40, i40 + measuredHeight2 + ((LinearLayout.LayoutParams) aVar3).topMargin + ((LinearLayout.LayoutParams) aVar3).bottomMargin + r(view));
                        iMax3 = z4 ? Math.max(measuredHeight2, i39) : i39;
                    }
                    if (i18 >= 0 && i18 == iP + 1) {
                        this.f6715c = this.f6718f;
                    }
                    if (iP < i18 && ((LinearLayout.LayoutParams) aVar3).weight > 0.0f) {
                        throw new RuntimeException("A child of LinearLayout with index less than mBaselineAlignedChildIndex has weight > 0, which won't work.  Either remove the weight, or don't set mBaselineAlignedChildIndex.");
                    }
                    if (mode == 1073741824 || ((LinearLayout.LayoutParams) aVar3).width != -1) {
                        z5 = false;
                    } else {
                        z5 = true;
                        z8 = true;
                    }
                    int i41 = ((LinearLayout.LayoutParams) aVar3).leftMargin + ((LinearLayout.LayoutParams) aVar3).rightMargin;
                    int measuredWidth2 = view.getMeasuredWidth() + i41;
                    iMax4 = Math.max(i16, measuredWidth2);
                    int i42 = iMax3;
                    int iCombineMeasuredStates2 = View.combineMeasuredStates(i15, view.getMeasuredState());
                    if (z9) {
                        i17 = iCombineMeasuredStates2;
                        z9 = ((LinearLayout.LayoutParams) aVar3).width == -1;
                        if (((LinearLayout.LayoutParams) aVar3).weight > 0.0f) {
                            if (!z5) {
                                i41 = measuredWidth2;
                            }
                            iMax2 = Math.max(iMax2, i41);
                        } else {
                            if (!z5) {
                                i41 = measuredWidth2;
                            }
                            iMax5 = Math.max(iMax5, i41);
                        }
                        iP += p(view, iP);
                        f5 = f12;
                        i20 = i42;
                        i22 = i17;
                    } else {
                        i17 = iCombineMeasuredStates2;
                    }
                    if (((LinearLayout.LayoutParams) aVar3).weight > 0.0f) {
                        if (!z5) {
                            i41 = measuredWidth2;
                        }
                        iMax2 = Math.max(iMax2, i41);
                    } else {
                        if (!z5) {
                            i41 = measuredWidth2;
                        }
                        iMax5 = Math.max(iMax5, i41);
                    }
                    iP += p(view, iP);
                    f5 = f12;
                    i20 = i42;
                    i22 = i17;
                }
                iP++;
                i21 = iMax4;
                i19 = iMax2;
                z6 = z4;
                mode2 = i14;
                virtualChildCount = i13;
            }
            iMax2 = i19;
            i13 = virtualChildCount;
            i14 = mode2;
            z4 = z6;
            f5 = f10;
            iMax4 = i21;
            iP++;
            i21 = iMax4;
            i19 = iMax2;
            z6 = z4;
            mode2 = i14;
            virtualChildCount = i13;
        }
    }

    public LinearLayoutCompat(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public LinearLayoutCompat(Context context, AttributeSet attributeSet, int i5) {
        super(context, attributeSet, i5);
        this.f6713a = true;
        this.f6714b = -1;
        this.f6715c = 0;
        this.f6717e = 8388659;
        Y yV = Y.v(context, attributeSet, R$styleable.LinearLayoutCompat, i5, 0);
        Ta.Q.i0(this, context, R$styleable.LinearLayoutCompat, attributeSet, yV.r(), i5, 0);
        int iK = yV.k(R$styleable.LinearLayoutCompat_android_orientation, -1);
        if (iK >= 0) {
            setOrientation(iK);
        }
        int iK2 = yV.k(R$styleable.LinearLayoutCompat_android_gravity, -1);
        if (iK2 >= 0) {
            setGravity(iK2);
        }
        boolean zA = yV.a(R$styleable.LinearLayoutCompat_android_baselineAligned, true);
        if (!zA) {
            setBaselineAligned(zA);
        }
        this.f6719g = yV.i(R$styleable.LinearLayoutCompat_android_weightSum, -1.0f);
        this.f6714b = yV.k(R$styleable.LinearLayoutCompat_android_baselineAlignedChildIndex, -1);
        this.f6720h = yV.a(R$styleable.LinearLayoutCompat_measureWithLargestChild, false);
        setDividerDrawable(yV.g(R$styleable.LinearLayoutCompat_divider));
        this.f6726n = yV.k(R$styleable.LinearLayoutCompat_showDividers, 0);
        this.f6727o = yV.f(R$styleable.LinearLayoutCompat_dividerPadding, 0);
        yV.w();
    }
}
