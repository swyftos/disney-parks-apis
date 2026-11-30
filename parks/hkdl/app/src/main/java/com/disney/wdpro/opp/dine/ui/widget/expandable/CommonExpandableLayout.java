package com.disney.wdpro.opp.dine.ui.widget.expandable;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.google.common.base.p;
import com.google.common.collect.u0;
import java.util.Iterator;
import java.util.List;
import rx.f;
import rx.h;
import rx.l;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public class CommonExpandableLayout extends FrameLayout {
    protected AnimatorSet animatorSet;
    protected FrameLayout expandableContainer;
    private final List<e> expandableViewToggleListeners;
    protected boolean expandedState;
    protected Animator fadeAnim;
    protected LayoutInflater inflaterService;

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            CommonExpandableLayout commonExpandableLayout = CommonExpandableLayout.this;
            commonExpandableLayout.f(commonExpandableLayout.expandedState, false);
            CommonExpandableLayout commonExpandableLayout2 = CommonExpandableLayout.this;
            commonExpandableLayout2.expandedState = !commonExpandableLayout2.expandedState;
        }
    }

    class b extends AnimatorListenerAdapter {
        final /* synthetic */ boolean val$firstTime;

        b(boolean z) {
            this.val$firstTime = z;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            CommonExpandableLayout.this.g(this.val$firstTime);
        }
    }

    class c extends AnimatorListenerAdapter {
        final /* synthetic */ boolean val$firstTime;

        c(boolean z) {
            this.val$firstTime = z;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            CommonExpandableLayout.this.h(this.val$firstTime);
        }
    }

    public interface d {
    }

    public interface e {
        void a(boolean z);

        void b(boolean z);
    }

    public CommonExpandableLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.expandableViewToggleListeners = u0.h();
        e(context, attributeSet, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g(boolean z) {
        this.expandableContainer.setVisibility(8);
        Iterator<e> it = this.expandableViewToggleListeners.iterator();
        while (it.hasNext()) {
            it.next().b(z);
        }
    }

    private View.OnClickListener getOnClickListener() {
        return new a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h(boolean z) {
        this.expandableContainer.setVisibility(0);
        Iterator<e> it = this.expandableViewToggleListeners.iterator();
        while (it.hasNext()) {
            it.next().a(z);
        }
    }

    protected void c(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, l.CommonExpandableLayout, 0, 0);
        try {
            this.expandedState = typedArrayObtainStyledAttributes.getBoolean(l.CommonExpandableLayout_expandedInInitialState, false);
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    protected void d(Context context) {
        LayoutInflater layoutInflater = (LayoutInflater) context.getSystemService("layout_inflater");
        this.inflaterService = layoutInflater;
        layoutInflater.inflate(h.common_custom_expandable_layout, (ViewGroup) this, true);
    }

    protected void e(Context context, AttributeSet attributeSet, int i) {
        d(context);
        c(context, attributeSet);
        this.expandableContainer = (FrameLayout) findViewById(f.expandable_layout_container);
        f(!this.expandedState, true);
    }

    public void f(boolean z, boolean z2) {
        AnimatorSet animatorSet = new AnimatorSet();
        this.animatorSet = animatorSet;
        animatorSet.setDuration(600L);
        Animator animator = this.fadeAnim;
        if (animator != null && animator.isRunning()) {
            this.fadeAnim.cancel();
        }
        if (z) {
            if (z2) {
                g(z2);
                return;
            }
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.expandableContainer, "alpha", 1.0f, 0.0f);
            this.fadeAnim = objectAnimatorOfFloat;
            objectAnimatorOfFloat.addListener(new b(z2));
            this.animatorSet.play(this.fadeAnim);
            this.animatorSet.start();
            return;
        }
        if (z2) {
            h(z2);
            return;
        }
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.expandableContainer, "alpha", 0.0f, 1.0f);
        this.fadeAnim = objectAnimatorOfFloat2;
        objectAnimatorOfFloat2.addListener(new c(z2));
        this.animatorSet.play(this.fadeAnim);
        this.animatorSet.start();
    }

    protected void setBeforeStartAnimationListener(d dVar) {
    }

    public void setOnExpandableViewToggleListener(e eVar) {
        this.expandableViewToggleListeners.add(eVar);
    }

    protected void setViewToFireExpandCollapseActions(View view) {
        p.s(view);
        view.setOnClickListener(getOnClickListener());
    }
}
