package com.google.android.material.internal;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.ColorDrawable;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewParent;
import android.view.inputmethod.InputMethodManager;
import p159m0.G;
import p159m0.Q;
import p159m0.f0;

/* JADX INFO: compiled from: ViewUtils.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class o {

    /* JADX INFO: compiled from: ViewUtils.java */
    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f31263a;

        a(View view) {
            this.f31263a = view;
        }

        @Override // java.lang.Runnable
        public void run() {
            ((InputMethodManager) this.f31263a.getContext().getSystemService("input_method")).showSoftInput(this.f31263a, 1);
        }
    }

    /* JADX INFO: compiled from: ViewUtils.java */
    class b implements G {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ d f31264a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ e f31265b;

        b(d dVar, e eVar) {
            this.f31264a = dVar;
            this.f31265b = eVar;
        }

        @Override // p159m0.G
        public f0 a(View view, f0 f0Var) {
            return this.f31264a.a(view, f0Var, new e(this.f31265b));
        }
    }

    /* JADX INFO: compiled from: ViewUtils.java */
    public interface d {
        f0 a(View view, f0 f0Var, e eVar);
    }

    public static void a(View view, d dVar) {
        Q.y0(view, new b(dVar, new e(Q.D(view), view.getPaddingTop(), Q.C(view), view.getPaddingBottom())));
        g(view);
    }

    public static float b(Context context, int i10) {
        return TypedValue.applyDimension(1, i10, context.getResources().getDisplayMetrics());
    }

    public static Integer c(View view) {
        if (view.getBackground() instanceof ColorDrawable) {
            return Integer.valueOf(((ColorDrawable) view.getBackground()).getColor());
        }
        return null;
    }

    public static float d(View view) {
        float fT = 0.0f;
        for (ViewParent parent = view.getParent(); parent instanceof View; parent = parent.getParent()) {
            fT += Q.t((View) parent);
        }
        return fT;
    }

    public static boolean e(View view) {
        return Q.y(view) == 1;
    }

    public static PorterDuff.Mode f(int i10, PorterDuff.Mode mode) {
        if (i10 == 3) {
            return PorterDuff.Mode.SRC_OVER;
        }
        if (i10 == 5) {
            return PorterDuff.Mode.SRC_IN;
        }
        if (i10 == 9) {
            return PorterDuff.Mode.SRC_ATOP;
        }
        switch (i10) {
            case 14:
                return PorterDuff.Mode.MULTIPLY;
            case 15:
                return PorterDuff.Mode.SCREEN;
            case 16:
                return PorterDuff.Mode.ADD;
            default:
                return mode;
        }
    }

    public static void g(View view) {
        if (Q.O(view)) {
            Q.h0(view);
        } else {
            view.addOnAttachStateChangeListener(new c());
        }
    }

    public static void h(View view) {
        view.requestFocus();
        view.post(new a(view));
    }

    /* JADX INFO: compiled from: ViewUtils.java */
    public static class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f31266a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f31267b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f31268c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f31269d;

        public e(int i10, int i11, int i12, int i13) {
            this.f31266a = i10;
            this.f31267b = i11;
            this.f31268c = i12;
            this.f31269d = i13;
        }

        public e(e eVar) {
            this.f31266a = eVar.f31266a;
            this.f31267b = eVar.f31267b;
            this.f31268c = eVar.f31268c;
            this.f31269d = eVar.f31269d;
        }
    }

    /* JADX INFO: compiled from: ViewUtils.java */
    class c implements View.OnAttachStateChangeListener {
        c() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            view.removeOnAttachStateChangeListener(this);
            Q.h0(view);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
        }
    }
}
