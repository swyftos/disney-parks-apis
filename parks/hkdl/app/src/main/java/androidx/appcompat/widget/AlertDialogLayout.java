package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.core.view.q0;
import com.baidu.location.LocationConst;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public class AlertDialogLayout extends LinearLayoutCompat {
    public AlertDialogLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0036  */
    private void forceUniformWidth(int i6, int i7) {
        AlertDialogLayout alertDialogLayout;
        int i8;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 1073741824);
        int i9 = 0;
        while (i9 < i6) {
            View childAt = this.getChildAt(i9);
            if (childAt.getVisibility() != 8) {
                LinearLayoutCompat.a aVar = (LinearLayoutCompat.a) childAt.getLayoutParams();
                if (((LinearLayout.LayoutParams) aVar).width == -1) {
                    int i10 = ((LinearLayout.LayoutParams) aVar).height;
                    ((LinearLayout.LayoutParams) aVar).height = childAt.getMeasuredHeight();
                    alertDialogLayout = this;
                    i8 = i7;
                    alertDialogLayout.measureChildWithMargins(childAt, iMakeMeasureSpec, 0, i8, 0);
                    ((LinearLayout.LayoutParams) aVar).height = i10;
                } else {
                    alertDialogLayout = this;
                    i8 = i7;
                }
            } else {
                alertDialogLayout = this;
                i8 = i7;
            }
            i9++;
            this = alertDialogLayout;
            i7 = i8;
        }
    }

    private static int h(View view) {
        int iZ = q0.z(view);
        if (iZ > 0) {
            return iZ;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            if (viewGroup.getChildCount() == 1) {
                return h(viewGroup.getChildAt(0));
            }
        }
        return 0;
    }

    private boolean i(int i6, int i7) {
        int iCombineMeasuredStates;
        int iH;
        int measuredHeight;
        int measuredHeight2;
        int childCount = getChildCount();
        View view = null;
        View view2 = null;
        View view3 = null;
        for (int i8 = 0; i8 < childCount; i8++) {
            View childAt = getChildAt(i8);
            if (childAt.getVisibility() != 8) {
                int id = childAt.getId();
                if (id == i.f.O) {
                    view = childAt;
                } else if (id == i.f.f16844k) {
                    view2 = childAt;
                } else {
                    if ((id != i.f.f16846m && id != i.f.f16848o) || view3 != null) {
                        return false;
                    }
                    view3 = childAt;
                }
            }
        }
        int mode = View.MeasureSpec.getMode(i7);
        int size = View.MeasureSpec.getSize(i7);
        int mode2 = View.MeasureSpec.getMode(i6);
        int paddingTop = getPaddingTop() + getPaddingBottom();
        if (view != null) {
            view.measure(i6, 0);
            paddingTop += view.getMeasuredHeight();
            iCombineMeasuredStates = View.combineMeasuredStates(0, view.getMeasuredState());
        } else {
            iCombineMeasuredStates = 0;
        }
        if (view2 != null) {
            view2.measure(i6, 0);
            iH = h(view2);
            measuredHeight = view2.getMeasuredHeight() - iH;
            paddingTop += iH;
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, view2.getMeasuredState());
        } else {
            iH = 0;
            measuredHeight = 0;
        }
        if (view3 != null) {
            view3.measure(i6, mode == 0 ? 0 : View.MeasureSpec.makeMeasureSpec(Math.max(0, size - paddingTop), mode));
            measuredHeight2 = view3.getMeasuredHeight();
            paddingTop += measuredHeight2;
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, view3.getMeasuredState());
        } else {
            measuredHeight2 = 0;
        }
        int i9 = size - paddingTop;
        if (view2 != null) {
            int i10 = paddingTop - iH;
            int iMin = Math.min(i9, measuredHeight);
            if (iMin > 0) {
                i9 -= iMin;
                iH += iMin;
            }
            view2.measure(i6, View.MeasureSpec.makeMeasureSpec(iH, 1073741824));
            paddingTop = i10 + view2.getMeasuredHeight();
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, view2.getMeasuredState());
        }
        if (view3 != null && i9 > 0) {
            view3.measure(i6, View.MeasureSpec.makeMeasureSpec(measuredHeight2 + i9, mode));
            paddingTop = (paddingTop - measuredHeight2) + view3.getMeasuredHeight();
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, view3.getMeasuredState());
        }
        int iMax = 0;
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt2 = getChildAt(i11);
            if (childAt2.getVisibility() != 8) {
                iMax = Math.max(iMax, childAt2.getMeasuredWidth());
            }
        }
        setMeasuredDimension(View.resolveSizeAndState(iMax + getPaddingLeft() + getPaddingRight(), i6, iCombineMeasuredStates), View.resolveSizeAndState(paddingTop, i7, 0));
        if (mode2 == 1073741824) {
            return true;
        }
        forceUniformWidth(childCount, i7);
        return true;
    }

    private void setChildFrame(View view, int i6, int i7, int i8, int i9) {
        view.layout(i6, i7, i8 + i6, i9 + i7);
    }

    /* JADX WARN: Code duplicated, block: B:32:0x00a0  */
    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z6, int i6, int i7, int i8, int i9) {
        int paddingTop;
        AlertDialogLayout alertDialogLayout;
        int i10;
        int i11;
        int i12;
        int paddingLeft = getPaddingLeft();
        int i13 = i8 - i6;
        int paddingRight = i13 - getPaddingRight();
        int paddingRight2 = (i13 - paddingLeft) - getPaddingRight();
        int measuredHeight = getMeasuredHeight();
        int childCount = getChildCount();
        int gravity = getGravity();
        int i14 = gravity & LocationConst.TrafficStatus.TRAFFIC_ERROR_PREDICT_GPS_NO_DATA;
        int i15 = gravity & 8388615;
        if (i14 != 16) {
            paddingTop = i14 != 80 ? getPaddingTop() : ((getPaddingTop() + i9) - i7) - measuredHeight;
        } else {
            paddingTop = getPaddingTop() + (((i9 - i7) - measuredHeight) / 2);
        }
        Drawable dividerDrawable = getDividerDrawable();
        int i16 = 0;
        int intrinsicHeight = dividerDrawable == null ? 0 : dividerDrawable.getIntrinsicHeight();
        while (i16 < childCount) {
            View childAt = this.getChildAt(i16);
            if (childAt == null || childAt.getVisibility() == 8) {
                alertDialogLayout = this;
            } else {
                int measuredWidth = childAt.getMeasuredWidth();
                int measuredHeight2 = childAt.getMeasuredHeight();
                LinearLayoutCompat.a aVar = (LinearLayoutCompat.a) childAt.getLayoutParams();
                int i17 = ((LinearLayout.LayoutParams) aVar).gravity;
                if (i17 < 0) {
                    i17 = i15;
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
                    if (this.hasDividerBeforeChildAt(i16)) {
                        paddingTop += intrinsicHeight;
                    }
                    int i19 = paddingTop + ((LinearLayout.LayoutParams) aVar).topMargin;
                    alertDialogLayout = this;
                    alertDialogLayout.setChildFrame(childAt, i18, i19, measuredWidth, measuredHeight2);
                    paddingTop = i19 + measuredHeight2 + ((LinearLayout.LayoutParams) aVar).bottomMargin;
                } else {
                    i10 = ((paddingRight2 - measuredWidth) / 2) + paddingLeft + ((LinearLayout.LayoutParams) aVar).leftMargin;
                    i11 = ((LinearLayout.LayoutParams) aVar).rightMargin;
                }
                i12 = i10 - i11;
                int i110 = i12;
                if (this.hasDividerBeforeChildAt(i16)) {
                    paddingTop += intrinsicHeight;
                }
                int i111 = paddingTop + ((LinearLayout.LayoutParams) aVar).topMargin;
                alertDialogLayout = this;
                alertDialogLayout.setChildFrame(childAt, i110, i111, measuredWidth, measuredHeight2);
                paddingTop = i111 + measuredHeight2 + ((LinearLayout.LayoutParams) aVar).bottomMargin;
            }
            i16++;
            this = alertDialogLayout;
        }
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.View
    protected void onMeasure(int i6, int i7) {
        if (i(i6, i7)) {
            return;
        }
        super.onMeasure(i6, i7);
    }
}
