package androidx.core.view;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.ContentInfo;
import android.view.Display;
import android.view.KeyEvent;
import android.view.PointerIcon;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.view.WindowInsets;
import android.view.WindowInsetsController;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@SuppressLint({"PrivateConstructorForUtilityClass"})
public class q0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static WeakHashMap<View, a1> f7602a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int[] f7603b = {e4.d.f12115b, e4.d.f12116c, e4.d.f12127n, e4.d.f12138y, e4.d.B, e4.d.C, e4.d.D, e4.d.E, e4.d.F, e4.d.G, e4.d.f12117d, e4.d.f12118e, e4.d.f12119f, e4.d.f12120g, e4.d.f12121h, e4.d.f12122i, e4.d.f12123j, e4.d.f12124k, e4.d.f12125l, e4.d.f12126m, e4.d.f12128o, e4.d.f12129p, e4.d.f12130q, e4.d.f12131r, e4.d.f12132s, e4.d.f12133t, e4.d.f12134u, e4.d.f12135v, e4.d.f12136w, e4.d.f12137x, e4.d.f12139z, e4.d.A};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final e0 f7604c = new e0() { // from class: androidx.core.view.p0
        @Override // androidx.core.view.e0
        public final d a(d dVar) {
            return q0.a(dVar);
        }
    };

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final e f7605d = new e();

    class a extends f<Boolean> {
        a(int i6, Class cls, int i7) {
            super(i6, cls, i7);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // androidx.core.view.q0.f
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public Boolean c(View view) {
            return Boolean.valueOf(l.c(view));
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // androidx.core.view.q0.f
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public void d(View view, Boolean bool) {
            l.f(view, bool.booleanValue());
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // androidx.core.view.q0.f
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public boolean g(Boolean bool, Boolean bool2) {
            return !a(bool, bool2);
        }
    }

    class b extends f<CharSequence> {
        b(int i6, Class cls, int i7, int i8) {
            super(i6, cls, i7, i8);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // androidx.core.view.q0.f
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public CharSequence c(View view) {
            return l.a(view);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // androidx.core.view.q0.f
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public void d(View view, CharSequence charSequence) {
            l.e(view, charSequence);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // androidx.core.view.q0.f
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public boolean g(CharSequence charSequence, CharSequence charSequence2) {
            return !TextUtils.equals(charSequence, charSequence2);
        }
    }

    class c extends f<CharSequence> {
        c(int i6, Class cls, int i7, int i8) {
            super(i6, cls, i7, i8);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // androidx.core.view.q0.f
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public CharSequence c(View view) {
            return n.b(view);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // androidx.core.view.q0.f
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public void d(View view, CharSequence charSequence) {
            n.d(view, charSequence);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // androidx.core.view.q0.f
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public boolean g(CharSequence charSequence, CharSequence charSequence2) {
            return !TextUtils.equals(charSequence, charSequence2);
        }
    }

    class d extends f<Boolean> {
        d(int i6, Class cls, int i7) {
            super(i6, cls, i7);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // androidx.core.view.q0.f
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public Boolean c(View view) {
            return Boolean.valueOf(l.b(view));
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // androidx.core.view.q0.f
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public void d(View view, Boolean bool) {
            l.d(view, bool.booleanValue());
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // androidx.core.view.q0.f
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public boolean g(Boolean bool, Boolean bool2) {
            return !a(bool, bool2);
        }
    }

    static class e implements ViewTreeObserver.OnGlobalLayoutListener, View.OnAttachStateChangeListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final WeakHashMap<View, Boolean> f7606a = new WeakHashMap<>();

        e() {
        }

        private void b(View view) {
            view.getViewTreeObserver().addOnGlobalLayoutListener(this);
        }

        private void d(View view) {
            view.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        }

        void a(View view) {
            this.f7606a.put(view, Boolean.valueOf(view.isShown() && view.getWindowVisibility() == 0));
            view.addOnAttachStateChangeListener(this);
            if (view.isAttachedToWindow()) {
                b(view);
            }
        }

        void c(View view) {
            this.f7606a.remove(view);
            view.removeOnAttachStateChangeListener(this);
            d(view);
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            b(view);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
        }
    }

    static abstract class f<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f7607a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Class<T> f7608b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f7609c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final int f7610d;

        f(int i6, Class<T> cls, int i7) {
            this(i6, cls, 0, i7);
        }

        private boolean b() {
            return Build.VERSION.SDK_INT >= this.f7609c;
        }

        boolean a(Boolean bool, Boolean bool2) {
            return (bool != null && bool.booleanValue()) == (bool2 != null && bool2.booleanValue());
        }

        abstract T c(View view);

        abstract void d(View view, T t6);

        T e(View view) {
            if (b()) {
                return c(view);
            }
            T t6 = (T) view.getTag(this.f7607a);
            if (this.f7608b.isInstance(t6)) {
                return t6;
            }
            return null;
        }

        void f(View view, T t6) {
            if (b()) {
                d(view, t6);
            } else if (g(e(view), t6)) {
                q0.i(view);
                view.setTag(this.f7607a, t6);
                q0.U(view, this.f7610d);
            }
        }

        abstract boolean g(T t6, T t7);

        f(int i6, Class<T> cls, int i7, int i8) {
            this.f7607a = i6;
            this.f7608b = cls;
            this.f7610d = i7;
            this.f7609c = i8;
        }
    }

    static class g {
        static WindowInsets a(View view, WindowInsets windowInsets) {
            return v0.f7629b ? v0.b(view, windowInsets) : view.dispatchApplyWindowInsets(windowInsets);
        }
    }

    private static class h {

        class a implements View.OnApplyWindowInsetsListener {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            k1 f7611a = null;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ View f7612b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ c0 f7613c;

            a(View view, c0 c0Var) {
                this.f7612b = view;
                this.f7613c = c0Var;
            }

            @Override // android.view.View.OnApplyWindowInsetsListener
            public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
                k1 k1VarF = k1.F(windowInsets, view);
                int i6 = Build.VERSION.SDK_INT;
                if (i6 < 30) {
                    h.a(windowInsets, this.f7612b);
                    if (k1VarF.equals(this.f7611a)) {
                        return this.f7613c.b(view, k1VarF).D();
                    }
                }
                this.f7611a = k1VarF;
                k1 k1VarB = this.f7613c.b(view, k1VarF);
                if (i6 >= 30) {
                    return k1VarB.D();
                }
                q0.i0(view);
                return k1VarB.D();
            }
        }

        static void a(WindowInsets windowInsets, View view) {
            View.OnApplyWindowInsetsListener onApplyWindowInsetsListener = (View.OnApplyWindowInsetsListener) view.getTag(e4.d.S);
            if (onApplyWindowInsetsListener != null) {
                onApplyWindowInsetsListener.onApplyWindowInsets(view, windowInsets);
            }
        }

        static k1 b(View view, k1 k1Var, Rect rect) {
            WindowInsets windowInsetsD = k1Var.D();
            if (windowInsetsD != null) {
                return k1.F(view.computeSystemWindowInsets(windowInsetsD, rect), view);
            }
            rect.setEmpty();
            return k1Var;
        }

        static void c(View view, c0 c0Var) {
            a aVar = c0Var != null ? new a(view, c0Var) : null;
            if (Build.VERSION.SDK_INT < 30) {
                view.setTag(e4.d.M, aVar);
            }
            if (view.getTag(e4.d.L) != null) {
                return;
            }
            if (aVar != null) {
                view.setOnApplyWindowInsetsListener(aVar);
            } else {
                view.setOnApplyWindowInsetsListener((View.OnApplyWindowInsetsListener) view.getTag(e4.d.S));
            }
        }
    }

    private static class i {
        public static k1 a(View view) {
            WindowInsets rootWindowInsets = view.getRootWindowInsets();
            if (rootWindowInsets == null) {
                return null;
            }
            k1 k1VarE = k1.E(rootWindowInsets);
            k1VarE.z(k1VarE);
            k1VarE.o(view.getRootView());
            return k1VarE;
        }
    }

    static class j {
        static void a(View view, PointerIcon pointerIcon) {
            view.setPointerIcon(pointerIcon);
        }
    }

    static class k {
        static int a(View view) {
            return view.getImportantForAutofill();
        }

        static void b(View view, int i6) {
            view.setImportantForAutofill(i6);
        }
    }

    static class l {
        static CharSequence a(View view) {
            return view.getAccessibilityPaneTitle();
        }

        static boolean b(View view) {
            return view.isAccessibilityHeading();
        }

        static boolean c(View view) {
            return view.isScreenReaderFocusable();
        }

        static void d(View view, boolean z6) {
            view.setAccessibilityHeading(z6);
        }

        static void e(View view, CharSequence charSequence) {
            view.setAccessibilityPaneTitle(charSequence);
        }

        static void f(View view, boolean z6) {
            view.setScreenReaderFocusable(z6);
        }
    }

    private static class m {
        static View.AccessibilityDelegate a(View view) {
            return view.getAccessibilityDelegate();
        }

        static void b(View view, Context context, int[] iArr, AttributeSet attributeSet, TypedArray typedArray, int i6, int i7) {
            view.saveAttributeDataForStyleable(context, iArr, attributeSet, typedArray, i6, i7);
        }
    }

    private static class n {
        static WindowInsets a(View view, WindowInsets windowInsets) {
            return view.dispatchApplyWindowInsets(windowInsets);
        }

        static CharSequence b(View view) {
            return view.getStateDescription();
        }

        public static m1 c(View view) {
            WindowInsetsController windowInsetsController = view.getWindowInsetsController();
            if (windowInsetsController != null) {
                return m1.g(windowInsetsController);
            }
            return null;
        }

        static void d(View view, CharSequence charSequence) {
            view.setStateDescription(charSequence);
        }
    }

    private static final class o {
        public static String[] a(View view) {
            return view.getReceiveContentMimeTypes();
        }

        public static androidx.core.view.d b(View view, androidx.core.view.d dVar) {
            ContentInfo contentInfoF = dVar.f();
            ContentInfo contentInfoPerformReceiveContent = view.performReceiveContent(contentInfoF);
            if (contentInfoPerformReceiveContent == null) {
                return null;
            }
            return contentInfoPerformReceiveContent == contentInfoF ? dVar : androidx.core.view.d.g(contentInfoPerformReceiveContent);
        }
    }

    @Deprecated
    public static int A(View view) {
        return view.getMinimumWidth();
    }

    public static void A0(View view, int i6, int i7) {
        view.setScrollIndicators(i6, i7);
    }

    public static String[] B(View view) {
        return Build.VERSION.SDK_INT >= 31 ? o.a(view) : (String[]) view.getTag(e4.d.O);
    }

    public static void B0(View view, CharSequence charSequence) {
        I0().f(view, charSequence);
    }

    @Deprecated
    public static int C(View view) {
        return view.getPaddingEnd();
    }

    public static void C0(View view, String str) {
        view.setTransitionName(str);
    }

    @Deprecated
    public static int D(View view) {
        return view.getPaddingStart();
    }

    @Deprecated
    public static void D0(View view, float f6) {
        view.setTranslationX(f6);
    }

    public static k1 E(View view) {
        return i.a(view);
    }

    @Deprecated
    public static void E0(View view, float f6) {
        view.setTranslationY(f6);
    }

    public static CharSequence F(View view) {
        return I0().e(view);
    }

    public static void F0(View view, float f6) {
        view.setTranslationZ(f6);
    }

    public static String G(View view) {
        return view.getTransitionName();
    }

    public static void G0(View view, f1.b bVar) {
        f1.e(view, bVar);
    }

    @Deprecated
    public static float H(View view) {
        return view.getTranslationX();
    }

    public static void H0(View view, float f6) {
        view.setZ(f6);
    }

    @Deprecated
    public static float I(View view) {
        return view.getTranslationY();
    }

    private static f<CharSequence> I0() {
        return new c(e4.d.Q, CharSequence.class, 64, 30);
    }

    public static float J(View view) {
        return view.getTranslationZ();
    }

    public static void J0(View view) {
        view.stopNestedScroll();
    }

    @Deprecated
    public static m1 K(View view) {
        if (Build.VERSION.SDK_INT >= 30) {
            return n.c(view);
        }
        for (Context context = view.getContext(); context instanceof ContextWrapper; context = ((ContextWrapper) context).getBaseContext()) {
            if (context instanceof Activity) {
                Window window = ((Activity) context).getWindow();
                if (window != null) {
                    return e1.b(window, view);
                }
                return null;
            }
        }
        return null;
    }

    @Deprecated
    public static int L(View view) {
        return view.getWindowSystemUiVisibility();
    }

    public static float M(View view) {
        return view.getZ();
    }

    public static boolean N(View view) {
        return l(view) != null;
    }

    @Deprecated
    public static boolean O(View view) {
        return view.hasTransientState();
    }

    public static boolean P(View view) {
        Boolean boolE = b().e(view);
        return boolE != null && boolE.booleanValue();
    }

    @Deprecated
    public static boolean Q(View view) {
        return view.isAttachedToWindow();
    }

    @Deprecated
    public static boolean R(View view) {
        return view.isLaidOut();
    }

    public static boolean S(View view) {
        return view.isNestedScrollingEnabled();
    }

    public static boolean T(View view) {
        Boolean boolE = k0().e(view);
        return boolE != null && boolE.booleanValue();
    }

    static void U(View view, int i6) {
        AccessibilityManager accessibilityManager = (AccessibilityManager) view.getContext().getSystemService("accessibility");
        if (accessibilityManager.isEnabled()) {
            boolean z6 = m(view) != null && view.isShown() && view.getWindowVisibility() == 0;
            if (view.getAccessibilityLiveRegion() != 0 || z6) {
                AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain();
                accessibilityEventObtain.setEventType(z6 ? 32 : 2048);
                accessibilityEventObtain.setContentChangeTypes(i6);
                if (z6) {
                    accessibilityEventObtain.getText().add(m(view));
                    u0(view);
                }
                view.sendAccessibilityEventUnchecked(accessibilityEventObtain);
                return;
            }
            if (i6 != 32) {
                if (view.getParent() != null) {
                    try {
                        view.getParent().notifySubtreeAccessibilityStateChanged(view, view, i6);
                        return;
                    } catch (AbstractMethodError unused) {
                        view.getParent().getClass();
                        return;
                    }
                }
                return;
            }
            AccessibilityEvent accessibilityEventObtain2 = AccessibilityEvent.obtain();
            view.onInitializeAccessibilityEvent(accessibilityEventObtain2);
            accessibilityEventObtain2.setEventType(32);
            accessibilityEventObtain2.setContentChangeTypes(i6);
            accessibilityEventObtain2.setSource(view);
            view.onPopulateAccessibilityEvent(accessibilityEventObtain2);
            accessibilityEventObtain2.getText().add(m(view));
            accessibilityManager.sendAccessibilityEvent(accessibilityEventObtain2);
        }
    }

    public static void V(View view, int i6) {
        view.offsetLeftAndRight(i6);
    }

    public static void W(View view, int i6) {
        view.offsetTopAndBottom(i6);
    }

    public static k1 X(View view, k1 k1Var) {
        WindowInsets windowInsetsD = k1Var.D();
        if (windowInsetsD != null) {
            WindowInsets windowInsetsOnApplyWindowInsets = view.onApplyWindowInsets(windowInsetsD);
            if (!windowInsetsOnApplyWindowInsets.equals(windowInsetsD)) {
                return k1.F(windowInsetsOnApplyWindowInsets, view);
            }
        }
        return k1Var;
    }

    @Deprecated
    public static void Y(View view, u4.j jVar) {
        view.onInitializeAccessibilityNodeInfo(jVar.f1());
    }

    private static f<CharSequence> Z() {
        return new b(e4.d.K, CharSequence.class, 8, 28);
    }

    public static /* synthetic */ androidx.core.view.d a(androidx.core.view.d dVar) {
        return dVar;
    }

    @Deprecated
    public static boolean a0(View view, int i6, Bundle bundle) {
        return view.performAccessibilityAction(i6, bundle);
    }

    private static f<Boolean> b() {
        return new d(e4.d.J, Boolean.class, 28);
    }

    public static androidx.core.view.d b0(View view, androidx.core.view.d dVar) {
        if (Log.isLoggable("ViewCompat", 3)) {
            Objects.toString(dVar);
            view.getClass();
            view.getId();
        }
        if (Build.VERSION.SDK_INT >= 31) {
            return o.b(view, dVar);
        }
        d0 d0Var = (d0) view.getTag(e4.d.N);
        if (d0Var == null) {
            return u(view).a(dVar);
        }
        androidx.core.view.d dVarA = d0Var.a(view, dVar);
        if (dVarA == null) {
            return null;
        }
        return u(view).a(dVarA);
    }

    public static int c(View view, CharSequence charSequence, u4.m mVar) {
        int iP = p(view, charSequence);
        if (iP != -1) {
            d(view, new u4.j.a(iP, charSequence, mVar));
        }
        return iP;
    }

    @Deprecated
    public static void c0(View view) {
        view.postInvalidateOnAnimation();
    }

    private static void d(View view, u4.j.a aVar) {
        i(view);
        g0(aVar.b(), view);
        n(view).add(aVar);
        U(view, 0);
    }

    @Deprecated
    public static void d0(View view, Runnable runnable) {
        view.postOnAnimation(runnable);
    }

    @Deprecated
    public static a1 e(View view) {
        if (f7602a == null) {
            f7602a = new WeakHashMap<>();
        }
        a1 a1Var = f7602a.get(view);
        if (a1Var != null) {
            return a1Var;
        }
        a1 a1Var2 = new a1(view);
        f7602a.put(view, a1Var2);
        return a1Var2;
    }

    @SuppressLint({"LambdaLast"})
    @Deprecated
    public static void e0(View view, Runnable runnable, long j6) {
        view.postOnAnimationDelayed(runnable, j6);
    }

    public static k1 f(View view, k1 k1Var, Rect rect) {
        return h.b(view, k1Var, rect);
    }

    public static void f0(View view, int i6) {
        g0(i6, view);
        U(view, 0);
    }

    public static k1 g(View view, k1 k1Var) {
        WindowInsets windowInsetsD = k1Var.D();
        if (windowInsetsD != null) {
            WindowInsets windowInsetsA = Build.VERSION.SDK_INT >= 30 ? n.a(view, windowInsetsD) : g.a(view, windowInsetsD);
            if (!windowInsetsA.equals(windowInsetsD)) {
                return k1.F(windowInsetsA, view);
            }
        }
        return k1Var;
    }

    private static void g0(int i6, View view) {
        List<u4.j.a> listN = n(view);
        for (int i7 = 0; i7 < listN.size(); i7++) {
            if (listN.get(i7).b() == i6) {
                listN.remove(i7);
                return;
            }
        }
    }

    static boolean h(View view, KeyEvent keyEvent) {
        return false;
    }

    public static void h0(View view, u4.j.a aVar, CharSequence charSequence, u4.m mVar) {
        if (mVar == null && charSequence == null) {
            f0(view, aVar.b());
        } else {
            d(view, aVar.a(charSequence, mVar));
        }
    }

    static void i(View view) {
        androidx.core.view.a aVarK = k(view);
        if (aVarK == null) {
            aVarK = new androidx.core.view.a();
        }
        l0(view, aVarK);
    }

    public static void i0(View view) {
        view.requestApplyInsets();
    }

    @Deprecated
    public static int j() {
        return View.generateViewId();
    }

    public static void j0(View view, @SuppressLint({"ContextFirst"}) Context context, int[] iArr, AttributeSet attributeSet, TypedArray typedArray, int i6, int i7) {
        m.b(view, context, iArr, attributeSet, typedArray, i6, i7);
    }

    public static androidx.core.view.a k(View view) {
        View.AccessibilityDelegate accessibilityDelegateL = l(view);
        if (accessibilityDelegateL == null) {
            return null;
        }
        return accessibilityDelegateL instanceof androidx.core.view.a.C0095a ? ((androidx.core.view.a.C0095a) accessibilityDelegateL).f7402a : new androidx.core.view.a(accessibilityDelegateL);
    }

    private static f<Boolean> k0() {
        return new a(e4.d.P, Boolean.class, 28);
    }

    private static View.AccessibilityDelegate l(View view) {
        return m.a(view);
    }

    public static void l0(View view, androidx.core.view.a aVar) {
        if (aVar == null && (l(view) instanceof androidx.core.view.a.C0095a)) {
            aVar = new androidx.core.view.a();
        }
        u0(view);
        view.setAccessibilityDelegate(aVar == null ? null : aVar.getBridge());
    }

    public static CharSequence m(View view) {
        return Z().e(view);
    }

    public static void m0(View view, boolean z6) {
        b().f(view, Boolean.valueOf(z6));
    }

    private static List<u4.j.a> n(View view) {
        ArrayList arrayList = (ArrayList) view.getTag(e4.d.H);
        if (arrayList != null) {
            return arrayList;
        }
        ArrayList arrayList2 = new ArrayList();
        view.setTag(e4.d.H, arrayList2);
        return arrayList2;
    }

    public static void n0(View view, CharSequence charSequence) {
        Z().f(view, charSequence);
        if (charSequence != null) {
            f7605d.a(view);
        } else {
            f7605d.c(view);
        }
    }

    @Deprecated
    public static float o(View view) {
        return view.getAlpha();
    }

    @Deprecated
    public static void o0(View view, float f6) {
        view.setAlpha(f6);
    }

    private static int p(View view, CharSequence charSequence) {
        List<u4.j.a> listN = n(view);
        for (int i6 = 0; i6 < listN.size(); i6++) {
            if (TextUtils.equals(charSequence, listN.get(i6).c())) {
                return listN.get(i6).b();
            }
        }
        int i7 = -1;
        int i8 = 0;
        while (true) {
            int[] iArr = f7603b;
            if (i8 >= iArr.length || i7 != -1) {
                break;
            }
            int i9 = iArr[i8];
            boolean z6 = true;
            for (int i10 = 0; i10 < listN.size(); i10++) {
                z6 &= listN.get(i10).b() != i9;
            }
            if (z6) {
                i7 = i9;
            }
            i8++;
        }
        return i7;
    }

    @Deprecated
    public static void p0(View view, Drawable drawable) {
        view.setBackground(drawable);
    }

    public static ColorStateList q(View view) {
        return view.getBackgroundTintList();
    }

    public static void q0(View view, ColorStateList colorStateList) {
        view.setBackgroundTintList(colorStateList);
    }

    public static PorterDuff.Mode r(View view) {
        return view.getBackgroundTintMode();
    }

    public static void r0(View view, PorterDuff.Mode mode) {
        view.setBackgroundTintMode(mode);
    }

    @Deprecated
    public static Display s(View view) {
        return view.getDisplay();
    }

    public static void s0(View view, float f6) {
        view.setElevation(f6);
    }

    public static float t(View view) {
        return view.getElevation();
    }

    @Deprecated
    public static void t0(View view, int i6) {
        view.setImportantForAccessibility(i6);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static e0 u(View view) {
        return view instanceof e0 ? (e0) view : f7604c;
    }

    private static void u0(View view) {
        if (view.getImportantForAccessibility() == 0) {
            view.setImportantForAccessibility(1);
        }
    }

    @Deprecated
    public static boolean v(View view) {
        return view.getFitsSystemWindows();
    }

    public static void v0(View view, int i6) {
        k.b(view, i6);
    }

    @Deprecated
    public static int w(View view) {
        return view.getImportantForAccessibility();
    }

    @Deprecated
    public static void w0(View view, int i6) {
        view.setLabelFor(i6);
    }

    @SuppressLint({"InlinedApi"})
    public static int x(View view) {
        return k.a(view);
    }

    public static void x0(View view, boolean z6) {
        view.setNestedScrollingEnabled(z6);
    }

    @Deprecated
    public static int y(View view) {
        return view.getLayoutDirection();
    }

    public static void y0(View view, c0 c0Var) {
        h.c(view, c0Var);
    }

    @Deprecated
    public static int z(View view) {
        return view.getMinimumHeight();
    }

    public static void z0(View view, g0 g0Var) {
        j.a(view, (PointerIcon) (g0Var != null ? g0Var.a() : null));
    }
}
