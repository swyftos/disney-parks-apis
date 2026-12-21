package p159m0;

import android.view.View;
import android.view.ViewTreeObserver;

/* JADX INFO: compiled from: OneShotPreDrawListener.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class J implements ViewTreeObserver.OnPreDrawListener, View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final View f47674a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ViewTreeObserver f47675b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Runnable f47676c;

    private J(View view, Runnable runnable) {
        this.f47674a = view;
        this.f47675b = view.getViewTreeObserver();
        this.f47676c = runnable;
    }

    public static J a(View view, Runnable runnable) {
        if (view == null) {
            throw new NullPointerException("view == null");
        }
        if (runnable == null) {
            throw new NullPointerException("runnable == null");
        }
        J j10 = new J(view, runnable);
        view.getViewTreeObserver().addOnPreDrawListener(j10);
        view.addOnAttachStateChangeListener(j10);
        return j10;
    }

    public void b() {
        if (this.f47675b.isAlive()) {
            this.f47675b.removeOnPreDrawListener(this);
        } else {
            this.f47674a.getViewTreeObserver().removeOnPreDrawListener(this);
        }
        this.f47674a.removeOnAttachStateChangeListener(this);
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public boolean onPreDraw() {
        b();
        this.f47676c.run();
        return true;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view) {
        this.f47675b = view.getViewTreeObserver();
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view) {
        b();
    }
}
