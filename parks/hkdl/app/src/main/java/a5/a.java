package a5;

import android.graphics.Rect;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import androidx.collection.m1;
import androidx.core.view.q0;
import java.util.ArrayList;
import java.util.List;
import u4.j;
import u4.k;
import u4.l;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public abstract class a extends androidx.core.view.a {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final Rect f549k = new Rect(Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final a5.b.a<j> f550l = new C0004a();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final a5.b.InterfaceC0005b<m1<j>, j> f551m = new b();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final AccessibilityManager f556e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final View f557f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private c f558g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Rect f552a = new Rect();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Rect f553b = new Rect();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Rect f554c = new Rect();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int[] f555d = new int[2];

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    int f559h = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    int f560i = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f561j = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: a5.a$a, reason: collision with other inner class name */
    class C0004a implements a5.b.a<j> {
        C0004a() {
        }

        @Override // a5.b.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(j jVar, Rect rect) {
            jVar.k(rect);
        }
    }

    class b implements a5.b.InterfaceC0005b<m1<j>, j> {
        b() {
        }

        @Override // a5.b.InterfaceC0005b
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public j a(m1<j> m1Var, int i6) {
            return m1Var.r(i6);
        }

        @Override // a5.b.InterfaceC0005b
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public int b(m1<j> m1Var) {
            return m1Var.p();
        }
    }

    private class c extends k {
        c() {
        }

        @Override // u4.k
        public j b(int i6) {
            return j.c0(a.this.w(i6));
        }

        @Override // u4.k
        public j d(int i6) {
            int i7 = i6 == 2 ? a.this.f559h : a.this.f560i;
            if (i7 == Integer.MIN_VALUE) {
                return null;
            }
            return b(i7);
        }

        @Override // u4.k
        public boolean f(int i6, int i7, Bundle bundle) {
            return a.this.E(i6, i7, bundle);
        }
    }

    public a(View view) {
        if (view == null) {
            throw new IllegalArgumentException("View may not be null");
        }
        this.f557f = view;
        this.f556e = (AccessibilityManager) view.getContext().getSystemService("accessibility");
        view.setFocusable(true);
        if (q0.w(view) == 0) {
            q0.t0(view, 1);
        }
    }

    private boolean F(int i6, int i7, Bundle bundle) {
        if (i7 == 1) {
            return I(i6);
        }
        if (i7 == 2) {
            return b(i6);
        }
        if (i7 != 64) {
            return i7 != 128 ? y(i6, i7, bundle) : a(i6);
        }
        return H(i6);
    }

    private boolean G(int i6, Bundle bundle) {
        return q0.a0(this.f557f, i6, bundle);
    }

    private boolean H(int i6) {
        int i7;
        if (!this.f556e.isEnabled() || !this.f556e.isTouchExplorationEnabled() || (i7 = this.f559h) == i6) {
            return false;
        }
        if (i7 != Integer.MIN_VALUE) {
            a(i7);
        }
        this.f559h = i6;
        this.f557f.invalidate();
        J(i6, 32768);
        return true;
    }

    private void K(int i6) {
        int i7 = this.f561j;
        if (i7 == i6) {
            return;
        }
        this.f561j = i6;
        J(i6, 128);
        J(i7, 256);
    }

    private boolean a(int i6) {
        if (this.f559h != i6) {
            return false;
        }
        this.f559h = Integer.MIN_VALUE;
        this.f557f.invalidate();
        J(i6, 65536);
        return true;
    }

    private boolean c() {
        int i6 = this.f560i;
        return i6 != Integer.MIN_VALUE && y(i6, 16, null);
    }

    private AccessibilityEvent d(int i6, int i7) {
        return i6 != -1 ? e(i6, i7) : f(i7);
    }

    private AccessibilityEvent e(int i6, int i7) {
        AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain(i7);
        j jVarW = w(i6);
        accessibilityEventObtain.getText().add(jVarW.D());
        accessibilityEventObtain.setContentDescription(jVarW.t());
        accessibilityEventObtain.setScrollable(jVarW.V());
        accessibilityEventObtain.setPassword(jVarW.U());
        accessibilityEventObtain.setEnabled(jVarW.N());
        accessibilityEventObtain.setChecked(jVarW.K());
        A(i6, accessibilityEventObtain);
        if (accessibilityEventObtain.getText().isEmpty() && accessibilityEventObtain.getContentDescription() == null) {
            throw new RuntimeException("Callbacks must add text or a content description in populateEventForVirtualViewId()");
        }
        accessibilityEventObtain.setClassName(jVarW.q());
        l.c(accessibilityEventObtain, this.f557f, i6);
        accessibilityEventObtain.setPackageName(this.f557f.getContext().getPackageName());
        return accessibilityEventObtain;
    }

    private AccessibilityEvent f(int i6) {
        AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain(i6);
        this.f557f.onInitializeAccessibilityEvent(accessibilityEventObtain);
        return accessibilityEventObtain;
    }

    private j g(int i6) {
        j jVarA0 = j.a0();
        jVarA0.x0(true);
        jVarA0.z0(true);
        jVarA0.o0("android.view.View");
        Rect rect = f549k;
        jVarA0.k0(rect);
        jVarA0.l0(rect);
        jVarA0.M0(this.f557f);
        C(i6, jVarA0);
        if (jVarA0.D() == null && jVarA0.t() == null) {
            throw new RuntimeException("Callbacks must add text or a content description in populateNodeForVirtualViewId()");
        }
        jVarA0.k(this.f553b);
        if (this.f553b.equals(rect)) {
            throw new RuntimeException("Callbacks must set parent bounds in populateNodeForVirtualViewId()");
        }
        int i7 = jVarA0.i();
        if ((i7 & 64) != 0) {
            throw new RuntimeException("Callbacks must not add ACTION_ACCESSIBILITY_FOCUS in populateNodeForVirtualViewId()");
        }
        if ((i7 & 128) != 0) {
            throw new RuntimeException("Callbacks must not add ACTION_CLEAR_ACCESSIBILITY_FOCUS in populateNodeForVirtualViewId()");
        }
        jVarA0.K0(this.f557f.getContext().getPackageName());
        jVarA0.V0(this.f557f, i6);
        if (this.f559h == i6) {
            jVarA0.h0(true);
            jVarA0.a(128);
        } else {
            jVarA0.h0(false);
            jVarA0.a(64);
        }
        boolean z6 = this.f560i == i6;
        if (z6) {
            jVarA0.a(2);
        } else if (jVarA0.P()) {
            jVarA0.a(1);
        }
        jVarA0.A0(z6);
        this.f557f.getLocationOnScreen(this.f555d);
        jVarA0.l(this.f552a);
        if (this.f552a.equals(rect)) {
            jVarA0.k(this.f552a);
            if (jVarA0.f22198b != -1) {
                j jVarA1 = j.a0();
                for (int i8 = jVarA0.f22198b; i8 != -1; i8 = jVarA1.f22198b) {
                    jVarA1.N0(this.f557f, -1);
                    jVarA1.k0(f549k);
                    C(i8, jVarA1);
                    jVarA1.k(this.f553b);
                    Rect rect2 = this.f552a;
                    Rect rect3 = this.f553b;
                    rect2.offset(rect3.left, rect3.top);
                }
                jVarA1.e0();
            }
            this.f552a.offset(this.f555d[0] - this.f557f.getScrollX(), this.f555d[1] - this.f557f.getScrollY());
        }
        if (this.f557f.getLocalVisibleRect(this.f554c)) {
            this.f554c.offset(this.f555d[0] - this.f557f.getScrollX(), this.f555d[1] - this.f557f.getScrollY());
            if (this.f552a.intersect(this.f554c)) {
                jVarA0.l0(this.f552a);
                if (t(this.f552a)) {
                    jVarA0.e1(true);
                }
            }
        }
        return jVarA0;
    }

    private j h() {
        j jVarB0 = j.b0(this.f557f);
        q0.Y(this.f557f, jVarB0);
        ArrayList arrayList = new ArrayList();
        p(arrayList);
        if (jVarB0.p() > 0 && arrayList.size() > 0) {
            throw new RuntimeException("Views cannot have both real and virtual children");
        }
        int size = arrayList.size();
        for (int i6 = 0; i6 < size; i6++) {
            jVarB0.d(this.f557f, ((Integer) arrayList.get(i6)).intValue());
        }
        return jVarB0;
    }

    private m1<j> l() {
        ArrayList arrayList = new ArrayList();
        p(arrayList);
        m1<j> m1Var = new m1<>();
        for (int i6 = 0; i6 < arrayList.size(); i6++) {
            m1Var.m(arrayList.get(i6).intValue(), g(arrayList.get(i6).intValue()));
        }
        return m1Var;
    }

    private void m(int i6, Rect rect) {
        w(i6).k(rect);
    }

    private static Rect q(View view, int i6, Rect rect) {
        int width = view.getWidth();
        int height = view.getHeight();
        if (i6 == 17) {
            rect.set(width, 0, width, height);
            return rect;
        }
        if (i6 == 33) {
            rect.set(0, height, width, height);
            return rect;
        }
        if (i6 == 66) {
            rect.set(-1, 0, -1, height);
            return rect;
        }
        if (i6 != 130) {
            throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
        }
        rect.set(0, -1, width, -1);
        return rect;
    }

    private boolean t(Rect rect) {
        if (rect == null || rect.isEmpty() || this.f557f.getWindowVisibility() != 0) {
            return false;
        }
        Object parent = this.f557f.getParent();
        while (parent instanceof View) {
            View view = (View) parent;
            if (view.getAlpha() <= 0.0f || view.getVisibility() != 0) {
                return false;
            }
            parent = view.getParent();
        }
        return parent != null;
    }

    private static int u(int i6) {
        if (i6 == 19) {
            return 33;
        }
        if (i6 != 21) {
            return i6 != 22 ? 130 : 66;
        }
        return 17;
    }

    private boolean v(int i6, Rect rect) {
        j jVar;
        m1<j> m1VarL = l();
        int i7 = this.f560i;
        j jVarE = i7 == Integer.MIN_VALUE ? null : m1VarL.e(i7);
        if (i6 == 1 || i6 == 2) {
            jVar = (j) a5.b.d(m1VarL, f551m, f550l, jVarE, i6, q0.y(this.f557f) == 1, false);
        } else {
            if (i6 != 17 && i6 != 33 && i6 != 66 && i6 != 130) {
                throw new IllegalArgumentException("direction must be one of {FOCUS_FORWARD, FOCUS_BACKWARD, FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
            }
            Rect rect2 = new Rect();
            int i8 = this.f560i;
            if (i8 != Integer.MIN_VALUE) {
                m(i8, rect2);
            } else if (rect != null) {
                rect2.set(rect);
            } else {
                q(this.f557f, i6, rect2);
            }
            jVar = (j) a5.b.c(m1VarL, f551m, f550l, jVarE, rect2, i6);
        }
        return I(jVar != null ? m1VarL.l(m1VarL.j(jVar)) : Integer.MIN_VALUE);
    }

    protected void A(int i6, AccessibilityEvent accessibilityEvent) {
    }

    protected void B(j jVar) {
    }

    protected abstract void C(int i6, j jVar);

    protected void D(int i6, boolean z6) {
    }

    boolean E(int i6, int i7, Bundle bundle) {
        return i6 != -1 ? F(i6, i7, bundle) : G(i7, bundle);
    }

    public final boolean I(int i6) {
        int i7;
        if ((!this.f557f.isFocused() && !this.f557f.requestFocus()) || (i7 = this.f560i) == i6) {
            return false;
        }
        if (i7 != Integer.MIN_VALUE) {
            b(i7);
        }
        if (i6 == Integer.MIN_VALUE) {
            return false;
        }
        this.f560i = i6;
        D(i6, true);
        J(i6, 8);
        return true;
    }

    public final boolean J(int i6, int i7) {
        ViewParent parent;
        if (i6 == Integer.MIN_VALUE || !this.f556e.isEnabled() || (parent = this.f557f.getParent()) == null) {
            return false;
        }
        return parent.requestSendAccessibilityEvent(this.f557f, d(i6, i7));
    }

    public final boolean b(int i6) {
        if (this.f560i != i6) {
            return false;
        }
        this.f560i = Integer.MIN_VALUE;
        D(i6, false);
        J(i6, 8);
        return true;
    }

    @Override // androidx.core.view.a
    public k getAccessibilityNodeProvider(View view) {
        if (this.f558g == null) {
            this.f558g = new c();
        }
        return this.f558g;
    }

    public final boolean i(MotionEvent motionEvent) {
        if (this.f556e.isEnabled() && this.f556e.isTouchExplorationEnabled()) {
            int action = motionEvent.getAction();
            if (action != 7 && action != 9) {
                if (action != 10 || this.f561j == Integer.MIN_VALUE) {
                    return false;
                }
                K(Integer.MIN_VALUE);
                return true;
            }
            int iO = o(motionEvent.getX(), motionEvent.getY());
            K(iO);
            if (iO != Integer.MIN_VALUE) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:18:0x0036  */
    public final boolean j(KeyEvent keyEvent) {
        int i6 = 0;
        if (keyEvent.getAction() != 1) {
            int keyCode = keyEvent.getKeyCode();
            if (keyCode != 61) {
                if (keyCode != 66) {
                    switch (keyCode) {
                        case 19:
                        case 20:
                        case 21:
                        case 22:
                            if (keyEvent.hasNoModifiers()) {
                                int iU = u(keyCode);
                                int repeatCount = keyEvent.getRepeatCount() + 1;
                                boolean z6 = false;
                                while (i6 < repeatCount && v(iU, null)) {
                                    i6++;
                                    z6 = true;
                                }
                                return z6;
                            }
                            break;
                        case 23:
                            if (keyEvent.hasNoModifiers() && keyEvent.getRepeatCount() == 0) {
                                c();
                                return true;
                            }
                            break;
                    }
                } else if (keyEvent.hasNoModifiers()) {
                    c();
                    return true;
                }
            } else {
                if (keyEvent.hasNoModifiers()) {
                    return v(2, null);
                }
                if (keyEvent.hasModifiers(1)) {
                    return v(1, null);
                }
            }
        }
        return false;
    }

    public final int k() {
        return this.f559h;
    }

    public final int n() {
        return this.f560i;
    }

    protected abstract int o(float f6, float f7);

    @Override // androidx.core.view.a
    public void onInitializeAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(view, accessibilityEvent);
        z(accessibilityEvent);
    }

    @Override // androidx.core.view.a
    public void onInitializeAccessibilityNodeInfo(View view, j jVar) {
        super.onInitializeAccessibilityNodeInfo(view, jVar);
        B(jVar);
    }

    protected abstract void p(List<Integer> list);

    public final void r(int i6) {
        s(i6, 0);
    }

    public final void s(int i6, int i7) {
        ViewParent parent;
        if (i6 == Integer.MIN_VALUE || !this.f556e.isEnabled() || (parent = this.f557f.getParent()) == null) {
            return;
        }
        AccessibilityEvent accessibilityEventD = d(i6, 2048);
        u4.b.c(accessibilityEventD, i7);
        parent.requestSendAccessibilityEvent(this.f557f, accessibilityEventD);
    }

    j w(int i6) {
        return i6 == -1 ? h() : g(i6);
    }

    public final void x(boolean z6, int i6, Rect rect) {
        int i7 = this.f560i;
        if (i7 != Integer.MIN_VALUE) {
            b(i7);
        }
        if (z6) {
            v(i6, rect);
        }
    }

    protected abstract boolean y(int i6, int i7, Bundle bundle);

    protected void z(AccessibilityEvent accessibilityEvent) {
    }
}
