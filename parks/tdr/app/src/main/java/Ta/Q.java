package Ta;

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
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
@SuppressLint({"PrivateConstructorForUtilityClass"})
public class Q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static WeakHashMap<View, a0> f18945a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int[] f18946b = {R$id.accessibility_custom_action_0, R$id.accessibility_custom_action_1, R$id.accessibility_custom_action_2, R$id.accessibility_custom_action_3, R$id.accessibility_custom_action_4, R$id.accessibility_custom_action_5, R$id.accessibility_custom_action_6, R$id.accessibility_custom_action_7, R$id.accessibility_custom_action_8, R$id.accessibility_custom_action_9, R$id.accessibility_custom_action_10, R$id.accessibility_custom_action_11, R$id.accessibility_custom_action_12, R$id.accessibility_custom_action_13, R$id.accessibility_custom_action_14, R$id.accessibility_custom_action_15, R$id.accessibility_custom_action_16, R$id.accessibility_custom_action_17, R$id.accessibility_custom_action_18, R$id.accessibility_custom_action_19, R$id.accessibility_custom_action_20, R$id.accessibility_custom_action_21, R$id.accessibility_custom_action_22, R$id.accessibility_custom_action_23, R$id.accessibility_custom_action_24, R$id.accessibility_custom_action_25, R$id.accessibility_custom_action_26, R$id.accessibility_custom_action_27, R$id.accessibility_custom_action_28, R$id.accessibility_custom_action_29, R$id.accessibility_custom_action_30, R$id.accessibility_custom_action_31};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final I f18947c = new I() { // from class: n0.P
        @Override // Ta.I
        public final C1295d a(C1295d c1295d) {
            return Q.a(c1295d);
        }
    };

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final e f18948d = new e();

    /* JADX INFO: compiled from: ViewCompat.java */
    class a extends f<Boolean> {
        a(int i5, Class cls, int i6) {
            super(i5, cls, i6);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // n0.Q.f
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public Boolean c(View view) {
            return Boolean.valueOf(l.c(view));
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // n0.Q.f
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public void d(View view, Boolean bool) {
            l.f(view, bool.booleanValue());
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // n0.Q.f
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public boolean g(Boolean bool, Boolean bool2) {
            return !a(bool, bool2);
        }
    }

    /* JADX INFO: compiled from: ViewCompat.java */
    class b extends f<CharSequence> {
        b(int i5, Class cls, int i6, int i7) {
            super(i5, cls, i6, i7);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // n0.Q.f
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public CharSequence c(View view) {
            return l.a(view);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // n0.Q.f
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public void d(View view, CharSequence charSequence) {
            l.e(view, charSequence);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // n0.Q.f
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public boolean g(CharSequence charSequence, CharSequence charSequence2) {
            return !TextUtils.equals(charSequence, charSequence2);
        }
    }

    /* JADX INFO: compiled from: ViewCompat.java */
    class c extends f<CharSequence> {
        c(int i5, Class cls, int i6, int i7) {
            super(i5, cls, i6, i7);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // n0.Q.f
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public CharSequence c(View view) {
            return n.a(view);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // n0.Q.f
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public void d(View view, CharSequence charSequence) {
            n.b(view, charSequence);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // n0.Q.f
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public boolean g(CharSequence charSequence, CharSequence charSequence2) {
            return !TextUtils.equals(charSequence, charSequence2);
        }
    }

    /* JADX INFO: compiled from: ViewCompat.java */
    class d extends f<Boolean> {
        d(int i5, Class cls, int i6) {
            super(i5, cls, i6);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // n0.Q.f
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public Boolean c(View view) {
            return Boolean.valueOf(l.b(view));
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // n0.Q.f
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public void d(View view, Boolean bool) {
            l.d(view, bool.booleanValue());
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // n0.Q.f
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public boolean g(Boolean bool, Boolean bool2) {
            return !a(bool, bool2);
        }
    }

    /* JADX INFO: compiled from: ViewCompat.java */
    static abstract class f<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f18950a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Class<T> f18951b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f18952c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final int f18953d;

        f(int i5, Class<T> cls, int i6) {
            this(i5, cls, 0, i6);
        }

        private boolean b() {
            return Build.VERSION.SDK_INT >= this.f18952c;
        }

        boolean a(Boolean bool, Boolean bool2) {
            return (bool != null && bool.booleanValue()) == (bool2 != null && bool2.booleanValue());
        }

        abstract T c(View view);

        abstract void d(View view, T t5);

        T e(View view) {
            if (b()) {
                return c(view);
            }
            T t5 = (T) view.getTag(this.f18950a);
            if (this.f18951b.isInstance(t5)) {
                return t5;
            }
            return null;
        }

        void f(View view, T t5) {
            if (b()) {
                d(view, t5);
            } else if (g(e(view), t5)) {
                Q.i(view);
                view.setTag(this.f18950a, t5);
                Q.T(view, this.f18953d);
            }
        }

        abstract boolean g(T t5, T t6);

        f(int i5, Class<T> cls, int i6, int i7) {
            this.f18950a = i5;
            this.f18951b = cls;
            this.f18953d = i6;
            this.f18952c = i7;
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
            f0 f18954a = null;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ View f18955b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ G f18956c;

            a(View view, G g5) {
                this.f18955b = view;
                this.f18956c = g5;
            }

            @Override // android.view.View.OnApplyWindowInsetsListener
            public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
                f0 f0VarV = f0.v(windowInsets, view);
                this.f18954a = f0VarV;
                return this.f18956c.a(view, f0VarV).t();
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

        static void j(View view, float f5) {
            view.setElevation(f5);
        }

        static void k(View view, G g5) {
            if (g5 == null) {
                view.setOnApplyWindowInsetsListener((View.OnApplyWindowInsetsListener) view.getTag(R$id.tag_window_insets_animation_callback));
            } else {
                view.setOnApplyWindowInsetsListener(new a(view, g5));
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

        static void b(View view, int i5, int i6) {
            view.setScrollIndicators(i5, i6);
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

        static void b(View view, int i5) {
            view.setImportantForAutofill(i5);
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

        static void d(View view, boolean z4) {
            view.setAccessibilityHeading(z4);
        }

        static void e(View view, CharSequence charSequence) {
            view.setAccessibilityPaneTitle(charSequence);
        }

        static void f(View view, boolean z4) {
            view.setScreenReaderFocusable(z4);
        }
    }

    /* JADX INFO: compiled from: ViewCompat.java */
    private static class m {
        static View.AccessibilityDelegate a(View view) {
            return view.getAccessibilityDelegate();
        }

        static void b(View view, Context context, int[] iArr, AttributeSet attributeSet, TypedArray typedArray, int i5, int i6) {
            view.saveAttributeDataForStyleable(context, iArr, attributeSet, typedArray, i5, i6);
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

        public static C1295d b(View view, C1295d c1295d) {
            ContentInfo contentInfoF = c1295d.f();
            ContentInfo contentInfoPerformReceiveContent = view.performReceiveContent(contentInfoF);
            if (contentInfoPerformReceiveContent == null) {
                return null;
            }
            return contentInfoPerformReceiveContent == contentInfoF ? c1295d : C1295d.g(contentInfoPerformReceiveContent);
        }
    }

    @Deprecated
    public static int A(View view) {
        return view.getMinimumWidth();
    }

    public static void A0(View view, K k5) {
        j.a(view, (PointerIcon) (k5 != null ? k5.a() : null));
    }

    public static String[] B(View view) {
        return Build.VERSION.SDK_INT >= 31 ? o.a(view) : (String[]) view.getTag(R$id.tag_on_receive_content_mime_types);
    }

    public static void B0(View view, int i5, int i6) {
        i.b(view, i5, i6);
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

    static void T(View view, int i5) {
        AccessibilityManager accessibilityManager = (AccessibilityManager) view.getContext().getSystemService("accessibility");
        if (accessibilityManager.isEnabled()) {
            boolean z4 = m(view) != null && view.isShown() && view.getWindowVisibility() == 0;
            if (view.getAccessibilityLiveRegion() != 0 || z4) {
                AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain();
                accessibilityEventObtain.setEventType(z4 ? 32 : 2048);
                accessibilityEventObtain.setContentChangeTypes(i5);
                if (z4) {
                    accessibilityEventObtain.getText().add(m(view));
                    w0(view);
                }
                view.sendAccessibilityEventUnchecked(accessibilityEventObtain);
                return;
            }
            if (i5 == 32) {
                AccessibilityEvent accessibilityEventObtain2 = AccessibilityEvent.obtain();
                view.onInitializeAccessibilityEvent(accessibilityEventObtain2);
                accessibilityEventObtain2.setEventType(32);
                accessibilityEventObtain2.setContentChangeTypes(i5);
                accessibilityEventObtain2.setSource(view);
                view.onPopulateAccessibilityEvent(accessibilityEventObtain2);
                accessibilityEventObtain2.getText().add(m(view));
                accessibilityManager.sendAccessibilityEvent(accessibilityEventObtain2);
                return;
            }
            if (view.getParent() != null) {
                try {
                    view.getParent().notifySubtreeAccessibilityStateChanged(view, view, i5);
                } catch (AbstractMethodError e5) {
                    Log.e("ViewCompat", view.getParent().getClass().getSimpleName() + " does not fully implement ViewParent", e5);
                }
            }
        }
    }

    public static void U(View view, int i5) {
        view.offsetLeftAndRight(i5);
    }

    public static void V(View view, int i5) {
        view.offsetTopAndBottom(i5);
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
    public static void X(View view, p071o0.h hVar) {
        view.onInitializeAccessibilityNodeInfo(hVar.E0());
    }

    private static f<CharSequence> Y() {
        return new b(R$id.tag_accessibility_pane_title, CharSequence.class, 8, 28);
    }

    @Deprecated
    public static boolean Z(View view, int i5, Bundle bundle) {
        return view.performAccessibilityAction(i5, bundle);
    }

    public static C1295d a0(View view, C1295d c1295d) {
        if (Log.isLoggable("ViewCompat", 3)) {
            Log.d("ViewCompat", "performReceiveContent: " + c1295d + ", view=" + view.getClass().getSimpleName() + "[" + view.getId() + "]");
        }
        if (Build.VERSION.SDK_INT >= 31) {
            return o.b(view, c1295d);
        }
        H h5 = (H) view.getTag(R$id.tag_on_receive_content_listener);
        if (h5 == null) {
            return u(view).a(c1295d);
        }
        C1295d c1295dA = h5.a(view, c1295d);
        if (c1295dA == null) {
            return null;
        }
        return u(view).a(c1295dA);
    }

    private static f<Boolean> b() {
        return new d(R$id.tag_accessibility_heading, Boolean.class, 28);
    }

    @Deprecated
    public static void b0(View view) {
        view.postInvalidateOnAnimation();
    }

    public static int c(View view, CharSequence charSequence, p071o0.k kVar) {
        int iO = o(view, charSequence);
        if (iO != -1) {
            d(view, new o0.h.a(iO, charSequence, kVar));
        }
        return iO;
    }

    @Deprecated
    public static void c0(View view, Runnable runnable) {
        view.postOnAnimation(runnable);
    }

    private static void d(View view, o0.h.a aVar) {
        i(view);
        f0(aVar.b(), view);
        n(view).add(aVar);
        T(view, 0);
    }

    @SuppressLint({"LambdaLast"})
    @Deprecated
    public static void d0(View view, Runnable runnable, long j5) {
        view.postOnAnimationDelayed(runnable, j5);
    }

    @Deprecated
    public static a0 e(View view) {
        if (f18945a == null) {
            f18945a = new WeakHashMap<>();
        }
        a0 a0Var = f18945a.get(view);
        if (a0Var != null) {
            return a0Var;
        }
        a0 a0Var2 = new a0(view);
        f18945a.put(view, a0Var2);
        return a0Var2;
    }

    public static void e0(View view, int i5) {
        f0(i5, view);
        T(view, 0);
    }

    public static f0 f(View view, f0 f0Var, Rect rect) {
        return h.a(view, f0Var, rect);
    }

    private static void f0(int i5, View view) {
        List<o0.h.a> listN = n(view);
        for (int i6 = 0; i6 < listN.size(); i6++) {
            if (listN.get(i6).b() == i5) {
                listN.remove(i6);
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

    public static void g0(View view, o0.h.a aVar, CharSequence charSequence, p071o0.k kVar) {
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
        C1292a c1292aK = k(view);
        if (c1292aK == null) {
            c1292aK = new C1292a();
        }
        k0(view, c1292aK);
    }

    public static void i0(View view, @SuppressLint({"ContextFirst"}) Context context, int[] iArr, AttributeSet attributeSet, TypedArray typedArray, int i5, int i6) {
        m.b(view, context, iArr, attributeSet, typedArray, i5, i6);
    }

    @Deprecated
    public static int j() {
        return View.generateViewId();
    }

    private static f<Boolean> j0() {
        return new a(R$id.tag_screen_reader_focusable, Boolean.class, 28);
    }

    public static C1292a k(View view) {
        View.AccessibilityDelegate accessibilityDelegateL = l(view);
        if (accessibilityDelegateL == null) {
            return null;
        }
        return accessibilityDelegateL instanceof C1292a.C0194a ? ((C1292a.C0194a) accessibilityDelegateL).f18972a : new C1292a(accessibilityDelegateL);
    }

    public static void k0(View view, C1292a c1292a) {
        if (c1292a == null && (l(view) instanceof C1292a.C0194a)) {
            c1292a = new C1292a();
        }
        w0(view);
        view.setAccessibilityDelegate(c1292a == null ? null : c1292a.d());
    }

    private static View.AccessibilityDelegate l(View view) {
        return m.a(view);
    }

    public static void l0(View view, boolean z4) {
        b().f(view, Boolean.valueOf(z4));
    }

    public static CharSequence m(View view) {
        return Y().e(view);
    }

    @Deprecated
    public static void m0(View view, int i5) {
        view.setAccessibilityLiveRegion(i5);
    }

    private static List<o0.h.a> n(View view) {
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
            f18948d.a(view);
        } else {
            f18948d.c(view);
        }
    }

    private static int o(View view, CharSequence charSequence) {
        List<o0.h.a> listN = n(view);
        for (int i5 = 0; i5 < listN.size(); i5++) {
            if (TextUtils.equals(charSequence, listN.get(i5).c())) {
                return listN.get(i5).b();
            }
        }
        int i6 = -1;
        int i7 = 0;
        while (true) {
            int[] iArr = f18946b;
            if (i7 >= iArr.length || i6 != -1) {
                break;
            }
            int i8 = iArr[i7];
            boolean z4 = true;
            for (int i9 = 0; i9 < listN.size(); i9++) {
                z4 &= listN.get(i9).b() != i8;
            }
            if (z4) {
                i6 = i8;
            }
            i7++;
        }
        return i6;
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

    public static void s0(View view, float f5) {
        h.j(view, f5);
    }

    public static float t(View view) {
        return h.d(view);
    }

    @Deprecated
    public static void t0(View view, boolean z4) {
        view.setFitsSystemWindows(z4);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static I u(View view) {
        return view instanceof I ? (I) view : f18947c;
    }

    @Deprecated
    public static void u0(View view, boolean z4) {
        view.setHasTransientState(z4);
    }

    @Deprecated
    public static boolean v(View view) {
        return view.getFitsSystemWindows();
    }

    @Deprecated
    public static void v0(View view, int i5) {
        view.setImportantForAccessibility(i5);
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

    public static void x0(View view, int i5) {
        k.b(view, i5);
    }

    @Deprecated
    public static int y(View view) {
        return view.getLayoutDirection();
    }

    public static void y0(View view, G g5) {
        h.k(view, g5);
    }

    @Deprecated
    public static int z(View view) {
        return view.getMinimumHeight();
    }

    @Deprecated
    public static void z0(View view, int i5, int i6, int i7, int i8) {
        view.setPaddingRelative(i5, i6, i7, i8);
    }

    /* JADX INFO: compiled from: ViewCompat.java */
    static class e implements ViewTreeObserver.OnGlobalLayoutListener, View.OnAttachStateChangeListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final WeakHashMap<View, Boolean> f18949a = new WeakHashMap<>();

        e() {
        }

        private void b(View view) {
            view.getViewTreeObserver().addOnGlobalLayoutListener(this);
        }

        private void d(View view) {
            view.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        }

        void a(View view) {
            this.f18949a.put(view, Boolean.valueOf(view.isShown() && view.getWindowVisibility() == 0));
            view.addOnAttachStateChangeListener(this);
            if (view.isAttachedToWindow()) {
                b(view);
            }
        }

        void c(View view) {
            this.f18949a.remove(view);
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

    public static /* synthetic */ C1295d a(C1295d c1295d) {
        return c1295d;
    }
}
