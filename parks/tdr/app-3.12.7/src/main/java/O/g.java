package O;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import java.util.Objects;
import p261u.G;
import p261u.O;
import p313y.p;

/* JADX INFO: compiled from: ScreenFlashView.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class g extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Window f9354a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private G.i f9355b;

    /* JADX INFO: compiled from: ScreenFlashView.java */
    class a implements G.i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private float f9356a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private ValueAnimator f9357b;

        a() {
        }

        @Override // u.G.i
        public void a(long j10, final G.j jVar) {
            O.a("ScreenFlashView", "ScreenFlash#apply");
            this.f9356a = g.this.getBrightness();
            g.this.setBrightness(1.0f);
            ValueAnimator valueAnimator = this.f9357b;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            g gVar = g.this;
            Objects.requireNonNull(jVar);
            this.f9357b = gVar.e(new Runnable() { // from class: O.f
                @Override // java.lang.Runnable
                public final void run() {
                    jVar.a();
                }
            });
        }

        @Override // u.G.i
        public void clear() {
            O.a("ScreenFlashView", "ScreenFlash#clearScreenFlashUi");
            ValueAnimator valueAnimator = this.f9357b;
            if (valueAnimator != null) {
                valueAnimator.cancel();
                this.f9357b = null;
            }
            g.this.setAlpha(0.0f);
            g.this.setBrightness(this.f9356a);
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
                g.a(this.f9352a, valueAnimator);
            }
        });
        valueAnimatorOfFloat.addListener(new b(runnable));
        valueAnimatorOfFloat.start();
        return valueAnimatorOfFloat;
    }

    private void f(Window window) {
        if (this.f9354a != window) {
            this.f9355b = window == null ? null : new a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float getBrightness() {
        Window window = this.f9354a;
        if (window != null) {
            return window.getAttributes().screenBrightness;
        }
        O.c("ScreenFlashView", "setBrightness: mScreenFlashWindow is null!");
        return Float.NaN;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setBrightness(float f10) {
        if (this.f9354a == null) {
            O.c("ScreenFlashView", "setBrightness: mScreenFlashWindow is null!");
            return;
        }
        if (Float.isNaN(f10)) {
            O.c("ScreenFlashView", "setBrightness: value is NaN!");
            return;
        }
        WindowManager.LayoutParams attributes = this.f9354a.getAttributes();
        attributes.screenBrightness = f10;
        this.f9354a.setAttributes(attributes);
        O.a("ScreenFlashView", "Brightness set to " + attributes.screenBrightness);
    }

    private void setScreenFlashUiInfo(G.i iVar) {
        O.a("ScreenFlashView", "setScreenFlashUiInfo: mCameraController is null!");
    }

    public G.i getScreenFlash() {
        return this.f9355b;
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
        this.f9354a = window;
        setScreenFlashUiInfo(getScreenFlash());
    }

    public g(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public g(Context context, AttributeSet attributeSet, int i10) {
        this(context, attributeSet, i10, 0);
    }

    public g(Context context, AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
        setBackgroundColor(-1);
        setAlpha(0.0f);
        setElevation(Float.MAX_VALUE);
    }

    /* JADX INFO: compiled from: ScreenFlashView.java */
    class b implements Animator.AnimatorListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Runnable f9359a;

        b(Runnable runnable) {
            this.f9359a = runnable;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            O.a("ScreenFlashView", "ScreenFlash#apply: onAnimationEnd");
            Runnable runnable = this.f9359a;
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
