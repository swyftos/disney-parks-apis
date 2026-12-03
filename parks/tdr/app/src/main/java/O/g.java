package O;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import java.util.Objects;
import p098u.G;
import p098u.O;
import p117y.p;

/* JADX INFO: compiled from: ScreenFlashView.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class g extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Window f3269a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private G.i f3270b;

    /* JADX INFO: compiled from: ScreenFlashView.java */
    class a implements G.i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private float f3271a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private ValueAnimator f3272b;

        a() {
        }

        @Override // u.G.i
        public void a(long j5, final G.j jVar) {
            O.a("ScreenFlashView", "ScreenFlash#apply");
            this.f3271a = g.this.getBrightness();
            g.this.setBrightness(1.0f);
            ValueAnimator valueAnimator = this.f3272b;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            g gVar = g.this;
            Objects.requireNonNull(jVar);
            this.f3272b = gVar.e(new Runnable() { // from class: O.f
                @Override // java.lang.Runnable
                public final void run() {
                    jVar.a();
                }
            });
        }

        @Override // u.G.i
        public void clear() {
            O.a("ScreenFlashView", "ScreenFlash#clearScreenFlashUi");
            ValueAnimator valueAnimator = this.f3272b;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.f3272b = null;
            }
            g.this.setAlpha(0.0f);
            g.this.setBrightness(this.f3271a);
        }
    }

    public g(Context context) {
        this(context, null);
    }

    public static /* synthetic */ void a(g gVar, ValueAnimator valueAnimator) {
        gVar.getClass();
        O.a("ScreenFlashView", "animateToFullOpacity: value = " + ((Float) valueAnimator.getAnimatedValue()).floatValue());
        gVar.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public ValueAnimator e(Runnable runnable) {
        O.a("ScreenFlashView", "animateToFullOpacity");
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(getVisibilityRampUpAnimationDurationMillis());
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: O.e
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                g.a(this.f3267a, valueAnimator);
            }
        });
        valueAnimatorOfFloat.addListener(new b(runnable));
        valueAnimatorOfFloat.start();
        return valueAnimatorOfFloat;
    }

    private void f(Window window) {
        if (this.f3269a != window) {
            this.f3270b = window == null ? null : new a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float getBrightness() {
        Window window = this.f3269a;
        if (window != null) {
            return window.getAttributes().screenBrightness;
        }
        O.c("ScreenFlashView", "setBrightness: mScreenFlashWindow is null!");
        return Float.NaN;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setBrightness(float f5) {
        if (this.f3269a == null) {
            O.c("ScreenFlashView", "setBrightness: mScreenFlashWindow is null!");
            return;
        }
        if (Float.isNaN(f5)) {
            O.c("ScreenFlashView", "setBrightness: value is NaN!");
            return;
        }
        WindowManager.LayoutParams attributes = this.f3269a.getAttributes();
        attributes.screenBrightness = f5;
        this.f3269a.setAttributes(attributes);
        O.a("ScreenFlashView", "Brightness set to " + attributes.screenBrightness);
    }

    private void setScreenFlashUiInfo(G.i iVar) {
        O.a("ScreenFlashView", "setScreenFlashUiInfo: mCameraController is null!");
    }

    public G.i getScreenFlash() {
        return this.f3270b;
    }

    public long getVisibilityRampUpAnimationDurationMillis() {
        return 1000L;
    }

    public void setController(O.a aVar) {
        p.a();
    }

    public void setScreenFlashWindow(Window window) {
        p.a();
        f(window);
        this.f3269a = window;
        setScreenFlashUiInfo(getScreenFlash());
    }

    public g(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public g(Context context, AttributeSet attributeSet, int i5) {
        this(context, attributeSet, i5, 0);
    }

    public g(Context context, AttributeSet attributeSet, int i5, int i6) {
        super(context, attributeSet, i5, i6);
        setBackgroundColor(-1);
        setAlpha(0.0f);
        setElevation(Float.MAX_VALUE);
    }

    /* JADX INFO: compiled from: ScreenFlashView.java */
    class b implements Animator.AnimatorListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Runnable f3274a;

        b(Runnable runnable) {
            this.f3274a = runnable;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            O.a("ScreenFlashView", "ScreenFlash#apply: onAnimationEnd");
            Runnable runnable = this.f3274a;
            if (runnable != null) {
                runnable.run();
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
        }
    }
}
