package com.google.android.material.behavior;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.accessibility.AccessibilityManager;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import bb0.h;
import com.google.android.material.behavior.HideBottomViewOnScrollBehavior;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* JADX INFO: loaded from: classes30.dex */
@Deprecated
public class HideBottomViewOnScrollBehavior<V extends View> extends CoordinatorLayout.c<V> {
    private static final int m = qa0.c.motionDurationLong2;
    private static final int n = qa0.c.motionDurationMedium4;
    private static final int o = qa0.c.motionEasingEmphasizedInterpolator;
    private final LinkedHashSet<c> a;
    private int b;
    private int c;
    private TimeInterpolator d;
    private TimeInterpolator e;
    private int f;
    private AccessibilityManager g;
    private AccessibilityManager.TouchExplorationStateChangeListener h;
    private boolean i;
    private int j;
    private int k;
    private ViewPropertyAnimator l;

    class a implements View.OnAttachStateChangeListener {
        a() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            if (HideBottomViewOnScrollBehavior.this.h == null || HideBottomViewOnScrollBehavior.this.g == null) {
                return;
            }
            HideBottomViewOnScrollBehavior.this.g.removeTouchExplorationStateChangeListener(HideBottomViewOnScrollBehavior.this.h);
            HideBottomViewOnScrollBehavior.this.h = null;
        }
    }

    class b extends AnimatorListenerAdapter {
        b() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            HideBottomViewOnScrollBehavior.this.l = null;
        }
    }

    public interface c {
        void a(View view, int i);
    }

    public HideBottomViewOnScrollBehavior() {
        this.a = new LinkedHashSet<>();
        this.f = 0;
        this.i = true;
        this.j = 2;
        this.k = 0;
    }

    public static /* synthetic */ void a(HideBottomViewOnScrollBehavior hideBottomViewOnScrollBehavior, View view, boolean z) {
        if (!z) {
            hideBottomViewOnScrollBehavior.getClass();
        } else if (hideBottomViewOnScrollBehavior.h()) {
            hideBottomViewOnScrollBehavior.m(view);
        }
    }

    private void f(V v, int i, long j, TimeInterpolator timeInterpolator) {
        this.l = v.animate().translationY(i).setInterpolator(timeInterpolator).setDuration(j).setListener(new b());
    }

    private void g(final V v) {
        if (this.g == null) {
            this.g = (AccessibilityManager) androidx.core.content.a.getSystemService(v.getContext(), AccessibilityManager.class);
        }
        if (this.g == null || this.h != null) {
            return;
        }
        AccessibilityManager.TouchExplorationStateChangeListener touchExplorationStateChangeListener = new AccessibilityManager.TouchExplorationStateChangeListener() { // from class: sa0.a
            @Override // android.view.accessibility.AccessibilityManager.TouchExplorationStateChangeListener
            public final void onTouchExplorationStateChanged(boolean z) {
                HideBottomViewOnScrollBehavior.a(this.a, v, z);
            }
        };
        this.h = touchExplorationStateChangeListener;
        this.g.addTouchExplorationStateChangeListener(touchExplorationStateChangeListener);
        v.addOnAttachStateChangeListener(new a());
    }

    private void o(V v, int i) {
        this.j = i;
        Iterator<c> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().a(v, this.j);
        }
    }

    public boolean h() {
        return this.j == 1;
    }

    public boolean i() {
        return this.j == 2;
    }

    public void j(V v, int i) {
        this.k = i;
        if (this.j == 1) {
            v.setTranslationY(this.f + i);
        }
    }

    public void k(V v) {
        l(v, true);
    }

    public void l(V v, boolean z) {
        AccessibilityManager accessibilityManager;
        if (h()) {
            return;
        }
        if (this.i && (accessibilityManager = this.g) != null && accessibilityManager.isTouchExplorationEnabled()) {
            return;
        }
        ViewPropertyAnimator viewPropertyAnimator = this.l;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
            v.clearAnimation();
        }
        o(v, 1);
        int i = this.f + this.k;
        if (z) {
            f(v, i, this.c, this.e);
        } else {
            v.setTranslationY(i);
        }
    }

    public void m(V v) {
        n(v, true);
    }

    public void n(V v, boolean z) {
        if (i()) {
            return;
        }
        ViewPropertyAnimator viewPropertyAnimator = this.l;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
            v.clearAnimation();
        }
        o(v, 2);
        if (z) {
            f(v, 0, this.b, this.d);
        } else {
            v.setTranslationY(0);
        }
    }

    public boolean onLayoutChild(CoordinatorLayout coordinatorLayout, V v, int i) {
        this.f = v.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) v.getLayoutParams()).bottomMargin;
        this.b = h.f(v.getContext(), m, 225);
        this.c = h.f(v.getContext(), n, 175);
        Context context = v.getContext();
        int i2 = o;
        this.d = h.g(context, i2, ra0.a.d);
        this.e = h.g(v.getContext(), i2, ra0.a.c);
        g(v);
        return super.onLayoutChild(coordinatorLayout, v, i);
    }

    public void onNestedScroll(CoordinatorLayout coordinatorLayout, V v, View view, int i, int i2, int i3, int i4, int i5, int[] iArr) {
        if (i2 > 0) {
            k(v);
        } else if (i2 < 0) {
            m(v);
        }
    }

    public boolean onStartNestedScroll(CoordinatorLayout coordinatorLayout, V v, View view, View view2, int i, int i2) {
        return i == 2;
    }

    public HideBottomViewOnScrollBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.a = new LinkedHashSet<>();
        this.f = 0;
        this.i = true;
        this.j = 2;
        this.k = 0;
    }
}
