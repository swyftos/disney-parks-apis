package androidx.core.view;

import android.view.View;
import android.view.ViewTreeObserver;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public final class f0 implements ViewTreeObserver.OnPreDrawListener, View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final View f7426a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ViewTreeObserver f7427b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Runnable f7428c;

    private f0(View view, Runnable runnable) {
        this.f7426a = view;
        this.f7427b = view.getViewTreeObserver();
        this.f7428c = runnable;
    }

    public static f0 a(View view, Runnable runnable) {
        if (view == null) {
            throw new NullPointerException("view == null");
        }
        if (runnable == null) {
            throw new NullPointerException("runnable == null");
        }
        f0 f0Var = new f0(view, runnable);
        view.getViewTreeObserver().addOnPreDrawListener(f0Var);
        view.addOnAttachStateChangeListener(f0Var);
        return f0Var;
    }

    public void b() {
        if (this.f7427b.isAlive()) {
            this.f7427b.removeOnPreDrawListener(this);
        } else {
            this.f7426a.getViewTreeObserver().removeOnPreDrawListener(this);
        }
        this.f7426a.removeOnAttachStateChangeListener(this);
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public boolean onPreDraw() {
        b();
        this.f7428c.run();
        return true;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view) {
        this.f7427b = view.getViewTreeObserver();
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view) {
        b();
    }
}
