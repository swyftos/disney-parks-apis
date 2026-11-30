package com.disney.wdpro.opp.dine.ui.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.widget.RelativeLayout;
import android.widget.TextView;
import rx.j;
import rx.k;
import rx.l;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public class CallToActionView extends RelativeLayout {
    private int animationDuration;
    private Animator fadeInAnimator;
    private Animator fadeOutAnimator;
    private TextView noButton;
    private TextView title;
    private ViewGroup viewGroup;
    private TextView yesButton;

    class a extends AnimatorListenerAdapter {
        a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            if (CallToActionView.this.title.hasFocus()) {
                return;
            }
            CallToActionView.this.title.requestFocus();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            super.onAnimationStart(animator);
            CallToActionView.this.setVisibility(0);
        }
    }

    class b extends AnimatorListenerAdapter {
        b() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            CallToActionView.this.setVisibility(4);
        }
    }

    class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            CallToActionView.a(CallToActionView.this);
            CallToActionView.this.d();
        }
    }

    class d implements View.OnClickListener {
        d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            CallToActionView.a(CallToActionView.this);
            CallToActionView.this.d();
        }
    }

    public interface e {
    }

    public CallToActionView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        e(context, attributeSet);
    }

    static /* bridge */ /* synthetic */ e a(CallToActionView callToActionView) {
        callToActionView.getClass();
        return null;
    }

    private String c(View view, int i, ViewGroup viewGroup, int i2, int i3) {
        return v00.b.f(view.getContext(), view.getContext().getString(i), viewGroup.indexOfChild(view) + i2, viewGroup.getChildCount() + i3, view.getContext().getString(j.opp_dine_accessibility_button_suffix));
    }

    private void e(Context context, AttributeSet attributeSet) {
        LayoutInflater.from(context).inflate(rx.h.opp_dine_item_confirm_view, (ViewGroup) this, true);
        this.title = (TextView) findViewById(rx.f.confirm_view_title_text);
        this.yesButton = (TextView) findViewById(rx.f.confirm_button_yes);
        this.noButton = (TextView) findViewById(rx.f.confirm_button_no);
        this.viewGroup = (ViewGroup) findViewById(rx.f.confirm_view_container);
        h(context, attributeSet);
        ValueAnimator valueAnimatorA = u00.a.a(this, this.animationDuration, new a());
        this.fadeInAnimator = valueAnimatorA;
        valueAnimatorA.setInterpolator(new LinearInterpolator());
        ValueAnimator valueAnimatorB = u00.a.b(this, this.animationDuration, new b());
        this.fadeOutAnimator = valueAnimatorB;
        valueAnimatorB.setInterpolator(new LinearInterpolator());
        this.yesButton.setOnClickListener(new c());
        this.noButton.setOnClickListener(new d());
    }

    private boolean f(int i) {
        return i != -1;
    }

    private int g(View view) {
        view.measure(-1, -2);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        return view.getMeasuredHeight() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
    }

    private void h(Context context, AttributeSet attributeSet) {
        if (attributeSet == null) {
            return;
        }
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, l.CallToActionView, 0, 0);
        try {
            int resourceId = typedArrayObtainStyledAttributes.getResourceId(l.CallToActionView_callToActionTitle, -1);
            int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(l.CallToActionView_callToActionYesTitle, -1);
            int resourceId3 = typedArrayObtainStyledAttributes.getResourceId(l.CallToActionView_callToActionNoTitle, -1);
            int i = typedArrayObtainStyledAttributes.getInt(l.CallToActionView_callToActionTitleTextStyle, -1);
            int resourceId4 = typedArrayObtainStyledAttributes.getResourceId(l.CallToActionView_callToActionFadeDuration, -1);
            j(this.title, resourceId);
            setTitleTextStyle(i);
            j(this.yesButton, resourceId2);
            j(this.noButton, resourceId3);
            TextView textView = this.yesButton;
            textView.setContentDescription(c(textView, resourceId2, this.viewGroup, 0, -2));
            TextView textView2 = this.noButton;
            textView2.setContentDescription(c(textView2, resourceId3, this.viewGroup, 1, -2));
            if (f(resourceId4)) {
                this.animationDuration = context.getResources().getInteger(resourceId4);
            } else {
                this.animationDuration = 300;
            }
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    private void j(TextView textView, int i) {
        if (f(i)) {
            textView.setText(i);
        }
    }

    private void setActionButtonsClickable(boolean z) {
        this.yesButton.setClickable(z);
        this.noButton.setClickable(z);
    }

    private void setTitleTextStyle(int i) {
        if (i != -1) {
            i();
        }
    }

    public void d() {
        setActionButtonsClickable(false);
        this.fadeOutAnimator.start();
    }

    public int getConfirmationAlertHeight() {
        return g(this) + g(this.title);
    }

    public void i() {
        Context context = this.title.getContext();
        this.title.setText(com.disney.wdpro.support.font.a.b(context, this.title.getText().toString(), k.sb_B1N, com.disney.wdpro.support.font.a.c(context)));
    }

    public void setNoButton(int i) {
        j(this.noButton, i);
    }

    public void setTitle(int i) {
        j(this.title, i);
    }

    public void setYesButton(int i) {
        j(this.yesButton, i);
    }
}
