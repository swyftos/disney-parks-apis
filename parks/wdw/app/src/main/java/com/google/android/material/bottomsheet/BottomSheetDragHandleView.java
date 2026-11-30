package com.google.android.material.bottomsheet;

import android.annotation.SuppressLint;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.r0;
import qa0.l;
import y4.j;
import y4.m;

/* JADX INFO: loaded from: classes30.dex */
public class BottomSheetDragHandleView extends AppCompatImageView implements AccessibilityManager.AccessibilityStateChangeListener {
    private static final int j = l.Widget_Material3_BottomSheet_DragHandle;
    private final AccessibilityManager a;
    private BottomSheetBehavior<?> b;
    private final GestureDetector c;
    private boolean d;
    private boolean e;
    private boolean f;
    private final String g;
    private final String h;
    private final BottomSheetBehavior.g i;

    /* JADX INFO: Access modifiers changed from: private */
    public boolean d() {
        boolean z = false;
        if (!g()) {
            return false;
        }
        if (!this.b.isFitToContents() && !this.b.shouldSkipHalfExpandedStateWhenDragging()) {
            z = true;
        }
        int state = this.b.getState();
        int i = 6;
        int i2 = 3;
        if (state == 4) {
            if (!z) {
                i = i2;
            }
        } else if (state != 3) {
            if (!this.d) {
                i2 = 4;
            }
            i = i2;
        } else if (!z) {
            i = 4;
        }
        this.b.setState(i);
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [com.google.android.material.bottomsheet.BottomSheetDragHandleView] */
    /* JADX WARN: Type inference failed for: r2v1, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r2v2, types: [android.view.View] */
    private BottomSheetBehavior<?> e() {
        while (true) {
            this = f(this);
            if (this == 0) {
                return null;
            }
            CoordinatorLayout.f layoutParams = this.getLayoutParams();
            if (layoutParams instanceof CoordinatorLayout.f) {
                CoordinatorLayout.c cVarF = layoutParams.f();
                if (cVarF instanceof BottomSheetBehavior) {
                    return (BottomSheetBehavior) cVarF;
                }
            }
        }
    }

    private static View f(View view) {
        Object parent = view.getParent();
        if (parent instanceof View) {
            return (View) parent;
        }
        return null;
    }

    private boolean g() {
        return this.b != null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void h(int i) {
        if (i == 4) {
            this.d = true;
        } else if (i == 3) {
            this.d = false;
        }
        r0.j0(this, j.a.i, this.d ? this.g : this.h, new m() { // from class: com.google.android.material.bottomsheet.c
            public final boolean a(View view, m.a aVar) {
                return this.a.d();
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void setBottomSheetBehavior(BottomSheetBehavior<?> bottomSheetBehavior) {
        BottomSheetBehavior<?> bottomSheetBehavior2 = this.b;
        if (bottomSheetBehavior2 != null) {
            bottomSheetBehavior2.removeBottomSheetCallback(this.i);
            this.b.setAccessibilityDelegateView(null);
            this.b.setDragHandleView(null);
        }
        this.b = bottomSheetBehavior;
        if (bottomSheetBehavior != null) {
            bottomSheetBehavior.setAccessibilityDelegateView(this);
            this.b.setDragHandleView(this);
            h(this.b.getState());
            this.b.addBottomSheetCallback(this.i);
        }
        setClickable(g());
    }

    @Override // android.view.accessibility.AccessibilityManager.AccessibilityStateChangeListener
    public void onAccessibilityStateChanged(boolean z) {
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onAttachedToWindow() {
        super/*android.view.View*/.onAttachedToWindow();
        setBottomSheetBehavior(e());
        AccessibilityManager accessibilityManager = this.a;
        if (accessibilityManager != null) {
            accessibilityManager.addAccessibilityStateChangeListener(this);
            onAccessibilityStateChanged(this.a.isEnabled());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onDetachedFromWindow() {
        AccessibilityManager accessibilityManager = this.a;
        if (accessibilityManager != null) {
            accessibilityManager.removeAccessibilityStateChangeListener(this);
        }
        setBottomSheetBehavior(null);
        super/*android.view.View*/.onDetachedFromWindow();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @SuppressLint({"ClickableViewAccessibility"})
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return (this.f || this.e) ? super/*android.view.View*/.onTouchEvent(motionEvent) : this.c.onTouchEvent(motionEvent);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setOnClickListener(View.OnClickListener onClickListener) {
        this.f = onClickListener != null;
        super/*android.view.View*/.setOnClickListener(onClickListener);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @SuppressLint({"ClickableViewAccessibility"})
    public void setOnTouchListener(View.OnTouchListener onTouchListener) {
        this.e = onTouchListener != null;
        super/*android.view.View*/.setOnTouchListener(onTouchListener);
    }
}
