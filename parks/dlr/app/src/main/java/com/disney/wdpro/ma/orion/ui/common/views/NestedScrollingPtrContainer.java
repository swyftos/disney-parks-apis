package com.disney.wdpro.ma.orion.ui.common.views;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.a0;
import androidx.core.view.c0;
import androidx.core.view.y;
import androidx.core.view.z;
import com.disney.wdpro.support.widget.pull_to_refresh.view.PtrDisneyContainer;
import com.google.android.material.appbar.AppBarLayout;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
public class NestedScrollingPtrContainer extends PtrDisneyContainer implements a0, y {
    private boolean appBarExpanded;
    private final z childHelper;
    private final c0 parentHelper;

    public NestedScrollingPtrContainer(Context context) {
        this(context, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private AppBarLayout findAppBarLayout() {
        Object parent = getParent();
        while (parent instanceof View) {
            View view = (View) parent;
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                for (int i = 0; i < viewGroup.getChildCount(); i++) {
                    if (viewGroup.getChildAt(i) instanceof AppBarLayout) {
                        return viewGroup.getChildAt(i);
                    }
                }
            }
            parent = view.getParent();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onAttachedToWindow$0(AppBarLayout appBarLayout, int i) {
        this.appBarExpanded = i == 0;
    }

    public boolean dispatchNestedFling(float f, float f2, boolean z) {
        return this.childHelper.a(f, f2, z);
    }

    public boolean dispatchNestedPreFling(float f, float f2) {
        return this.childHelper.b(f, f2);
    }

    public boolean dispatchNestedPreScroll(int i, int i2, int[] iArr, int[] iArr2, int i3) {
        return this.childHelper.d(i, i2, iArr, iArr2, i3);
    }

    public boolean dispatchNestedScroll(int i, int i2, int i3, int i4, int[] iArr, int i5) {
        return this.childHelper.g(i, i2, i3, i4, iArr, i5);
    }

    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        return (motionEvent.getAction() != 2 || this.appBarExpanded) ? super/*com.disney.wdpro.support.widget.pull_to_refresh.view.PtrBaseContainer*/.dispatchTouchEvent(motionEvent) : dispatchTouchEventSupper(motionEvent);
    }

    public int getNestedScrollAxes() {
        return this.parentHelper.a();
    }

    public boolean hasNestedScrollingParent(int i) {
        return this.childHelper.l(i);
    }

    public boolean isNestedScrollingEnabled() {
        return this.childHelper.m();
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onAttachedToWindow() {
        super/*android.view.View*/.onAttachedToWindow();
        AppBarLayout appBarLayoutFindAppBarLayout = findAppBarLayout();
        if (appBarLayoutFindAppBarLayout != null) {
            appBarLayoutFindAppBarLayout.addOnOffsetChangedListener(new AppBarLayout.h() { // from class: com.disney.wdpro.ma.orion.ui.common.views.a
                public final void a(AppBarLayout appBarLayout, int i) {
                    this.a.lambda$onAttachedToWindow$0(appBarLayout, i);
                }
            });
        }
    }

    public void onNestedPreScroll(View view, int i, int i2, int[] iArr, int i3) {
        dispatchNestedPreScroll(i, i2, iArr, null, i3);
    }

    public void onNestedScroll(View view, int i, int i2, int i3, int i4, int i5) {
        dispatchNestedScroll(i, i2, i3, i4, null, i5);
    }

    public void onNestedScrollAccepted(View view, View view2, int i, int i2) {
        this.parentHelper.c(view, view2, i, i2);
    }

    public boolean onStartNestedScroll(View view, View view2, int i, int i2) {
        boolean z = (i & 2) != 0;
        if (z) {
            startNestedScroll(i, i2);
        }
        return z;
    }

    public void onStopNestedScroll(View view, int i) {
        this.parentHelper.e(view, i);
        stopNestedScroll(i);
    }

    public void setNestedScrollingEnabled(boolean z) {
        this.childHelper.n(z);
    }

    public boolean startNestedScroll(int i, int i2) {
        return this.childHelper.q(i, i2);
    }

    public void stopNestedScroll(int i) {
        this.childHelper.s(i);
    }

    public NestedScrollingPtrContainer(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public boolean dispatchNestedPreScroll(int i, int i2, int[] iArr, int[] iArr2) {
        return dispatchNestedPreScroll(i, i2, iArr, iArr2, 0);
    }

    public boolean dispatchNestedScroll(int i, int i2, int i3, int i4, int[] iArr) {
        return dispatchNestedScroll(i, i2, i3, i4, iArr, 0);
    }

    public boolean hasNestedScrollingParent() {
        return hasNestedScrollingParent(0);
    }

    public boolean startNestedScroll(int i) {
        return startNestedScroll(i, 0);
    }

    public void stopNestedScroll() {
        stopNestedScroll(0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public NestedScrollingPtrContainer(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.appBarExpanded = true;
        this.parentHelper = new c0(this);
        z zVar = new z(this);
        this.childHelper = zVar;
        zVar.n(true);
    }
}
