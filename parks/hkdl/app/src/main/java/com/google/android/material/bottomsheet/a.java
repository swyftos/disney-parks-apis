package com.google.android.material.bottomsheet;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import androidx.appcompat.app.m;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.c0;
import androidx.core.view.e1;
import androidx.core.view.k1;
import androidx.core.view.q0;
import com.google.android.material.internal.o;
import pa0.i;
import u4.j;
import z90.g;
import z90.l;

/* JADX INFO: loaded from: hkdl-dex\classes15.dex */
public class a extends m {
    private BottomSheetBehavior<FrameLayout> g;
    private FrameLayout h;
    private CoordinatorLayout i;
    private FrameLayout j;
    boolean k;
    boolean l;
    private boolean m;
    private boolean n;
    private f o;
    private boolean p;
    private ka0.c q;
    private BottomSheetBehavior.g r;

    /* JADX INFO: renamed from: com.google.android.material.bottomsheet.a$a, reason: collision with other inner class name */
    class C0000a implements c0 {
        C0000a() {
        }

        public k1 b(View view, k1 k1Var) {
            if (a.this.o != null) {
                a.this.g.G0(a.this.o);
            }
            if (k1Var != null) {
                a aVar = a.this;
                aVar.o = new f(aVar.j, k1Var, null);
                a.this.o.b(a.this.getWindow());
                a.this.g.c0(a.this.o);
            }
            return k1Var;
        }
    }

    class b implements View.OnClickListener {
        b() {
        }

        /* JADX WARN: Type inference failed for: r2v1, types: [android.app.Dialog, com.google.android.material.bottomsheet.a] */
        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ?? r2 = a.this;
            if (r2.l && r2.isShowing() && a.this.x()) {
                a.this.cancel();
            }
        }
    }

    class c extends androidx.core.view.a {
        c() {
        }

        public void onInitializeAccessibilityNodeInfo(View view, j jVar) {
            super.onInitializeAccessibilityNodeInfo(view, jVar);
            if (!a.this.l) {
                jVar.u0(false);
            } else {
                jVar.a(1048576);
                jVar.u0(true);
            }
        }

        public boolean performAccessibilityAction(View view, int i, Bundle bundle) {
            if (i == 1048576) {
                a aVar = a.this;
                if (aVar.l) {
                    aVar.cancel();
                    return true;
                }
            }
            return super.performAccessibilityAction(view, i, bundle);
        }
    }

    class d implements View.OnTouchListener {
        d() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            return true;
        }
    }

    class e extends BottomSheetBehavior.g {
        e() {
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.g
        public void onSlide(View view, float f) {
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.g
        public void onStateChanged(View view, int i) {
            if (i == 5) {
                a.this.cancel();
            }
        }
    }

    private static class f extends BottomSheetBehavior.g {
        private final Boolean a;
        private final k1 b;
        private Window c;
        private boolean d;

        /* synthetic */ f(View view, k1 k1Var, C0000a c0000a) {
            this(view, k1Var);
        }

        private void a(View view) {
            if (view.getTop() < this.b.m()) {
                Window window = this.c;
                if (window != null) {
                    Boolean bool = this.a;
                    com.google.android.material.internal.d.f(window, bool == null ? this.d : bool.booleanValue());
                }
                view.setPadding(view.getPaddingLeft(), this.b.m() - view.getTop(), view.getPaddingRight(), view.getPaddingBottom());
                return;
            }
            if (view.getTop() != 0) {
                Window window2 = this.c;
                if (window2 != null) {
                    com.google.android.material.internal.d.f(window2, this.d);
                }
                view.setPadding(view.getPaddingLeft(), 0, view.getPaddingRight(), view.getPaddingBottom());
            }
        }

        void b(Window window) {
            if (this.c == window) {
                return;
            }
            this.c = window;
            if (window != null) {
                this.d = e1.b(window, window.getDecorView()).b();
            }
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.g
        void onLayout(View view) {
            a(view);
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.g
        public void onSlide(View view, float f) {
            a(view);
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.g
        public void onStateChanged(View view, int i) {
            a(view);
        }

        private f(View view, k1 k1Var) {
            this.b = k1Var;
            i iVarT0 = BottomSheetBehavior.q0(view).t0();
            ColorStateList colorStateListD = iVarT0 != null ? iVarT0.D() : view.getBackgroundTintList();
            if (colorStateListD != null) {
                this.a = Boolean.valueOf(fa0.a.h(colorStateListD.getDefaultColor()));
                return;
            }
            Integer numD = o.d(view);
            if (numD != null) {
                this.a = Boolean.valueOf(fa0.a.h(numD.intValue()));
            } else {
                this.a = null;
            }
        }
    }

    public a(Context context) {
        this(context, 0);
        u();
    }

    private static int k(Context context, int i) {
        if (i != 0) {
            return i;
        }
        TypedValue typedValue = new TypedValue();
        return context.getTheme().resolveAttribute(z90.c.c, typedValue, true) ? typedValue.resourceId : l.g;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private FrameLayout r() {
        if (this.h == null) {
            FrameLayout frameLayout = (FrameLayout) View.inflate(getContext(), z90.i.a, null);
            this.h = frameLayout;
            this.i = frameLayout.findViewById(g.e);
            FrameLayout frameLayout2 = (FrameLayout) this.h.findViewById(g.f);
            this.j = frameLayout2;
            BottomSheetBehavior<FrameLayout> bottomSheetBehaviorQ0 = BottomSheetBehavior.q0(frameLayout2);
            this.g = bottomSheetBehaviorQ0;
            bottomSheetBehaviorQ0.c0(this.r);
            this.g.R0(this.l);
            this.q = new ka0.c(this.g, this.j);
        }
        return this.h;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void u() {
        TypedArray typedArrayObtainStyledAttributes = getContext().getTheme().obtainStyledAttributes(new int[]{z90.c.r});
        this.p = typedArrayObtainStyledAttributes.getBoolean(0, false);
        typedArrayObtainStyledAttributes.recycle();
    }

    private void y() {
        ka0.c cVar = this.q;
        if (cVar == null) {
            return;
        }
        if (this.l) {
            cVar.b();
        } else {
            cVar.d();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private View z(int i, View view, ViewGroup.LayoutParams layoutParams) {
        r();
        CoordinatorLayout coordinatorLayoutFindViewById = this.h.findViewById(g.e);
        if (i != 0 && view == null) {
            view = getLayoutInflater().inflate(i, (ViewGroup) coordinatorLayoutFindViewById, false);
        }
        if (this.p) {
            q0.y0(this.h, new C0000a());
        }
        this.j.removeAllViews();
        if (layoutParams == null) {
            this.j.addView(view);
        } else {
            this.j.addView(view, layoutParams);
        }
        coordinatorLayoutFindViewById.findViewById(g.V).setOnClickListener(new b());
        q0.l0(this.j, new c());
        this.j.setOnTouchListener(new d());
        return this.h;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void cancel() {
        BottomSheetBehavior<FrameLayout> bottomSheetBehaviorS = s();
        if (!this.k || bottomSheetBehaviorS.u0() == 5) {
            super/*android.app.Dialog*/.cancel();
        } else {
            bottomSheetBehaviorS.Z0(5);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onAttachedToWindow() {
        super/*android.app.Dialog*/.onAttachedToWindow();
        Window window = getWindow();
        if (window != null) {
            boolean z = this.p && Color.alpha(window.getNavigationBarColor()) < 255;
            FrameLayout frameLayout = this.h;
            if (frameLayout != null) {
                frameLayout.setFitsSystemWindows(!z);
            }
            CoordinatorLayout coordinatorLayout = this.i;
            if (coordinatorLayout != null) {
                coordinatorLayout.setFitsSystemWindows(!z);
            }
            e1.c(window, !z);
            f fVar = this.o;
            if (fVar != null) {
                fVar.b(window);
            }
        }
        y();
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        if (window != null) {
            window.setStatusBarColor(0);
            window.addFlags(Integer.MIN_VALUE);
            window.setLayout(-1, -1);
        }
    }

    public void onDetachedFromWindow() {
        f fVar = this.o;
        if (fVar != null) {
            fVar.b(null);
        }
        ka0.c cVar = this.q;
        if (cVar != null) {
            cVar.d();
        }
    }

    protected void onStart() {
        super/*androidx.activity.z*/.onStart();
        BottomSheetBehavior<FrameLayout> bottomSheetBehavior = this.g;
        if (bottomSheetBehavior == null || bottomSheetBehavior.u0() != 5) {
            return;
        }
        this.g.Z0(4);
    }

    public BottomSheetBehavior<FrameLayout> s() {
        if (this.g == null) {
            r();
        }
        return this.g;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setCancelable(boolean z) {
        super/*android.app.Dialog*/.setCancelable(z);
        if (this.l != z) {
            this.l = z;
            BottomSheetBehavior<FrameLayout> bottomSheetBehavior = this.g;
            if (bottomSheetBehavior != null) {
                bottomSheetBehavior.R0(z);
            }
            if (getWindow() != null) {
                y();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setCanceledOnTouchOutside(boolean z) {
        super/*android.app.Dialog*/.setCanceledOnTouchOutside(z);
        if (z && !this.l) {
            this.l = true;
        }
        this.m = z;
        this.n = true;
    }

    public void setContentView(int i) {
        super.setContentView(z(i, null, null));
    }

    public boolean t() {
        return this.k;
    }

    void v() {
        this.g.G0(this.r);
    }

    public void w(boolean z) {
        this.k = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    boolean x() {
        if (!this.n) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(new int[]{R.attr.windowCloseOnTouchOutside});
            this.m = typedArrayObtainStyledAttributes.getBoolean(0, true);
            typedArrayObtainStyledAttributes.recycle();
            this.n = true;
        }
        return this.m;
    }

    public void setContentView(View view) {
        super.setContentView(z(0, view, null));
    }

    public a(Context context, int i) {
        super(context, k(context, i));
        this.l = true;
        this.m = true;
        this.r = new e();
        m(1);
        u();
    }

    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        super.setContentView(z(0, view, layoutParams));
    }
}
