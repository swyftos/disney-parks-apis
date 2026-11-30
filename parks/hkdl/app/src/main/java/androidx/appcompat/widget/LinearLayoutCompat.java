package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.LinearLayout;
import androidx.core.view.q0;
import com.baidu.location.LocationConst;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public class LinearLayoutCompat extends ViewGroup {
    private static final String ACCESSIBILITY_CLASS_NAME = "androidx.appcompat.widget.LinearLayoutCompat";
    public static final int HORIZONTAL = 0;
    private static final int INDEX_BOTTOM = 2;
    private static final int INDEX_CENTER_VERTICAL = 0;
    private static final int INDEX_FILL = 3;
    private static final int INDEX_TOP = 1;
    public static final int SHOW_DIVIDER_BEGINNING = 1;
    public static final int SHOW_DIVIDER_END = 4;
    public static final int SHOW_DIVIDER_MIDDLE = 2;
    public static final int SHOW_DIVIDER_NONE = 0;
    public static final int VERTICAL = 1;
    private static final int VERTICAL_GRAVITY_COUNT = 4;
    private boolean mBaselineAligned;
    private int mBaselineAlignedChildIndex;
    private int mBaselineChildTop;
    private Drawable mDivider;
    private int mDividerHeight;
    private int mDividerPadding;
    private int mDividerWidth;
    private int mGravity;
    private int[] mMaxAscent;
    private int[] mMaxDescent;
    private int mOrientation;
    private int mShowDividers;
    private int mTotalLength;
    private boolean mUseLargestChild;
    private float mWeightSum;

    public static class a extends LinearLayout.LayoutParams {
        public a(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        public a(int i6, int i7) {
            super(i6, i7);
        }

        public a(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
        }

        public a(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
        }
    }

    public LinearLayoutCompat(Context context) {
        this(context, null);
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0036  */
    private void forceUniformHeight(int i6, int i7) {
        LinearLayoutCompat linearLayoutCompat;
        int i8;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 1073741824);
        int i9 = 0;
        while (i9 < i6) {
            View virtualChildAt = this.getVirtualChildAt(i9);
            if (virtualChildAt.getVisibility() != 8) {
                a aVar = (a) virtualChildAt.getLayoutParams();
                if (((LinearLayout.LayoutParams) aVar).height == -1) {
                    int i10 = ((LinearLayout.LayoutParams) aVar).width;
                    ((LinearLayout.LayoutParams) aVar).width = virtualChildAt.getMeasuredWidth();
                    linearLayoutCompat = this;
                    i8 = i7;
                    linearLayoutCompat.measureChildWithMargins(virtualChildAt, i8, 0, iMakeMeasureSpec, 0);
                    ((LinearLayout.LayoutParams) aVar).width = i10;
                } else {
                    linearLayoutCompat = this;
                    i8 = i7;
                }
            } else {
                linearLayoutCompat = this;
                i8 = i7;
            }
            i9++;
            this = linearLayoutCompat;
            i7 = i8;
        }
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0036  */
    private void forceUniformWidth(int i6, int i7) {
        LinearLayoutCompat linearLayoutCompat;
        int i8;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 1073741824);
        int i9 = 0;
        while (i9 < i6) {
            View virtualChildAt = this.getVirtualChildAt(i9);
            if (virtualChildAt.getVisibility() != 8) {
                a aVar = (a) virtualChildAt.getLayoutParams();
                if (((LinearLayout.LayoutParams) aVar).width == -1) {
                    int i10 = ((LinearLayout.LayoutParams) aVar).height;
                    ((LinearLayout.LayoutParams) aVar).height = virtualChildAt.getMeasuredHeight();
                    linearLayoutCompat = this;
                    i8 = i7;
                    linearLayoutCompat.measureChildWithMargins(virtualChildAt, iMakeMeasureSpec, 0, i8, 0);
                    ((LinearLayout.LayoutParams) aVar).height = i10;
                } else {
                    linearLayoutCompat = this;
                    i8 = i7;
                }
            } else {
                linearLayoutCompat = this;
                i8 = i7;
            }
            i9++;
            this = linearLayoutCompat;
            i7 = i8;
        }
    }

    private void setChildFrame(View view, int i6, int i7, int i8, int i9) {
        view.layout(i6, i7, i8 + i6, i9 + i7);
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof a;
    }

    void drawDividersHorizontal(Canvas canvas) {
        int right;
        int left;
        int i6;
        int virtualChildCount = getVirtualChildCount();
        boolean zB = o0.b(this);
        for (int i7 = 0; i7 < virtualChildCount; i7++) {
            View virtualChildAt = getVirtualChildAt(i7);
            if (virtualChildAt != null && virtualChildAt.getVisibility() != 8 && hasDividerBeforeChildAt(i7)) {
                a aVar = (a) virtualChildAt.getLayoutParams();
                drawVerticalDivider(canvas, zB ? virtualChildAt.getRight() + ((LinearLayout.LayoutParams) aVar).rightMargin : (virtualChildAt.getLeft() - ((LinearLayout.LayoutParams) aVar).leftMargin) - this.mDividerWidth);
            }
        }
        if (hasDividerBeforeChildAt(virtualChildCount)) {
            View virtualChildAt2 = getVirtualChildAt(virtualChildCount - 1);
            if (virtualChildAt2 != null) {
                a aVar2 = (a) virtualChildAt2.getLayoutParams();
                if (zB) {
                    left = virtualChildAt2.getLeft() - ((LinearLayout.LayoutParams) aVar2).leftMargin;
                    i6 = this.mDividerWidth;
                    right = left - i6;
                } else {
                    right = virtualChildAt2.getRight() + ((LinearLayout.LayoutParams) aVar2).rightMargin;
                }
            } else if (zB) {
                right = getPaddingLeft();
            } else {
                left = getWidth() - getPaddingRight();
                i6 = this.mDividerWidth;
                right = left - i6;
            }
            drawVerticalDivider(canvas, right);
        }
    }

    void drawDividersVertical(Canvas canvas) {
        int virtualChildCount = getVirtualChildCount();
        for (int i6 = 0; i6 < virtualChildCount; i6++) {
            View virtualChildAt = getVirtualChildAt(i6);
            if (virtualChildAt != null && virtualChildAt.getVisibility() != 8 && hasDividerBeforeChildAt(i6)) {
                drawHorizontalDivider(canvas, (virtualChildAt.getTop() - ((LinearLayout.LayoutParams) ((a) virtualChildAt.getLayoutParams())).topMargin) - this.mDividerHeight);
            }
        }
        if (hasDividerBeforeChildAt(virtualChildCount)) {
            View virtualChildAt2 = getVirtualChildAt(virtualChildCount - 1);
            drawHorizontalDivider(canvas, virtualChildAt2 == null ? (getHeight() - getPaddingBottom()) - this.mDividerHeight : virtualChildAt2.getBottom() + ((LinearLayout.LayoutParams) ((a) virtualChildAt2.getLayoutParams())).bottomMargin);
        }
    }

    void drawHorizontalDivider(Canvas canvas, int i6) {
        this.mDivider.setBounds(getPaddingLeft() + this.mDividerPadding, i6, (getWidth() - getPaddingRight()) - this.mDividerPadding, this.mDividerHeight + i6);
        this.mDivider.draw(canvas);
    }

    void drawVerticalDivider(Canvas canvas, int i6) {
        this.mDivider.setBounds(i6, getPaddingTop() + this.mDividerPadding, this.mDividerWidth + i6, (getHeight() - getPaddingBottom()) - this.mDividerPadding);
        this.mDivider.draw(canvas);
    }

    @Override // android.view.View
    public int getBaseline() {
        int i6;
        if (this.mBaselineAlignedChildIndex < 0) {
            return super.getBaseline();
        }
        int childCount = getChildCount();
        int i7 = this.mBaselineAlignedChildIndex;
        if (childCount <= i7) {
            throw new RuntimeException("mBaselineAlignedChildIndex of LinearLayout set to an index that is out of bounds.");
        }
        View childAt = getChildAt(i7);
        int baseline = childAt.getBaseline();
        if (baseline == -1) {
            if (this.mBaselineAlignedChildIndex == 0) {
                return -1;
            }
            throw new RuntimeException("mBaselineAlignedChildIndex of LinearLayout points to a View that doesn't know how to get its baseline.");
        }
        int bottom = this.mBaselineChildTop;
        if (this.mOrientation == 1 && (i6 = this.mGravity & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) != 48) {
            if (i6 == 16) {
                bottom += ((((getBottom() - getTop()) - getPaddingTop()) - getPaddingBottom()) - this.mTotalLength) / 2;
            } else if (i6 == 80) {
                bottom = ((getBottom() - getTop()) - getPaddingBottom()) - this.mTotalLength;
            }
        }
        return bottom + ((LinearLayout.LayoutParams) ((a) childAt.getLayoutParams())).topMargin + baseline;
    }

    public int getBaselineAlignedChildIndex() {
        return this.mBaselineAlignedChildIndex;
    }

    int getChildrenSkipCount(View view, int i6) {
        return 0;
    }

    public Drawable getDividerDrawable() {
        return this.mDivider;
    }

    public int getDividerPadding() {
        return this.mDividerPadding;
    }

    public int getDividerWidth() {
        return this.mDividerWidth;
    }

    public int getGravity() {
        return this.mGravity;
    }

    int getLocationOffset(View view) {
        return 0;
    }

    int getNextLocationOffset(View view) {
        return 0;
    }

    public int getOrientation() {
        return this.mOrientation;
    }

    public int getShowDividers() {
        return this.mShowDividers;
    }

    View getVirtualChildAt(int i6) {
        return getChildAt(i6);
    }

    int getVirtualChildCount() {
        return getChildCount();
    }

    public float getWeightSum() {
        return this.mWeightSum;
    }

    protected boolean hasDividerBeforeChildAt(int i6) {
        if (i6 == 0) {
            return (this.mShowDividers & 1) != 0;
        }
        if (i6 == getChildCount()) {
            return (this.mShowDividers & 4) != 0;
        }
        if ((this.mShowDividers & 2) != 0) {
            for (int i7 = i6 - 1; i7 >= 0; i7--) {
                if (getChildAt(i7).getVisibility() != 8) {
                    return true;
                }
            }
        }
        return false;
    }

    public boolean isBaselineAligned() {
        return this.mBaselineAligned;
    }

    public boolean isMeasureWithLargestChildEnabled() {
        return this.mUseLargestChild;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:32:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:34:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:36:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:37:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:39:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:41:0x00df  */
    /* JADX WARN: Code duplicated, block: B:43:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:44:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:47:0x0100  */
    /* JADX WARN: Code duplicated, block: B:48:0x0105  */
    void layoutHorizontal(int i6, int i7, int i8, int i9) {
        int paddingLeft;
        int i10;
        int i11;
        char c7;
        char c8;
        int i12;
        int childrenSkipCount;
        int i13;
        int baseline;
        int i14;
        int i15;
        int i16;
        int measuredHeight;
        int i17;
        boolean zB = o0.b(this);
        int paddingTop = getPaddingTop();
        int i18 = i9 - i7;
        int paddingBottom = i18 - getPaddingBottom();
        int paddingBottom2 = (i18 - paddingTop) - getPaddingBottom();
        int virtualChildCount = getVirtualChildCount();
        int i19 = this.mGravity;
        int i20 = i19 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA;
        boolean z6 = this.mBaselineAligned;
        int[] iArr = this.mMaxAscent;
        int[] iArr2 = this.mMaxDescent;
        int iB = androidx.core.view.m.b(8388615 & i19, getLayoutDirection());
        char c9 = 2;
        char c10 = 1;
        if (iB != 1) {
            paddingLeft = iB != 5 ? getPaddingLeft() : ((getPaddingLeft() + i8) - i6) - this.mTotalLength;
        } else {
            paddingLeft = getPaddingLeft() + (((i8 - i6) - this.mTotalLength) / 2);
        }
        if (zB) {
            i10 = virtualChildCount - 1;
            i11 = -1;
        } else {
            i10 = 0;
            i11 = 1;
        }
        int i21 = 0;
        while (i21 < virtualChildCount) {
            int i22 = i10 + (i11 * i21);
            int i23 = i21;
            View virtualChildAt = getVirtualChildAt(i22);
            if (virtualChildAt == null) {
                paddingLeft += measureNullChild(i22);
                childrenSkipCount = i23;
                i12 = paddingTop;
                c7 = c9;
                c8 = c10;
            } else {
                c7 = c9;
                c8 = c10;
                if (virtualChildAt.getVisibility() != 8) {
                    int measuredWidth = virtualChildAt.getMeasuredWidth();
                    int measuredHeight2 = virtualChildAt.getMeasuredHeight();
                    a aVar = (a) virtualChildAt.getLayoutParams();
                    int i24 = paddingLeft;
                    if (z6) {
                        i13 = measuredHeight2;
                        baseline = ((LinearLayout.LayoutParams) aVar).height != -1 ? virtualChildAt.getBaseline() : -1;
                        i14 = ((LinearLayout.LayoutParams) aVar).gravity;
                        if (i14 < 0) {
                            i14 = i20;
                        }
                        i15 = i14 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA;
                        i12 = paddingTop;
                        if (i15 != 16) {
                            if (i15 != 48) {
                                i16 = i12 + ((LinearLayout.LayoutParams) aVar).topMargin;
                                if (baseline != -1) {
                                    i16 += iArr[c8] - baseline;
                                }
                            } else if (i15 != 80) {
                                i16 = i12;
                            } else {
                                i16 = (paddingBottom - i13) - ((LinearLayout.LayoutParams) aVar).bottomMargin;
                                if (baseline != -1) {
                                    measuredHeight = iArr2[c7] - (virtualChildAt.getMeasuredHeight() - baseline);
                                }
                            }
                            if (hasDividerBeforeChildAt(i22)) {
                                i17 = i24 + this.mDividerWidth;
                            } else {
                                i17 = i24;
                            }
                            int i25 = ((LinearLayout.LayoutParams) aVar).leftMargin + i17;
                            setChildFrame(virtualChildAt, getLocationOffset(virtualChildAt) + i25, i16, measuredWidth, i13);
                            int nextLocationOffset = i25 + ((LinearLayout.LayoutParams) aVar).rightMargin + measuredWidth + getNextLocationOffset(virtualChildAt);
                            childrenSkipCount = getChildrenSkipCount(virtualChildAt, i22) + i23;
                            paddingLeft = nextLocationOffset;
                        } else {
                            i16 = i12 + ((paddingBottom2 - i13) / 2) + ((LinearLayout.LayoutParams) aVar).topMargin;
                            measuredHeight = ((LinearLayout.LayoutParams) aVar).bottomMargin;
                        }
                        i16 -= measuredHeight;
                        if (hasDividerBeforeChildAt(i22)) {
                            i17 = i24 + this.mDividerWidth;
                        } else {
                            i17 = i24;
                        }
                        int i26 = ((LinearLayout.LayoutParams) aVar).leftMargin + i17;
                        setChildFrame(virtualChildAt, getLocationOffset(virtualChildAt) + i26, i16, measuredWidth, i13);
                        int nextLocationOffset2 = i26 + ((LinearLayout.LayoutParams) aVar).rightMargin + measuredWidth + getNextLocationOffset(virtualChildAt);
                        childrenSkipCount = getChildrenSkipCount(virtualChildAt, i22) + i23;
                        paddingLeft = nextLocationOffset2;
                    } else {
                        i13 = measuredHeight2;
                    }
                    i14 = ((LinearLayout.LayoutParams) aVar).gravity;
                    if (i14 < 0) {
                        i14 = i20;
                    }
                    i15 = i14 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA;
                    i12 = paddingTop;
                    if (i15 != 16) {
                        if (i15 != 48) {
                            i16 = i12 + ((LinearLayout.LayoutParams) aVar).topMargin;
                            if (baseline != -1) {
                                i16 += iArr[c8] - baseline;
                            }
                        } else if (i15 != 80) {
                            i16 = i12;
                        } else {
                            i16 = (paddingBottom - i13) - ((LinearLayout.LayoutParams) aVar).bottomMargin;
                            if (baseline != -1) {
                                measuredHeight = iArr2[c7] - (virtualChildAt.getMeasuredHeight() - baseline);
                            }
                        }
                        if (hasDividerBeforeChildAt(i22)) {
                            i17 = i24 + this.mDividerWidth;
                        } else {
                            i17 = i24;
                        }
                        int i27 = ((LinearLayout.LayoutParams) aVar).leftMargin + i17;
                        setChildFrame(virtualChildAt, getLocationOffset(virtualChildAt) + i27, i16, measuredWidth, i13);
                        int nextLocationOffset3 = i27 + ((LinearLayout.LayoutParams) aVar).rightMargin + measuredWidth + getNextLocationOffset(virtualChildAt);
                        childrenSkipCount = getChildrenSkipCount(virtualChildAt, i22) + i23;
                        paddingLeft = nextLocationOffset3;
                    } else {
                        i16 = i12 + ((paddingBottom2 - i13) / 2) + ((LinearLayout.LayoutParams) aVar).topMargin;
                        measuredHeight = ((LinearLayout.LayoutParams) aVar).bottomMargin;
                    }
                    i16 -= measuredHeight;
                    if (hasDividerBeforeChildAt(i22)) {
                        i17 = i24 + this.mDividerWidth;
                    } else {
                        i17 = i24;
                    }
                    int i28 = ((LinearLayout.LayoutParams) aVar).leftMargin + i17;
                    setChildFrame(virtualChildAt, getLocationOffset(virtualChildAt) + i28, i16, measuredWidth, i13);
                    int nextLocationOffset4 = i28 + ((LinearLayout.LayoutParams) aVar).rightMargin + measuredWidth + getNextLocationOffset(virtualChildAt);
                    childrenSkipCount = getChildrenSkipCount(virtualChildAt, i22) + i23;
                    paddingLeft = nextLocationOffset4;
                } else {
                    i12 = paddingTop;
                    childrenSkipCount = i23;
                }
            }
            i21 = childrenSkipCount + 1;
            c9 = c7;
            c10 = c8;
            paddingTop = i12;
        }
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0099  */
    void layoutVertical(int i6, int i7, int i8, int i9) {
        int paddingTop;
        int i10;
        int i11;
        int i12;
        LinearLayoutCompat linearLayoutCompat;
        int paddingLeft = getPaddingLeft();
        int i13 = i8 - i6;
        int paddingRight = i13 - getPaddingRight();
        int paddingRight2 = (i13 - paddingLeft) - getPaddingRight();
        int virtualChildCount = getVirtualChildCount();
        int i14 = this.mGravity;
        int i15 = i14 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA;
        int i16 = i14 & 8388615;
        if (i15 != 16) {
            paddingTop = i15 != 80 ? getPaddingTop() : ((getPaddingTop() + i9) - i7) - this.mTotalLength;
        } else {
            paddingTop = getPaddingTop() + (((i9 - i7) - this.mTotalLength) / 2);
        }
        int childrenSkipCount = 0;
        while (childrenSkipCount < virtualChildCount) {
            View virtualChildAt = this.getVirtualChildAt(childrenSkipCount);
            if (virtualChildAt == null) {
                paddingTop += this.measureNullChild(childrenSkipCount);
            } else {
                if (virtualChildAt.getVisibility() != 8) {
                    int measuredWidth = virtualChildAt.getMeasuredWidth();
                    int measuredHeight = virtualChildAt.getMeasuredHeight();
                    a aVar = (a) virtualChildAt.getLayoutParams();
                    int i17 = ((LinearLayout.LayoutParams) aVar).gravity;
                    if (i17 < 0) {
                        i17 = i16;
                    }
                    int iB = androidx.core.view.m.b(i17, this.getLayoutDirection()) & 7;
                    if (iB != 1) {
                        if (iB != 5) {
                            i12 = ((LinearLayout.LayoutParams) aVar).leftMargin + paddingLeft;
                        } else {
                            i10 = paddingRight - measuredWidth;
                            i11 = ((LinearLayout.LayoutParams) aVar).rightMargin;
                        }
                        int i18 = i12;
                        if (this.hasDividerBeforeChildAt(childrenSkipCount)) {
                            paddingTop += this.mDividerHeight;
                        }
                        int i19 = paddingTop + ((LinearLayout.LayoutParams) aVar).topMargin;
                        linearLayoutCompat = this;
                        linearLayoutCompat.setChildFrame(virtualChildAt, i18, i19 + this.getLocationOffset(virtualChildAt), measuredWidth, measuredHeight);
                        paddingTop = i19 + measuredHeight + ((LinearLayout.LayoutParams) aVar).bottomMargin + linearLayoutCompat.getNextLocationOffset(virtualChildAt);
                        childrenSkipCount += linearLayoutCompat.getChildrenSkipCount(virtualChildAt, childrenSkipCount);
                    } else {
                        i10 = ((paddingRight2 - measuredWidth) / 2) + paddingLeft + ((LinearLayout.LayoutParams) aVar).leftMargin;
                        i11 = ((LinearLayout.LayoutParams) aVar).rightMargin;
                    }
                    i12 = i10 - i11;
                    int i110 = i12;
                    if (this.hasDividerBeforeChildAt(childrenSkipCount)) {
                        paddingTop += this.mDividerHeight;
                    }
                    int i111 = paddingTop + ((LinearLayout.LayoutParams) aVar).topMargin;
                    linearLayoutCompat = this;
                    linearLayoutCompat.setChildFrame(virtualChildAt, i110, i111 + this.getLocationOffset(virtualChildAt), measuredWidth, measuredHeight);
                    paddingTop = i111 + measuredHeight + ((LinearLayout.LayoutParams) aVar).bottomMargin + linearLayoutCompat.getNextLocationOffset(virtualChildAt);
                    childrenSkipCount += linearLayoutCompat.getChildrenSkipCount(virtualChildAt, childrenSkipCount);
                }
                childrenSkipCount++;
                this = linearLayoutCompat;
            }
            linearLayoutCompat = this;
            childrenSkipCount++;
            this = linearLayoutCompat;
        }
    }

    void measureChildBeforeLayout(View view, int i6, int i7, int i8, int i9, int i10) {
        measureChildWithMargins(view, i7, i8, i9, i10);
    }

    /* JADX WARN: Code duplicated, block: B:203:0x0461  */
    void measureHorizontal(int i6, int i7) {
        int i8;
        int i9;
        float f6;
        int i10;
        int i11;
        int i12;
        int i13;
        int iMax;
        int i14;
        int baseline;
        int i15;
        int i16;
        byte b7;
        int i17;
        int i18;
        int i19;
        boolean z6;
        View view;
        boolean z7;
        int baseline2;
        this.mTotalLength = 0;
        int virtualChildCount = getVirtualChildCount();
        int mode = View.MeasureSpec.getMode(i6);
        int mode2 = View.MeasureSpec.getMode(i7);
        if (this.mMaxAscent == null || this.mMaxDescent == null) {
            this.mMaxAscent = new int[4];
            this.mMaxDescent = new int[4];
        }
        int[] iArr = this.mMaxAscent;
        int[] iArr2 = this.mMaxDescent;
        iArr[3] = -1;
        iArr[2] = -1;
        iArr[1] = -1;
        iArr[0] = -1;
        iArr2[3] = -1;
        iArr2[2] = -1;
        iArr2[1] = -1;
        iArr2[0] = -1;
        boolean z8 = this.mBaselineAligned;
        boolean z9 = this.mUseLargestChild;
        int i20 = 1073741824;
        boolean z10 = mode == 1073741824;
        boolean z11 = z9;
        int childrenSkipCount = 0;
        int i21 = 0;
        int iMax2 = 0;
        boolean z12 = false;
        int iCombineMeasuredStates = 0;
        boolean z13 = false;
        boolean z14 = true;
        float f7 = 0.0f;
        int iMax3 = 0;
        int iMax4 = 0;
        while (true) {
            i8 = i21;
            if (childrenSkipCount >= virtualChildCount) {
                break;
            }
            boolean z15 = z8;
            View virtualChildAt = getVirtualChildAt(childrenSkipCount);
            if (virtualChildAt == null) {
                this.mTotalLength += measureNullChild(childrenSkipCount);
            } else {
                if (virtualChildAt.getVisibility() == 8) {
                    childrenSkipCount += getChildrenSkipCount(virtualChildAt, childrenSkipCount);
                } else {
                    if (hasDividerBeforeChildAt(childrenSkipCount)) {
                        this.mTotalLength += this.mDividerWidth;
                    }
                    a aVar = (a) virtualChildAt.getLayoutParams();
                    float f8 = ((LinearLayout.LayoutParams) aVar).weight;
                    float f9 = f7 + f8;
                    if (mode == i20 && ((LinearLayout.LayoutParams) aVar).width == 0 && f8 > 0.0f) {
                        if (z10) {
                            this.mTotalLength += ((LinearLayout.LayoutParams) aVar).leftMargin + ((LinearLayout.LayoutParams) aVar).rightMargin;
                        } else {
                            int i22 = this.mTotalLength;
                            this.mTotalLength = Math.max(i22, ((LinearLayout.LayoutParams) aVar).leftMargin + i22 + ((LinearLayout.LayoutParams) aVar).rightMargin);
                        }
                        if (z15) {
                            int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
                            virtualChildAt.measure(iMakeMeasureSpec, iMakeMeasureSpec);
                        } else {
                            z12 = true;
                        }
                        i18 = i8;
                        i19 = 1073741824;
                        z6 = z11;
                        view = virtualChildAt;
                    } else {
                        if (((LinearLayout.LayoutParams) aVar).width != 0 || f8 <= 0.0f) {
                            b7 = -2;
                            i17 = Integer.MIN_VALUE;
                        } else {
                            b7 = -2;
                            ((LinearLayout.LayoutParams) aVar).width = -2;
                            i17 = 0;
                        }
                        virtualChildCount = virtualChildCount;
                        mode = mode;
                        iArr = iArr;
                        i18 = i8;
                        i19 = 1073741824;
                        z6 = z11;
                        iArr2 = iArr2;
                        int i23 = i17;
                        measureChildBeforeLayout(virtualChildAt, childrenSkipCount, i6, f9 == 0.0f ? this.mTotalLength : 0, i7, 0);
                        view = virtualChildAt;
                        if (i23 != Integer.MIN_VALUE) {
                            ((LinearLayout.LayoutParams) aVar).width = i23;
                        }
                        int measuredWidth = view.getMeasuredWidth();
                        if (z10) {
                            this.mTotalLength += ((LinearLayout.LayoutParams) aVar).leftMargin + measuredWidth + ((LinearLayout.LayoutParams) aVar).rightMargin + getNextLocationOffset(view);
                        } else {
                            int i24 = this.mTotalLength;
                            this.mTotalLength = Math.max(i24, i24 + measuredWidth + ((LinearLayout.LayoutParams) aVar).leftMargin + ((LinearLayout.LayoutParams) aVar).rightMargin + getNextLocationOffset(view));
                        }
                        if (z6) {
                            iMax2 = Math.max(measuredWidth, iMax2);
                        }
                    }
                    if (mode2 == i19 || ((LinearLayout.LayoutParams) aVar).height != -1) {
                        z7 = false;
                    } else {
                        z7 = true;
                        z13 = true;
                    }
                    int i25 = ((LinearLayout.LayoutParams) aVar).topMargin + ((LinearLayout.LayoutParams) aVar).bottomMargin;
                    int measuredHeight = view.getMeasuredHeight() + i25;
                    iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, view.getMeasuredState());
                    if (z15 && (baseline2 = view.getBaseline()) != -1) {
                        int i26 = ((LinearLayout.LayoutParams) aVar).gravity;
                        if (i26 < 0) {
                            i26 = this.mGravity;
                        }
                        int i27 = (((i26 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) >> 4) & (-2)) >> 1;
                        iArr[i27] = Math.max(iArr[i27], baseline2);
                        iArr2[i27] = Math.max(iArr2[i27], measuredHeight - baseline2);
                    }
                    int iMax5 = Math.max(i18, measuredHeight);
                    z14 = z14 && ((LinearLayout.LayoutParams) aVar).height == -1;
                    if (((LinearLayout.LayoutParams) aVar).weight > 0.0f) {
                        if (!z7) {
                            i25 = measuredHeight;
                        }
                        iMax4 = Math.max(iMax4, i25);
                    } else {
                        if (z7 == 0) {
                            i25 = measuredHeight;
                        }
                        iMax3 = Math.max(iMax3, i25);
                    }
                    childrenSkipCount += getChildrenSkipCount(view, childrenSkipCount);
                    i21 = iMax5;
                    f7 = f9;
                }
                childrenSkipCount++;
                z11 = z6;
                iArr2 = iArr2;
                z8 = z15;
                mode = mode;
                iArr = iArr;
                virtualChildCount = virtualChildCount;
                i20 = 1073741824;
            }
            virtualChildCount = virtualChildCount;
            mode = mode;
            iArr = iArr;
            iArr2 = iArr2;
            i21 = i8;
            z6 = z11;
            childrenSkipCount++;
            z11 = z6;
            iArr2 = iArr2;
            z8 = z15;
            mode = mode;
            iArr = iArr;
            virtualChildCount = virtualChildCount;
            i20 = 1073741824;
        }
        boolean z16 = z8;
        int i28 = virtualChildCount;
        int i29 = mode;
        int[] iArr3 = iArr;
        int[] iArr4 = iArr2;
        int i30 = iCombineMeasuredStates;
        boolean z17 = z11;
        if (this.mTotalLength > 0) {
            i9 = i28;
            if (hasDividerBeforeChildAt(i9)) {
                this.mTotalLength += this.mDividerWidth;
            }
        } else {
            i9 = i28;
        }
        int i31 = iArr3[1];
        int iMax6 = (i31 == -1 && iArr3[0] == -1 && iArr3[2] == -1 && iArr3[3] == -1) ? i8 : Math.max(i8, Math.max(iArr3[3], Math.max(iArr3[0], Math.max(i31, iArr3[2]))) + Math.max(iArr4[3], Math.max(iArr4[0], Math.max(iArr4[1], iArr4[2]))));
        if (z17) {
            i10 = i29;
            if (i10 == Integer.MIN_VALUE || i10 == 0) {
                this.mTotalLength = 0;
                int childrenSkipCount2 = 0;
                while (childrenSkipCount2 < i9) {
                    View virtualChildAt2 = getVirtualChildAt(childrenSkipCount2);
                    if (virtualChildAt2 == null) {
                        this.mTotalLength += measureNullChild(childrenSkipCount2);
                    } else {
                        if (virtualChildAt2.getVisibility() == 8) {
                            childrenSkipCount2 += getChildrenSkipCount(virtualChildAt2, childrenSkipCount2);
                        } else {
                            a aVar2 = (a) virtualChildAt2.getLayoutParams();
                            if (z10) {
                                this.mTotalLength += ((LinearLayout.LayoutParams) aVar2).leftMargin + iMax2 + ((LinearLayout.LayoutParams) aVar2).rightMargin + getNextLocationOffset(virtualChildAt2);
                            } else {
                                f7 = f7;
                                int i32 = this.mTotalLength;
                                this.mTotalLength = Math.max(i32, i32 + iMax2 + ((LinearLayout.LayoutParams) aVar2).leftMargin + ((LinearLayout.LayoutParams) aVar2).rightMargin + getNextLocationOffset(virtualChildAt2));
                            }
                        }
                        childrenSkipCount2++;
                        f7 = f7;
                        iMax6 = iMax6;
                    }
                    childrenSkipCount2++;
                    f7 = f7;
                    iMax6 = iMax6;
                }
            }
            f6 = f7;
        } else {
            f6 = f7;
            i10 = i29;
        }
        int iMax7 = iMax6;
        int paddingLeft = this.mTotalLength + getPaddingLeft() + getPaddingRight();
        this.mTotalLength = paddingLeft;
        int iResolveSizeAndState = View.resolveSizeAndState(Math.max(paddingLeft, getSuggestedMinimumWidth()), i6, 0);
        int i33 = (16777215 & iResolveSizeAndState) - this.mTotalLength;
        if (z12 || (i33 != 0 && f6 > 0.0f)) {
            float f10 = this.mWeightSum;
            if (f10 > 0.0f) {
                f6 = f10;
            }
            iArr3[3] = -1;
            iArr3[2] = -1;
            iArr3[1] = -1;
            iArr3[0] = -1;
            iArr4[3] = -1;
            iArr4[2] = -1;
            iArr4[1] = -1;
            iArr4[0] = -1;
            this.mTotalLength = 0;
            int iCombineMeasuredStates2 = i30;
            int iMax8 = -1;
            int i34 = 0;
            while (i34 < i9) {
                View virtualChildAt3 = getVirtualChildAt(i34);
                if (virtualChildAt3 == null || virtualChildAt3.getVisibility() == 8) {
                    iResolveSizeAndState = iResolveSizeAndState;
                } else {
                    a aVar3 = (a) virtualChildAt3.getLayoutParams();
                    float f11 = ((LinearLayout.LayoutParams) aVar3).weight;
                    if (f11 > 0.0f) {
                        int i35 = (int) ((i33 * f11) / f6);
                        f6 -= f11;
                        i33 -= i35;
                        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i7, getPaddingTop() + getPaddingBottom() + ((LinearLayout.LayoutParams) aVar3).topMargin + ((LinearLayout.LayoutParams) aVar3).bottomMargin, ((LinearLayout.LayoutParams) aVar3).height);
                        if (((LinearLayout.LayoutParams) aVar3).width == 0) {
                            i16 = 1073741824;
                            if (i10 == 1073741824) {
                                if (i35 <= 0) {
                                    i35 = 0;
                                }
                                virtualChildAt3.measure(View.MeasureSpec.makeMeasureSpec(i35, 1073741824), childMeasureSpec);
                            }
                            iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates2, virtualChildAt3.getMeasuredState() & (-16777216));
                        } else {
                            i16 = 1073741824;
                        }
                        int measuredWidth2 = virtualChildAt3.getMeasuredWidth() + i35;
                        if (measuredWidth2 < 0) {
                            measuredWidth2 = 0;
                        }
                        virtualChildAt3.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth2, i16), childMeasureSpec);
                        iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates2, virtualChildAt3.getMeasuredState() & (-16777216));
                    }
                    if (z10) {
                        this.mTotalLength += virtualChildAt3.getMeasuredWidth() + ((LinearLayout.LayoutParams) aVar3).leftMargin + ((LinearLayout.LayoutParams) aVar3).rightMargin + getNextLocationOffset(virtualChildAt3);
                    } else {
                        int i36 = this.mTotalLength;
                        this.mTotalLength = Math.max(i36, virtualChildAt3.getMeasuredWidth() + i36 + ((LinearLayout.LayoutParams) aVar3).leftMargin + ((LinearLayout.LayoutParams) aVar3).rightMargin + getNextLocationOffset(virtualChildAt3));
                    }
                    boolean z18 = mode2 != 1073741824 && ((LinearLayout.LayoutParams) aVar3).height == -1;
                    int i37 = ((LinearLayout.LayoutParams) aVar3).topMargin + ((LinearLayout.LayoutParams) aVar3).bottomMargin;
                    int measuredHeight2 = virtualChildAt3.getMeasuredHeight() + i37;
                    iMax8 = Math.max(iMax8, measuredHeight2);
                    if (!z18) {
                        i37 = measuredHeight2;
                    }
                    int iMax9 = Math.max(iMax3, i37);
                    if (z14) {
                        i14 = -1;
                        boolean z19 = ((LinearLayout.LayoutParams) aVar3).height == -1;
                        if (z16 && (baseline = virtualChildAt3.getBaseline()) != i14) {
                            i15 = ((LinearLayout.LayoutParams) aVar3).gravity;
                            if (i15 < 0) {
                                i15 = this.mGravity;
                            }
                            int i38 = (((i15 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) >> 4) & (-2)) >> 1;
                            iArr3[i38] = Math.max(iArr3[i38], baseline);
                            iArr4[i38] = Math.max(iArr4[i38], measuredHeight2 - baseline);
                        }
                        iMax3 = iMax9;
                        z14 = z19;
                    } else {
                        i14 = -1;
                    }
                    if (z16) {
                        i15 = ((LinearLayout.LayoutParams) aVar3).gravity;
                        if (i15 < 0) {
                            i15 = this.mGravity;
                        }
                        int i39 = (((i15 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) >> 4) & (-2)) >> 1;
                        iArr3[i39] = Math.max(iArr3[i39], baseline);
                        iArr4[i39] = Math.max(iArr4[i39], measuredHeight2 - baseline);
                    }
                    iMax3 = iMax9;
                    z14 = z19;
                }
                i34++;
                iResolveSizeAndState = iResolveSizeAndState;
            }
            i11 = iResolveSizeAndState;
            i12 = -16777216;
            this.mTotalLength += getPaddingLeft() + getPaddingRight();
            int i40 = iArr3[1];
            iMax7 = (i40 == -1 && iArr3[0] == -1 && iArr3[2] == -1 && iArr3[3] == -1) ? iMax8 : Math.max(iMax8, Math.max(iArr3[3], Math.max(iArr3[0], Math.max(i40, iArr3[2]))) + Math.max(iArr4[3], Math.max(iArr4[0], Math.max(iArr4[1], iArr4[2]))));
            i13 = iCombineMeasuredStates2;
            iMax = iMax3;
        } else {
            iMax = Math.max(iMax3, iMax4);
            if (z17 && i10 != 1073741824) {
                for (int i41 = 0; i41 < i9; i41++) {
                    View virtualChildAt4 = getVirtualChildAt(i41);
                    if (virtualChildAt4 != null && virtualChildAt4.getVisibility() != 8 && ((LinearLayout.LayoutParams) ((a) virtualChildAt4.getLayoutParams())).weight > 0.0f) {
                        virtualChildAt4.measure(View.MeasureSpec.makeMeasureSpec(iMax2, 1073741824), View.MeasureSpec.makeMeasureSpec(virtualChildAt4.getMeasuredHeight(), 1073741824));
                    }
                }
            }
            i11 = iResolveSizeAndState;
            i13 = i30;
            i12 = -16777216;
        }
        if (z14 || mode2 == 1073741824) {
            iMax = iMax7;
        }
        setMeasuredDimension(i11 | (i13 & i12), View.resolveSizeAndState(Math.max(iMax + getPaddingTop() + getPaddingBottom(), getSuggestedMinimumHeight()), i7, i13 << 16));
        if (z13) {
            forceUniformHeight(i9, i6);
        }
    }

    int measureNullChild(int i6) {
        return 0;
    }

    /* JADX WARN: Code duplicated, block: B:64:0x0156 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:66:0x0159  */
    /* JADX WARN: Code duplicated, block: B:68:0x0160 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:70:0x0163  */
    void measureVertical(int i6, int i7) {
        int i8;
        int iMax;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        View view;
        boolean z6;
        int iMax2;
        boolean z7;
        int iMax3;
        int i18;
        this.mTotalLength = 0;
        int virtualChildCount = getVirtualChildCount();
        int mode = View.MeasureSpec.getMode(i6);
        int mode2 = View.MeasureSpec.getMode(i7);
        int i19 = this.mBaselineAlignedChildIndex;
        boolean z8 = this.mUseLargestChild;
        int childrenSkipCount = 0;
        int i20 = 0;
        int iMax4 = 0;
        int i21 = 0;
        int i22 = 0;
        int iMax5 = 0;
        boolean z9 = false;
        boolean z10 = false;
        float f6 = 0.0f;
        boolean z11 = true;
        while (true) {
            int i23 = 8;
            if (childrenSkipCount >= virtualChildCount) {
                float f7 = f6;
                int i24 = i20;
                int i25 = virtualChildCount;
                int i26 = mode2;
                boolean z12 = z8;
                int i27 = iMax4;
                int iMax6 = i21;
                int iCombineMeasuredStates = i22;
                if (this.mTotalLength > 0) {
                    i8 = i25;
                    if (hasDividerBeforeChildAt(i8)) {
                        this.mTotalLength += this.mDividerHeight;
                    }
                } else {
                    i8 = i25;
                }
                int i28 = i26;
                if (z12 && (i28 == Integer.MIN_VALUE || i28 == 0)) {
                    this.mTotalLength = 0;
                    int childrenSkipCount2 = 0;
                    while (childrenSkipCount2 < i8) {
                        View virtualChildAt = getVirtualChildAt(childrenSkipCount2);
                        if (virtualChildAt == null) {
                            this.mTotalLength += measureNullChild(childrenSkipCount2);
                        } else if (virtualChildAt.getVisibility() == i23) {
                            childrenSkipCount2 += getChildrenSkipCount(virtualChildAt, childrenSkipCount2);
                        } else {
                            a aVar = (a) virtualChildAt.getLayoutParams();
                            int i29 = this.mTotalLength;
                            this.mTotalLength = Math.max(i29, i29 + i27 + ((LinearLayout.LayoutParams) aVar).topMargin + ((LinearLayout.LayoutParams) aVar).bottomMargin + getNextLocationOffset(virtualChildAt));
                        }
                        childrenSkipCount2++;
                        i23 = 8;
                    }
                }
                int paddingTop = this.mTotalLength + getPaddingTop() + getPaddingBottom();
                this.mTotalLength = paddingTop;
                int iResolveSizeAndState = View.resolveSizeAndState(Math.max(paddingTop, getSuggestedMinimumHeight()), i7, 0);
                int i30 = (16777215 & iResolveSizeAndState) - this.mTotalLength;
                if (z9 || (i30 != 0 && f7 > 0.0f)) {
                    float f8 = this.mWeightSum;
                    if (f8 <= 0.0f) {
                        f8 = f7;
                    }
                    this.mTotalLength = 0;
                    float f9 = f8;
                    int i31 = i30;
                    int i32 = 0;
                    while (i32 < i8) {
                        View virtualChildAt2 = getVirtualChildAt(i32);
                        if (virtualChildAt2.getVisibility() == 8) {
                            i28 = i28;
                            i32 = i32;
                        } else {
                            a aVar2 = (a) virtualChildAt2.getLayoutParams();
                            float f10 = ((LinearLayout.LayoutParams) aVar2).weight;
                            if (f10 > 0.0f) {
                                int i33 = (int) ((i31 * f10) / f9);
                                f9 -= f10;
                                i31 -= i33;
                                int childMeasureSpec = ViewGroup.getChildMeasureSpec(i6, getPaddingLeft() + getPaddingRight() + ((LinearLayout.LayoutParams) aVar2).leftMargin + ((LinearLayout.LayoutParams) aVar2).rightMargin, ((LinearLayout.LayoutParams) aVar2).width);
                                if (((LinearLayout.LayoutParams) aVar2).height == 0) {
                                    i10 = 1073741824;
                                    if (i28 == 1073741824) {
                                        virtualChildAt2.measure(childMeasureSpec, View.MeasureSpec.makeMeasureSpec(i33 > 0 ? i33 : 0, 1073741824));
                                    }
                                    iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, virtualChildAt2.getMeasuredState() & (-256));
                                } else {
                                    i10 = 1073741824;
                                }
                                int measuredHeight = virtualChildAt2.getMeasuredHeight() + i33;
                                if (measuredHeight < 0) {
                                    measuredHeight = 0;
                                }
                                virtualChildAt2.measure(childMeasureSpec, View.MeasureSpec.makeMeasureSpec(measuredHeight, i10));
                                iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, virtualChildAt2.getMeasuredState() & (-256));
                            } else {
                                i28 = i28;
                            }
                            int i34 = ((LinearLayout.LayoutParams) aVar2).leftMargin + ((LinearLayout.LayoutParams) aVar2).rightMargin;
                            int measuredWidth = virtualChildAt2.getMeasuredWidth() + i34;
                            iMax6 = Math.max(iMax6, measuredWidth);
                            if (mode != 1073741824) {
                                i9 = -1;
                                if (((LinearLayout.LayoutParams) aVar2).width == -1) {
                                    measuredWidth = i34;
                                }
                            } else {
                                i9 = -1;
                            }
                            int iMax7 = Math.max(iMax5, measuredWidth);
                            boolean z13 = z11 && ((LinearLayout.LayoutParams) aVar2).width == i9;
                            int i35 = this.mTotalLength;
                            this.mTotalLength = Math.max(i35, i35 + virtualChildAt2.getMeasuredHeight() + ((LinearLayout.LayoutParams) aVar2).topMargin + ((LinearLayout.LayoutParams) aVar2).bottomMargin + getNextLocationOffset(virtualChildAt2));
                            iMax5 = iMax7;
                            z11 = z13;
                        }
                        i32++;
                        i28 = i28;
                    }
                    this.mTotalLength += getPaddingTop() + getPaddingBottom();
                    iMax = iMax5;
                } else {
                    iMax = Math.max(iMax5, i24);
                    if (z12 && i28 != 1073741824) {
                        for (int i36 = 0; i36 < i8; i36++) {
                            View virtualChildAt3 = getVirtualChildAt(i36);
                            if (virtualChildAt3 != null && virtualChildAt3.getVisibility() != 8 && ((LinearLayout.LayoutParams) ((a) virtualChildAt3.getLayoutParams())).weight > 0.0f) {
                                virtualChildAt3.measure(View.MeasureSpec.makeMeasureSpec(virtualChildAt3.getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(i27, 1073741824));
                            }
                        }
                    }
                }
                if (!z11 && mode != 1073741824) {
                    iMax6 = iMax;
                }
                setMeasuredDimension(View.resolveSizeAndState(Math.max(iMax6 + getPaddingLeft() + getPaddingRight(), getSuggestedMinimumWidth()), i6, iCombineMeasuredStates), iResolveSizeAndState);
                if (z10) {
                    forceUniformWidth(i8, i7);
                    return;
                }
                return;
            }
            float f11 = f6;
            View virtualChildAt4 = getVirtualChildAt(childrenSkipCount);
            if (virtualChildAt4 == null) {
                this.mTotalLength += measureNullChild(childrenSkipCount);
            } else {
                if (virtualChildAt4.getVisibility() == 8) {
                    childrenSkipCount += getChildrenSkipCount(virtualChildAt4, childrenSkipCount);
                } else {
                    if (hasDividerBeforeChildAt(childrenSkipCount)) {
                        this.mTotalLength += this.mDividerHeight;
                    }
                    a aVar3 = (a) virtualChildAt4.getLayoutParams();
                    float f12 = ((LinearLayout.LayoutParams) aVar3).weight;
                    float f13 = f11 + f12;
                    if (mode2 == 1073741824 && ((LinearLayout.LayoutParams) aVar3).height == 0 && f12 > 0.0f) {
                        int i37 = this.mTotalLength;
                        this.mTotalLength = Math.max(i37, ((LinearLayout.LayoutParams) aVar3).topMargin + i37 + ((LinearLayout.LayoutParams) aVar3).bottomMargin);
                        iMax2 = i20;
                        i14 = virtualChildCount;
                        i15 = mode2;
                        z9 = true;
                        i17 = i21;
                        i16 = i22;
                        z6 = z8;
                    } else {
                        if (((LinearLayout.LayoutParams) aVar3).height != 0 || f12 <= 0.0f) {
                            i11 = Integer.MIN_VALUE;
                        } else {
                            ((LinearLayout.LayoutParams) aVar3).height = -2;
                            i11 = 0;
                        }
                        if (f13 == 0.0f) {
                            int i38 = i22;
                            i13 = this.mTotalLength;
                            i12 = i38;
                        } else {
                            i12 = i22;
                            i13 = 0;
                        }
                        int i39 = iMax4;
                        i14 = virtualChildCount;
                        i15 = mode2;
                        i16 = i12;
                        i17 = i21;
                        view = virtualChildAt4;
                        z6 = z8;
                        iMax2 = i20;
                        measureChildBeforeLayout(view, childrenSkipCount, i6, 0, i7, i13);
                        if (i11 != Integer.MIN_VALUE) {
                            ((LinearLayout.LayoutParams) aVar3).height = i11;
                        }
                        int measuredHeight2 = view.getMeasuredHeight();
                        int i40 = this.mTotalLength;
                        this.mTotalLength = Math.max(i40, i40 + measuredHeight2 + ((LinearLayout.LayoutParams) aVar3).topMargin + ((LinearLayout.LayoutParams) aVar3).bottomMargin + getNextLocationOffset(view));
                        iMax4 = z6 ? Math.max(measuredHeight2, i39) : i39;
                    }
                    if (i19 >= 0 && i19 == childrenSkipCount + 1) {
                        view = virtualChildAt4;
                        this.mBaselineChildTop = this.mTotalLength;
                    }
                    if (childrenSkipCount < i19 && ((LinearLayout.LayoutParams) aVar3).weight > 0.0f) {
                        throw new RuntimeException("A child of LinearLayout with index less than mBaselineAlignedChildIndex has weight > 0, which won't work.  Either remove the weight, or don't set mBaselineAlignedChildIndex.");
                    }
                    if (mode == 1073741824 || ((LinearLayout.LayoutParams) aVar3).width != -1) {
                        z7 = false;
                    } else {
                        z7 = true;
                        z10 = true;
                    }
                    int i41 = ((LinearLayout.LayoutParams) aVar3).leftMargin + ((LinearLayout.LayoutParams) aVar3).rightMargin;
                    int measuredWidth2 = view.getMeasuredWidth() + i41;
                    iMax3 = Math.max(i17, measuredWidth2);
                    int i42 = iMax4;
                    int iCombineMeasuredStates2 = View.combineMeasuredStates(i16, view.getMeasuredState());
                    if (z11) {
                        i18 = iCombineMeasuredStates2;
                        z11 = ((LinearLayout.LayoutParams) aVar3).width == -1;
                        if (((LinearLayout.LayoutParams) aVar3).weight > 0.0f) {
                            if (!z7) {
                                i41 = measuredWidth2;
                            }
                            iMax2 = Math.max(iMax2, i41);
                        } else {
                            if (!z7) {
                                i41 = measuredWidth2;
                            }
                            iMax5 = Math.max(iMax5, i41);
                        }
                        childrenSkipCount += getChildrenSkipCount(view, childrenSkipCount);
                        f6 = f13;
                        iMax4 = i42;
                        i22 = i18;
                    } else {
                        i18 = iCombineMeasuredStates2;
                    }
                    if (((LinearLayout.LayoutParams) aVar3).weight > 0.0f) {
                        if (!z7) {
                            i41 = measuredWidth2;
                        }
                        iMax2 = Math.max(iMax2, i41);
                    } else {
                        if (!z7) {
                            i41 = measuredWidth2;
                        }
                        iMax5 = Math.max(iMax5, i41);
                    }
                    childrenSkipCount += getChildrenSkipCount(view, childrenSkipCount);
                    f6 = f13;
                    iMax4 = i42;
                    i22 = i18;
                }
                childrenSkipCount++;
                i21 = iMax3;
                i20 = iMax2;
                z8 = z6;
                mode2 = i15;
                virtualChildCount = i14;
            }
            iMax2 = i20;
            i14 = virtualChildCount;
            i15 = mode2;
            z6 = z8;
            f6 = f11;
            iMax3 = i21;
            childrenSkipCount++;
            i21 = iMax3;
            i20 = iMax2;
            z8 = z6;
            mode2 = i15;
            virtualChildCount = i14;
        }
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        if (this.mDivider == null) {
            return;
        }
        if (this.mOrientation == 1) {
            drawDividersVertical(canvas);
        } else {
            drawDividersHorizontal(canvas);
        }
    }

    @Override // android.view.View
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName(ACCESSIBILITY_CLASS_NAME);
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(ACCESSIBILITY_CLASS_NAME);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z6, int i6, int i7, int i8, int i9) {
        if (this.mOrientation == 1) {
            layoutVertical(i6, i7, i8, i9);
        } else {
            layoutHorizontal(i6, i7, i8, i9);
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i6, int i7) {
        if (this.mOrientation == 1) {
            measureVertical(i6, i7);
        } else {
            measureHorizontal(i6, i7);
        }
    }

    public void setBaselineAligned(boolean z6) {
        this.mBaselineAligned = z6;
    }

    public void setBaselineAlignedChildIndex(int i6) {
        if (i6 >= 0 && i6 < getChildCount()) {
            this.mBaselineAlignedChildIndex = i6;
            return;
        }
        throw new IllegalArgumentException("base aligned child index out of range (0, " + getChildCount() + ")");
    }

    public void setDividerDrawable(Drawable drawable) {
        if (drawable == this.mDivider) {
            return;
        }
        this.mDivider = drawable;
        if (drawable != null) {
            this.mDividerWidth = drawable.getIntrinsicWidth();
            this.mDividerHeight = drawable.getIntrinsicHeight();
        } else {
            this.mDividerWidth = 0;
            this.mDividerHeight = 0;
        }
        setWillNotDraw(drawable == null);
        requestLayout();
    }

    public void setDividerPadding(int i6) {
        this.mDividerPadding = i6;
    }

    public void setGravity(int i6) {
        if (this.mGravity != i6) {
            if ((8388615 & i6) == 0) {
                i6 |= 8388611;
            }
            if ((i6 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) == 0) {
                i6 |= 48;
            }
            this.mGravity = i6;
            requestLayout();
        }
    }

    public void setHorizontalGravity(int i6) {
        int i7 = i6 & 8388615;
        int i8 = this.mGravity;
        if ((8388615 & i8) != i7) {
            this.mGravity = i7 | ((-8388616) & i8);
            requestLayout();
        }
    }

    public void setMeasureWithLargestChildEnabled(boolean z6) {
        this.mUseLargestChild = z6;
    }

    public void setOrientation(int i6) {
        if (this.mOrientation != i6) {
            this.mOrientation = i6;
            requestLayout();
        }
    }

    public void setShowDividers(int i6) {
        if (i6 != this.mShowDividers) {
            requestLayout();
        }
        this.mShowDividers = i6;
    }

    public void setVerticalGravity(int i6) {
        int i7 = i6 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA;
        int i8 = this.mGravity;
        if ((i8 & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA) != i7) {
            this.mGravity = i7 | (i8 & (-113));
            requestLayout();
        }
    }

    public void setWeightSum(float f6) {
        this.mWeightSum = Math.max(0.0f, f6);
    }

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }

    public LinearLayoutCompat(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup
    public a generateDefaultLayoutParams() {
        int i6 = this.mOrientation;
        if (i6 == 0) {
            return new a(-2, -2);
        }
        if (i6 == 1) {
            return new a(-1, -2);
        }
        return null;
    }

    public LinearLayoutCompat(Context context, AttributeSet attributeSet, int i6) {
        super(context, attributeSet, i6);
        this.mBaselineAligned = true;
        this.mBaselineAlignedChildIndex = -1;
        this.mBaselineChildTop = 0;
        this.mGravity = 8388659;
        h0 h0VarV = h0.v(context, attributeSet, i.j.f16903a1, i6, 0);
        q0.j0(this, context, i.j.f16903a1, attributeSet, h0VarV.r(), i6, 0);
        int iK = h0VarV.k(i.j.f16913c1, -1);
        if (iK >= 0) {
            setOrientation(iK);
        }
        int iK2 = h0VarV.k(i.j.f16908b1, -1);
        if (iK2 >= 0) {
            setGravity(iK2);
        }
        boolean zA = h0VarV.a(i.j.f16918d1, true);
        if (!zA) {
            setBaselineAligned(zA);
        }
        this.mWeightSum = h0VarV.i(i.j.f16928f1, -1.0f);
        this.mBaselineAlignedChildIndex = h0VarV.k(i.j.f16923e1, -1);
        this.mUseLargestChild = h0VarV.a(i.j.f16943i1, false);
        setDividerDrawable(h0VarV.g(i.j.f16933g1));
        this.mShowDividers = h0VarV.k(i.j.f16948j1, 0);
        this.mDividerPadding = h0VarV.f(i.j.f16938h1, 0);
        h0VarV.x();
    }

    @Override // android.view.ViewGroup
    public a generateLayoutParams(AttributeSet attributeSet) {
        return new a(getContext(), attributeSet);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup
    public a generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof a) {
            return new a((ViewGroup.MarginLayoutParams) layoutParams);
        }
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            return new a((ViewGroup.MarginLayoutParams) layoutParams);
        }
        return new a(layoutParams);
    }
}
