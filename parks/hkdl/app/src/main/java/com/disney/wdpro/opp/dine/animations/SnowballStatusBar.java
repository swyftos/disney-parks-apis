package com.disney.wdpro.opp.dine.animations;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.drawable.Animatable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import rx.d;
import rx.f;
import rx.g;
import rx.h;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public class SnowballStatusBar extends FrameLayout {
    private ImageView dot1;
    private ImageView dot2;
    private ImageView dot3;
    private View foregroundView;
    private ImageView line1;
    private ImageView line2;
    private int revealScreenTime;
    private int shortDelay;
    private int unmaskTime;

    class a extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: com.disney.wdpro.opp.dine.animations.SnowballStatusBar$a$a, reason: collision with other inner class name */
        class RunnableC0009a implements Runnable {
            RunnableC0009a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                SnowballStatusBar snowballStatusBar = SnowballStatusBar.this;
                snowballStatusBar.k(snowballStatusBar.dot1, d.opp_anim_status_bar_av_dot_1_three_pulse).start();
            }
        }

        a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            SnowballStatusBar snowballStatusBar = SnowballStatusBar.this;
            snowballStatusBar.k(snowballStatusBar.dot1, d.opp_anim_status_bar_av_dot_1_grow_and_first_pulse).start();
            SnowballStatusBar.this.dot1.postDelayed(new RunnableC0009a(), SnowballStatusBar.this.revealScreenTime);
        }
    }

    class b implements Runnable {

        class a implements Runnable {

            /* JADX INFO: renamed from: com.disney.wdpro.opp.dine.animations.SnowballStatusBar$b$a$a, reason: collision with other inner class name */
            class RunnableC0010a implements Runnable {
                RunnableC0010a() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    SnowballStatusBar snowballStatusBar = SnowballStatusBar.this;
                    snowballStatusBar.k(snowballStatusBar.dot3, d.opp_anim_status_bar_av_dot_3).start();
                }
            }

            a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                SnowballStatusBar snowballStatusBar = SnowballStatusBar.this;
                snowballStatusBar.k(snowballStatusBar.dot1, d.opp_anim_status_bar_av_dot_to_green).start();
                SnowballStatusBar snowballStatusBar2 = SnowballStatusBar.this;
                snowballStatusBar2.k(snowballStatusBar2.dot2, d.opp_anim_status_bar_av_dot_to_green).start();
                SnowballStatusBar snowballStatusBar3 = SnowballStatusBar.this;
                snowballStatusBar3.k(snowballStatusBar3.dot3, d.opp_anim_status_bar_av_dot_to_green).start();
                SnowballStatusBar snowballStatusBar4 = SnowballStatusBar.this;
                snowballStatusBar4.k(snowballStatusBar4.line1, d.opp_anim_status_bar_av_line_to_green).start();
                SnowballStatusBar snowballStatusBar5 = SnowballStatusBar.this;
                snowballStatusBar5.k(snowballStatusBar5.line2, d.opp_anim_status_bar_av_line_to_green).start();
                SnowballStatusBar.this.dot1.postDelayed(new RunnableC0010a(), SnowballStatusBar.this.shortDelay);
            }
        }

        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            SnowballStatusBar snowballStatusBar = SnowballStatusBar.this;
            snowballStatusBar.k(snowballStatusBar.dot3, d.opp_anim_status_bar_av_dot_3_grow).start();
            SnowballStatusBar.this.dot1.postDelayed(new a(), SnowballStatusBar.this.shortDelay);
        }
    }

    class c implements ValueAnimator.AnimatorUpdateListener {
        c() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            int iIntValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
            ViewGroup.LayoutParams layoutParams = SnowballStatusBar.this.foregroundView.getLayoutParams();
            layoutParams.width = iIntValue;
            SnowballStatusBar.this.foregroundView.setLayoutParams(layoutParams);
        }
    }

    public SnowballStatusBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        l();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Animatable k(ImageView imageView, int i) {
        androidx.vectordrawable.graphics.drawable.c cVarA = androidx.vectordrawable.graphics.drawable.c.a(getContext(), i);
        imageView.setImageDrawable(cVarA);
        return cVarA;
    }

    private void l() {
        View.inflate(getContext(), h.opp_anim_snowball_status_bar, this);
        this.dot1 = (ImageView) findViewById(f.status_bar_iv_circle);
        this.dot2 = (ImageView) findViewById(f.status_bar_iv_circle_2);
        this.dot3 = (ImageView) findViewById(f.status_bar_iv_circle_3);
        this.line1 = (ImageView) findViewById(f.status_bar_iv_line);
        this.line2 = (ImageView) findViewById(f.status_bar_iv_line_2);
        this.foregroundView = findViewById(f.status_bar_foreground);
        this.unmaskTime = getResources().getInteger(g.opp_anim_status_bar_unmask_time);
        this.revealScreenTime = getResources().getInteger(g.opp_anim_status_bar_reveal_screen_time);
        this.shortDelay = getResources().getInteger(g.opp_anim_status_bar_short_delay);
    }

    private void m() {
        k(this.dot1, d.opp_anim_status_bar_av_dot_gray).start();
        k(this.line1, d.opp_anim_status_bar_av_line_gray).start();
        k(this.dot2, d.opp_anim_status_bar_av_dot_gray).start();
        k(this.line2, d.opp_anim_status_bar_av_line_gray).start();
        k(this.dot3, d.opp_anim_status_bar_av_dot_gray).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void q() {
        k(this.dot2, d.opp_anim_status_bar_av_dot_2).start();
    }

    private void r(AnimatorListenerAdapter animatorListenerAdapter) {
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(this.foregroundView.getMeasuredWidth(), 0);
        valueAnimatorOfInt.addUpdateListener(new c());
        valueAnimatorOfInt.setDuration(this.unmaskTime);
        valueAnimatorOfInt.addListener(animatorListenerAdapter);
        valueAnimatorOfInt.start();
    }

    public void n() {
        m();
        this.foregroundView.setVisibility(8);
        k(this.dot1, d.opp_anim_status_bar_av_dot_blue).start();
    }

    public void o() {
        n();
        k(this.line1, d.opp_anim_status_bar_av_line_blue).start();
        k(this.dot2, d.opp_anim_status_bar_av_dot_blue).start();
    }

    public void p() {
        this.foregroundView.setVisibility(8);
        k(this.dot1, d.opp_anim_status_bar_av_dot_green).start();
        k(this.line1, d.opp_anim_status_bar_av_line_green).start();
        k(this.dot2, d.opp_anim_status_bar_av_dot_green).start();
        k(this.line2, d.opp_anim_status_bar_av_line_green).start();
        k(this.dot3, d.opp_anim_status_bar_av_dot_green).start();
    }

    public void s() {
        m();
        r(new a());
    }

    public void t() {
        k(this.line1, d.opp_anim_status_bar_av_line_grow).start();
        this.dot1.postDelayed(new Runnable() { // from class: tx.a
            @Override // java.lang.Runnable
            public final void run() {
                this.a.q();
            }
        }, this.shortDelay);
    }

    public void u() {
        k(this.line2, d.opp_anim_status_bar_av_line_grow).start();
        this.dot1.postDelayed(new b(), this.shortDelay);
    }
}
