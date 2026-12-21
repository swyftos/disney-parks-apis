package p159m0;

import android.annotation.SuppressLint;
import android.content.Context;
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
import android.view.WindowInsets;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import androidx.core.R$id;
import java.util.ArrayList;
import java.util.List;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: ViewCompat.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
@SuppressLint({"PrivateConstructorForUtilityClass"})
public class Q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static WeakHashMap<View, a0> f47690a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int[] f47691b = {R$id.accessibility_custom_action_0, R$id.accessibility_custom_action_1, R$id.accessibility_custom_action_2, R$id.accessibility_custom_action_3, R$id.accessibility_custom_action_4, R$id.accessibility_custom_action_5, R$id.accessibility_custom_action_6, R$id.accessibility_custom_action_7, R$id.accessibility_custom_action_8, R$id.accessibility_custom_action_9, R$id.accessibility_custom_action_10, R$id.accessibility_custom_action_11, R$id.accessibility_custom_action_12, R$id.accessibility_custom_action_13, R$id.accessibility_custom_action_14, R$id.accessibility_custom_action_15, R$id.accessibility_custom_action_16, R$id.accessibility_custom_action_17, R$id.accessibility_custom_action_18, R$id.accessibility_custom_action_19, R$id.accessibility_custom_action_20, R$id.accessibility_custom_action_21, R$id.accessibility_custom_action_22, R$id.accessibility_custom_action_23, R$id.accessibility_custom_action_24, R$id.accessibility_custom_action_25, R$id.accessibility_custom_action_26, R$id.accessibility_custom_action_27, R$id.accessibility_custom_action_28, R$id.accessibility_custom_action_29, R$id.accessibility_custom_action_30, R$id.accessibility_custom_action_31};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final I f47692c = new I() { // from class: m0.P
        @Override // p159m0.I
        public final C4509d a(C4509d c4509d) {
            return Q.a(c4509d);
        }
    };

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final e f47693d = new e();

    /* JADX INFO: compiled from: ViewCompat.java */
    class a extends f<Boolean> {
        a(int i10, Class cls, int i11) {
            super(i10, cls, i11);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // m0.Q.f
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public Boolean c(View view) {
            return Boolean.valueOf(l.c(view));
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // m0.Q.f
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public void d(View view, Boolean bool) {
            l.f(view, bool.booleanValue());
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // m0.Q.f
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public boolean g(Boolean bool, Boolean bool2) {
            return !a(bool, bool2);
        }
    }

    /* JADX INFO: compiled from: ViewCompat.java */
    class b extends f<CharSequence> {
        b(int i10, Class cls, int i11, int i12) {
            super(i10, cls, i11, i12);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // m0.Q.f
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public CharSequence c(View view) {
            return l.a(view);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // m0.Q.f
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public void d(View view, CharSequence charSequence) {
            l.e(view, charSequence);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // m0.Q.f
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public boolean g(CharSequence charSequence, CharSequence charSequence2) {
            return !TextUtils.equals(charSequence, charSequence2);
        }
    }

    /* JADX INFO: compiled from: ViewCompat.java */
    class c extends f<CharSequence> {
        c(int i10, Class cls, int i11, int i12) {
            super(i10, cls, i11, i12);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // m0.Q.f
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public CharSequence c(View view) {
            return n.a(view);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // m0.Q.f
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public void d(View view, CharSequence charSequence) {
            n.b(view, charSequence);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // m0.Q.f
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public boolean g(CharSequence charSequence, CharSequence charSequence2) {
            return !TextUtils.equals(charSequence, charSequence2);
        }
    }

    /* JADX INFO: compiled from: ViewCompat.java */
    class d extends f<Boolean> {
        d(int i10, Class cls, int i11) {
            super(i10, cls, i11);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // m0.Q.f
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public Boolean c(View view) {
            return Boolean.valueOf(l.b(view));
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // m0.Q.f
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public void d(View view, Boolean bool) {
            l.d(view, bool.booleanValue());
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // m0.Q.f
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public boolean g(Boolean bool, Boolean bool2) {
            return !a(bool, bool2);
        }
    }

    /* JADX INFO: compiled from: ViewCompat.java */
    static abstract class f<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f47695a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Class<T> f47696b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f47697c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final int f47698d;

        f(int i10, Class<T> cls, int i11) {
            this(i10, cls, 0, i11);
        }

        private boolean b() {
            return Build.VERSION.SDK_INT >= this.f47697c;
        }

        boolean a(Boolean bool, Boolean bool2) {
            return (bool != null && bool.booleanValue()) == (bool2 != null && bool2.booleanValue());
        }

        abstract T c(View view);

        abstract void d(View view, T t10);

        T e(View view) {
            if (b()) {
                return c(view);
            }
            T t10 = (T) view.getTag(this.f47695a);
            if (this.f47696b.isInstance(t10)) {
                return t10;
            }
            return null;
        }

        void f(View view, T t10) {
            if (b()) {
                d(view, t10);
            } else if (g(e(view), t10)) {
                Q.i(view);
                view.setTag(this.f47695a, t10);
                Q.T(view, this.f47698d);
            }
        }

        abstract boolean g(T t10, T t11);

        f(int i10, Class<T> cls, int i11, int i12) {
            this.f47695a = i10;
            this.f47696b = cls;
            this.f47698d = i11;
            this.f47697c = i12;
        }
    }

    /* JADX INFO: compiled from: ViewCompat.java */
    static class g {
        static WindowInsets a(View view, WindowInsets windowInsets) {
            return view.dispatchApplyWindowInsets(windowInsets);
        }

        static WindowInsets b(View view, WindowInsets windowInsets) {
            return view.onApplyWindowInsets(windowInsets);
        }

        static void c(View view) {
            view.requestApplyInsets();
        }
    }

    /* JADX INFO: compiled from: ViewCompat.java */
    private static class h {

        /* JADX INFO: compiled from: ViewCompat.java */
        class a implements View.OnApplyWindowInsetsListener {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            f0 f47699a = null;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ View f47700b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ G f47701c;

            a(View view, G g10) {
                this.f47700b = view;
                this.f47701c = g10;
            }

            @Override // android.view.View.OnApplyWindowInsetsListener
            public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
                f0 f0VarV = f0.v(windowInsets, view);
                this.f47699a = f0VarV;
                return this.f47701c.a(view, f0VarV).t();
            }
        }

        static f0 a(View view, f0 f0Var, Rect rect) {
            WindowInsets windowInsetsT = f0Var.t();
            if (windowInsetsT != null) {
                return f0.v(view.computeSystemWindowInsets(windowInsetsT, rect), view);
            }
            rect.setEmpty();
            return f0Var;
        }

        static ColorStateList b(View view) {
            return view.getBackgroundTintList();
        }

        static PorterDuff.Mode c(View view) {
            return view.getBackgroundTintMode();
        }

        static float d(View view) {
            return view.getElevation();
        }

        static String e(View view) {
            return view.getTransitionName();
        }

        static float f(View view) {
            return view.getZ();
        }

        static boolean g(View view) {
            return view.isNestedScrollingEnabled();
        }

        static void h(View view, ColorStateList colorStateList) {
            view.setBackgroundTintList(colorStateList);
        }

        static void i(View view, PorterDuff.Mode mode) {
            view.setBackgroundTintMode(mode);
        }

        static void j(View view, float f10) {
            view.setElevation(f10);
        }

        static void k(View view, G g10) {
            if (g10 == null) {
                view.setOnApplyWindowInsetsListener((View.OnApplyWindowInsetsListener) view.getTag(R$id.tag_window_insets_animation_callback));
            } else {
                view.setOnApplyWindowInsetsListener(new a(view, g10));
            }
        }

        static void l(View view, String str) {
            view.setTransitionName(str);
        }

        static void m(View view) {
            view.stopNestedScroll();
        }
    }

    /* JADX INFO: compiled from: ViewCompat.java */
    private static class i {
        public static f0 a(View view) {
            WindowInsets rootWindowInsets = view.getRootWindowInsets();
            if (rootWindowInsets == null) {
                return null;
            }
            f0 f0VarU = f0.u(rootWindowInsets);
            f0VarU.s(f0VarU);
            f0VarU.d(view.getRootView());
            return f0VarU;
        }

        static void b(View view, int i10, int i11) {
            view.setScrollIndicators(i10, i11);
        }
    }

    /* JADX INFO: compiled from: ViewCompat.java */
    static class j {
        static void a(View view, PointerIcon pointerIcon) {
            view.setPointerIcon(pointerIcon);
        }
    }

    /* JADX INFO: compiled from: ViewCompat.java */
    static class k {
        static int a(View view) {
            return view.getImportantForAutofill();
        }

        static void b(View view, int i10) {
            view.setImportantForAutofill(i10);
        }
    }

    /* JADX INFO: compiled from: ViewCompat.java */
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

        static void d(View view, boolean z10) {
            view.setAccessibilityHeading(z10);
        }

        static void e(View view, CharSequence charSequence) {
            view.setAccessibilityPaneTitle(charSequence);
        }

        static void f(View view, boolean z10) {
            view.setScreenReaderFocusable(z10);
        }
    }

    /* JADX INFO: compiled from: ViewCompat.java */
    private static class m {
        static View.AccessibilityDelegate a(View view) {
            return view.getAccessibilityDelegate();
        }

        static void b(View view, Context context, int[] iArr, AttributeSet attributeSet, TypedArray typedArray, int i10, int i11) {
            view.saveAttributeDataForStyleable(context, iArr, attributeSet, typedArray, i10, i11);
        }
    }

    /* JADX INFO: compiled from: ViewCompat.java */
    private static class n {
        static CharSequence a(View view) {
            return view.getStateDescription();
        }

        static void b(View view, CharSequence charSequence) {
            view.setStateDescription(charSequence);
        }
    }

    /* JADX INFO: compiled from: ViewCompat.java */
    private static final class o {
        public static String[] a(View view) {
            return view.getReceiveContentMimeTypes();
        }

        public static C4509d b(View view, C4509d c4509d) {
            ContentInfo contentInfoF = c4509d.f();
            ContentInfo contentInfoPerformReceiveContent = view.performReceiveContent(contentInfoF);
            if (contentInfoPerformReceiveContent == null) {
                return null;
            }
            return contentInfoPerformReceiveContent == contentInfoF ? c4509d : C4509d.g(contentInfoPerformReceiveContent);
        }
    }

    @Deprecated
    public static int A(View view) {
        return view.getMinimumWidth();
    }

    public static void A0(View view, K k10) {
        j.a(view, (PointerIcon) (k10 != null ? k10.a() : null));
    }

    public static String[] B(View view) {
        return Build.VERSION.SDK_INT >= 31 ? o.a(view) : (String[]) view.getTag(R$id.tag_on_receive_content_mime_types);
    }

    public static void B0(View view, int i10, int i11) {
        i.b(view, i10, i11);
    }

    @Deprecated
    public static int C(View view) {
        return view.getPaddingEnd();
    }

    public static void C0(View view, CharSequence charSequence) {
        E0().f(view, charSequence);
    }

    @Deprecated
    public static int D(View view) {
        return view.getPaddingStart();
    }

    public static void D0(View view, String str) {
        h.l(view, str);
    }

    public static f0 E(View view) {
        return i.a(view);
    }

    private static f<CharSequence> E0() {
        return new c(R$id.tag_state_description, CharSequence.class, 64, 30);
    }

    public static CharSequence F(View view) {
        return E0().e(view);
    }

    public static void F0(View view) {
        h.m(view);
    }

    public static String G(View view) {
        return h.e(view);
    }

    @Deprecated
    public static int H(View view) {
        return view.getWindowSystemUiVisibility();
    }

    public static float I(View view) {
        return h.f(view);
    }

    public static boolean J(View view) {
        return l(view) != null;
    }

    @Deprecated
    public static boolean K(View view) {
        return view.hasOnClickListeners();
    }

    @Deprecated
    public static boolean L(View view) {
        return view.hasOverlappingRendering();
    }

    @Deprecated
    public static boolean M(View view) {
        return view.hasTransientState();
    }

    public static boolean N(View view) {
        Boolean boolE = b().e(view);
        return boolE != null && boolE.booleanValue();
    }

    @Deprecated
    public static boolean O(View view) {
        return view.isAttachedToWindow();
    }

    @Deprecated
    public static boolean P(View view) {
        return view.isLaidOut();
    }

    public static boolean Q(View view) {
        return h.g(view);
    }

    @Deprecated
    public static boolean R(View view) {
        return view.isPaddingRelative();
    }

    public static boolean S(View view) {
        Boolean boolE = j0().e(view);
        return boolE != null && boolE.booleanValue();
    }

    static void T(View view, int i10) {
        AccessibilityManager accessibilityManager = (AccessibilityManager) view.getContext().getSystemService("accessibility");
        if (accessibilityManager.isEnabled()) {
            boolean z10 = m(view) != null && view.isShown() && view.getWindowVisibility() == 0;
            if (view.getAccessibilityLiveRegion() != 0 || z10) {
                AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain();
                accessibilityEventObtain.setEventType(z10 ? 32 : 2048);
                accessibilityEventObtain.setContentChangeTypes(i10);
                if (z10) {
                    accessibilityEventObtain.getText().add(m(view));
                    w0(view);
                }
                view.sendAccessibilityEventUnchecked(accessibilityEventObtain);
                return;
            }
            if (i10 == 32) {
                AccessibilityEvent accessibilityEventObtain2 = AccessibilityEvent.obtain();
                view.onInitializeAccessibilityEvent(accessibilityEventObtain2);
                accessibilityEventObtain2.setEventType(32);
                accessibilityEventObtain2.setContentChangeTypes(i10);
                accessibilityEventObtain2.setSource(view);
                view.onPopulateAccessibilityEvent(accessibilityEventObtain2);
                accessibilityEventObtain2.getText().add(m(view));
                accessibilityManager.sendAccessibilityEvent(accessibilityEventObtain2);
                return;
            }
            if (view.getParent() != null) {
                try {
                    view.getParent().notifySubtreeAccessibilityStateChanged(view, view, i10);
                } catch (AbstractMethodError e10) {
                    Log.e("ViewCompat", view.getParent().getClass().getSimpleName() + " does not fully implement ViewParent", e10);
                }
            }
        }
    }

    public static void U(View view, int i10) {
        view.offsetLeftAndRight(i10);
    }

    public static void V(View view, int i10) {
        view.offsetTopAndBottom(i10);
    }

    public static f0 W(View view, f0 f0Var) {
        WindowInsets windowInsetsT = f0Var.t();
        if (windowInsetsT != null) {
            WindowInsets windowInsetsB = g.b(view, windowInsetsT);
            if (!windowInsetsB.equals(windowInsetsT)) {
                return f0.v(windowInsetsB, view);
            }
        }
        return f0Var;
    }

    @Deprecated
    public static void X(View view, p172n0.h hVar) {
        view.onInitializeAccessibilityNodeInfo(hVar.E0());
    }

    private static f<CharSequence> Y() {
        return new b(R$id.tag_accessibility_pane_title, CharSequence.class, 8, 28);
    }

    @Deprecated
    public static boolean Z(View view, int i10, Bundle bundle) {
        return view.performAccessibilityAction(i10, bundle);
    }

    public static C4509d a0(View view, C4509d c4509d) {
        if (Log.isLoggable("ViewCompat", 3)) {
            Log.d("ViewCompat", "performReceiveContent: " + c4509d + ", view=" + view.getClass().getSimpleName() + "[" + view.getId() + "]");
        }
        if (Build.VERSION.SDK_INT >= 31) {
            return o.b(view, c4509d);
        }
        H h10 = (H) view.getTag(R$id.tag_on_receive_content_listener);
        if (h10 == null) {
            return u(view).a(c4509d);
        }
        C4509d c4509dA = h10.a(view, c4509d);
        if (c4509dA == null) {
            return null;
        }
        return u(view).a(c4509dA);
    }

    private static f<Boolean> b() {
        return new d(R$id.tag_accessibility_heading, Boolean.class, 28);
    }

    @Deprecated
    public static void b0(View view) {
        view.postInvalidateOnAnimation();
    }

    public static int c(View view, CharSequence charSequence, p172n0.k kVar) {
        int iO = o(view, charSequence);
        if (iO != -1) {
            d(view, new n0.h.a(iO, charSequence, kVar));
        }
        return iO;
    }

    @Deprecated
    public static void c0(View view, Runnable runnable) {
        view.postOnAnimation(runnable);
    }

    private static void d(View view, n0.h.a aVar) {
        i(view);
        f0(aVar.b(), view);
        n(view).add(aVar);
        T(view, 0);
    }

    @SuppressLint({"LambdaLast"})
    @Deprecated
    public static void d0(View view, Runnable runnable, long j10) {
        view.postOnAnimationDelayed(runnable, j10);
    }

    @Deprecated
    public static a0 e(View view) {
        if (f47690a == null) {
            f47690a = new WeakHashMap<>();
        }
        a0 a0Var = f47690a.get(view);
        if (a0Var != null) {
            return a0Var;
        }
        a0 a0Var2 = new a0(view);
        f47690a.put(view, a0Var2);
        return a0Var2;
    }

    public static void e0(View view, int i10) {
        f0(i10, view);
        T(view, 0);
    }

    public static f0 f(View view, f0 f0Var, Rect rect) {
        return h.a(view, f0Var, rect);
    }

    private static void f0(int i10, View view) {
        List<n0.h.a> listN = n(view);
        for (int i11 = 0; i11 < listN.size(); i11++) {
            if (listN.get(i11).b() == i10) {
                listN.remove(i11);
                return;
            }
        }
    }

    public static f0 g(View view, f0 f0Var) {
        WindowInsets windowInsetsT = f0Var.t();
        if (windowInsetsT != null) {
            WindowInsets windowInsetsA = g.a(view, windowInsetsT);
            if (!windowInsetsA.equals(windowInsetsT)) {
                return f0.v(windowInsetsA, view);
            }
        }
        return f0Var;
    }

    public static void g0(View view, n0.h.a aVar, CharSequence charSequence, p172n0.k kVar) {
        if (kVar == null && charSequence == null) {
            e0(view, aVar.b());
        } else {
            d(view, aVar.a(charSequence, kVar));
        }
    }

    static boolean h(View view, KeyEvent keyEvent) {
        return false;
    }

    public static void h0(View view) {
        g.c(view);
    }

    static void i(View view) {
        C4506a c4506aK = k(view);
        if (c4506aK == null) {
            c4506aK = new C4506a();
        }
        k0(view, c4506aK);
    }

    public static void i0(View view, @SuppressLint({"ContextFirst"}) Context context, int[] iArr, AttributeSet attributeSet, TypedArray typedArray, int i10, int i11) {
        m.b(view, context, iArr, attributeSet, typedArray, i10, i11);
    }

    @Deprecated
    public static int j() {
        return View.generateViewId();
    }

    private static f<Boolean> j0() {
        return new a(R$id.tag_screen_reader_focusable, Boolean.class, 28);
    }

    public static C4506a k(View view) {
        View.AccessibilityDelegate accessibilityDelegateL = l(view);
        if (accessibilityDelegateL == null) {
            return null;
        }
        return accessibilityDelegateL instanceof C4506a.C0446a ? ((C4506a.C0446a) accessibilityDelegateL).f47717a : new C4506a(accessibilityDelegateL);
    }

    public static void k0(View view, C4506a c4506a) {
        if (c4506a == null && (l(view) instanceof C4506a.C0446a)) {
            c4506a = new C4506a();
        }
        w0(view);
        view.setAccessibilityDelegate(c4506a == null ? null : c4506a.d());
    }

    private static View.AccessibilityDelegate l(View view) {
        return m.a(view);
    }

    public static void l0(View view, boolean z10) {
        b().f(view, Boolean.valueOf(z10));
    }

    public static CharSequence m(View view) {
        return Y().e(view);
    }

    @Deprecated
    public static void m0(View view, int i10) {
        view.setAccessibilityLiveRegion(i10);
    }

    private static List<n0.h.a> n(View view) {
        ArrayList arrayList = (ArrayList) view.getTag(R$id.tag_accessibility_actions);
        if (arrayList != null) {
            return arrayList;
        }
        ArrayList arrayList2 = new ArrayList();
        view.setTag(R$id.tag_accessibility_actions, arrayList2);
        return arrayList2;
    }

    public static void n0(View view, CharSequence charSequence) {
        Y().f(view, charSequence);
        if (charSequence != null) {
            f47693d.a(view);
        } else {
            f47693d.c(view);
        }
    }

    private static int o(View view, CharSequence charSequence) {
        List<n0.h.a> listN = n(view);
        for (int i10 = 0; i10 < listN.size(); i10++) {
            if (TextUtils.equals(charSequence, listN.get(i10).c())) {
                return listN.get(i10).b();
            }
        }
        int i11 = -1;
        int i12 = 0;
        while (true) {
            int[] iArr = f47691b;
            if (i12 >= iArr.length || i11 != -1) {
                break;
            }
            int i13 = iArr[i12];
            boolean z10 = true;
            for (int i14 = 0; i14 < listN.size(); i14++) {
                z10 &= listN.get(i14).b() != i13;
            }
            if (z10) {
                i11 = i13;
            }
            i12++;
        }
        return i11;
    }

    @Deprecated
    public static void o0(View view, Drawable drawable) {
        view.setBackground(drawable);
    }

    public static ColorStateList p(View view) {
        return h.b(view);
    }

    public static void p0(View view, ColorStateList colorStateList) {
        h.h(view, colorStateList);
    }

    public static PorterDuff.Mode q(View view) {
        return h.c(view);
    }

    public static void q0(View view, PorterDuff.Mode mode) {
        h.i(view, mode);
    }

    @Deprecated
    public static Rect r(View view) {
        return view.getClipBounds();
    }

    @Deprecated
    public static void r0(View view, Rect rect) {
        view.setClipBounds(rect);
    }

    @Deprecated
    public static Display s(View view) {
        return view.getDisplay();
    }

    public static void s0(View view, float f10) {
        h.j(view, f10);
    }

    public static float t(View view) {
        return h.d(view);
    }

    @Deprecated
    public static void t0(View view, boolean z10) {
        view.setFitsSystemWindows(z10);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static I u(View view) {
        return view instanceof I ? (I) view : f47692c;
    }

    @Deprecated
    public static void u0(View view, boolean z10) {
        view.setHasTransientState(z10);
    }

    @Deprecated
    public static boolean v(View view) {
        return view.getFitsSystemWindows();
    }

    @Deprecated
    public static void v0(View view, int i10) {
        view.setImportantForAccessibility(i10);
    }

    @Deprecated
    public static int w(View view) {
        return view.getImportantForAccessibility();
    }

    private static void w0(View view) {
        if (view.getImportantForAccessibility() == 0) {
            view.setImportantForAccessibility(1);
        }
    }

    @SuppressLint({"InlinedApi"})
    public static int x(View view) {
        return k.a(view);
    }

    public static void x0(View view, int i10) {
        k.b(view, i10);
    }

    @Deprecated
    public static int y(View view) {
        return view.getLayoutDirection();
    }

    public static void y0(View view, G g10) {
        h.k(view, g10);
    }

    @Deprecated
    public static int z(View view) {
        return view.getMinimumHeight();
    }

    @Deprecated
    public static void z0(View view, int i10, int i11, int i12, int i13) {
        view.setPaddingRelative(i10, i11, i12, i13);
    }

    /* JADX INFO: compiled from: ViewCompat.java */
    static class e implements ViewTreeObserver.OnGlobalLayoutListener, View.OnAttachStateChangeListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final WeakHashMap<View, Boolean> f47694a = new WeakHashMap<>();

        e() {
        }

        private void b(View view) {
            view.getViewTreeObserver().addOnGlobalLayoutListener(this);
        }

        private void d(View view) {
            view.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        }

        void a(View view) {
            this.f47694a.put(view, Boolean.valueOf(view.isShown() && view.getWindowVisibility() == 0));
            view.addOnAttachStateChangeListener(this);
            if (view.isAttachedToWindow()) {
                b(view);
            }
        }

        void c(View view) {
            this.f47694a.remove(view);
            view.removeOnAttachStateChangeListener(this);
            d(view);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            b(view);
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
        }
    }

    public static /* synthetic */ C4509d a(C4509d c4509d) {
        return c4509d;
    }
}
