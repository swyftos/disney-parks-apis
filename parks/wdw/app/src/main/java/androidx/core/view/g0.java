package androidx.core.view;

import android.view.View;
import android.view.ViewTreeObserver;

/* JADX INFO: loaded from: classes.dex */
public final class g0 implements ViewTreeObserver.OnPreDrawListener, View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final View f7131a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ViewTreeObserver f7132b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Runnable f7133c;

    private g0(View view, Runnable runnable) {
        this.f7131a = view;
        this.f7132b = view.getViewTreeObserver();
        this.f7133c = runnable;
    }

    public static g0 a(View view, Runnable runnable) {
        if (view == null) {
            throw new NullPointerException("view == null");
        }
        if (runnable == null) {
            throw new NullPointerException("runnable == null");
        }
        g0 g0Var = new g0(view, runnable);
        view.getViewTreeObserver().addOnPreDrawListener(g0Var);
        view.addOnAttachStateChangeListener(g0Var);
        return g0Var;
    }

    public void b() {
        if (this.f7132b.isAlive()) {
            this.f7132b.removeOnPreDrawListener(this);
        } else {
            this.f7131a.getViewTreeObserver().removeOnPreDrawListener(this);
        }
        this.f7131a.removeOnAttachStateChangeListener(this);
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public boolean onPreDraw() {
        b();
        this.f7133c.run();
        return true;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view) {
        this.f7132b = view.getViewTreeObserver();
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view) {
        b();
    }
}
