package com.google.android.material.bottomsheet;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import androidx.appcompat.app.o;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.R$attr;
import com.google.android.material.R$id;
import com.google.android.material.R$layout;
import com.google.android.material.R$style;
import n0.G;
import n0.Q;
import n0.f0;
import o0.h;
import p043p5.g;

/* JADX INFO: compiled from: BottomSheetDialog.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class a extends o {
    private BottomSheetBehavior<FrameLayout> f;
    private FrameLayout g;
    private CoordinatorLayout h;
    private FrameLayout i;
    boolean j;
    boolean k;
    private boolean l;
    private boolean m;
    private BottomSheetBehavior.f n;
    private boolean o;
    private BottomSheetBehavior.f p;

    /* JADX INFO: renamed from: com.google.android.material.bottomsheet.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: BottomSheetDialog.java */
    class C0058a implements G {
        C0058a() {
        }

        public f0 a(View view, f0 f0Var) {
            if (a.this.n != null) {
                a.this.f.q0(a.this.n);
            }
            if (f0Var != null) {
                a aVar = a.this;
                aVar.n = new f(aVar.i, f0Var, null);
                a.this.f.W(a.this.n);
            }
            return f0Var;
        }
    }

    /* JADX INFO: compiled from: BottomSheetDialog.java */
    class b implements View.OnClickListener {
        b() {
        }

        /* JADX WARN: Type inference failed for: r2v1, types: [android.app.Dialog, com.google.android.material.bottomsheet.a] */
        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ?? r2 = a.this;
            if (r2.k && r2.isShowing() && a.this.r()) {
                a.this.cancel();
            }
        }
    }

    /* JADX INFO: compiled from: BottomSheetDialog.java */
    class c extends n0.a {
        c() {
        }

        public void g(View view, h hVar) {
            super.g(view, hVar);
            if (!a.this.k) {
                hVar.i0(false);
            } else {
                hVar.a(1048576);
                hVar.i0(true);
            }
        }

        public boolean j(View view, int i, Bundle bundle) {
            if (i == 1048576) {
                a aVar = a.this;
                if (aVar.k) {
                    aVar.cancel();
                    return true;
                }
            }
            return super.j(view, i, bundle);
        }
    }

    /* JADX INFO: compiled from: BottomSheetDialog.java */
    class d implements View.OnTouchListener {
        d() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            return true;
        }
    }

    /* JADX INFO: compiled from: BottomSheetDialog.java */
    private static class f extends BottomSheetBehavior.f {
        private final boolean a;
        private final boolean b;
        private final f0 c;

        /* synthetic */ f(View view, f0 f0Var, C0058a c0058a) {
            this(view, f0Var);
        }

        private void d(View view) {
            if (view.getTop() < this.c.k()) {
                a.q(view, this.a);
                view.setPadding(view.getPaddingLeft(), this.c.k() - view.getTop(), view.getPaddingRight(), view.getPaddingBottom());
            } else if (view.getTop() != 0) {
                a.q(view, this.b);
                view.setPadding(view.getPaddingLeft(), 0, view.getPaddingRight(), view.getPaddingBottom());
            }
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.f
        void a(View view) {
            d(view);
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.f
        public void b(View view, float f) {
            d(view);
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.f
        public void c(View view, int i) {
            d(view);
        }

        private f(View view, f0 f0Var) {
            this.c = f0Var;
            boolean z = (view.getSystemUiVisibility() & 8192) != 0;
            this.b = z;
            g gVarI0 = BottomSheetBehavior.f0(view).i0();
            ColorStateList colorStateListX = gVarI0 != null ? gVarI0.x() : Q.p(view);
            if (colorStateListX != null) {
                this.a = p010e5.a.f(colorStateListX.getDefaultColor());
            } else if (view.getBackground() instanceof ColorDrawable) {
                this.a = p010e5.a.f(((ColorDrawable) view.getBackground()).getColor());
            } else {
                this.a = z;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public a(Context context, int i) {
        super(context, f(context, i));
        this.k = true;
        this.l = true;
        this.p = new e();
        h(1);
        this.o = getContext().getTheme().obtainStyledAttributes(new int[]{R$attr.enableEdgeToEdge}).getBoolean(0, false);
    }

    private static int f(Context context, int i) {
        if (i != 0) {
            return i;
        }
        TypedValue typedValue = new TypedValue();
        return context.getTheme().resolveAttribute(R$attr.bottomSheetDialogTheme, typedValue, true) ? typedValue.resourceId : R$style.Theme_Design_Light_BottomSheetDialog;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private FrameLayout m() {
        if (this.g == null) {
            FrameLayout frameLayout = (FrameLayout) View.inflate(getContext(), R$layout.design_bottom_sheet_dialog, null);
            this.g = frameLayout;
            this.h = frameLayout.findViewById(R$id.coordinator);
            FrameLayout frameLayout2 = (FrameLayout) this.g.findViewById(R$id.design_bottom_sheet);
            this.i = frameLayout2;
            BottomSheetBehavior<FrameLayout> bottomSheetBehaviorF0 = BottomSheetBehavior.f0(frameLayout2);
            this.f = bottomSheetBehaviorF0;
            bottomSheetBehaviorF0.W(this.p);
            this.f.A0(this.k);
        }
        return this.g;
    }

    public static void q(View view, boolean z) {
        int systemUiVisibility = view.getSystemUiVisibility();
        view.setSystemUiVisibility(z ? systemUiVisibility | 8192 : systemUiVisibility & (-8193));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private View s(int i, View view, ViewGroup.LayoutParams layoutParams) {
        m();
        CoordinatorLayout coordinatorLayoutFindViewById = this.g.findViewById(R$id.coordinator);
        if (i != 0 && view == null) {
            view = getLayoutInflater().inflate(i, (ViewGroup) coordinatorLayoutFindViewById, false);
        }
        if (this.o) {
            Q.y0(this.i, new C0058a());
        }
        this.i.removeAllViews();
        if (layoutParams == null) {
            this.i.addView(view);
        } else {
            this.i.addView(view, layoutParams);
        }
        coordinatorLayoutFindViewById.findViewById(R$id.touch_outside).setOnClickListener(new b());
        Q.k0(this.i, new c());
        this.i.setOnTouchListener(new d());
        return this.g;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void cancel() {
        BottomSheetBehavior<FrameLayout> bottomSheetBehaviorN = n();
        if (!this.j || bottomSheetBehaviorN.j0() == 5) {
            super/*android.app.Dialog*/.cancel();
        } else {
            bottomSheetBehaviorN.H0(5);
        }
    }

    public BottomSheetBehavior<FrameLayout> n() {
        if (this.f == null) {
            m();
        }
        return this.f;
    }

    public boolean o() {
        return this.j;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onAttachedToWindow() {
        super/*android.app.Dialog*/.onAttachedToWindow();
        Window window = getWindow();
        if (window != null) {
            boolean z = this.o && Color.alpha(window.getNavigationBarColor()) < 255;
            FrameLayout frameLayout = this.g;
            if (frameLayout != null) {
                frameLayout.setFitsSystemWindows(!z);
            }
            CoordinatorLayout coordinatorLayout = this.h;
            if (coordinatorLayout != null) {
                coordinatorLayout.setFitsSystemWindows(!z);
            }
            if (z) {
                window.getDecorView().setSystemUiVisibility(768);
            }
        }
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

    protected void onStart() {
        super/*androidx.activity.q*/.onStart();
        BottomSheetBehavior<FrameLayout> bottomSheetBehavior = this.f;
        if (bottomSheetBehavior == null || bottomSheetBehavior.j0() != 5) {
            return;
        }
        this.f.H0(4);
    }

    void p() {
        this.f.q0(this.p);
    }

    /* JADX WARN: Multi-variable type inference failed */
    boolean r() {
        if (!this.m) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(new int[]{R.attr.windowCloseOnTouchOutside});
            this.l = typedArrayObtainStyledAttributes.getBoolean(0, true);
            typedArrayObtainStyledAttributes.recycle();
            this.m = true;
        }
        return this.l;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setCancelable(boolean z) {
        super/*android.app.Dialog*/.setCancelable(z);
        if (this.k != z) {
            this.k = z;
            BottomSheetBehavior<FrameLayout> bottomSheetBehavior = this.f;
            if (bottomSheetBehavior != null) {
                bottomSheetBehavior.A0(z);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setCanceledOnTouchOutside(boolean z) {
        super/*android.app.Dialog*/.setCanceledOnTouchOutside(z);
        if (z && !this.k) {
            this.k = true;
        }
        this.l = z;
        this.m = true;
    }

    public void setContentView(int i) {
        super.setContentView(s(i, null, null));
    }

    public void setContentView(View view) {
        super.setContentView(s(0, view, null));
    }

    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        super.setContentView(s(0, view, layoutParams));
    }

    /* JADX INFO: compiled from: BottomSheetDialog.java */
    class e extends BottomSheetBehavior.f {
        e() {
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.f
        public void c(View view, int i) {
            if (i == 5) {
                a.this.cancel();
            }
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.f
        public void b(View view, float f) {
        }
    }
}
