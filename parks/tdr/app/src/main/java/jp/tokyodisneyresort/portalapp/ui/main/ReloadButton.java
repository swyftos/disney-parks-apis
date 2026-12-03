package jp.tokyodisneyresort.portalapp.ui.main;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.RotateAnimation;
import android.widget.ImageButton;
import androidx.constraintlayout.widget.ConstraintLayout;
import jp.tokyodisneyresort.portalapp.R;
import jp.tokyodisneyresort.portalapp.ui.main.ReloadButton;
import jp.tokyodisneyresort.portalapp.utils.C1287j;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;
import p079za.G;
import p079za.k;

/* JADX INFO: compiled from: ReloadButton.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 32\u00020\u0001:\u00014B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0014¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0014¢\u0006\u0004\b\r\u0010\fJ\r\u0010\u000e\u001a\u00020\n¢\u0006\u0004\b\u000e\u0010\fJ\r\u0010\u000f\u001a\u00020\n¢\u0006\u0004\b\u000f\u0010\fJ\u001b\u0010\u0012\u001a\u00020\n2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\n0\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u001b\u0010\u0014\u001a\u00020\n2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\n0\u0010¢\u0006\u0004\b\u0014\u0010\u0013R\u001b\u0010\u001a\u001a\u00020\u00158BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0016\u0010\u001e\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR(\u0010$\u001a\b\u0012\u0004\u0012\u00020\n0\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010\u0013R\u0016\u0010(\u001a\u00020%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010'R\u0014\u0010,\u001a\u00020)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R\u0018\u00100\u001a\u0004\u0018\u00010-8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010/R\u0016\u00102\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u0010\u001d¨\u00065"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/main/ReloadButton;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lza/G;", "onAttachedToWindow", "()V", "onDetachedFromWindow", "R", "L", "Lkotlin/Function0;", "onFinish", "P", "(LKa/a;)V", "M", "Landroid/widget/ImageButton;", "y", "Lza/k;", "getReloadButton", "()Landroid/widget/ImageButton;", "reloadButton", "", "z", "Z", "isAnimating", "A", "LKa/a;", "getOnRequireRefresh", "()LKa/a;", "setOnRequireRefresh", "onRequireRefresh", "", "B", "J", "reloadButtonAnimationStartTime", "Landroid/os/Handler;", "C", "Landroid/os/Handler;", "reloadButtonAnimationHandler", "Ljava/lang/Runnable;", "D", "Ljava/lang/Runnable;", "reloadButtonAnimationRunnable", "E", "isReloadButtonAnimationCompleted", "F", "a", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class ReloadButton extends ConstraintLayout {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private Ka.a<G> onRequireRefresh;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private long reloadButtonAnimationStartTime;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    private final Handler reloadButtonAnimationHandler;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    private Runnable reloadButtonAnimationRunnable;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    private boolean isReloadButtonAnimationCompleted;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    private final k reloadButton;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    private boolean isAnimating;

    /* JADX INFO: compiled from: LambdaListeners.kt */
    @Metadata(k = 3, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            if (ReloadButton.this.isAnimating) {
                return;
            }
            ReloadButton.this.getOnRequireRefresh().invoke();
            ReloadButton.this.R();
        }
    }

    /* JADX INFO: compiled from: ReloadButton.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\u0006¨\u0006\t"}, d2 = {"jp/tokyodisneyresort/portalapp/ui/main/ReloadButton$c", "Landroid/view/animation/Animation$AnimationListener;", "Landroid/view/animation/Animation;", "animation", "Lza/G;", "onAnimationRepeat", "(Landroid/view/animation/Animation;)V", "onAnimationEnd", "onAnimationStart", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class c implements Animation.AnimationListener {
        c() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            C1346t.f(animation, "animation");
            ReloadButton.this.isAnimating = false;
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
            C1346t.f(animation, "animation");
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
            C1346t.f(animation, "animation");
            ReloadButton.this.isAnimating = true;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ReloadButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        C1346t.f(context, "context");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void N(ReloadButton reloadButton, Ka.a aVar) {
        if (reloadButton.isReloadButtonAnimationCompleted) {
            return;
        }
        aVar.invoke();
        reloadButton.isReloadButtonAnimationCompleted = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final G O() {
        return G.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Q(ReloadButton reloadButton, Ka.a aVar) {
        if (reloadButton.isReloadButtonAnimationCompleted) {
            return;
        }
        aVar.invoke();
        reloadButton.isReloadButtonAnimationCompleted = true;
    }

    private final ImageButton getReloadButton() {
        return (ImageButton) this.reloadButton.getValue();
    }

    public final void L() {
        Animation animation = getReloadButton().getAnimation();
        if (animation == null || !animation.hasStarted()) {
            return;
        }
        this.isAnimating = false;
        animation.cancel();
    }

    public final void M(final Ka.a<G> onFinish) {
        C1346t.f(onFinish, "onFinish");
        long jCurrentTimeMillis = System.currentTimeMillis() - this.reloadButtonAnimationStartTime;
        if (jCurrentTimeMillis < 1000) {
            long j = 1000 - jCurrentTimeMillis;
            Runnable runnable = this.reloadButtonAnimationRunnable;
            if (runnable != null) {
                this.reloadButtonAnimationHandler.removeCallbacks(runnable);
            }
            Runnable runnable2 = new Runnable() { // from class: o9.U1
                @Override // java.lang.Runnable
                public final void run() {
                    ReloadButton.N(this.a, onFinish);
                }
            };
            this.reloadButtonAnimationHandler.postDelayed(runnable2, j);
            this.reloadButtonAnimationRunnable = runnable2;
            return;
        }
        Runnable runnable3 = this.reloadButtonAnimationRunnable;
        if (runnable3 != null) {
            this.reloadButtonAnimationHandler.removeCallbacks(runnable3);
        }
        if (this.isReloadButtonAnimationCompleted) {
            return;
        }
        onFinish.invoke();
        this.isReloadButtonAnimationCompleted = true;
    }

    public final void P(final Ka.a<G> onFinish) {
        C1346t.f(onFinish, "onFinish");
        this.reloadButtonAnimationStartTime = System.currentTimeMillis();
        this.isReloadButtonAnimationCompleted = false;
        Runnable runnable = this.reloadButtonAnimationRunnable;
        if (runnable != null) {
            this.reloadButtonAnimationHandler.removeCallbacks(runnable);
        }
        Runnable runnable2 = new Runnable() { // from class: o9.T1
            @Override // java.lang.Runnable
            public final void run() {
                ReloadButton.Q(this.a, onFinish);
            }
        };
        this.reloadButtonAnimationHandler.postDelayed(runnable2, 1000L);
        this.reloadButtonAnimationRunnable = runnable2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void R() {
        L();
        RotateAnimation rotateAnimation = new RotateAnimation(0.0f, 360.0f, getWidth() / 2, getHeight() / 2);
        rotateAnimation.setRepeatMode(1);
        rotateAnimation.setRepeatCount(-1);
        rotateAnimation.setDuration(1000L);
        rotateAnimation.setAnimationListener(new c());
        getReloadButton().startAnimation(rotateAnimation);
    }

    public final Ka.a<G> getOnRequireRefresh() {
        return this.onRequireRefresh;
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onAttachedToWindow() {
        super/*android.view.View*/.onAttachedToWindow();
        getReloadButton().setOnClickListener(new b());
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onDetachedFromWindow() {
        super/*android.view.View*/.onDetachedFromWindow();
        Runnable runnable = this.reloadButtonAnimationRunnable;
        if (runnable != null) {
            this.reloadButtonAnimationHandler.removeCallbacks(runnable);
        }
        this.reloadButtonAnimationRunnable = null;
    }

    public final void setOnRequireRefresh(Ka.a<G> aVar) {
        C1346t.f(aVar, "<set-?>");
        this.onRequireRefresh = aVar;
    }

    public /* synthetic */ ReloadButton(Context context, AttributeSet attributeSet, int i, int i2, C1338k c1338k) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ReloadButton(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C1346t.f(context, "context");
        this.reloadButton = C1287j.e(this, R.id.image_button_reload);
        this.onRequireRefresh = new Ka.a() { // from class: o9.S1
            @Override // Ka.a
            public final Object invoke() {
                return ReloadButton.O();
            }
        };
        this.reloadButtonAnimationHandler = new Handler(Looper.getMainLooper());
        View.inflate(context, R.layout.custom_reload_button, this);
    }
}
