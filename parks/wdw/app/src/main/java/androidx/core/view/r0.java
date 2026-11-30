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
import android.view.ViewParent;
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

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"PrivateConstructorForUtilityClass"})
public class r0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static WeakHashMap<View, b1> f7309a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int[] f7310b = {i4.e.accessibility_custom_action_0, i4.e.accessibility_custom_action_1, i4.e.accessibility_custom_action_2, i4.e.accessibility_custom_action_3, i4.e.accessibility_custom_action_4, i4.e.accessibility_custom_action_5, i4.e.accessibility_custom_action_6, i4.e.accessibility_custom_action_7, i4.e.accessibility_custom_action_8, i4.e.accessibility_custom_action_9, i4.e.accessibility_custom_action_10, i4.e.accessibility_custom_action_11, i4.e.accessibility_custom_action_12, i4.e.accessibility_custom_action_13, i4.e.accessibility_custom_action_14, i4.e.accessibility_custom_action_15, i4.e.accessibility_custom_action_16, i4.e.accessibility_custom_action_17, i4.e.accessibility_custom_action_18, i4.e.accessibility_custom_action_19, i4.e.accessibility_custom_action_20, i4.e.accessibility_custom_action_21, i4.e.accessibility_custom_action_22, i4.e.accessibility_custom_action_23, i4.e.accessibility_custom_action_24, i4.e.accessibility_custom_action_25, i4.e.accessibility_custom_action_26, i4.e.accessibility_custom_action_27, i4.e.accessibility_custom_action_28, i4.e.accessibility_custom_action_29, i4.e.accessibility_custom_action_30, i4.e.accessibility_custom_action_31};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final f0 f7311c = new f0() { // from class: androidx.core.view.q0
        @Override // androidx.core.view.f0
        public final d onReceiveContent(d dVar) {
            return r0.a(dVar);
        }
    };

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final e f7312d = new e();

    class a extends f<Boolean> {
        a(int i6, Class cls, int i7) {
            super(i6, cls, i7);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // androidx.core.view.r0.f
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public Boolean c(View view) {
            return Boolean.valueOf(l.c(view));
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // androidx.core.view.r0.f
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public void d(View view, Boolean bool) {
            l.f(view, bool.booleanValue());
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // androidx.core.view.r0.f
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
        @Override // androidx.core.view.r0.f
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public CharSequence c(View view) {
            return l.a(view);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // androidx.core.view.r0.f
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public void d(View view, CharSequence charSequence) {
            l.e(view, charSequence);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // androidx.core.view.r0.f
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
        @Override // androidx.core.view.r0.f
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public CharSequence c(View view) {
            return n.b(view);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // androidx.core.view.r0.f
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public void d(View view, CharSequence charSequence) {
            n.d(view, charSequence);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // androidx.core.view.r0.f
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
        @Override // androidx.core.view.r0.f
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public Boolean c(View view) {
            return Boolean.valueOf(l.b(view));
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // androidx.core.view.r0.f
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public void d(View view, Boolean bool) {
            l.d(view, bool.booleanValue());
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // androidx.core.view.r0.f
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public boolean g(Boolean bool, Boolean bool2) {
            return !a(bool, bool2);
        }
    }

    static class e implements ViewTreeObserver.OnGlobalLayoutListener, View.OnAttachStateChangeListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final WeakHashMap<View, Boolean> f7313a = new WeakHashMap<>();

        e() {
        }

        private void b(View view) {
            view.getViewTreeObserver().addOnGlobalLayoutListener(this);
        }

        private void d(View view) {
            view.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        }

        void a(View view) {
            this.f7313a.put(view, Boolean.valueOf(view.isShown() && view.getWindowVisibility() == 0));
            view.addOnAttachStateChangeListener(this);
            if (view.isAttachedToWindow()) {
                b(view);
            }
        }

        void c(View view) {
            this.f7313a.remove(view);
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
        private final int f7314a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Class<T> f7315b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f7316c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final int f7317d;

        f(int i6, Class<T> cls, int i7) {
            this(i6, cls, 0, i7);
        }

        private boolean b() {
            return Build.VERSION.SDK_INT >= this.f7316c;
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
            T t5 = (T) view.getTag(this.f7314a);
            if (this.f7315b.isInstance(t5)) {
                return t5;
            }
            return null;
        }

        void f(View view, T t5) {
            if (b()) {
                d(view, t5);
            } else if (g(e(view), t5)) {
                r0.j(view);
                view.setTag(this.f7314a, t5);
                r0.W(view, this.f7317d);
            }
        }

        abstract boolean g(T t5, T t6);

        f(int i6, Class<T> cls, int i7, int i8) {
            this.f7314a = i6;
            this.f7315b = cls;
            this.f7317d = i7;
            this.f7316c = i8;
        }
    }

    static class g {
        static WindowInsets a(View view, WindowInsets windowInsets) {
            return w0.f7336b ? w0.b(view, windowInsets) : view.dispatchApplyWindowInsets(windowInsets);
        }
    }

    private static class h {

        class a implements View.OnApplyWindowInsetsListener {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            l1 f7318a = null;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ View f7319b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ d0 f7320c;

            a(View view, d0 d0Var) {
                this.f7319b = view;
                this.f7320c = d0Var;
            }

            @Override // android.view.View.OnApplyWindowInsetsListener
            public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
                l1 l1VarG = l1.G(windowInsets, view);
                int i6 = Build.VERSION.SDK_INT;
                if (i6 < 30) {
                    h.a(windowInsets, this.f7319b);
                    if (l1VarG.equals(this.f7318a)) {
                        return this.f7320c.a(view, l1VarG).E();
                    }
                }
                this.f7318a = l1VarG;
                l1 l1VarA = this.f7320c.a(view, l1VarG);
                if (i6 >= 30) {
                    return l1VarA.E();
                }
                r0.k0(view);
                return l1VarA.E();
            }
        }

        static void a(WindowInsets windowInsets, View view) {
            View.OnApplyWindowInsetsListener onApplyWindowInsetsListener = (View.OnApplyWindowInsetsListener) view.getTag(i4.e.tag_window_insets_animation_callback);
            if (onApplyWindowInsetsListener != null) {
                onApplyWindowInsetsListener.onApplyWindowInsets(view, windowInsets);
            }
        }

        static l1 b(View view, l1 l1Var, Rect rect) {
            WindowInsets windowInsetsE = l1Var.E();
            if (windowInsetsE != null) {
                return l1.G(view.computeSystemWindowInsets(windowInsetsE, rect), view);
            }
            rect.setEmpty();
            return l1Var;
        }

        static void c(View view, d0 d0Var) {
            a aVar = d0Var != null ? new a(view, d0Var) : null;
            if (Build.VERSION.SDK_INT < 30) {
                view.setTag(i4.e.tag_on_apply_window_listener, aVar);
            }
            if (view.getTag(i4.e.tag_compat_insets_dispatch) != null) {
                return;
            }
            if (aVar != null) {
                view.setOnApplyWindowInsetsListener(aVar);
            } else {
                view.setOnApplyWindowInsetsListener((View.OnApplyWindowInsetsListener) view.getTag(i4.e.tag_window_insets_animation_callback));
            }
        }
    }

    private static class i {
        public static l1 a(View view) {
            WindowInsets rootWindowInsets = view.getRootWindowInsets();
            if (rootWindowInsets == null) {
                return null;
            }
            l1 l1VarF = l1.F(rootWindowInsets);
            l1VarF.A(l1VarF);
            l1VarF.p(view.getRootView());
            return l1VarF;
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

        static void d(View view, boolean z5) {
            view.setAccessibilityHeading(z5);
        }

        static void e(View view, CharSequence charSequence) {
            view.setAccessibilityPaneTitle(charSequence);
        }

        static void f(View view, boolean z5) {
            view.setScreenReaderFocusable(z5);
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

        public static n1 c(View view) {
            WindowInsetsController windowInsetsController = view.getWindowInsetsController();
            if (windowInsetsController != null) {
                return n1.g(windowInsetsController);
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
        return view.getMinimumHeight();
    }

    public static void A0(View view, d0 d0Var) {
        h.c(view, d0Var);
    }

    @Deprecated
    public static int B(View view) {
        return view.getMinimumWidth();
    }

    public static void B0(View view, h0 h0Var) {
        j.a(view, (PointerIcon) (h0Var != null ? h0Var.a() : null));
    }

    public static String[] C(View view) {
        return Build.VERSION.SDK_INT >= 31 ? o.a(view) : (String[]) view.getTag(i4.e.tag_on_receive_content_mime_types);
    }

    public static void C0(View view, boolean z5) {
        m0().f(view, Boolean.valueOf(z5));
    }

    @Deprecated
    public static int D(View view) {
        return view.getPaddingEnd();
    }

    public static void D0(View view, int i6, int i7) {
        view.setScrollIndicators(i6, i7);
    }

    @Deprecated
    public static int E(View view) {
        return view.getPaddingStart();
    }

    public static void E0(View view, CharSequence charSequence) {
        L0().f(view, charSequence);
    }

    @Deprecated
    public static ViewParent F(View view) {
        return view.getParentForAccessibility();
    }

    public static void F0(View view, String str) {
        view.setTransitionName(str);
    }

    public static l1 G(View view) {
        return i.a(view);
    }

    @Deprecated
    public static void G0(View view, float f6) {
        view.setTranslationX(f6);
    }

    public static CharSequence H(View view) {
        return L0().e(view);
    }

    @Deprecated
    public static void H0(View view, float f6) {
        view.setTranslationY(f6);
    }

    public static String I(View view) {
        return view.getTransitionName();
    }

    public static void I0(View view, float f6) {
        view.setTranslationZ(f6);
    }

    @Deprecated
    public static float J(View view) {
        return view.getTranslationX();
    }

    public static void J0(View view, g1.b bVar) {
        g1.e(view, bVar);
    }

    @Deprecated
    public static float K(View view) {
        return view.getTranslationY();
    }

    public static void K0(View view, float f6) {
        view.setZ(f6);
    }

    public static float L(View view) {
        return view.getTranslationZ();
    }

    private static f<CharSequence> L0() {
        return new c(i4.e.tag_state_description, CharSequence.class, 64, 30);
    }

    @Deprecated
    public static n1 M(View view) {
        if (Build.VERSION.SDK_INT >= 30) {
            return n.c(view);
        }
        for (Context context = view.getContext(); context instanceof ContextWrapper; context = ((ContextWrapper) context).getBaseContext()) {
            if (context instanceof Activity) {
                Window window = ((Activity) context).getWindow();
                if (window != null) {
                    return f1.b(window, view);
                }
                return null;
            }
        }
        return null;
    }

    public static void M0(View view) {
        view.stopNestedScroll();
    }

    @Deprecated
    public static int N(View view) {
        return view.getWindowSystemUiVisibility();
    }

    public static float O(View view) {
        return view.getZ();
    }

    public static boolean P(View view) {
        return m(view) != null;
    }

    @Deprecated
    public static boolean Q(View view) {
        return view.hasTransientState();
    }

    public static boolean R(View view) {
        Boolean boolE = b().e(view);
        return boolE != null && boolE.booleanValue();
    }

    @Deprecated
    public static boolean S(View view) {
        return view.isAttachedToWindow();
    }

    @Deprecated
    public static boolean T(View view) {
        return view.isLaidOut();
    }

    public static boolean U(View view) {
        return view.isNestedScrollingEnabled();
    }

    public static boolean V(View view) {
        Boolean boolE = m0().e(view);
        return boolE != null && boolE.booleanValue();
    }

    static void W(View view, int i6) {
        AccessibilityManager accessibilityManager = (AccessibilityManager) view.getContext().getSystemService("accessibility");
        if (accessibilityManager.isEnabled()) {
            boolean z5 = n(view) != null && view.isShown() && view.getWindowVisibility() == 0;
            if (view.getAccessibilityLiveRegion() != 0 || z5) {
                AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain();
                accessibilityEventObtain.setEventType(z5 ? 32 : 2048);
                accessibilityEventObtain.setContentChangeTypes(i6);
                if (z5) {
                    accessibilityEventObtain.getText().add(n(view));
                    w0(view);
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
            accessibilityEventObtain2.getText().add(n(view));
            accessibilityManager.sendAccessibilityEvent(accessibilityEventObtain2);
        }
    }

    public static void X(View view, int i6) {
        view.offsetLeftAndRight(i6);
    }

    public static void Y(View view, int i6) {
        view.offsetTopAndBottom(i6);
    }

    public static l1 Z(View view, l1 l1Var) {
        WindowInsets windowInsetsE = l1Var.E();
        if (windowInsetsE != null) {
            WindowInsets windowInsetsOnApplyWindowInsets = view.onApplyWindowInsets(windowInsetsE);
            if (!windowInsetsOnApplyWindowInsets.equals(windowInsetsE)) {
                return l1.G(windowInsetsOnApplyWindowInsets, view);
            }
        }
        return l1Var;
    }

    public static /* synthetic */ androidx.core.view.d a(androidx.core.view.d dVar) {
        return dVar;
    }

    @Deprecated
    public static void a0(View view, y4.j jVar) {
        view.onInitializeAccessibilityNodeInfo(jVar.i1());
    }

    private static f<Boolean> b() {
        return new d(i4.e.tag_accessibility_heading, Boolean.class, 28);
    }

    private static f<CharSequence> b0() {
        return new b(i4.e.tag_accessibility_pane_title, CharSequence.class, 8, 28);
    }

    public static int c(View view, CharSequence charSequence, y4.m mVar) {
        int iQ = q(view, charSequence);
        if (iQ != -1) {
            d(view, new y4.j.a(iQ, charSequence, mVar));
        }
        return iQ;
    }

    @Deprecated
    public static boolean c0(View view, int i6, Bundle bundle) {
        return view.performAccessibilityAction(i6, bundle);
    }

    private static void d(View view, y4.j.a aVar) {
        j(view);
        i0(aVar.b(), view);
        o(view).add(aVar);
        W(view, 0);
    }

    public static androidx.core.view.d d0(View view, androidx.core.view.d dVar) {
        if (Log.isLoggable("ViewCompat", 3)) {
            Objects.toString(dVar);
            view.getClass();
            view.getId();
        }
        if (Build.VERSION.SDK_INT >= 31) {
            return o.b(view, dVar);
        }
        e0 e0Var = (e0) view.getTag(i4.e.tag_on_receive_content_listener);
        if (e0Var == null) {
            return v(view).onReceiveContent(dVar);
        }
        androidx.core.view.d dVarA = e0Var.a(view, dVar);
        if (dVarA == null) {
            return null;
        }
        return v(view).onReceiveContent(dVarA);
    }

    @Deprecated
    public static b1 e(View view) {
        if (f7309a == null) {
            f7309a = new WeakHashMap<>();
        }
        b1 b1Var = f7309a.get(view);
        if (b1Var != null) {
            return b1Var;
        }
        b1 b1Var2 = new b1(view);
        f7309a.put(view, b1Var2);
        return b1Var2;
    }

    @Deprecated
    public static void e0(View view) {
        view.postInvalidateOnAnimation();
    }

    public static l1 f(View view, l1 l1Var, Rect rect) {
        return h.b(view, l1Var, rect);
    }

    @Deprecated
    public static void f0(View view, Runnable runnable) {
        view.postOnAnimation(runnable);
    }

    public static l1 g(View view, l1 l1Var) {
        WindowInsets windowInsetsE = l1Var.E();
        if (windowInsetsE != null) {
            WindowInsets windowInsetsA = Build.VERSION.SDK_INT >= 30 ? n.a(view, windowInsetsE) : g.a(view, windowInsetsE);
            if (!windowInsetsA.equals(windowInsetsE)) {
                return l1.G(windowInsetsA, view);
            }
        }
        return l1Var;
    }

    @SuppressLint({"LambdaLast"})
    @Deprecated
    public static void g0(View view, Runnable runnable, long j6) {
        view.postOnAnimationDelayed(runnable, j6);
    }

    static boolean h(View view, KeyEvent keyEvent) {
        return false;
    }

    public static void h0(View view, int i6) {
        i0(i6, view);
        W(view, 0);
    }

    public static void i(View view) {
        j(view);
    }

    private static void i0(int i6, View view) {
        List<y4.j.a> listO = o(view);
        for (int i7 = 0; i7 < listO.size(); i7++) {
            if (listO.get(i7).b() == i6) {
                listO.remove(i7);
                return;
            }
        }
    }

    static void j(View view) {
        androidx.core.view.a aVarL = l(view);
        if (aVarL == null) {
            aVarL = new androidx.core.view.a();
        }
        n0(view, aVarL);
    }

    public static void j0(View view, y4.j.a aVar, CharSequence charSequence, y4.m mVar) {
        if (mVar == null && charSequence == null) {
            h0(view, aVar.b());
        } else {
            d(view, aVar.a(charSequence, mVar));
        }
    }

    @Deprecated
    public static int k() {
        return View.generateViewId();
    }

    public static void k0(View view) {
        view.requestApplyInsets();
    }

    public static androidx.core.view.a l(View view) {
        View.AccessibilityDelegate accessibilityDelegateM = m(view);
        if (accessibilityDelegateM == null) {
            return null;
        }
        return accessibilityDelegateM instanceof androidx.core.view.a.C0089a ? ((androidx.core.view.a.C0089a) accessibilityDelegateM).f7105a : new androidx.core.view.a(accessibilityDelegateM);
    }

    public static void l0(View view, @SuppressLint({"ContextFirst"}) Context context, int[] iArr, AttributeSet attributeSet, TypedArray typedArray, int i6, int i7) {
        m.b(view, context, iArr, attributeSet, typedArray, i6, i7);
    }

    private static View.AccessibilityDelegate m(View view) {
        return m.a(view);
    }

    private static f<Boolean> m0() {
        return new a(i4.e.tag_screen_reader_focusable, Boolean.class, 28);
    }

    public static CharSequence n(View view) {
        return b0().e(view);
    }

    public static void n0(View view, androidx.core.view.a aVar) {
        if (aVar == null && (m(view) instanceof androidx.core.view.a.C0089a)) {
            aVar = new androidx.core.view.a();
        }
        w0(view);
        view.setAccessibilityDelegate(aVar == null ? null : aVar.getBridge());
    }

    private static List<y4.j.a> o(View view) {
        ArrayList arrayList = (ArrayList) view.getTag(i4.e.tag_accessibility_actions);
        if (arrayList != null) {
            return arrayList;
        }
        ArrayList arrayList2 = new ArrayList();
        view.setTag(i4.e.tag_accessibility_actions, arrayList2);
        return arrayList2;
    }

    public static void o0(View view, boolean z5) {
        b().f(view, Boolean.valueOf(z5));
    }

    @Deprecated
    public static float p(View view) {
        return view.getAlpha();
    }

    public static void p0(View view, CharSequence charSequence) {
        b0().f(view, charSequence);
        if (charSequence != null) {
            f7312d.a(view);
        } else {
            f7312d.c(view);
        }
    }

    private static int q(View view, CharSequence charSequence) {
        List<y4.j.a> listO = o(view);
        for (int i6 = 0; i6 < listO.size(); i6++) {
            if (TextUtils.equals(charSequence, listO.get(i6).c())) {
                return listO.get(i6).b();
            }
        }
        int i7 = -1;
        int i8 = 0;
        while (true) {
            int[] iArr = f7310b;
            if (i8 >= iArr.length || i7 != -1) {
                break;
            }
            int i9 = iArr[i8];
            boolean z5 = true;
            for (int i10 = 0; i10 < listO.size(); i10++) {
                z5 &= listO.get(i10).b() != i9;
            }
            if (z5) {
                i7 = i9;
            }
            i8++;
        }
        return i7;
    }

    @Deprecated
    public static void q0(View view, float f6) {
        view.setAlpha(f6);
    }

    public static ColorStateList r(View view) {
        return view.getBackgroundTintList();
    }

    @Deprecated
    public static void r0(View view, Drawable drawable) {
        view.setBackground(drawable);
    }

    public static PorterDuff.Mode s(View view) {
        return view.getBackgroundTintMode();
    }

    public static void s0(View view, ColorStateList colorStateList) {
        view.setBackgroundTintList(colorStateList);
    }

    @Deprecated
    public static Display t(View view) {
        return view.getDisplay();
    }

    public static void t0(View view, PorterDuff.Mode mode) {
        view.setBackgroundTintMode(mode);
    }

    public static float u(View view) {
        return view.getElevation();
    }

    public static void u0(View view, float f6) {
        view.setElevation(f6);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static f0 v(View view) {
        return view instanceof f0 ? (f0) view : f7311c;
    }

    @Deprecated
    public static void v0(View view, int i6) {
        view.setImportantForAccessibility(i6);
    }

    @Deprecated
    public static boolean w(View view) {
        return view.getFitsSystemWindows();
    }

    private static void w0(View view) {
        if (view.getImportantForAccessibility() == 0) {
            view.setImportantForAccessibility(1);
        }
    }

    @Deprecated
    public static int x(View view) {
        return view.getImportantForAccessibility();
    }

    public static void x0(View view, int i6) {
        k.b(view, i6);
    }

    @SuppressLint({"InlinedApi"})
    public static int y(View view) {
        return k.a(view);
    }

    @Deprecated
    public static void y0(View view, int i6) {
        view.setLabelFor(i6);
    }

    @Deprecated
    public static int z(View view) {
        return view.getLayoutDirection();
    }

    public static void z0(View view, boolean z5) {
        view.setNestedScrollingEnabled(z5);
    }
}
