package com.google.android.material.appbar;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.l1;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import com.google.android.material.card.MaterialCardView;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
abstract class d extends e<View> {
    final Rect d;
    final Rect e;
    private int f;
    private int g;

    public d() {
        this.d = new Rect();
        this.e = new Rect();
        this.f = 0;
    }

    private static int j(int i) {
        return i == 0 ? MaterialCardView.CHECKED_ICON_GRAVITY_TOP_START : i;
    }

    @Override // com.google.android.material.appbar.e
    protected void b(CoordinatorLayout coordinatorLayout, View view, int i) {
        View viewD = d(coordinatorLayout.getDependencies(view));
        if (viewD == null) {
            super.b(coordinatorLayout, view, i);
            this.f = 0;
            return;
        }
        CoordinatorLayout.f layoutParams = view.getLayoutParams();
        Rect rect = this.d;
        rect.set(coordinatorLayout.getPaddingLeft() + ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin, viewD.getBottom() + ((ViewGroup.MarginLayoutParams) layoutParams).topMargin, (coordinatorLayout.getWidth() - coordinatorLayout.getPaddingRight()) - ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin, ((coordinatorLayout.getHeight() + viewD.getBottom()) - coordinatorLayout.getPaddingBottom()) - ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin);
        l1 lastWindowInsets = coordinatorLayout.getLastWindowInsets();
        if (lastWindowInsets != null && coordinatorLayout.getFitsSystemWindows() && !view.getFitsSystemWindows()) {
            rect.left += lastWindowInsets.l();
            rect.right -= lastWindowInsets.m();
        }
        Rect rect2 = this.e;
        Gravity.apply(j(layoutParams.c), view.getMeasuredWidth(), view.getMeasuredHeight(), rect, rect2, i);
        int iE = e(viewD);
        view.layout(rect2.left, rect2.top - iE, rect2.right, rect2.bottom - iE);
        this.f = rect2.top - viewD.getBottom();
    }

    abstract View d(List<View> list);

    final int e(View view) {
        if (this.g == 0) {
            return 0;
        }
        float f = f(view);
        int i = this.g;
        return r4.a.c((int) (f * i), 0, i);
    }

    float f(View view) {
        return 1.0f;
    }

    public final int g() {
        return this.g;
    }

    int h(View view) {
        return view.getMeasuredHeight();
    }

    final int i() {
        return this.f;
    }

    public final void k(int i) {
        this.g = i;
    }

    protected boolean l() {
        return false;
    }

    public boolean onMeasureChild(CoordinatorLayout coordinatorLayout, View view, int i, int i2, int i3, int i4) {
        View viewD;
        l1 lastWindowInsets;
        int i5 = view.getLayoutParams().height;
        if ((i5 != -1 && i5 != -2) || (viewD = d(coordinatorLayout.getDependencies(view))) == null) {
            return false;
        }
        int size = View.MeasureSpec.getSize(i3);
        if (size <= 0) {
            size = coordinatorLayout.getHeight();
        } else if (viewD.getFitsSystemWindows() && (lastWindowInsets = coordinatorLayout.getLastWindowInsets()) != null) {
            size += lastWindowInsets.n() + lastWindowInsets.k();
        }
        int iH = size + h(viewD);
        int measuredHeight = viewD.getMeasuredHeight();
        if (l()) {
            view.setTranslationY(-measuredHeight);
        } else {
            view.setTranslationY(BitmapDescriptorFactory.HUE_RED);
            iH -= measuredHeight;
        }
        coordinatorLayout.onMeasureChild(view, i, i2, View.MeasureSpec.makeMeasureSpec(iH, i5 == -1 ? 1073741824 : Integer.MIN_VALUE), i4);
        return true;
    }

    public d(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.d = new Rect();
        this.e = new Rect();
        this.f = 0;
    }
}
