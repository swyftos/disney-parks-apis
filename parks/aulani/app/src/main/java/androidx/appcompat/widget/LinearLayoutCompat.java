package androidx.appcompat.widget;

import android.R;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.inspector.PropertyMapper;
import android.view.inspector.PropertyReader;
import android.widget.LinearLayout;
import androidx.core.view.GravityCompat;
import androidx.core.view.InputDeviceCompat;
import androidx.core.view.ViewCompat;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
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

    @Retention(RetentionPolicy.SOURCE)
    public @interface DividerMode {
    }

    public final class InspectionCompanion implements android.view.inspector.InspectionCompanion<LinearLayoutCompat> {
        private int mBaselineAlignedChildIndexId;
        private int mBaselineAlignedId;
        private int mDividerId;
        private int mDividerPaddingId;
        private int mGravityId;
        private int mMeasureWithLargestChildId;
        private int mOrientationId;
        private boolean mPropertiesMapped;
        private int mShowDividersId;
        private int mWeightSumId;

        @Override // android.view.inspector.InspectionCompanion
        public /* bridge */ /* synthetic */ void readProperties(LinearLayoutCompat r1, PropertyReader r2) {
            readProperties2(r1, r2);
        }

        public InspectionCompanion() {
            this.mPropertiesMapped = false;
        }

        @Override // android.view.inspector.InspectionCompanion
        public void mapProperties(PropertyMapper r4) {
            this.mBaselineAlignedId = r4.mapBoolean("baselineAligned", R.attr.baselineAligned);
            this.mBaselineAlignedChildIndexId = r4.mapInt("baselineAlignedChildIndex", R.attr.baselineAlignedChildIndex);
            this.mGravityId = r4.mapGravity("gravity", R.attr.gravity);
            this.mOrientationId = r4.mapIntEnum("orientation", R.attr.orientation, new AnonymousClass1(this));
            this.mWeightSumId = r4.mapFloat("weightSum", R.attr.weightSum);
            this.mDividerId = r4.mapObject("divider", androidx.appcompat.R.attr.divider);
            this.mDividerPaddingId = r4.mapInt("dividerPadding", androidx.appcompat.R.attr.dividerPadding);
            this.mMeasureWithLargestChildId = r4.mapBoolean("measureWithLargestChild", androidx.appcompat.R.attr.measureWithLargestChild);
            this.mShowDividersId = r4.mapIntFlag("showDividers", androidx.appcompat.R.attr.showDividers, new AnonymousClass2(this));
            this.mPropertiesMapped = true;
        }

        /* JADX INFO: renamed from: readProperties, reason: avoid collision after fix types in other method */
        public void readProperties2(LinearLayoutCompat r3, PropertyReader r4) {
            if (this.mPropertiesMapped == false) goto L7;
            r4.readBoolean(this.mBaselineAlignedId, r3.isBaselineAligned());
            r4.readInt(this.mBaselineAlignedChildIndexId, r3.getBaselineAlignedChildIndex());
            r4.readGravity(this.mGravityId, r3.getGravity());
            r4.readIntEnum(this.mOrientationId, r3.getOrientation());
            r4.readFloat(this.mWeightSumId, r3.getWeightSum());
            r4.readObject(this.mDividerId, r3.getDividerDrawable());
            r4.readInt(this.mDividerPaddingId, r3.getDividerPadding());
            r4.readBoolean(this.mMeasureWithLargestChildId, r3.isMeasureWithLargestChildEnabled());
            r4.readIntFlag(this.mShowDividersId, r3.getShowDividers());
            return;
        L7:
            throw new android.view.inspector.InspectionCompanion.UninitializedPropertyMapException();
        }
    }

    public static class LayoutParams extends LinearLayout.LayoutParams {
        public LayoutParams(Context r1, AttributeSet r2) {
            super(r1, r2);
        }

        public LayoutParams(int r1, int r2) {
            super(r1, r2);
        }

        public LayoutParams(int r1, int r2, float r3) {
            super(r1, r2, r3);
        }

        public LayoutParams(ViewGroup.LayoutParams r1) {
            super(r1);
        }

        public LayoutParams(ViewGroup.MarginLayoutParams r1) {
            super(r1);
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface OrientationMode {
    }

    int getChildrenSkipCount(View r1, int r2) {
        return 0;
    }

    int getLocationOffset(View r1) {
        return 0;
    }

    int getNextLocationOffset(View r1) {
        return 0;
    }

    int measureNullChild(int r1) {
        return 0;
    }

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }

    @Override // android.view.ViewGroup
    protected /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return generateDefaultLayoutParams();
    }

    @Override // android.view.ViewGroup
    public /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateLayoutParams(AttributeSet r1) {
        return generateLayoutParams(r1);
    }

    @Override // android.view.ViewGroup
    protected /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams r1) {
        return generateLayoutParams(r1);
    }

    public LinearLayoutCompat(Context r2) {
        this(r2, null);
    }

    public LinearLayoutCompat(Context r2, AttributeSet r3) {
        this(r2, r3, 0);
    }

    public LinearLayoutCompat(Context r12, AttributeSet r13, int r14) {
        super(r12, r13, r14);
        this.mBaselineAligned = true;
        this.mBaselineAlignedChildIndex = -1;
        this.mBaselineChildTop = 0;
        this.mGravity = 8388659;
        TintTypedArray r3 = TintTypedArray.obtainStyledAttributes(r12, r13, androidx.appcompat.R.styleable.LinearLayoutCompat, r14, 0);
        ViewCompat.saveAttributeDataForStyleable(this, r12, androidx.appcompat.R.styleable.LinearLayoutCompat, r13, r3.getWrappedTypeArray(), r14, 0);
        int r11 = r3.getInt(androidx.appcompat.R.styleable.LinearLayoutCompat_android_orientation, -1);
        if (r11 < 0) goto L5;
        setOrientation(r11);
    L5:
        int r15 = r3.getInt(androidx.appcompat.R.styleable.LinearLayoutCompat_android_gravity, -1);
        if (r15 < 0) goto L8;
        setGravity(r15);
    L8:
        boolean r16 = r3.getBoolean(androidx.appcompat.R.styleable.LinearLayoutCompat_android_baselineAligned, true);
        if (r16 == true) goto L11;
        setBaselineAligned(r16);
    L11:
        this.mWeightSum = r3.getFloat(androidx.appcompat.R.styleable.LinearLayoutCompat_android_weightSum, -1.0f);
        this.mBaselineAlignedChildIndex = r3.getInt(androidx.appcompat.R.styleable.LinearLayoutCompat_android_baselineAlignedChildIndex, -1);
        this.mUseLargestChild = r3.getBoolean(androidx.appcompat.R.styleable.LinearLayoutCompat_measureWithLargestChild, false);
        setDividerDrawable(r3.getDrawable(androidx.appcompat.R.styleable.LinearLayoutCompat_divider));
        this.mShowDividers = r3.getInt(androidx.appcompat.R.styleable.LinearLayoutCompat_showDividers, 0);
        this.mDividerPadding = r3.getDimensionPixelSize(androidx.appcompat.R.styleable.LinearLayoutCompat_dividerPadding, 0);
        r3.recycle();
    }

    public void setShowDividers(int r2) {
        if (r2 == this.mShowDividers) goto L5;
        requestLayout();
    L5:
        this.mShowDividers = r2;
    }

    public int getShowDividers() {
        return this.mShowDividers;
    }

    public Drawable getDividerDrawable() {
        return this.mDivider;
    }

    public void setDividerDrawable(Drawable r3) {
        if (r3 != this.mDivider) goto L5;
        return;
    L5:
        this.mDivider = r3;
        boolean r0 = false;
        if (r3 == null) goto L8;
        this.mDividerWidth = r3.getIntrinsicWidth();
        this.mDividerHeight = r3.getIntrinsicHeight();
    L9:
        if (r3 != null) goto L11;
        r0 = true;
    L11:
        setWillNotDraw(r0);
        requestLayout();
        return;
    L8:
        this.mDividerWidth = 0;
        this.mDividerHeight = 0;
        goto L9
    }

    public void setDividerPadding(int r1) {
        this.mDividerPadding = r1;
    }

    public int getDividerPadding() {
        return this.mDividerPadding;
    }

    public int getDividerWidth() {
        return this.mDividerWidth;
    }

    @Override // android.view.View
    protected void onDraw(Canvas r3) {
        if (this.mDivider != null) goto L6;
        return;
    L6:
        if (this.mOrientation != 1) goto L9;
        drawDividersVertical(r3);
        return;
    L9:
        drawDividersHorizontal(r3);
    }

    void drawDividersVertical(Canvas r6) {
        int r0 = getVirtualChildCount();
        int r1 = 0;
    L3:
        if (r1 >= r0) goto L13;
        View r2 = getVirtualChildAt(r1);
        if (r2 == null) goto L11;
        if (r2.getVisibility() == 8) goto L11;
        if (hasDividerBeforeChildAt(r1) == false) goto L11;
        drawHorizontalDivider(r6, (r2.getTop() - ((LayoutParams) r2.getLayoutParams()).topMargin) - this.mDividerHeight);
    L11:
        r1 = r1 + 1;
        goto L3
    L13:
        if (hasDividerBeforeChildAt(r0) == false) goto L25;
        View r3 = getVirtualChildAt(r0 - 1);
        if (r3 != null) goto L17;
        int r4 = (getHeight() - getPaddingBottom()) - this.mDividerHeight;
    L18:
        drawHorizontalDivider(r6, r4);
        return;
    L17:
        r4 = r3.getBottom() + ((LayoutParams) r3.getLayoutParams()).bottomMargin;
        goto L18
    }

    void drawDividersHorizontal(Canvas r7) {
        int r0 = getVirtualChildCount();
        boolean r1 = ViewUtils.isLayoutRtl(this);
        int r2 = 0;
    L3:
        if (r2 >= r0) goto L17;
        View r3 = getVirtualChildAt(r2);
        if (r3 == null) goto L15;
        if (r3.getVisibility() == 8) goto L15;
        if (hasDividerBeforeChildAt(r2) == false) goto L15;
        LayoutParams r4 = (LayoutParams) r3.getLayoutParams();
        if (r1 == false) goto L13;
        int r5 = r3.getRight() + r4.rightMargin;
    L14:
        drawVerticalDivider(r7, r5);
        goto L15
    L13:
        r5 = (r3.getLeft() - r4.leftMargin) - this.mDividerWidth;
    L15:
        r2 = r2 + 1;
        goto L3
    L17:
        if (hasDividerBeforeChildAt(r0) == false) goto L35;
        View r6 = getVirtualChildAt(r0 - 1);
        if (r6 != null) goto L23;
        if (r1 == false) goto L22;
        int r8 = getPaddingLeft();
    L28:
        drawVerticalDivider(r7, r8);
        return;
    L22:
        int r9 = getWidth() - getPaddingRight();
        int r10 = this.mDividerWidth;
    L26:
        r8 = r9 - r10;
        goto L28
    L23:
        LayoutParams r11 = (LayoutParams) r6.getLayoutParams();
        if (r1 == false) goto L27;
        r9 = r6.getLeft() - r11.leftMargin;
        r10 = this.mDividerWidth;
        goto L26
    L27:
        r8 = r6.getRight() + r11.rightMargin;
        goto L28
    }

    void drawHorizontalDivider(Canvas r5, int r6) {
        this.mDivider.setBounds(getPaddingLeft() + this.mDividerPadding, r6, (getWidth() - getPaddingRight()) - this.mDividerPadding, this.mDividerHeight + r6);
        this.mDivider.draw(r5);
    }

    void drawVerticalDivider(Canvas r6, int r7) {
        this.mDivider.setBounds(r7, getPaddingTop() + this.mDividerPadding, this.mDividerWidth + r7, (getHeight() - getPaddingBottom()) - this.mDividerPadding);
        this.mDivider.draw(r6);
    }

    public boolean isBaselineAligned() {
        return this.mBaselineAligned;
    }

    public void setBaselineAligned(boolean r1) {
        this.mBaselineAligned = r1;
    }

    public boolean isMeasureWithLargestChildEnabled() {
        return this.mUseLargestChild;
    }

    public void setMeasureWithLargestChildEnabled(boolean r1) {
        this.mUseLargestChild = r1;
    }

    @Override // android.view.View
    public int getBaseline() {
        if (this.mBaselineAlignedChildIndex < 0) goto L5;
        int r0 = getChildCount();
        int r1 = this.mBaselineAlignedChildIndex;
        if (r0 <= r1) goto L29;
        View r2 = getChildAt(r1);
        int r3 = r2.getBaseline();
        if (r3 == (-1)) goto L11;
        int r4 = this.mBaselineChildTop;
        if (this.mOrientation != 1) goto L27;
        int r5 = this.mGravity & 112;
        if (r5 == 48) goto L27;
        if (r5 != 16) goto L22;
        r4 = r4 + (((((getBottom() - getTop()) - getPaddingTop()) - getPaddingBottom()) - this.mTotalLength) / 2);
        goto L27
    L22:
        if (r5 != 80) goto L27;
        r4 = ((getBottom() - getTop()) - getPaddingBottom()) - this.mTotalLength;
    L27:
        return (r4 + ((LayoutParams) r2.getLayoutParams()).topMargin) + r3;
    L11:
        if (this.mBaselineAlignedChildIndex != 0) goto L14;
        return -1;
    L14:
        throw new RuntimeException("mBaselineAlignedChildIndex of LinearLayout points to a View that doesn't know how to get its baseline.");
    L29:
        throw new RuntimeException("mBaselineAlignedChildIndex of LinearLayout set to an index that is out of bounds.");
    L5:
        return super.getBaseline();
    }

    public int getBaselineAlignedChildIndex() {
        return this.mBaselineAlignedChildIndex;
    }

    public void setBaselineAlignedChildIndex(int r3) {
        if (r3 < 0) goto L8;
        if (r3 >= getChildCount()) goto L8;
        this.mBaselineAlignedChildIndex = r3;
        return;
    L8:
        throw new IllegalArgumentException("base aligned child index out of range (0, " + getChildCount() + ")");
    }

    View getVirtualChildAt(int r1) {
        return getChildAt(r1);
    }

    int getVirtualChildCount() {
        return getChildCount();
    }

    public float getWeightSum() {
        return this.mWeightSum;
    }

    public void setWeightSum(float r2) {
        this.mWeightSum = Math.max(0.0f, r2);
    }

    @Override // android.view.View
    protected void onMeasure(int r3, int r4) {
        if (this.mOrientation != 1) goto L6;
        measureVertical(r3, r4);
        return;
    L6:
        measureHorizontal(r3, r4);
    }

    protected boolean hasDividerBeforeChildAt(int r5) {
        if (r5 != 0) goto L9;
        if ((this.mShowDividers & 1) == 0) goto L7;
        return true;
    L7:
        return false;
    L9:
        if (r5 != getChildCount()) goto L15;
        if ((this.mShowDividers & 4) == 0) goto L13;
        return true;
    L13:
        return false;
    L15:
        if ((this.mShowDividers & 2) == 0) goto L22;
        int r6 = r5 - 1;
    L17:
        if (r6 < 0) goto L22;
        if (getChildAt(r6).getVisibility() != 8) goto L20;
        r6 = r6 - 1;
        goto L17
    L20:
        return true;
    L22:
        return false;
    }

    void measureVertical(int r28, int r29) {
        this.mTotalLength = 0;
        int r8 = getVirtualChildCount();
        int r9 = View.MeasureSpec.getMode(r28);
        int r10 = View.MeasureSpec.getMode(r29);
        int r11 = this.mBaselineAlignedChildIndex;
        boolean r12 = this.mUseLargestChild;
        int r2 = 0;
        int r3 = 0;
        int r4 = 0;
        int r5 = 0;
        int r6 = 0;
        int r15 = 0;
        boolean r16 = false;
        boolean r18 = false;
        float r1 = 0.0f;
        boolean r17 = true;
    L3:
        int r7 = 8;
        if (r2 >= r8) goto L74;
        float r21 = r1;
        View r13 = getVirtualChildAt(r2);
        if (r13 != null) goto L10;
        this.mTotalLength += measureNullChild(r2);
    L8:
        int r22 = r4;
        int r26 = r8;
        int r24 = r10;
        boolean r25 = r12;
        r1 = r21;
        int r14 = r3;
        int r19 = r5;
    L73:
        r2 = r2 + 1;
        r3 = r14;
        r5 = r19;
        r4 = r22;
        r10 = r24;
        r12 = r25;
        r8 = r26;
        goto L3
    L10:
        if (r13.getVisibility() != 8) goto L13;
        r2 = r2 + getChildrenSkipCount(r13, r2);
        goto L8
    L13:
        if (hasDividerBeforeChildAt(r2) == false) goto L15;
        this.mTotalLength += this.mDividerHeight;
    L15:
        LayoutParams r20 = (LayoutParams) r13.getLayoutParams();
        float r110 = r21 + r20.weight;
        if (r10 != 1073741824) goto L23;
        if (r20.height != 0) goto L23;
        if (r20.weight <= 0.0f) goto L23;
        int r111 = this.mTotalLength;
        this.mTotalLength = Math.max(r111, (r20.topMargin + r111) + r20.bottomMargin);
        r26 = r8;
        r25 = r12;
        float r23 = r110;
        r16 = true;
        View r27 = r13;
        int r112 = r3;
        int r30 = r6;
        r24 = r10;
        int r113 = r5;
    L39:
        if (r11 >= 0) goto L41;
    L43:
        if (r2 >= r11) goto L50;
        if (r20.weight <= 0.0f) goto L50;
        throw new RuntimeException("A child of LinearLayout with index less than mBaselineAlignedChildIndex has weight > 0, which won't work.  Either remove the weight, or don't set mBaselineAlignedChildIndex.");
    L50:
        if (r9 != 1073741824) goto L52;
    L54:
        boolean r31 = false;
    L55:
        int r114 = r20.leftMargin + r20.rightMargin;
        int r115 = r27.getMeasuredWidth() + r114;
        r19 = Math.max(r113, r115);
        r22 = r4;
        int r32 = View.combineMeasuredStates(r30, r27.getMeasuredState());
        if (r17 == false) goto L60;
        int r210 = r32;
        if (r20.width != (-1)) goto L61;
        r17 = true;
    L63:
        if (r20.weight <= 0.0f) goto L68;
        if (r31 == true) goto L67;
        r114 = r115;
    L67:
        r14 = Math.max(r112, r114);
    L72:
        r2 = r2 + getChildrenSkipCount(r27, r2);
        r1 = r23;
        r6 = r210;
        goto L73
    L68:
        if (r31 == true) goto L71;
        r114 = r115;
    L71:
        r15 = Math.max(r15, r114);
        r14 = r112;
    L61:
        r17 = false;
        goto L63
    L60:
        r210 = r32;
        goto L61
    L52:
        if (r20.width != (-1)) goto L54;
        r31 = true;
        r18 = true;
        goto L55
    L41:
        if (r11 != (r2 + 1)) goto L43;
        this.mBaselineChildTop = this.mTotalLength;
    L23:
        if (r20.height == 0) goto L25;
    L27:
        int r116 = Integer.MIN_VALUE;
    L29:
        if (r110 != 0.0f) goto L31;
        int r211 = r6;
        int r33 = this.mTotalLength;
        int r34 = r211;
    L32:
        int r212 = r4;
        r23 = r110;
        r26 = r8;
        r25 = r12;
        r30 = r34;
        r112 = r3;
        r27 = r13;
        r24 = r10;
        r113 = r5;
        measureChildBeforeLayout(r27, r2, r28, 0, r29, r33);
        if (r116 == Integer.MIN_VALUE) goto L35;
        r20.height = r116;
    L35:
        int r35 = r27.getMeasuredHeight();
        int r36 = this.mTotalLength;
        this.mTotalLength = Math.max(r36, (((r36 + r35) + r20.topMargin) + r20.bottomMargin) + getNextLocationOffset(r27));
        if (r25 == false) goto L38;
        r4 = Math.max(r35, r212);
        goto L39
    L38:
        r4 = r212;
        goto L39
    L31:
        r34 = r6;
        r33 = 0;
        goto L32
    L25:
        if (r20.weight <= 0.0f) goto L27;
        r20.height = -2;
        r116 = 0;
        goto L29
    L74:
        float r213 = r1;
        int r117 = r4;
        int r214 = r8;
        int r215 = r10;
        boolean r216 = r12;
        int r118 = r3;
        int r119 = r5;
        int r37 = r6;
        if (this.mTotalLength <= 0) goto L79;
        int r38 = r214;
        if (hasDividerBeforeChildAt(r38) == false) goto L80;
        this.mTotalLength += this.mDividerHeight;
    L80:
        int r39 = r215;
        if (r216 == true) goto L83;
    L95:
        int r40 = this.mTotalLength + (getPaddingTop() + getPaddingBottom());
        this.mTotalLength = r40;
        int r41 = View.resolveSizeAndState(Math.max(r40, getSuggestedMinimumHeight()), r29, 0);
        int r42 = (16777215 & r41) - this.mTotalLength;
        if (r16 == true) goto L116;
        if (r42 != 0) goto L99;
    L101:
        int r43 = Math.max(r15, r118);
        if (r216 == true) goto L104;
    L158:
        if (r17 == false) goto L160;
    L162:
        setMeasuredDimension(View.resolveSizeAndState(Math.max(r119 + (getPaddingLeft() + getPaddingRight()), getSuggestedMinimumWidth()), r28, r37), r41);
        if (r18 == false) goto L182;
        forceUniformWidth(r38, r29);
        return;
    L182:
        return;
    L160:
        if (r9 == 1073741824) goto L162;
        r119 = r43;
        goto L162
    L104:
        if (r39 == 1073741824) goto L158;
        int r44 = 0;
    L106:
        if (r44 >= r38) goto L158;
        View r45 = getVirtualChildAt(r44);
        if (r45 == null) goto L115;
        if (r45.getVisibility() == 8) goto L115;
        if (((LayoutParams) r45.getLayoutParams()).weight <= 0.0f) goto L115;
        r45.measure(View.MeasureSpec.makeMeasureSpec(r45.getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(r117, 1073741824));
    L115:
        r44 = r44 + 1;
        goto L106
    L99:
        if (r213 <= 0.0f) goto L101;
    L116:
        float r46 = this.mWeightSum;
        if (r46 <= 0.0f) goto L119;
        r213 = r46;
    L119:
        this.mTotalLength = 0;
        int r120 = r42;
        int r47 = 0;
    L120:
        if (r47 >= r38) goto L157;
        View r121 = getVirtualChildAt(r47);
        if (r121.getVisibility() != 8) goto L124;
        int r217 = r39;
        r47 = r47;
    L156:
        r47 = r47 + 1;
        r39 = r217;
        goto L120
    L124:
        LayoutParams r122 = (LayoutParams) r121.getLayoutParams();
        float r48 = r122.weight;
        if (r48 <= 0.0f) goto L142;
        int r123 = (int) ((r120 * r48) / r213);
        r213 = r213 - r48;
        r120 = r120 - r123;
        int r49 = getChildMeasureSpec(r28, ((getPaddingLeft() + getPaddingRight()) + r122.leftMargin) + r122.rightMargin, r122.width);
        if (r122.height != 0) goto L135;
        int r50 = 1073741824;
        if (r39 != 1073741824) goto L136;
        if (r123 > 0) goto L134;
        r123 = 0;
    L134:
        r121.measure(r49, View.MeasureSpec.makeMeasureSpec(r123, 1073741824));
    L140:
        r37 = View.combineMeasuredStates(r37, r121.getMeasuredState() & InputDeviceCompat.SOURCE_ANY);
    L136:
        int r124 = r121.getMeasuredHeight() + r123;
        if (r124 >= 0) goto L139;
        r124 = 0;
    L139:
        r121.measure(r49, View.MeasureSpec.makeMeasureSpec(r124, r50));
        goto L140
    L135:
        r50 = 1073741824;
    L142:
        int r51 = r122.leftMargin + r122.rightMargin;
        int r52 = r121.getMeasuredWidth() + r51;
        r119 = Math.max(r119, r52);
        if (r9 == 1073741824) goto L147;
        r217 = r39;
        int r53 = -1;
        if (r122.width == (-1)) goto L149;
    L148:
        r51 = r52;
    L149:
        int r54 = Math.max(r15, r51);
        if (r17 == true) goto L152;
    L154:
        boolean r55 = false;
    L155:
        int r125 = this.mTotalLength;
        this.mTotalLength = Math.max(r125, (((r121.getMeasuredHeight() + r125) + r122.topMargin) + r122.bottomMargin) + getNextLocationOffset(r121));
        r15 = r54;
        r17 = r55;
        goto L156
    L152:
        if (r122.width != r53) goto L154;
        r55 = true;
        goto L155
    L147:
        r217 = r39;
        r53 = -1;
        goto L148
    L157:
        this.mTotalLength += getPaddingTop() + getPaddingBottom();
        r43 = r15;
        goto L158
    L83:
        if (r39 == Integer.MIN_VALUE) goto L85;
        if (r39 != 0) goto L95;
    L85:
        this.mTotalLength = 0;
        int r56 = 0;
    L86:
        if (r56 >= r38) goto L95;
        View r57 = getVirtualChildAt(r56);
        if (r57 != null) goto L91;
        this.mTotalLength += measureNullChild(r56);
    L94:
        r56 = r56 + 1;
        r7 = 8;
        goto L86
    L91:
        if (r57.getVisibility() != r7) goto L93;
        r56 = r56 + getChildrenSkipCount(r57, r56);
        goto L94
    L93:
        LayoutParams r126 = (LayoutParams) r57.getLayoutParams();
        int r127 = this.mTotalLength;
        this.mTotalLength = Math.max(r127, (((r127 + r117) + r126.topMargin) + r126.bottomMargin) + getNextLocationOffset(r57));
        goto L94
    L79:
        r38 = r214;
        goto L80
    }

    private void forceUniformWidth(int r10, int r11) {
        int r4 = View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 1073741824);
        int r0 = 0;
    L3:
        if (r0 >= r10) goto L11;
        View r3 = this.getVirtualChildAt(r0);
        if (r3.getVisibility() == 8) goto L9;
        LayoutParams r1 = (LayoutParams) r3.getLayoutParams();
        if (r1.width != (-1)) goto L9;
        int r8 = r1.height;
        r1.height = r3.getMeasuredHeight();
        LinearLayoutCompat r2 = this;
        int r6 = r11;
        r2.measureChildWithMargins(r3, r4, 0, r6, 0);
        r1.height = r8;
    L10:
        r0 = r0 + 1;
        LinearLayoutCompat this = r2;
        r11 = r6;
    L9:
        r2 = this;
        r6 = r11;
        goto L10
    }

    void measureHorizontal(int r39, int r40) {
        this.mTotalLength = 0;
        int r8 = getVirtualChildCount();
        int r9 = View.MeasureSpec.getMode(r39);
        int r10 = View.MeasureSpec.getMode(r40);
        if (this.mMaxAscent != null) goto L5;
    L6:
        this.mMaxAscent = new int[4];
        this.mMaxDescent = new int[4];
    L7:
        int[] r12 = this.mMaxAscent;
        int[] r13 = this.mMaxDescent;
        r12[3] = -1;
        r12[2] = -1;
        r12[1] = -1;
        r12[0] = -1;
        r13[3] = -1;
        r13[2] = -1;
        r13[1] = -1;
        r13[0] = -1;
        boolean r1 = this.mBaselineAligned;
        boolean r2 = this.mUseLargestChild;
        int r3 = 1073741824;
        if (r9 != 1073741824) goto L10;
        boolean r18 = true;
    L11:
        boolean r4 = r2;
        int r5 = 0;
        int r6 = 0;
        int r15 = 0;
        boolean r22 = false;
        int r24 = 0;
        boolean r26 = false;
        boolean r25 = true;
        float r7 = 0.0f;
        int r11 = 0;
        int r14 = 0;
    L12:
        int r27 = r6;
        if (r5 >= r8) goto L89;
        boolean r30 = r1;
        View r16 = getVirtualChildAt(r5);
        if (r16 != null) goto L19;
        this.mTotalLength += measureNullChild(r5);
    L17:
        r8 = r8;
        r9 = r9;
        r12 = r12;
        r13 = r13;
        r6 = r27;
        boolean r28 = r4;
    L88:
        r5 = r5 + 1;
        r4 = r28;
        r13 = r13;
        r1 = r30;
        r9 = r9;
        r12 = r12;
        r8 = r8;
        r3 = 1073741824;
        goto L12
    L19:
        if (r16.getVisibility() != 8) goto L22;
        r5 = r5 + getChildrenSkipCount(r16, r5);
        goto L17
    L22:
        if (hasDividerBeforeChildAt(r5) == false) goto L24;
        this.mTotalLength += this.mDividerWidth;
    L24:
        LayoutParams r17 = (LayoutParams) r16.getLayoutParams();
        float r32 = r7 + r17.weight;
        if (r9 != r3) goto L38;
        if (r17.width != 0) goto L38;
        if (r17.weight <= 0.0f) goto L38;
        if (r18 == false) goto L32;
        this.mTotalLength += r17.leftMargin + r17.rightMargin;
    L33:
        if (r30 == false) goto L35;
        int r19 = View.MeasureSpec.makeMeasureSpec(0, 0);
        r16.measure(r19, r19);
    L36:
        int r110 = r27;
        int r20 = 1073741824;
        r28 = r4;
        View r21 = r16;
    L56:
        if (r10 != r20) goto L58;
    L60:
        boolean r23 = false;
    L61:
        int r29 = r17.topMargin + r17.bottomMargin;
        int r31 = r21.getMeasuredHeight() + r29;
        r24 = View.combineMeasuredStates(r24, r21.getMeasuredState());
        if (r30 == false) goto L71;
        int r33 = r21.getBaseline();
        if (r33 == (-1)) goto L71;
        if (r17.gravity >= 0) goto L68;
        int r111 = this.mGravity;
    L69:
        int r112 = (((r111 & 112) >> 4) & (-2)) >> 1;
        r12[r112] = Math.max(r12[r112], r33);
        r13[r112] = Math.max(r13[r112], r31 - r33);
        goto L71
    L68:
        r111 = r17.gravity;
    L71:
        int r34 = Math.max(r110, r31);
        if (r25 == true) goto L74;
    L76:
        r25 = false;
    L78:
        if (r17.weight <= 0.0f) goto L83;
        if (r23 == true) goto L82;
        r29 = r31;
    L82:
        r14 = Math.max(r14, r29);
    L87:
        r5 = r5 + getChildrenSkipCount(r21, r5);
        r6 = r34;
        r7 = r32;
        goto L88
    L83:
        if (r23 != 0) goto L86;
        r29 = r31;
    L86:
        r11 = Math.max(r11, r29);
        goto L87
    L74:
        if (r17.height != (-1)) goto L76;
        r25 = true;
        goto L78
    L58:
        if (r17.height != (-1)) goto L60;
        r23 = true;
        r26 = true;
        goto L61
    L35:
        r22 = true;
        goto L36
    L32:
        int r35 = this.mTotalLength;
        this.mTotalLength = Math.max(r35, (r17.leftMargin + r35) + r17.rightMargin);
    L38:
        if (r17.width == 0) goto L40;
    L42:
        byte r36 = -2;
        int r37 = Integer.MIN_VALUE;
    L44:
        if (r32 != 0.0f) goto L46;
        int r38 = this.mTotalLength;
    L47:
        r8 = r8;
        r9 = r9;
        r12 = r12;
        r110 = r27;
        r20 = 1073741824;
        r28 = r4;
        r13 = r13;
        int r113 = r37;
        measureChildBeforeLayout(r16, r5, r39, r38, r40, 0);
        r21 = r16;
        if (r113 == Integer.MIN_VALUE) goto L50;
        r17.width = r113;
    L50:
        int r41 = r21.getMeasuredWidth();
        if (r18 == false) goto L53;
        this.mTotalLength += ((r17.leftMargin + r41) + r17.rightMargin) + getNextLocationOffset(r21);
    L54:
        if (r28 == false) goto L56;
        r15 = Math.max(r41, r15);
        goto L56
    L53:
        int r42 = this.mTotalLength;
        this.mTotalLength = Math.max(r42, (((r42 + r41) + r17.leftMargin) + r17.rightMargin) + getNextLocationOffset(r21));
        goto L54
    L46:
        r38 = 0;
        goto L47
    L40:
        if (r17.weight <= 0.0f) goto L42;
        r36 = -2;
        r17.width = -2;
        r37 = 0;
        goto L44
    L89:
        boolean r310 = r1;
        int r311 = r8;
        int r312 = r9;
        int[] r313 = r12;
        int[] r210 = r13;
        int r43 = r24;
        boolean r211 = r4;
        if (this.mTotalLength <= 0) goto L94;
        int r44 = r311;
        if (hasDividerBeforeChildAt(r44) == false) goto L95;
        this.mTotalLength += this.mDividerWidth;
    L95:
        int r45 = r313[1];
        if (r45 == (-1)) goto L98;
    L105:
        int r46 = Math.max(r27, Math.max(r313[3], Math.max(r313[0], Math.max(r45, r313[2]))) + Math.max(r210[3], Math.max(r210[0], Math.max(r210[1], r210[2]))));
    L106:
        if (r211 == false) goto L127;
        int r47 = r312;
        if (r47 == Integer.MIN_VALUE) goto L112;
        if (r47 == 0) goto L112;
    L111:
        float r314 = r7;
    L128:
        int r315 = r46;
        int r48 = this.mTotalLength + (getPaddingLeft() + getPaddingRight());
        this.mTotalLength = r48;
        int r49 = View.resolveSizeAndState(Math.max(r48, getSuggestedMinimumWidth()), r39, 0);
        int r50 = (16777215 & r49) - this.mTotalLength;
        if (r22 == true) goto L150;
        if (r50 != 0) goto L132;
    L134:
        int r51 = Math.max(r11, r14);
        if (r211 == true) goto L137;
    L149:
        int r212 = r49;
        int r213 = r43;
        int r214 = ViewCompat.MEASURED_STATE_MASK;
    L221:
        if (r25 == false) goto L223;
    L225:
        r51 = r315;
    L226:
        setMeasuredDimension(r212 | (r213 & r214), View.resolveSizeAndState(Math.max(r51 + (getPaddingTop() + getPaddingBottom()), getSuggestedMinimumHeight()), r40, r213 << 16));
        if (r26 == false) goto L244;
        forceUniformHeight(r44, r39);
        return;
    L244:
        return;
    L223:
        if (r10 == 1073741824) goto L225;
    L137:
        if (r47 == 1073741824) goto L149;
        int r52 = 0;
    L139:
        if (r52 >= r44) goto L149;
        View r53 = getVirtualChildAt(r52);
        if (r53 == null) goto L148;
        if (r53.getVisibility() == 8) goto L148;
        if (((LayoutParams) r53.getLayoutParams()).weight <= 0.0f) goto L148;
        r53.measure(View.MeasureSpec.makeMeasureSpec(r15, 1073741824), View.MeasureSpec.makeMeasureSpec(r53.getMeasuredHeight(), 1073741824));
    L148:
        r52 = r52 + 1;
        goto L139
    L132:
        if (r314 <= 0.0f) goto L134;
    L150:
        float r54 = this.mWeightSum;
        if (r54 <= 0.0f) goto L153;
        r314 = r54;
    L153:
        r313[3] = -1;
        r313[2] = -1;
        r313[1] = -1;
        r313[0] = -1;
        r210[3] = -1;
        r210[2] = -1;
        r210[1] = -1;
        r210[0] = -1;
        this.mTotalLength = 0;
        int r55 = r43;
        int r56 = -1;
        int r114 = 0;
    L154:
        if (r114 >= r44) goto L209;
        View r115 = getVirtualChildAt(r114);
        if (r115 != null) goto L158;
    L207:
        r49 = r49;
    L208:
        r114 = r114 + 1;
        r49 = r49;
        goto L154
    L158:
        if (r115.getVisibility() == 8) goto L207;
        LayoutParams r116 = (LayoutParams) r115.getLayoutParams();
        float r57 = r116.weight;
        if (r57 <= 0.0f) goto L178;
        int r117 = (int) ((r50 * r57) / r314);
        r314 = r314 - r57;
        r50 = r50 - r117;
        int r58 = getChildMeasureSpec(r40, ((getPaddingTop() + getPaddingBottom()) + r116.topMargin) + r116.bottomMargin, r116.height);
        if (r116.width != 0) goto L171;
        int r59 = 1073741824;
        if (r47 != 1073741824) goto L172;
        if (r117 > 0) goto L170;
        r117 = 0;
    L170:
        r115.measure(View.MeasureSpec.makeMeasureSpec(r117, 1073741824), r58);
    L176:
        r55 = View.combineMeasuredStates(r55, r115.getMeasuredState() & ViewCompat.MEASURED_STATE_MASK);
    L172:
        int r118 = r115.getMeasuredWidth() + r117;
        if (r118 >= 0) goto L175;
        r118 = 0;
    L175:
        r115.measure(View.MeasureSpec.makeMeasureSpec(r118, r59), r58);
        goto L176
    L171:
        r59 = 1073741824;
    L178:
        if (r18 == false) goto L180;
        this.mTotalLength += ((r115.getMeasuredWidth() + r116.leftMargin) + r116.rightMargin) + getNextLocationOffset(r115);
    L182:
        if (r10 != 1073741824) goto L184;
    L186:
        boolean r60 = false;
    L187:
        int r61 = r116.topMargin + r116.bottomMargin;
        int r119 = r115.getMeasuredHeight() + r61;
        r56 = Math.max(r56, r119);
        if (r60 == true) goto L191;
        r61 = r119;
    L191:
        int r62 = Math.max(r11, r61);
        if (r25 == false) goto L196;
        int r120 = -1;
        if (r116.height != (-1)) goto L197;
        boolean r63 = true;
    L198:
        if (r310 == false) goto L206;
        int r121 = r115.getBaseline();
        if (r121 == r120) goto L206;
        if (r116.gravity >= 0) goto L204;
        int r122 = this.mGravity;
    L205:
        int r123 = (((r122 & 112) >> 4) & (-2)) >> 1;
        r313[r123] = Math.max(r313[r123], r121);
        r210[r123] = Math.max(r210[r123], r119 - r121);
        goto L206
    L204:
        r122 = r116.gravity;
    L206:
        r11 = r62;
        r25 = r63;
    L197:
        r63 = false;
        goto L198
    L196:
        r120 = -1;
        goto L197
    L184:
        if (r116.height != (-1)) goto L186;
        r60 = true;
        goto L187
    L180:
        int r64 = this.mTotalLength;
        this.mTotalLength = Math.max(r64, (((r115.getMeasuredWidth() + r64) + r116.leftMargin) + r116.rightMargin) + getNextLocationOffset(r115));
        goto L182
    L209:
        r212 = r49;
        r214 = ViewCompat.MEASURED_STATE_MASK;
        this.mTotalLength += getPaddingLeft() + getPaddingRight();
        int r65 = r313[1];
        if (r65 == (-1)) goto L212;
    L219:
        int r66 = Math.max(r56, Math.max(r313[3], Math.max(r313[0], Math.max(r65, r313[2]))) + Math.max(r210[3], Math.max(r210[0], Math.max(r210[1], r210[2]))));
    L220:
        r315 = r66;
        r213 = r55;
        r51 = r11;
        goto L221
    L212:
        if (r313[0] != (-1)) goto L219;
        if (r313[2] != (-1)) goto L219;
        if (r313[3] != (-1)) goto L219;
        r66 = r56;
    L112:
        this.mTotalLength = 0;
        int r67 = 0;
    L113:
        if (r67 >= r44) goto L111;
        View r68 = getVirtualChildAt(r67);
        if (r68 != null) goto L118;
        this.mTotalLength += measureNullChild(r67);
    L126:
        r67 = r67 + 1;
        r7 = r7;
        r46 = r46;
        goto L113
    L118:
        if (r68.getVisibility() != 8) goto L122;
        r67 = r67 + getChildrenSkipCount(r68, r67);
        goto L126
    L122:
        LayoutParams r124 = (LayoutParams) r68.getLayoutParams();
        if (r18 == false) goto L125;
        this.mTotalLength += ((r124.leftMargin + r15) + r124.rightMargin) + getNextLocationOffset(r68);
        goto L126
    L125:
        r7 = r7;
        int r69 = this.mTotalLength;
        this.mTotalLength = Math.max(r69, (((r69 + r15) + r124.leftMargin) + r124.rightMargin) + getNextLocationOffset(r68));
        goto L126
    L127:
        r314 = r7;
        r47 = r312;
        goto L128
    L98:
        if (r313[0] != (-1)) goto L105;
        if (r313[2] != (-1)) goto L105;
        if (r313[3] != (-1)) goto L105;
        r46 = r27;
        goto L106
    L94:
        r44 = r311;
        goto L95
    L10:
        r18 = false;
        goto L11
    L5:
        if (this.mMaxDescent != null) goto L7;
        goto L6
    }

    private void forceUniformHeight(int r10, int r11) {
        int r6 = View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 1073741824);
        int r0 = 0;
    L3:
        if (r0 >= r10) goto L11;
        View r3 = this.getVirtualChildAt(r0);
        if (r3.getVisibility() == 8) goto L9;
        LayoutParams r1 = (LayoutParams) r3.getLayoutParams();
        if (r1.height != (-1)) goto L9;
        int r8 = r1.width;
        r1.width = r3.getMeasuredWidth();
        LinearLayoutCompat r2 = this;
        int r4 = r11;
        r2.measureChildWithMargins(r3, r4, 0, r6, 0);
        r1.width = r8;
    L10:
        r0 = r0 + 1;
        LinearLayoutCompat this = r2;
        r11 = r4;
    L9:
        r2 = this;
        r4 = r11;
        goto L10
    }

    void measureChildBeforeLayout(View r1, int r2, int r3, int r4, int r5, int r6) {
        measureChildWithMargins(r1, r3, r4, r5, r6);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean r2, int r3, int r4, int r5, int r6) {
        if (this.mOrientation != 1) goto L6;
        layoutVertical(r3, r4, r5, r6);
        return;
    L6:
        layoutHorizontal(r3, r4, r5, r6);
    }

    void layoutVertical(int r12, int r13, int r14, int r15) {
        int r0 = getPaddingLeft();
        int r16 = r14 - r12;
        int r17 = r16 - getPaddingRight();
        int r18 = (r16 - r0) - getPaddingRight();
        int r1 = getVirtualChildCount();
        int r2 = this.mGravity;
        int r3 = r2 & 112;
        int r4 = r2 & GravityCompat.RELATIVE_HORIZONTAL_GRAVITY_MASK;
        if (r3 != 16) goto L5;
        int r19 = getPaddingTop() + (((r15 - r13) - this.mTotalLength) / 2);
    L9:
        int r110 = 0;
    L10:
        if (r110 >= r1) goto L33;
        View r5 = this.getVirtualChildAt(r110);
        if (r5 != null) goto L15;
        r19 = r19 + this.measureNullChild(r110);
    L31:
        LinearLayoutCompat r6 = this;
    L32:
        r110 = r110 + 1;
        LinearLayoutCompat this = r6;
        goto L10
    L15:
        if (r5.getVisibility() == 8) goto L31;
        int r7 = r5.getMeasuredWidth();
        int r8 = r5.getMeasuredHeight();
        LayoutParams r10 = (LayoutParams) r5.getLayoutParams();
        int r9 = r10.gravity;
        if (r9 >= 0) goto L19;
        r9 = r4;
    L19:
        int r11 = GravityCompat.getAbsoluteGravity(r9, this.getLayoutDirection()) & 7;
        if (r11 != 1) goto L22;
        int r20 = (((r18 - r7) / 2) + r0) + r10.leftMargin;
        int r21 = r10.rightMargin;
    L26:
        int r22 = r20 - r21;
    L27:
        int r23 = r22;
        if (this.hasDividerBeforeChildAt(r110) == false) goto L30;
        r19 = r19 + this.mDividerHeight;
    L30:
        int r111 = r19 + r10.topMargin;
        int r24 = r111 + this.getLocationOffset(r5);
        r6 = this;
        r6.setChildFrame(r5, r23, r24, r7, r8);
        r19 = r111 + ((r8 + r10.bottomMargin) + r6.getNextLocationOffset(r5));
        r110 = r110 + r6.getChildrenSkipCount(r5, r110);
        goto L32
    L22:
        if (r11 == 5) goto L24;
        r22 = r10.leftMargin + r0;
        goto L27
    L24:
        r20 = r17 - r7;
        r21 = r10.rightMargin;
        goto L26
    L33:
        return;
    L5:
        if (r3 == 80) goto L7;
        r19 = getPaddingTop();
        goto L9
    L7:
        r19 = ((getPaddingTop() + r15) - r13) - this.mTotalLength;
        goto L9
    }

    void layoutHorizontal(int r22, int r23, int r24, int r25) {
        boolean r1 = ViewUtils.isLayoutRtl(this);
        int r6 = getPaddingTop();
        int r2 = r25 - r23;
        int r7 = r2 - getPaddingBottom();
        int r8 = (r2 - r6) - getPaddingBottom();
        int r9 = getVirtualChildCount();
        int r3 = this.mGravity;
        int r10 = r3 & 112;
        boolean r11 = this.mBaselineAligned;
        int[] r12 = this.mMaxAscent;
        int[] r13 = this.mMaxDescent;
        int r4 = GravityCompat.getAbsoluteGravity(8388615 & r3, getLayoutDirection());
        char r14 = 2;
        char r15 = 1;
        if (r4 != 1) goto L5;
        int r5 = getPaddingLeft() + (((r24 - r22) - this.mTotalLength) / 2);
    L10:
        if (r1 == false) goto L12;
        int r16 = r9 - 1;
        int r17 = -1;
    L13:
        int r18 = 0;
    L14:
        if (r18 >= r9) goto L52;
        int r19 = r16 + (r17 * r18);
        int r20 = r18;
        View r21 = getVirtualChildAt(r19);
        if (r21 != null) goto L18;
        r5 = r5 + measureNullChild(r19);
        int r26 = r20;
        int r110 = r6;
        char r27 = r14;
        char r28 = r15;
    L51:
        r18 = r26 + 1;
        r14 = r27;
        r15 = r28;
        r6 = r110;
        goto L14
    L18:
        r27 = r14;
        r28 = r15;
        if (r21.getVisibility() == 8) goto L50;
        int r111 = r21.getMeasuredWidth();
        int r29 = r21.getMeasuredHeight();
        LayoutParams r30 = (LayoutParams) r21.getLayoutParams();
        int r210 = r5;
        if (r11 == false) goto L25;
        int r112 = r29;
        if (r30.height == (-1)) goto L26;
        int r31 = r21.getBaseline();
    L27:
        int r32 = r30.gravity;
        if (r32 >= 0) goto L30;
        r32 = r10;
    L30:
        int r33 = r32 & 112;
        r110 = r6;
        if (r33 != 16) goto L33;
        int r34 = (r110 + ((r8 - r112) / 2)) + r30.topMargin;
        int r35 = r30.bottomMargin;
    L44:
        r34 = r34 - r35;
    L46:
        if (hasDividerBeforeChildAt(r19) == false) goto L48;
        int r36 = r210 + this.mDividerWidth;
    L49:
        int r37 = r30.leftMargin + r36;
        setChildFrame(r21, getLocationOffset(r21) + r37, r34, r111, r112);
        int r38 = r37 + ((r30.rightMargin + r111) + getNextLocationOffset(r21));
        r26 = getChildrenSkipCount(r21, r19) + r20;
        r5 = r38;
        goto L51
    L48:
        r36 = r210;
        goto L49
    L33:
        if (r33 != 48) goto L35;
        r34 = r110 + r30.topMargin;
        if (r31 == (-1)) goto L46;
        r34 = r34 + (r12[r28] - r31);
        goto L46
    L35:
        if (r33 == 80) goto L37;
        r34 = r110;
        goto L46
    L37:
        r34 = (r7 - r112) - r30.bottomMargin;
        if (r31 == (-1)) goto L46;
        r35 = r13[r27] - (r21.getMeasuredHeight() - r31);
    L26:
        r31 = -1;
        goto L27
    L25:
        r112 = r29;
        goto L26
    L50:
        r110 = r6;
        r26 = r20;
        goto L51
    L52:
        return;
    L12:
        r16 = 0;
        r17 = 1;
        goto L13
    L5:
        if (r4 == 5) goto L7;
        r5 = getPaddingLeft();
        goto L10
    L7:
        r5 = ((getPaddingLeft() + r24) - r22) - this.mTotalLength;
        goto L10
    }

    private void setChildFrame(View r1, int r2, int r3, int r4, int r5) {
        r1.layout(r2, r3, r4 + r2, r5 + r3);
    }

    public void setOrientation(int r2) {
        if (this.mOrientation == r2) goto L6;
        this.mOrientation = r2;
        requestLayout();
        return;
    }

    public int getOrientation() {
        return this.mOrientation;
    }

    public void setGravity(int r2) {
        if (this.mGravity != r2) goto L5;
        return;
    L5:
        if ((8388615 & r2) != 0) goto L8;
        r2 = r2 | GravityCompat.START;
    L8:
        if ((r2 & 112) != 0) goto L10;
        r2 = r2 | 48;
    L10:
        this.mGravity = r2;
        requestLayout();
    }

    public int getGravity() {
        return this.mGravity;
    }

    public void setHorizontalGravity(int r3) {
        int r4 = r3 & GravityCompat.RELATIVE_HORIZONTAL_GRAVITY_MASK;
        int r1 = this.mGravity;
        if ((8388615 & r1) == r4) goto L6;
        this.mGravity = r4 | ((-8388616) & r1);
        requestLayout();
        return;
    }

    public void setVerticalGravity(int r3) {
        int r4 = r3 & 112;
        int r0 = this.mGravity;
        if ((r0 & 112) == r4) goto L6;
        this.mGravity = r4 | (r0 & (-113));
        requestLayout();
        return;
    }

    @Override // android.view.ViewGroup
    public LayoutParams generateLayoutParams(AttributeSet r2) {
        return new LayoutParams(getContext(), r2);
    }

    @Override // android.view.ViewGroup
    protected LayoutParams generateDefaultLayoutParams() {
        int r2 = this.mOrientation;
        if (r2 != 0) goto L7;
        return new LayoutParams(-2, -2);
    L7:
        if (r2 == 1) goto L9;
        return null;
    L9:
        return new LayoutParams(-1, -2);
    }

    @Override // android.view.ViewGroup
    protected LayoutParams generateLayoutParams(ViewGroup.LayoutParams r1) {
        if ((r1 instanceof LayoutParams) == false) goto L7;
        return new LayoutParams((LayoutParams) r1);
    L7:
        if ((r1 instanceof ViewGroup.MarginLayoutParams) == false) goto L11;
        return new LayoutParams((ViewGroup.MarginLayoutParams) r1);
    L11:
        return new LayoutParams(r1);
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams r1) {
        return r1 instanceof LayoutParams;
    }

    @Override // android.view.View
    public void onInitializeAccessibilityEvent(AccessibilityEvent r1) {
        super.onInitializeAccessibilityEvent(r1);
        r1.setClassName(ACCESSIBILITY_CLASS_NAME);
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo r1) {
        super.onInitializeAccessibilityNodeInfo(r1);
        r1.setClassName(ACCESSIBILITY_CLASS_NAME);
    }
}
