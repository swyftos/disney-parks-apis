package z20;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.graphics.drawable.Drawable;
import android.util.Property;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.disney.wdpro.park.activities.FinderActivity;
import com.disney.wdpro.support.views.AnimatedImageView;
import com.google.common.base.p;
import w00.k6;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
public class b {
    private com.disney.wdpro.commons.monitor.d analyticsTimeTracker;
    private AnimatedImageView animatedImageView;
    private ImageView logoImage;
    private d splashAnimMediatorListener;
    private z20.d splashAnimationConfig;
    private f splashAnimationHelper;
    private View splashContent;
    private TextView splashCopyrightView;
    private TextView splashSponsorView;

    class a extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: z20.b$a$a, reason: collision with other inner class name */
        class C0090a extends AnimatedImageView.c {
            C0090a() {
            }

            public void a() {
                super.a();
                b.this.splashContent.setVisibility(8);
                b.this.animatedImageView.setVisibility(8);
                if (b.this.splashAnimMediatorListener != null) {
                    b.this.splashAnimMediatorListener.onAnimationEnd();
                }
                if (b.this.analyticsTimeTracker != null) {
                    b.this.analyticsTimeTracker.c();
                }
            }

            public boolean d(long j) {
                return true;
            }
        }

        /* JADX INFO: renamed from: z20.b$a$b, reason: collision with other inner class name */
        class C0091b extends AnimatorListenerAdapter {
            C0091b() {
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                b.this.splashContent.setVisibility(8);
                b.this.animatedImageView.setVisibility(8);
                if (b.this.splashAnimMediatorListener != null) {
                    b.this.splashAnimMediatorListener.onAnimationEnd();
                }
                if (b.this.analyticsTimeTracker != null) {
                    b.this.analyticsTimeTracker.c();
                }
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
            }
        }

        a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            AnimatorSet animatorSet = new AnimatorSet();
            AnimatedImageView animatedImageView = b.this.animatedImageView;
            Property property = View.ALPHA;
            animatorSet.playTogether(ObjectAnimator.ofFloat(animatedImageView, (Property<AnimatedImageView, Float>) property, 1.0f, 0.0f), ObjectAnimator.ofFloat(b.this.splashContent, (Property<View, Float>) property, 1.0f, 0.0f));
            animatorSet.setDuration(b.this.splashAnimationConfig.e());
            animatorSet.setStartDelay(b.this.splashAnimationConfig.c());
            animatorSet.addListener(new C0091b());
            animatorSet.start();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            b.this.animatedImageView.setVisibility(0);
            b.this.animatedImageView.v(b.this.splashAnimationConfig.a(), new AnimatedImageView.f().m(new C0090a()).l(b.this.splashAnimationConfig.c()).d());
        }
    }

    /* JADX INFO: renamed from: z20.b$b, reason: collision with other inner class name */
    class C0092b extends AnimatorListenerAdapter {
        C0092b() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (b.this.splashSponsorView != null) {
                b.this.splashSponsorView.setVisibility(8);
            }
            if (b.this.splashAnimMediatorListener != null) {
                b.this.splashAnimMediatorListener.onAnimationEnd();
            }
        }
    }

    public static class c {
        private com.disney.wdpro.commons.monitor.d analyticsTimeTracker;
        private FinderActivity finderActivity;
        private d splashAnimMediatorListener;
        private f splashAnimationHelper;

        public c(FinderActivity finderActivity) {
            this.finderActivity = finderActivity;
        }

        public b e() {
            p.t(this.finderActivity, "FinderActivity can not be null");
            p.t(this.splashAnimationHelper, "SplashAnimationHelper can not be null");
            return new b(this);
        }

        public c f(com.disney.wdpro.commons.monitor.d dVar) {
            this.analyticsTimeTracker = dVar;
            return this;
        }

        public c g(d dVar) {
            this.splashAnimMediatorListener = dVar;
            return this;
        }

        public c h(f fVar) {
            this.splashAnimationHelper = fVar;
            return this;
        }
    }

    public interface d {
        void onAnimationEnd();
    }

    private void h(z20.d dVar) {
        if (!this.splashAnimationHelper.b() || dVar == null) {
            return;
        }
        this.splashContent.setBackground(dVar.b());
        this.logoImage.setImageDrawable(dVar.f());
        this.splashCopyrightView.setTextColor(dVar.h());
        TextView textView = this.splashSponsorView;
        if (textView != null) {
            textView.setTextColor(dVar.h());
            this.splashSponsorView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, dVar.g());
        }
    }

    private void i() {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.splashContent, (Property<View, Float>) View.ALPHA, 1.0f, 0.0f);
        objectAnimatorOfFloat.setDuration(800L);
        objectAnimatorOfFloat.addListener(new C0092b());
        objectAnimatorOfFloat.start();
    }

    private void j() {
        AnimatedImageView animatedImageView = this.animatedImageView;
        Property property = View.ALPHA;
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(animatedImageView, (Property<AnimatedImageView, Float>) property, 1.0f, 1.0f);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.logoImage, (Property<ImageView, Float>) property, 1.0f, 1.0f);
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(this.splashCopyrightView, (Property<TextView, Float>) property, 1.0f, 1.0f);
        final AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.setDuration(this.splashAnimationConfig.d());
        TextView textView = this.splashSponsorView;
        if (textView != null) {
            animatorSet.playTogether(objectAnimatorOfFloat2, objectAnimatorOfFloat3, objectAnimatorOfFloat, ObjectAnimator.ofFloat(textView, (Property<TextView, Float>) property, 1.0f, 1.0f));
        } else {
            animatorSet.playTogether(objectAnimatorOfFloat2, objectAnimatorOfFloat3, objectAnimatorOfFloat);
        }
        animatorSet.addListener(new a());
        this.animatedImageView.post(new Runnable() { // from class: z20.a
            @Override // java.lang.Runnable
            public final void run() {
                animatorSet.start();
            }
        });
    }

    public void g() {
        this.splashContent.setVisibility(0);
        if (!this.splashAnimationHelper.b() || this.splashAnimationConfig == null) {
            i();
        } else {
            j();
        }
    }

    private b(c cVar) {
        this.splashAnimMediatorListener = cVar.splashAnimMediatorListener;
        this.splashContent = cVar.finderActivity.findViewById(k6.splash_container_views);
        try {
            this.splashSponsorView = (TextView) cVar.finderActivity.findViewById(k6.splash_sponsor_view);
        } catch (NoSuchFieldError e) {
            e.getMessage();
        }
        this.splashCopyrightView = (TextView) cVar.finderActivity.findViewById(k6.splash_copyright_view);
        this.animatedImageView = cVar.finderActivity.findViewById(k6.splash_animated_image_view);
        this.splashCopyrightView = (TextView) cVar.finderActivity.findViewById(k6.splash_copyright_view);
        this.logoImage = (ImageView) cVar.finderActivity.findViewById(k6.splash_logo);
        f fVar = cVar.splashAnimationHelper;
        this.splashAnimationHelper = fVar;
        this.splashAnimationConfig = fVar.a();
        this.analyticsTimeTracker = cVar.analyticsTimeTracker;
        h(this.splashAnimationHelper.a());
    }
}
