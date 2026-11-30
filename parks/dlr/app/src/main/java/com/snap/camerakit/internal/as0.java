package com.snap.camerakit.internal;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatTextView;
import com.venuenext.vncoredata.utils.Utils;
import kotlin.Metadata;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\fB\u001b\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bB#\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0007\u0010\u000b¨\u0006\r"}, d2 = {"Lcom/snap/camerakit/internal/as0;", "Landroidx/appcompat/widget/AppCompatTextView;", "Lcom/snap/camerakit/internal/qk0;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", Utils.Str.EMPTY_STRING, "attributeSetId", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "com/snap/camerakit/internal/wr0", "camera-kit-core_release"}, k = 1, mv = {1, 8, 0}, xi = n36.LENSSTUDIO_DOCUMENT_RECOVER_FIELD_NUMBER)
public final class as0 extends AppCompatTextView implements qk0 {
    public static final /* synthetic */ int d = 0;
    public final Handler a;
    public final wp5 b;
    public zf5 c;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public as0(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        vc0.j(context, "context");
    }

    public static final void c(hc hcVar) {
        vc0.j(hcVar, "$tmp0");
        hcVar.a();
    }

    public static final void h(hc hcVar) {
        vc0.j(hcVar, "$tmp0");
        hcVar.a();
    }

    public static final void i(hc hcVar) {
        vc0.j(hcVar, "$tmp0");
        hcVar.a();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.snap.camerakit.internal.mo2
    public final void accept(Object obj) {
        String string;
        qa0 qa0Var = (qa0) obj;
        vc0.j(qa0Var, "viewModel");
        if (qa0Var instanceof nf) {
            nf nfVar = (nf) qa0Var;
            f(nfVar.b, nfVar.c, nfVar.d);
            return;
        }
        if (!(qa0Var instanceof l5)) {
            if (qa0Var instanceof m00) {
                g(((m00) qa0Var).a);
                return;
            }
            return;
        }
        l5 l5Var = (l5) qa0Var;
        tb0 tb0Var = l5Var.a;
        int identifier = getResources().getIdentifier(tb0Var.a, "string", getContext().getPackageName());
        if (identifier != 0) {
            string = getResources().getString(identifier);
            vc0.i(string, "resources.getString(stringId)");
        } else {
            string = "Missing translation for [" + tb0Var + ']';
        }
        f(string, l5Var.b, l5Var.c);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void f(String str, boolean z, boolean z2) {
        int i;
        Animator animator;
        Handler handler = this.a;
        final wp5 wp5Var = this.b;
        handler.removeCallbacks(new Runnable() { // from class: com.snap.camerakit.internal.n6
            @Override // java.lang.Runnable
            public final void run() {
                as0.h(wp5Var);
            }
        });
        if (z2) {
            Animator animatorA = this.c.a();
            if (animatorA != null && animatorA.isRunning()) {
                g(false);
            }
            if (z) {
                AnimatorSet animatorSet = new AnimatorSet();
                i = 0;
                ObjectAnimator duration = ObjectAnimator.ofFloat(this, "alpha", 1.0f).setDuration(((long) (1.0f - getAlpha())) * 250);
                vc0.i(duration, "ofFloat(target, \"alpha\",…   .setDuration(duration)");
                ObjectAnimator duration2 = ObjectAnimator.ofFloat(this, "alpha", 0.0f).setDuration((long) (250 * getAlpha()));
                vc0.i(duration2, "ofFloat(target, \"alpha\",…   .setDuration(duration)");
                duration2.setStartDelay(1000L);
                duration2.addListener(new g46(null, new yf4(new u96(this, animatorSet)), 7));
                animatorSet.playSequentially(duration, duration2);
                animator = animatorSet;
            } else {
                i = 0;
                ObjectAnimator duration3 = ObjectAnimator.ofFloat(this, "alpha", 1.0f).setDuration(((long) (1.0f - getAlpha())) * 250);
                vc0.i(duration3, "ofFloat(target, \"alpha\",…   .setDuration(duration)");
                animator = duration3;
            }
            bw4 bw4Var = new bw4(str, animator);
            Animator animatorA2 = this.c.a();
            if (animatorA2 != null) {
                animatorA2.cancel();
            }
            Animator animatorA3 = bw4Var.a();
            if (animatorA3 != null) {
                animatorA3.start();
            }
            this.c = bw4Var;
        } else {
            i = 0;
            setAlpha(1.0f);
            bw4 bw4Var2 = new bw4(str, null);
            Animator animatorA4 = this.c.a();
            if (animatorA4 != null) {
                animatorA4.cancel();
            }
            Animator animatorA5 = bw4Var2.a();
            if (animatorA5 != null) {
                animatorA5.start();
            }
            this.c = bw4Var2;
            if (z) {
                Handler handler2 = this.a;
                final wp5 wp5Var2 = this.b;
                handler2.postDelayed(new Runnable() { // from class: com.snap.camerakit.internal.o6
                    @Override // java.lang.Runnable
                    public final void run() {
                        as0.i(wp5Var2);
                    }
                }, 1000L);
            }
        }
        setVisibility(i);
        setText(str);
        setFocusable(true);
        setFocusableInTouchMode(true);
        announceForAccessibility(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void g(boolean z) {
        c65 c65Var;
        Handler handler = this.a;
        final wp5 wp5Var = this.b;
        handler.removeCallbacks(new Runnable() { // from class: com.snap.camerakit.internal.m6
            @Override // java.lang.Runnable
            public final void run() {
                as0.c(wp5Var);
            }
        });
        if (z) {
            ObjectAnimator duration = ObjectAnimator.ofFloat(this, "alpha", 0.0f).setDuration((long) (250 * getAlpha()));
            vc0.i(duration, "ofFloat(target, \"alpha\",…   .setDuration(duration)");
            duration.addListener(new g46(new w34(new c06(this)), null, 13));
            c65Var = new c65(duration);
        } else {
            setVisibility(8);
            setAlpha(0.0f);
            setFocusable(false);
            setFocusableInTouchMode(false);
            c65Var = new c65();
        }
        Animator animatorA = this.c.a();
        if (animatorA != null) {
            animatorA.cancel();
        }
        Animator animatorA2 = c65Var.a();
        if (animatorA2 != null) {
            animatorA2.start();
        }
        this.c = c65Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public as0(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        vc0.j(context, "context");
        this.a = new Handler(Looper.getMainLooper());
        this.b = new wp5(this);
        this.c = new c65();
    }
}
