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
import p159m0.C4506a;
import p159m0.G;
import p159m0.Q;
import p159m0.f0;
import p172n0.h;
import p189o5.g;

/* JADX INFO: compiled from: BottomSheetDialog.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class a extends o {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private BottomSheetBehavior<FrameLayout> f30670f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private FrameLayout f30671g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private CoordinatorLayout f30672h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private FrameLayout f30673i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    boolean f30674j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    boolean f30675k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f30676l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f30677m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private BottomSheetBehavior.f f30678n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f30679o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private BottomSheetBehavior.f f30680p;

    /* JADX INFO: renamed from: com.google.android.material.bottomsheet.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: BottomSheetDialog.java */
    class C0292a implements G {
        C0292a() {
        }

        @Override // p159m0.G
        public f0 a(View view, f0 f0Var) {
            if (a.this.f30678n != null) {
                a.this.f30670f.q0(a.this.f30678n);
            }
            if (f0Var != null) {
                a aVar = a.this;
                aVar.f30678n = new f(aVar.f30673i, f0Var, null);
                a.this.f30670f.W(a.this.f30678n);
            }
            return f0Var;
        }
    }

    /* JADX INFO: compiled from: BottomSheetDialog.java */
    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            a aVar = a.this;
            if (aVar.f30675k && aVar.isShowing() && a.this.r()) {
                a.this.cancel();
            }
        }
    }

    /* JADX INFO: compiled from: BottomSheetDialog.java */
    class c extends C4506a {
        c() {
        }

        @Override // p159m0.C4506a
        public void g(View view, h hVar) {
            super.g(view, hVar);
            if (!a.this.f30675k) {
                hVar.i0(false);
            } else {
                hVar.a(1048576);
                hVar.i0(true);
            }
        }

        @Override // p159m0.C4506a
        public boolean j(View view, int i10, Bundle bundle) {
            if (i10 == 1048576) {
                a aVar = a.this;
                if (aVar.f30675k) {
                    aVar.cancel();
                    return true;
                }
            }
            return super.j(view, i10, bundle);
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

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final boolean f30686a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean f30687b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final f0 f30688c;

        /* synthetic */ f(View view, f0 f0Var, C0292a c0292a) {
            this(view, f0Var);
        }

        private void d(View view) {
            if (view.getTop() < this.f30688c.k()) {
                a.q(view, this.f30686a);
                view.setPadding(view.getPaddingLeft(), this.f30688c.k() - view.getTop(), view.getPaddingRight(), view.getPaddingBottom());
            } else if (view.getTop() != 0) {
                a.q(view, this.f30687b);
                view.setPadding(view.getPaddingLeft(), 0, view.getPaddingRight(), view.getPaddingBottom());
            }
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.f
        void a(View view) {
            d(view);
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.f
        public void b(View view, float f10) {
            d(view);
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.f
        public void c(View view, int i10) {
            d(view);
        }

        private f(View view, f0 f0Var) {
            this.f30688c = f0Var;
            boolean z10 = (view.getSystemUiVisibility() & 8192) != 0;
            this.f30687b = z10;
            g gVarI0 = BottomSheetBehavior.f0(view).i0();
            ColorStateList colorStateListX = gVarI0 != null ? gVarI0.x() : Q.p(view);
            if (colorStateListX != null) {
                this.f30686a = p046d5.a.f(colorStateListX.getDefaultColor());
            } else if (view.getBackground() instanceof ColorDrawable) {
                this.f30686a = p046d5.a.f(((ColorDrawable) view.getBackground()).getColor());
            } else {
                this.f30686a = z10;
            }
        }
    }

    public a(Context context, int i10) {
        super(context, f(context, i10));
        this.f30675k = true;
        this.f30676l = true;
        this.f30680p = new e();
        h(1);
        this.f30679o = getContext().getTheme().obtainStyledAttributes(new int[]{R$attr.enableEdgeToEdge}).getBoolean(0, false);
    }

    private static int f(Context context, int i10) {
        if (i10 != 0) {
            return i10;
        }
        TypedValue typedValue = new TypedValue();
        return context.getTheme().resolveAttribute(R$attr.bottomSheetDialogTheme, typedValue, true) ? typedValue.resourceId : R$style.Theme_Design_Light_BottomSheetDialog;
    }

    private FrameLayout m() {
        if (this.f30671g == null) {
            FrameLayout frameLayout = (FrameLayout) View.inflate(getContext(), R$layout.design_bottom_sheet_dialog, null);
            this.f30671g = frameLayout;
            this.f30672h = (CoordinatorLayout) frameLayout.findViewById(R$id.coordinator);
            FrameLayout frameLayout2 = (FrameLayout) this.f30671g.findViewById(R$id.design_bottom_sheet);
            this.f30673i = frameLayout2;
            BottomSheetBehavior<FrameLayout> bottomSheetBehaviorF0 = BottomSheetBehavior.f0(frameLayout2);
            this.f30670f = bottomSheetBehaviorF0;
            bottomSheetBehaviorF0.W(this.f30680p);
            this.f30670f.A0(this.f30675k);
        }
        return this.f30671g;
    }

    public static void q(View view, boolean z10) {
        int systemUiVisibility = view.getSystemUiVisibility();
        view.setSystemUiVisibility(z10 ? systemUiVisibility | 8192 : systemUiVisibility & (-8193));
    }

    private View s(int i10, View view, ViewGroup.LayoutParams layoutParams) {
        m();
        CoordinatorLayout coordinatorLayout = (CoordinatorLayout) this.f30671g.findViewById(R$id.coordinator);
        if (i10 != 0 && view == null) {
            view = getLayoutInflater().inflate(i10, (ViewGroup) coordinatorLayout, false);
        }
        if (this.f30679o) {
            Q.y0(this.f30673i, new C0292a());
        }
        this.f30673i.removeAllViews();
        if (layoutParams == null) {
            this.f30673i.addView(view);
        } else {
            this.f30673i.addView(view, layoutParams);
        }
        coordinatorLayout.findViewById(R$id.touch_outside).setOnClickListener(new b());
        Q.k0(this.f30673i, new c());
        this.f30673i.setOnTouchListener(new d());
        return this.f30671g;
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void cancel() {
        BottomSheetBehavior<FrameLayout> bottomSheetBehaviorN = n();
        if (!this.f30674j || bottomSheetBehaviorN.j0() == 5) {
            super.cancel();
        } else {
            bottomSheetBehaviorN.H0(5);
        }
    }

    public BottomSheetBehavior<FrameLayout> n() {
        if (this.f30670f == null) {
            m();
        }
        return this.f30670f;
    }

    public boolean o() {
        return this.f30674j;
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        Window window = getWindow();
        if (window != null) {
            boolean z10 = this.f30679o && Color.alpha(window.getNavigationBarColor()) < 255;
            FrameLayout frameLayout = this.f30671g;
            if (frameLayout != null) {
                frameLayout.setFitsSystemWindows(!z10);
            }
            CoordinatorLayout coordinatorLayout = this.f30672h;
            if (coordinatorLayout != null) {
                coordinatorLayout.setFitsSystemWindows(!z10);
            }
            if (z10) {
                window.getDecorView().setSystemUiVisibility(768);
            }
        }
    }

    @Override // androidx.appcompat.app.o, androidx.view.q, android.app.Dialog
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        if (window != null) {
            window.setStatusBarColor(0);
            window.addFlags(Integer.MIN_VALUE);
            window.setLayout(-1, -1);
        }
    }

    @Override // androidx.view.q, android.app.Dialog
    protected void onStart() {
        super.onStart();
        BottomSheetBehavior<FrameLayout> bottomSheetBehavior = this.f30670f;
        if (bottomSheetBehavior == null || bottomSheetBehavior.j0() != 5) {
            return;
        }
        this.f30670f.H0(4);
    }

    void p() {
        this.f30670f.q0(this.f30680p);
    }

    boolean r() {
        if (!this.f30677m) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(new int[]{R.attr.windowCloseOnTouchOutside});
            this.f30676l = typedArrayObtainStyledAttributes.getBoolean(0, true);
            typedArrayObtainStyledAttributes.recycle();
            this.f30677m = true;
        }
        return this.f30676l;
    }

    @Override // android.app.Dialog
    public void setCancelable(boolean z10) {
        super.setCancelable(z10);
        if (this.f30675k != z10) {
            this.f30675k = z10;
            BottomSheetBehavior<FrameLayout> bottomSheetBehavior = this.f30670f;
            if (bottomSheetBehavior != null) {
                bottomSheetBehavior.A0(z10);
            }
        }
    }

    @Override // android.app.Dialog
    public void setCanceledOnTouchOutside(boolean z10) {
        super.setCanceledOnTouchOutside(z10);
        if (z10 && !this.f30675k) {
            this.f30675k = true;
        }
        this.f30676l = z10;
        this.f30677m = true;
    }

    @Override // androidx.appcompat.app.o, androidx.view.q, android.app.Dialog
    public void setContentView(int i10) {
        super.setContentView(s(i10, null, null));
    }

    @Override // androidx.appcompat.app.o, androidx.view.q, android.app.Dialog
    public void setContentView(View view) {
        super.setContentView(s(0, view, null));
    }

    @Override // androidx.appcompat.app.o, androidx.view.q, android.app.Dialog
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        super.setContentView(s(0, view, layoutParams));
    }

    /* JADX INFO: compiled from: BottomSheetDialog.java */
    class e extends BottomSheetBehavior.f {
        e() {
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.f
        public void c(View view, int i10) {
            if (i10 == 5) {
                a.this.cancel();
            }
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.f
        public void b(View view, float f10) {
        }
    }
}
