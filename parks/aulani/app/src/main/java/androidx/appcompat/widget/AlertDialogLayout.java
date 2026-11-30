package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.R;
import androidx.core.view.GravityCompat;
import androidx.core.view.ViewCompat;

/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
public class AlertDialogLayout extends LinearLayoutCompat {
    public AlertDialogLayout(Context r1) {
        super(r1);
    }

    public AlertDialogLayout(Context r1, AttributeSet r2) {
        super(r1, r2);
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.View
    protected void onMeasure(int r2, int r3) {
        if (tryOnMeasure(r2, r3) == true) goto L6;
        super.onMeasure(r2, r3);
        return;
    }

    private boolean tryOnMeasure(int r17, int r18) {
        int r3 = getChildCount();
        View r4 = null;
        View r6 = null;
        View r7 = null;
        int r8 = 0;
    L4:
        if (r8 >= r3) goto L24;
        View r10 = getChildAt(r8);
        if (r10.getVisibility() == 8) goto L23;
        int r9 = r10.getId();
        if (r9 != R.id.topPanel) goto L12;
        r4 = r10;
        goto L23
    L12:
        if (r9 != R.id.buttonPanel) goto L15;
        r6 = r10;
        goto L23
    L15:
        if (r9 != R.id.contentPanel) goto L17;
    L20:
        if (r7 != null) goto L21;
        r7 = r10;
        goto L23
    L21:
        return false;
    L17:
        if (r9 == R.id.customPanel) goto L20;
        return false;
    L23:
        r8 = r8 + 1;
        goto L4
    L24:
        int r11 = View.MeasureSpec.getMode(r18);
        int r12 = View.MeasureSpec.getSize(r18);
        int r13 = View.MeasureSpec.getMode(r17);
        int r14 = getPaddingTop() + getPaddingBottom();
        if (r4 == null) goto L27;
        r4.measure(r17, 0);
        r14 = r14 + r4.getMeasuredHeight();
        int r5 = View.combineMeasuredStates(0, r4.getMeasuredState());
    L28:
        if (r6 == null) goto L30;
        r6.measure(r17, 0);
        int r15 = resolveMinimumHeight(r6);
        int r16 = r6.getMeasuredHeight() - r15;
        r14 = r14 + r15;
        r5 = View.combineMeasuredStates(r5, r6.getMeasuredState());
    L31:
        if (r7 == null) goto L36;
        if (r11 != 0) goto L34;
        int r19 = 0;
    L35:
        r7.measure(r17, r19);
        int r110 = r7.getMeasuredHeight();
        r14 = r14 + r110;
        r5 = View.combineMeasuredStates(r5, r7.getMeasuredState());
    L37:
        int r111 = r12 - r14;
        if (r6 == null) goto L43;
        int r112 = r14 - r15;
        int r113 = Math.min(r111, r16);
        if (r113 <= 0) goto L42;
        r111 = r111 - r113;
        r15 = r15 + r113;
    L42:
        r6.measure(r17, View.MeasureSpec.makeMeasureSpec(r15, 1073741824));
        r14 = r112 + r6.getMeasuredHeight();
        r5 = View.combineMeasuredStates(r5, r6.getMeasuredState());
    L43:
        if (r7 == null) goto L46;
        if (r111 <= 0) goto L46;
        r7.measure(r17, View.MeasureSpec.makeMeasureSpec(r110 + r111, r11));
        r14 = (r14 - r110) + r7.getMeasuredHeight();
        r5 = View.combineMeasuredStates(r5, r7.getMeasuredState());
    L46:
        int r20 = 0;
        int r21 = 0;
    L47:
        if (r20 >= r3) goto L52;
        View r22 = getChildAt(r20);
        if (r22.getVisibility() == 8) goto L51;
        r21 = Math.max(r21, r22.getMeasuredWidth());
    L51:
        r20 = r20 + 1;
        goto L47
    L52:
        setMeasuredDimension(View.resolveSizeAndState(r21 + (getPaddingLeft() + getPaddingRight()), r17, r5), View.resolveSizeAndState(r14, r18, 0));
        if (r13 == 1073741824) goto L67;
        forceUniformWidth(r3, r18);
        return true;
    L67:
        return true;
    L34:
        r19 = View.MeasureSpec.makeMeasureSpec(Math.max(0, r12 - r14), r11);
        goto L35
    L36:
        r110 = 0;
        goto L37
    L30:
        r15 = 0;
        r16 = 0;
        goto L31
    L27:
        r5 = 0;
        goto L28
    }

    private void forceUniformWidth(int r10, int r11) {
        int r4 = View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 1073741824);
        int r0 = 0;
    L3:
        if (r0 >= r10) goto L11;
        View r3 = this.getChildAt(r0);
        if (r3.getVisibility() == 8) goto L9;
        LinearLayoutCompat.LayoutParams r1 = (LinearLayoutCompat.LayoutParams) r3.getLayoutParams();
        if (r1.width != (-1)) goto L9;
        int r8 = r1.height;
        r1.height = r3.getMeasuredHeight();
        AlertDialogLayout r2 = this;
        int r6 = r11;
        r2.measureChildWithMargins(r3, r4, 0, r6, 0);
        r1.height = r8;
    L10:
        r0 = r0 + 1;
        AlertDialogLayout this = r2;
        r11 = r6;
    L9:
        r2 = this;
        r6 = r11;
        goto L10
    }

    private static int resolveMinimumHeight(View r3) {
        int r0 = ViewCompat.getMinimumHeight(r3);
        if (r0 <= 0) goto L6;
        return r0;
    L6:
        if ((r3 instanceof ViewGroup) == false) goto L11;
        ViewGroup r4 = (ViewGroup) r3;
        if (r4.getChildCount() != 1) goto L11;
        return resolveMinimumHeight(r4.getChildAt(0));
    L11:
        return 0;
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean r11, int r12, int r13, int r14, int r15) {
        int r16 = getPaddingLeft();
        int r17 = r14 - r12;
        int r18 = r17 - getPaddingRight();
        int r19 = (r17 - r16) - getPaddingRight();
        int r0 = getMeasuredHeight();
        int r1 = getChildCount();
        int r2 = getGravity();
        int r3 = r2 & 112;
        int r4 = r2 & GravityCompat.RELATIVE_HORIZONTAL_GRAVITY_MASK;
        if (r3 != 16) goto L5;
        int r110 = getPaddingTop() + (((r15 - r13) - r0) / 2);
    L9:
        Drawable r111 = getDividerDrawable();
        int r5 = 0;
        if (r111 != null) goto L12;
        int r112 = 0;
    L13:
        if (r5 >= r1) goto L35;
        View r6 = this.getChildAt(r5);
        if (r6 != null) goto L17;
    L33:
        AlertDialogLayout r7 = this;
    L34:
        r5 = r5 + 1;
        AlertDialogLayout this = r7;
        goto L13
    L17:
        if (r6.getVisibility() == 8) goto L33;
        int r8 = r6.getMeasuredWidth();
        int r9 = r6.getMeasuredHeight();
        LinearLayoutCompat.LayoutParams r10 = (LinearLayoutCompat.LayoutParams) r6.getLayoutParams();
        int r20 = r10.gravity;
        if (r20 >= 0) goto L21;
        r20 = r4;
    L21:
        int r21 = GravityCompat.getAbsoluteGravity(r20, this.getLayoutDirection()) & 7;
        if (r21 != 1) goto L24;
        int r22 = (((r19 - r8) / 2) + r16) + r10.leftMargin;
        int r23 = r10.rightMargin;
    L28:
        int r24 = r22 - r23;
    L29:
        int r25 = r24;
        if (this.hasDividerBeforeChildAt(r5) == false) goto L32;
        r110 = r110 + r112;
    L32:
        int r26 = r110 + r10.topMargin;
        r7 = this;
        r7.setChildFrame(r6, r25, r26, r8, r9);
        r110 = r26 + (r9 + r10.bottomMargin);
        goto L34
    L24:
        if (r21 == 5) goto L26;
        r24 = r10.leftMargin + r16;
        goto L29
    L26:
        r22 = r18 - r8;
        r23 = r10.rightMargin;
        goto L28
    L35:
        return;
    L12:
        r112 = r111.getIntrinsicHeight();
        goto L13
    L5:
        if (r3 == 80) goto L7;
        r110 = getPaddingTop();
        goto L9
    L7:
        r110 = ((getPaddingTop() + r15) - r13) - r0;
        goto L9
    }

    private void setChildFrame(View r1, int r2, int r3, int r4, int r5) {
        r1.layout(r2, r3, r4 + r2, r5 + r3);
    }
}
