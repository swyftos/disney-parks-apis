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
import androidx.core.view.d0;
import androidx.core.view.f1;
import androidx.core.view.l1;
import androidx.core.view.r0;
import com.google.android.exoplayer2.source.ProgressiveMediaSource;
import com.google.android.material.internal.o;
import gb0.i;
import qa0.g;
import qa0.l;
import y4.j;

/* JADX INFO: loaded from: classes30.dex */
public class a extends m {
    private BottomSheetBehavior<FrameLayout> a;
    private FrameLayout b;
    private CoordinatorLayout c;
    private FrameLayout d;
    boolean e;
    boolean f;
    private boolean g;
    private boolean h;
    private f i;
    private boolean j;
    private bb0.c k;
    private BottomSheetBehavior.g l;

    /* JADX INFO: renamed from: com.google.android.material.bottomsheet.a$a, reason: collision with other inner class name */
    class C0018a implements d0 {
        C0018a() {
        }

        public l1 a(View view, l1 l1Var) {
            if (a.this.i != null) {
                a.this.a.removeBottomSheetCallback(a.this.i);
            }
            if (l1Var != null) {
                a aVar = a.this;
                aVar.i = new f(aVar.d, l1Var, null);
                a.this.i.b(a.this.getWindow());
                a.this.a.addBottomSheetCallback(a.this.i);
            }
            return l1Var;
        }
    }

    class b implements View.OnClickListener {
        b() {
        }

        /* JADX WARN: Type inference failed for: r2v1, types: [android.app.Dialog, com.google.android.material.bottomsheet.a] */
        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ?? r2 = a.this;
            if (r2.f && r2.isShowing() && a.this.n()) {
                a.this.cancel();
            }
        }
    }

    class c extends androidx.core.view.a {
        c() {
        }

        public void onInitializeAccessibilityNodeInfo(View view, j jVar) {
            super.onInitializeAccessibilityNodeInfo(view, jVar);
            if (!a.this.f) {
                jVar.w0(false);
            } else {
                jVar.a(ProgressiveMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES);
                jVar.w0(true);
            }
        }

        public boolean performAccessibilityAction(View view, int i, Bundle bundle) {
            if (i == 1048576) {
                a aVar = a.this;
                if (aVar.f) {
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
        private final l1 b;
        private Window c;
        private boolean d;

        /* synthetic */ f(View view, l1 l1Var, C0018a c0018a) {
            this(view, l1Var);
        }

        private void a(View view) {
            if (view.getTop() < this.b.n()) {
                Window window = this.c;
                if (window != null) {
                    Boolean bool = this.a;
                    com.google.android.material.internal.d.f(window, bool == null ? this.d : bool.booleanValue());
                }
                view.setPadding(view.getPaddingLeft(), this.b.n() - view.getTop(), view.getPaddingRight(), view.getPaddingBottom());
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
                this.d = f1.b(window, window.getDecorView()).b();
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

        private f(View view, l1 l1Var) {
            this.b = l1Var;
            i materialShapeDrawable = BottomSheetBehavior.from(view).getMaterialShapeDrawable();
            ColorStateList colorStateListD = materialShapeDrawable != null ? materialShapeDrawable.D() : view.getBackgroundTintList();
            if (colorStateListD != null) {
                this.a = Boolean.valueOf(wa0.a.h(colorStateListD.getDefaultColor()));
                return;
            }
            Integer numE = o.e(view);
            if (numE != null) {
                this.a = Boolean.valueOf(wa0.a.h(numE.intValue()));
            } else {
                this.a = null;
            }
        }
    }

    public a(Context context) {
        this(context, 0);
        k();
    }

    private static int getThemeResId(Context context, int i) {
        if (i != 0) {
            return i;
        }
        TypedValue typedValue = new TypedValue();
        return context.getTheme().resolveAttribute(qa0.c.bottomSheetDialogTheme, typedValue, true) ? typedValue.resourceId : l.Theme_Design_Light_BottomSheetDialog;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private FrameLayout h() {
        if (this.b == null) {
            FrameLayout frameLayout = (FrameLayout) View.inflate(getContext(), qa0.i.design_bottom_sheet_dialog, null);
            this.b = frameLayout;
            this.c = frameLayout.findViewById(g.coordinator);
            FrameLayout frameLayout2 = (FrameLayout) this.b.findViewById(g.design_bottom_sheet);
            this.d = frameLayout2;
            BottomSheetBehavior<FrameLayout> bottomSheetBehaviorFrom = BottomSheetBehavior.from(frameLayout2);
            this.a = bottomSheetBehaviorFrom;
            bottomSheetBehaviorFrom.addBottomSheetCallback(this.l);
            this.a.setHideable(this.f);
            this.k = new bb0.c(this.a, this.d);
        }
        return this.b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void k() {
        TypedArray typedArrayObtainStyledAttributes = getContext().getTheme().obtainStyledAttributes(new int[]{qa0.c.enableEdgeToEdge});
        this.j = typedArrayObtainStyledAttributes.getBoolean(0, false);
        typedArrayObtainStyledAttributes.recycle();
    }

    private void o() {
        bb0.c cVar = this.k;
        if (cVar == null) {
            return;
        }
        if (this.f) {
            cVar.b();
        } else {
            cVar.d();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private View p(int i, View view, ViewGroup.LayoutParams layoutParams) {
        h();
        CoordinatorLayout coordinatorLayoutFindViewById = this.b.findViewById(g.coordinator);
        if (i != 0 && view == null) {
            view = getLayoutInflater().inflate(i, (ViewGroup) coordinatorLayoutFindViewById, false);
        }
        if (this.j) {
            r0.A0(this.b, new C0018a());
        }
        this.d.removeAllViews();
        if (layoutParams == null) {
            this.d.addView(view);
        } else {
            this.d.addView(view, layoutParams);
        }
        coordinatorLayoutFindViewById.findViewById(g.touch_outside).setOnClickListener(new b());
        r0.n0(this.d, new c());
        this.d.setOnTouchListener(new d());
        return this.b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void cancel() {
        BottomSheetBehavior<FrameLayout> bottomSheetBehaviorI = i();
        if (!this.e || bottomSheetBehaviorI.getState() == 5) {
            super/*android.app.Dialog*/.cancel();
        } else {
            bottomSheetBehaviorI.setState(5);
        }
    }

    public BottomSheetBehavior<FrameLayout> i() {
        if (this.a == null) {
            h();
        }
        return this.a;
    }

    public boolean j() {
        return this.e;
    }

    void l() {
        this.a.removeBottomSheetCallback(this.l);
    }

    public void m(boolean z) {
        this.e = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    boolean n() {
        if (!this.h) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(new int[]{R.attr.windowCloseOnTouchOutside});
            this.g = typedArrayObtainStyledAttributes.getBoolean(0, true);
            typedArrayObtainStyledAttributes.recycle();
            this.h = true;
        }
        return this.g;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onAttachedToWindow() {
        super/*android.app.Dialog*/.onAttachedToWindow();
        Window window = getWindow();
        if (window != null) {
            boolean z = this.j && Color.alpha(window.getNavigationBarColor()) < 255;
            FrameLayout frameLayout = this.b;
            if (frameLayout != null) {
                frameLayout.setFitsSystemWindows(!z);
            }
            CoordinatorLayout coordinatorLayout = this.c;
            if (coordinatorLayout != null) {
                coordinatorLayout.setFitsSystemWindows(!z);
            }
            f1.c(window, !z);
            f fVar = this.i;
            if (fVar != null) {
                fVar.b(window);
            }
        }
        o();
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
        f fVar = this.i;
        if (fVar != null) {
            fVar.b(null);
        }
        bb0.c cVar = this.k;
        if (cVar != null) {
            cVar.d();
        }
    }

    protected void onStart() {
        super/*androidx.activity.z*/.onStart();
        BottomSheetBehavior<FrameLayout> bottomSheetBehavior = this.a;
        if (bottomSheetBehavior == null || bottomSheetBehavior.getState() != 5) {
            return;
        }
        this.a.setState(4);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setCancelable(boolean z) {
        super/*android.app.Dialog*/.setCancelable(z);
        if (this.f != z) {
            this.f = z;
            BottomSheetBehavior<FrameLayout> bottomSheetBehavior = this.a;
            if (bottomSheetBehavior != null) {
                bottomSheetBehavior.setHideable(z);
            }
            if (getWindow() != null) {
                o();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setCanceledOnTouchOutside(boolean z) {
        super/*android.app.Dialog*/.setCanceledOnTouchOutside(z);
        if (z && !this.f) {
            this.f = true;
        }
        this.g = z;
        this.h = true;
    }

    public void setContentView(int i) {
        super.setContentView(p(i, null, null));
    }

    public void setContentView(View view) {
        super.setContentView(p(0, view, null));
    }

    public a(Context context, int i) {
        super(context, getThemeResId(context, i));
        this.f = true;
        this.g = true;
        this.l = new e();
        supportRequestWindowFeature(1);
        k();
    }

    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        super.setContentView(p(0, view, layoutParams));
    }
}
