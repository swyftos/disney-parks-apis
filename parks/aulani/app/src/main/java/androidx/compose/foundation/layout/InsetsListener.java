package androidx.compose.foundation.layout;

import android.view.View;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.WindowInsetsAnimationCompat;
import androidx.core.view.WindowInsetsCompat;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: WindowInsets.android.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0002\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001dH\u0016J\u0018\u0010\u001e\u001a\u00020\u001f2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020\u001fH\u0016J\u001e\u0010!\u001a\u00020\u00152\u0006\u0010\"\u001a\u00020\u00152\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u001d0$H\u0016J\u0010\u0010%\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001dH\u0016J\u0018\u0010&\u001a\u00020\u00152\u0006\u0010'\u001a\u00020(2\u0006\u0010\"\u001a\u00020\u0015H\u0016J\b\u0010)\u001a\u00020\u001bH\u0016J\u0010\u0010*\u001a\u00020\u001b2\u0006\u0010'\u001a\u00020(H\u0016J\u0010\u0010+\u001a\u00020\u001b2\u0006\u0010,\u001a\u00020(H\u0016R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u001a\u0010\u000b\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0011\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u000e\"\u0004\b\u0013\u0010\u0010R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019¨\u0006-"}, d2 = {"Landroidx/compose/foundation/layout/InsetsListener;", "Landroidx/core/view/WindowInsetsAnimationCompat$Callback;", "Ljava/lang/Runnable;", "Landroidx/core/view/OnApplyWindowInsetsListener;", "Landroid/view/View$OnAttachStateChangeListener;", "composeInsets", "Landroidx/compose/foundation/layout/WindowInsetsHolder;", "<init>", "(Landroidx/compose/foundation/layout/WindowInsetsHolder;)V", "getComposeInsets", "()Landroidx/compose/foundation/layout/WindowInsetsHolder;", "prepared", "", "getPrepared", "()Z", "setPrepared", "(Z)V", "runningAnimation", "getRunningAnimation", "setRunningAnimation", "savedInsets", "Landroidx/core/view/WindowInsetsCompat;", "getSavedInsets", "()Landroidx/core/view/WindowInsetsCompat;", "setSavedInsets", "(Landroidx/core/view/WindowInsetsCompat;)V", "onPrepare", "", "animation", "Landroidx/core/view/WindowInsetsAnimationCompat;", "onStart", "Landroidx/core/view/WindowInsetsAnimationCompat$BoundsCompat;", "bounds", "onProgress", "insets", "runningAnimations", "", "onEnd", "onApplyWindowInsets", "view", "Landroid/view/View;", "run", "onViewAttachedToWindow", "onViewDetachedFromWindow", "v", "foundation-layout"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class InsetsListener extends WindowInsetsAnimationCompat.Callback implements Runnable, OnApplyWindowInsetsListener, View.OnAttachStateChangeListener {
    private final WindowInsetsHolder composeInsets;
    private boolean prepared;
    private boolean runningAnimation;
    private WindowInsetsCompat savedInsets;

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View r1) {
    }

    public final WindowInsetsHolder getComposeInsets() {
        return this.composeInsets;
    }

    public InsetsListener(WindowInsetsHolder r2) {
        super(!r2.getConsumes() ? 1 : 0);
        this.composeInsets = r2;
    }

    public final boolean getPrepared() {
        return this.prepared;
    }

    public final void setPrepared(boolean r1) {
        this.prepared = r1;
    }

    public final boolean getRunningAnimation() {
        return this.runningAnimation;
    }

    public final void setRunningAnimation(boolean r1) {
        this.runningAnimation = r1;
    }

    public final WindowInsetsCompat getSavedInsets() {
        return this.savedInsets;
    }

    public final void setSavedInsets(WindowInsetsCompat r1) {
        this.savedInsets = r1;
    }

    @Override // androidx.core.view.WindowInsetsAnimationCompat.Callback
    public void onPrepare(WindowInsetsAnimationCompat r2) {
        this.prepared = true;
        this.runningAnimation = true;
        super.onPrepare(r2);
    }

    @Override // androidx.core.view.WindowInsetsAnimationCompat.Callback
    public WindowInsetsAnimationCompat.BoundsCompat onStart(WindowInsetsAnimationCompat r2, WindowInsetsAnimationCompat.BoundsCompat r3) {
        this.prepared = false;
        return super.onStart(r2, r3);
    }

    @Override // androidx.core.view.WindowInsetsAnimationCompat.Callback
    public WindowInsetsCompat onProgress(WindowInsetsCompat r4, List<WindowInsetsAnimationCompat> r5) {
        WindowInsetsHolder.update$default(this.composeInsets, r4, 0, 2, null);
        if (this.composeInsets.getConsumes() == true) goto L5;
        return r4;
    L5:
        return WindowInsetsCompat.CONSUMED;
    }

    @Override // androidx.core.view.WindowInsetsAnimationCompat.Callback
    public void onEnd(WindowInsetsAnimationCompat r7) {
        this.prepared = false;
        this.runningAnimation = false;
        WindowInsetsCompat r1 = this.savedInsets;
        if (r7.getDurationMillis() <= 0) goto L6;
        if (r1 == null) goto L6;
        this.composeInsets.updateImeAnimationSource(r1);
        this.composeInsets.updateImeAnimationTarget(r1);
        WindowInsetsHolder.update$default(this.composeInsets, r1, 0, 2, null);
    L6:
        this.savedInsets = null;
        super.onEnd(r7);
    }

    @Override // androidx.core.view.OnApplyWindowInsetsListener
    public WindowInsetsCompat onApplyWindowInsets(View r4, WindowInsetsCompat r5) {
        this.savedInsets = r5;
        this.composeInsets.updateImeAnimationTarget(r5);
        if (this.prepared == true) goto L9;
        if (this.runningAnimation == true) goto L9;
        this.composeInsets.updateImeAnimationSource(r5);
        WindowInsetsHolder.update$default(this.composeInsets, r5, 0, 2, null);
    L9:
        if (this.composeInsets.getConsumes() == true) goto L11;
        return r5;
    L11:
        return WindowInsetsCompat.CONSUMED;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.prepared == false) goto L8;
        this.prepared = false;
        this.runningAnimation = false;
        WindowInsetsCompat r1 = this.savedInsets;
        if (r1 == null) goto L9;
        this.composeInsets.updateImeAnimationSource(r1);
        WindowInsetsHolder.update$default(this.composeInsets, r1, 0, 2, null);
        this.savedInsets = null;
        return;
    L9:
        return;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View r1) {
        r1.requestApplyInsets();
    }
}
