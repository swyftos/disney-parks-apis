package androidx.compose.foundation.layout;

import android.os.Build;
import android.view.View;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0002\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004B\u000f\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J%\u0010\u0016\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00122\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\t0\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0018\u0010\rJ\u001f\u0010\u001b\u001a\u00020\u00122\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010\u001f\u001a\u00020\u000b2\u0006\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010\"\u001a\u00020\u000b2\u0006\u0010!\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\"\u0010 R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0018\u0010#\u001a\u0004\b$\u0010%R\"\u0010,\u001a\u00020&8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R\"\u0010/\u001a\u00020&8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010'\u001a\u0004\b-\u0010)\"\u0004\b.\u0010+R$\u00105\u001a\u0004\u0018\u00010\u00128\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u00100\u001a\u0004\b1\u00102\"\u0004\b3\u00104¨\u00066"}, d2 = {"Landroidx/compose/foundation/layout/n1;", "Landroidx/core/view/f1$b;", "Ljava/lang/Runnable;", "Landroidx/core/view/c0;", "Landroid/view/View$OnAttachStateChangeListener;", "Landroidx/compose/foundation/layout/u3;", "composeInsets", "<init>", "(Landroidx/compose/foundation/layout/u3;)V", "Landroidx/core/view/f1;", "animation", "", "d", "(Landroidx/core/view/f1;)V", "Landroidx/core/view/f1$a;", "bounds", "f", "(Landroidx/core/view/f1;Landroidx/core/view/f1$a;)Landroidx/core/view/f1$a;", "Landroidx/core/view/k1;", "insets", "", "runningAnimations", "e", "(Landroidx/core/view/k1;Ljava/util/List;)Landroidx/core/view/k1;", "c", "Landroid/view/View;", "view", "b", "(Landroid/view/View;Landroidx/core/view/k1;)Landroidx/core/view/k1;", "run", "()V", "onViewAttachedToWindow", "(Landroid/view/View;)V", "v", "onViewDetachedFromWindow", "Landroidx/compose/foundation/layout/u3;", "getComposeInsets", "()Landroidx/compose/foundation/layout/u3;", "", "Z", "getPrepared", "()Z", "setPrepared", "(Z)V", "prepared", "getRunningAnimation", "setRunningAnimation", "runningAnimation", "Landroidx/core/view/k1;", "getSavedInsets", "()Landroidx/core/view/k1;", "setSavedInsets", "(Landroidx/core/view/k1;)V", "savedInsets", "foundation-layout"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class n1 extends androidx.core.view.f1.b implements Runnable, androidx.core.view.c0, View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final u3 composeInsets;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private boolean prepared;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private boolean runningAnimation;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private androidx.core.view.k1 savedInsets;

    public n1(u3 u3Var) {
        super(!u3Var.getConsumes() ? 1 : 0);
        this.composeInsets = u3Var;
    }

    @Override // androidx.core.view.c0
    public androidx.core.view.k1 b(View view, androidx.core.view.k1 insets) {
        this.savedInsets = insets;
        this.composeInsets.n(insets);
        if (this.prepared) {
            if (Build.VERSION.SDK_INT == 30) {
                view.post(this);
            }
        } else if (!this.runningAnimation) {
            this.composeInsets.m(insets);
            u3.l(this.composeInsets, insets, 0, 2, null);
        }
        return this.composeInsets.getConsumes() ? androidx.core.view.k1.f7539b : insets;
    }

    @Override // androidx.core.view.f1.b
    public void c(androidx.core.view.f1 animation) {
        this.prepared = false;
        this.runningAnimation = false;
        androidx.core.view.k1 k1Var = this.savedInsets;
        if (animation.b() > 0 && k1Var != null) {
            this.composeInsets.m(k1Var);
            this.composeInsets.n(k1Var);
            u3.l(this.composeInsets, k1Var, 0, 2, null);
        }
        this.savedInsets = null;
        super.c(animation);
    }

    @Override // androidx.core.view.f1.b
    public void d(androidx.core.view.f1 animation) {
        this.prepared = true;
        this.runningAnimation = true;
        super.d(animation);
    }

    @Override // androidx.core.view.f1.b
    public androidx.core.view.k1 e(androidx.core.view.k1 insets, List<androidx.core.view.f1> runningAnimations) {
        u3.l(this.composeInsets, insets, 0, 2, null);
        return this.composeInsets.getConsumes() ? androidx.core.view.k1.f7539b : insets;
    }

    @Override // androidx.core.view.f1.b
    public androidx.core.view.f1.a f(androidx.core.view.f1 animation, androidx.core.view.f1.a bounds) {
        this.prepared = false;
        return super.f(animation, bounds);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view) {
        view.requestApplyInsets();
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View v6) {
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.prepared) {
            this.prepared = false;
            this.runningAnimation = false;
            androidx.core.view.k1 k1Var = this.savedInsets;
            if (k1Var != null) {
                this.composeInsets.m(k1Var);
                u3.l(this.composeInsets, k1Var, 0, 2, null);
                this.savedInsets = null;
            }
        }
    }
}
