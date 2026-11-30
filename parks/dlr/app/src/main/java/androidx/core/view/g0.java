package androidx.core.view;

import android.view.View;
import android.view.ViewTreeObserver;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
public final class g0 implements ViewTreeObserver.OnPreDrawListener, View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final View f7314a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ViewTreeObserver f7315b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Runnable f7316c;

    private g0(View view, Runnable runnable) {
        this.f7314a = view;
        this.f7315b = view.getViewTreeObserver();
        this.f7316c = runnable;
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
        if (this.f7315b.isAlive()) {
            this.f7315b.removeOnPreDrawListener(this);
        } else {
            this.f7314a.getViewTreeObserver().removeOnPreDrawListener(this);
        }
        this.f7314a.removeOnAttachStateChangeListener(this);
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public boolean onPreDraw() {
        b();
        this.f7316c.run();
        return true;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view) {
        this.f7315b = view.getViewTreeObserver();
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view) {
        b();
    }
}
