package co.ujet.android.libs.flowLayout;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import co.ujet.android.ui.R;
import com.adobe.marketing.mobile.analytics.internal.AnalyticsConstants;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\u0018\u00002\u00020\u0001:\u0001\u0010B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR$\u0010\u000f\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u00068F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u0011"}, d2 = {"Lco/ujet/android/libs/flowLayout/FlowLayout;", "Landroid/view/ViewGroup;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyle", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "gravityValue", "getGravity", "()I", "setGravity", "(I)V", "gravity", "LayoutParams", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
public final class FlowLayout extends ViewGroup {
    public int a;
    public final ArrayList b;
    public final ArrayList c;
    public final ArrayList d;

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lco/ujet/android/libs/flowLayout/FlowLayout$LayoutParams;", "Landroid/view/ViewGroup$MarginLayoutParams;", "ujet_basicRelease"}, k = 1, mv = {1, 8, 0})
    public static final class LayoutParams extends ViewGroup.MarginLayoutParams {
        public final int a;

        public LayoutParams(int i, int i2) {
            super(i, i2);
            this.a = -1;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            Intrinsics.checkNotNullParameter(context, AnalyticsConstants.ANALYTICS_REQUEST_CONTEXT_DATA_KEY);
            this.a = -1;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.FlowLayout_Layout);
            Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "c.obtainStyledAttributes…leable.FlowLayout_Layout)");
            try {
                int i = typedArrayObtainStyledAttributes.getInt(R.styleable.FlowLayout_Layout_android_layout_gravity, -1);
                typedArrayObtainStyledAttributes.recycle();
                this.a = i;
            } catch (Throwable th) {
                typedArrayObtainStyledAttributes.recycle();
                throw th;
            }
        }

        public LayoutParams(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.a = -1;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public FlowLayout(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        Intrinsics.checkNotNullParameter(layoutParams, "p");
        return super.checkLayoutParams(layoutParams) && (layoutParams instanceof LayoutParams);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new LayoutParams(-1, -1);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        Intrinsics.checkNotNullParameter(attributeSet, "attrs");
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "context");
        return new LayoutParams(context, attributeSet);
    }

    /* JADX INFO: renamed from: getGravity, reason: from getter */
    public final int getA() {
        return this.a;
    }

    /* JADX WARN: Code duplicated, block: B:58:0x018b  */
    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        float f;
        int i5;
        int i6;
        int i7;
        int i8;
        FlowLayout flowLayout = this;
        flowLayout.b.clear();
        flowLayout.c.clear();
        flowLayout.d.clear();
        int width = flowLayout.getWidth();
        int height = flowLayout.getHeight();
        int paddingTop = flowLayout.getPaddingTop();
        ArrayList arrayList = new ArrayList();
        int i9 = flowLayout.a & 7;
        if (i9 != 1) {
            f = (i9 == 3 || i9 != 5) ? 0.0f : 1.0f;
        } else {
            f = 0.5f;
        }
        int childCount = flowLayout.getChildCount();
        int i10 = 0;
        int iCoerceAtLeast = 0;
        int i11 = 0;
        while (true) {
            i5 = 8;
            if (i10 >= childCount) {
                break;
            }
            View childAt = flowLayout.getChildAt(i10);
            if (childAt.getVisibility() != 8) {
                ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type co.ujet.android.libs.flowLayout.FlowLayout.LayoutParams");
                LayoutParams layoutParams2 = (LayoutParams) layoutParams;
                int measuredWidth = childAt.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) layoutParams2).leftMargin + ((ViewGroup.MarginLayoutParams) layoutParams2).rightMargin;
                int measuredHeight = childAt.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin + ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin;
                if (i11 + measuredWidth > width) {
                    flowLayout.c.add(Integer.valueOf(iCoerceAtLeast));
                    flowLayout.b.add(arrayList);
                    flowLayout.d.add(Integer.valueOf(flowLayout.getPaddingLeft() + ((int) ((width - i11) * f))));
                    paddingTop += iCoerceAtLeast;
                    arrayList = new ArrayList();
                    iCoerceAtLeast = 0;
                    i11 = 0;
                }
                i11 += measuredWidth;
                iCoerceAtLeast = RangesKt.coerceAtLeast(iCoerceAtLeast, measuredHeight);
                Intrinsics.checkNotNullExpressionValue(childAt, "child");
                arrayList.add(childAt);
            }
            i10++;
        }
        flowLayout.c.add(Integer.valueOf(iCoerceAtLeast));
        flowLayout.b.add(arrayList);
        flowLayout.d.add(Integer.valueOf(flowLayout.getPaddingLeft() + ((int) ((width - i11) * f))));
        int i12 = paddingTop + iCoerceAtLeast;
        int i13 = flowLayout.a & 112;
        if (i13 != 16) {
            i6 = i13 != 80 ? 0 : height - i12;
        } else {
            i6 = (height - i12) / 2;
        }
        int size = flowLayout.b.size();
        int paddingTop2 = flowLayout.getPaddingTop();
        int i14 = 0;
        while (i14 < size) {
            int iIntValue = ((Number) flowLayout.c.get(i14)).intValue();
            List list = (List) flowLayout.b.get(i14);
            int iIntValue2 = ((Number) flowLayout.d.get(i14)).intValue();
            int size2 = list.size();
            int i15 = 0;
            while (i15 < size2) {
                View view = (View) list.get(i15);
                if (view.getVisibility() == i5) {
                    size = size;
                } else {
                    ViewGroup.LayoutParams layoutParams3 = view.getLayoutParams();
                    Intrinsics.checkNotNull(layoutParams3, "null cannot be cast to non-null type co.ujet.android.libs.flowLayout.FlowLayout.LayoutParams");
                    LayoutParams layoutParams4 = (LayoutParams) layoutParams3;
                    if (((ViewGroup.MarginLayoutParams) layoutParams4).height == -1) {
                        int i16 = ((ViewGroup.MarginLayoutParams) layoutParams4).width;
                        if (i16 == -1) {
                            i8 = 1073741824;
                        } else {
                            if (i16 >= 0) {
                                i8 = 1073741824;
                            } else {
                                i8 = Integer.MIN_VALUE;
                            }
                            view.measure(View.MeasureSpec.makeMeasureSpec(i16, i8), View.MeasureSpec.makeMeasureSpec((iIntValue - ((ViewGroup.MarginLayoutParams) layoutParams4).topMargin) - ((ViewGroup.MarginLayoutParams) layoutParams4).bottomMargin, 1073741824));
                        }
                        i16 = i11;
                        view.measure(View.MeasureSpec.makeMeasureSpec(i16, i8), View.MeasureSpec.makeMeasureSpec((iIntValue - ((ViewGroup.MarginLayoutParams) layoutParams4).topMargin) - ((ViewGroup.MarginLayoutParams) layoutParams4).bottomMargin, 1073741824));
                    }
                    int measuredWidth2 = view.getMeasuredWidth();
                    int measuredHeight2 = view.getMeasuredHeight();
                    if (Gravity.isVertical(layoutParams4.a)) {
                        int i17 = layoutParams4.a;
                        if (i17 == 16 || i17 == 17) {
                            i7 = (((iIntValue - measuredHeight2) - ((ViewGroup.MarginLayoutParams) layoutParams4).topMargin) - ((ViewGroup.MarginLayoutParams) layoutParams4).bottomMargin) / 2;
                        } else if (i17 != 80) {
                            i7 = 0;
                        } else {
                            i7 = ((iIntValue - measuredHeight2) - ((ViewGroup.MarginLayoutParams) layoutParams4).topMargin) - ((ViewGroup.MarginLayoutParams) layoutParams4).bottomMargin;
                        }
                    } else {
                        i7 = 0;
                    }
                    int i18 = ((ViewGroup.MarginLayoutParams) layoutParams4).leftMargin;
                    int i19 = ((ViewGroup.MarginLayoutParams) layoutParams4).topMargin;
                    view.layout(iIntValue2 + i18, paddingTop2 + i19 + i7 + i6, iIntValue2 + measuredWidth2 + i18, paddingTop2 + measuredHeight2 + i19 + i7 + i6);
                    iIntValue2 = measuredWidth2 + ((ViewGroup.MarginLayoutParams) layoutParams4).leftMargin + ((ViewGroup.MarginLayoutParams) layoutParams4).rightMargin + iIntValue2;
                }
                i15++;
                size = size;
                i5 = 8;
            }
            paddingTop2 += iIntValue;
            i14++;
            flowLayout = this;
            i5 = 8;
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x004c A[PHI: r3 r5 r13 r14
  0x004c: PHI (r3v8 int) = (r3v4 int), (r3v1 int) binds: [B:34:0x00dc, B:10:0x004a] A[DONT_GENERATE, DONT_INLINE]
  0x004c: PHI (r5v14 int) = (r5v10 int), (r5v1 int) binds: [B:34:0x00dc, B:10:0x004a] A[DONT_GENERATE, DONT_INLINE]
  0x004c: PHI (r13v5 int) = (r13v2 int), (r13v1 int) binds: [B:34:0x00dc, B:10:0x004a] A[DONT_GENERATE, DONT_INLINE]
  0x004c: PHI (r14v4 int) = (r14v2 int), (r14v1 int) binds: [B:34:0x00dc, B:10:0x004a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:25:0x008c  */
    /* JADX WARN: Code duplicated, block: B:26:0x0091 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:27:0x0093  */
    /* JADX WARN: Code duplicated, block: B:28:0x0098  */
    /* JADX WARN: Code duplicated, block: B:31:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:33:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:49:0x00e0 A[SYNTHETIC] */
    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        int i4;
        int i5;
        int measuredWidth;
        int i6;
        int iCoerceAtLeast;
        super.onMeasure(i, i2);
        int size = (View.MeasureSpec.getSize(i) - getPaddingLeft()) - getPaddingRight();
        int size2 = View.MeasureSpec.getSize(i2);
        int mode = View.MeasureSpec.getMode(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        int paddingBottom = getPaddingBottom() + getPaddingTop();
        int childCount = getChildCount();
        int i7 = paddingBottom;
        int i8 = 0;
        int i9 = 0;
        int iCoerceAtLeast2 = 0;
        int i10 = 0;
        while (i9 < childCount) {
            View childAt = getChildAt(i9);
            boolean z = i9 == childCount + (-1);
            if (childAt.getVisibility() != 8) {
                measureChildWithMargins(childAt, i, i8, i2, i7);
                ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type co.ujet.android.libs.flowLayout.FlowLayout.LayoutParams");
                LayoutParams layoutParams2 = (LayoutParams) layoutParams;
                int i11 = ((ViewGroup.MarginLayoutParams) layoutParams2).width;
                if (i11 == -1) {
                    i11 = size - (((ViewGroup.MarginLayoutParams) layoutParams2).leftMargin + ((ViewGroup.MarginLayoutParams) layoutParams2).rightMargin);
                } else {
                    if (i11 == -2) {
                        i11 = size - (((ViewGroup.MarginLayoutParams) layoutParams2).leftMargin + ((ViewGroup.MarginLayoutParams) layoutParams2).rightMargin);
                    } else {
                        if (i11 < 0) {
                            i11 = size;
                        }
                        i4 = ((ViewGroup.MarginLayoutParams) layoutParams2).height;
                        if (i4 >= 0) {
                            i5 = 1073741824;
                        } else if (mode2 == 0) {
                            i5 = 0;
                            i4 = 0;
                        } else {
                            i5 = Integer.MIN_VALUE;
                            i4 = size2;
                        }
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(i11, i3), View.MeasureSpec.makeMeasureSpec(i4, i5));
                        measuredWidth = childAt.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) layoutParams2).leftMargin + ((ViewGroup.MarginLayoutParams) layoutParams2).rightMargin;
                        i6 = i8 + measuredWidth;
                        if (i6 > size) {
                            iCoerceAtLeast2 = RangesKt.coerceAtLeast(iCoerceAtLeast2, i8);
                            i7 += i10;
                            iCoerceAtLeast = childAt.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin + ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin;
                            i8 = measuredWidth;
                        } else {
                            iCoerceAtLeast = RangesKt.coerceAtLeast(i10, childAt.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin + ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin);
                            i8 = i6;
                            i7 = i7;
                        }
                        i10 = iCoerceAtLeast;
                        if (z) {
                            iCoerceAtLeast2 = RangesKt.coerceAtLeast(iCoerceAtLeast2, i8);
                            i7 += i10;
                        }
                    }
                    i3 = Integer.MIN_VALUE;
                    i4 = ((ViewGroup.MarginLayoutParams) layoutParams2).height;
                    if (i4 >= 0) {
                        i5 = 1073741824;
                    } else if (mode2 == 0) {
                        i5 = 0;
                        i4 = 0;
                    } else {
                        i5 = Integer.MIN_VALUE;
                        i4 = size2;
                    }
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(i11, i3), View.MeasureSpec.makeMeasureSpec(i4, i5));
                    measuredWidth = childAt.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) layoutParams2).leftMargin + ((ViewGroup.MarginLayoutParams) layoutParams2).rightMargin;
                    i6 = i8 + measuredWidth;
                    if (i6 > size) {
                        iCoerceAtLeast2 = RangesKt.coerceAtLeast(iCoerceAtLeast2, i8);
                        i7 += i10;
                        iCoerceAtLeast = childAt.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin + ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin;
                        i8 = measuredWidth;
                    } else {
                        iCoerceAtLeast = RangesKt.coerceAtLeast(i10, childAt.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin + ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin);
                        i8 = i6;
                        i7 = i7;
                    }
                    i10 = iCoerceAtLeast;
                    if (z) {
                        iCoerceAtLeast2 = RangesKt.coerceAtLeast(iCoerceAtLeast2, i8);
                        i7 += i10;
                    }
                }
                i3 = 1073741824;
                i4 = ((ViewGroup.MarginLayoutParams) layoutParams2).height;
                if (i4 >= 0) {
                    i5 = 1073741824;
                } else if (mode2 == 0) {
                    i5 = 0;
                    i4 = 0;
                } else {
                    i5 = Integer.MIN_VALUE;
                    i4 = size2;
                }
                childAt.measure(View.MeasureSpec.makeMeasureSpec(i11, i3), View.MeasureSpec.makeMeasureSpec(i4, i5));
                measuredWidth = childAt.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) layoutParams2).leftMargin + ((ViewGroup.MarginLayoutParams) layoutParams2).rightMargin;
                i6 = i8 + measuredWidth;
                if (i6 > size) {
                    iCoerceAtLeast2 = RangesKt.coerceAtLeast(iCoerceAtLeast2, i8);
                    i7 += i10;
                    iCoerceAtLeast = childAt.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin + ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin;
                    i8 = measuredWidth;
                } else {
                    iCoerceAtLeast = RangesKt.coerceAtLeast(i10, childAt.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin + ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin);
                    i8 = i6;
                    i7 = i7;
                }
                i10 = iCoerceAtLeast;
                if (z) {
                    iCoerceAtLeast2 = RangesKt.coerceAtLeast(iCoerceAtLeast2, i8);
                    i7 += i10;
                }
            } else if (z) {
                iCoerceAtLeast2 = RangesKt.coerceAtLeast(iCoerceAtLeast2, i8);
                i7 += i10;
            }
            i9++;
        }
        int i12 = i7;
        int paddingRight = getPaddingRight() + getPaddingLeft() + iCoerceAtLeast2;
        if (mode != 1073741824) {
            size = paddingRight;
        }
        if (mode2 != 1073741824) {
            size2 = i12;
        }
        setMeasuredDimension(size, size2);
    }

    public final void setGravity(int i) {
        if (this.a != i) {
            if ((8388615 & i) == 0) {
                i = 8388611;
            }
            if ((i & 112) == 0) {
                i = 48;
            }
            this.a = i;
            requestLayout();
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public FlowLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        Intrinsics.checkNotNullParameter(layoutParams, "p");
        return new LayoutParams(layoutParams);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public FlowLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = 8388659;
        this.b = new ArrayList();
        this.c = new ArrayList();
        this.d = new ArrayList();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.FlowLayout, i, 0);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "context.obtainStyledAttr…ut, defStyle, 0\n        )");
        try {
            int i2 = typedArrayObtainStyledAttributes.getInt(R.styleable.FlowLayout_android_gravity, -1);
            if (i2 > 0) {
                setGravity(i2);
            }
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public /* synthetic */ FlowLayout(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }
}
