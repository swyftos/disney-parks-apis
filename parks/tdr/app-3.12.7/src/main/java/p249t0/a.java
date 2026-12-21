package p249t0;

import S.l;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import java.util.ArrayList;
import java.util.List;
import p159m0.C4506a;
import p159m0.Q;
import p172n0.h;
import p172n0.i;
import p172n0.j;

/* JADX INFO: compiled from: ExploreByTouchHelper.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public abstract class a extends C4506a {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final Rect f51717n = new Rect(Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final t0.b.a<h> f51718o = new C0491a();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final p249t0.b.InterfaceC0492b<l<h>, h> f51719p = new b();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final AccessibilityManager f51724h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final View f51725i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private c f51726j;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Rect f51720d = new Rect();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Rect f51721e = new Rect();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Rect f51722f = new Rect();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int[] f51723g = new int[2];

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    int f51727k = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    int f51728l = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f51729m = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: t0.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ExploreByTouchHelper.java */
    class C0491a implements t0.b.a<h> {
        C0491a() {
        }

        @Override // t0.b.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(h hVar, Rect rect) {
            hVar.j(rect);
        }
    }

    /* JADX INFO: compiled from: ExploreByTouchHelper.java */
    class b implements p249t0.b.InterfaceC0492b<l<h>, h> {
        b() {
        }

        @Override // p249t0.b.InterfaceC0492b
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public h a(l<h> lVar, int i10) {
            return lVar.s(i10);
        }

        @Override // p249t0.b.InterfaceC0492b
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public int b(l<h> lVar) {
            return lVar.r();
        }
    }

    /* JADX INFO: compiled from: ExploreByTouchHelper.java */
    private class c extends i {
        c() {
        }

        @Override // p172n0.i
        public h b(int i10) {
            return h.U(a.this.H(i10));
        }

        @Override // p172n0.i
        public h d(int i10) {
            int i11 = i10 == 2 ? a.this.f51727k : a.this.f51728l;
            if (i11 == Integer.MIN_VALUE) {
                return null;
            }
            return b(i11);
        }

        @Override // p172n0.i
        public boolean f(int i10, int i11, Bundle bundle) {
            return a.this.P(i10, i11, bundle);
        }
    }

    public a(View view) {
        if (view == null) {
            throw new IllegalArgumentException("View may not be null");
        }
        this.f51725i = view;
        this.f51724h = (AccessibilityManager) view.getContext().getSystemService("accessibility");
        view.setFocusable(true);
        if (Q.w(view) == 0) {
            Q.v0(view, 1);
        }
    }

    private static Rect D(View view, int i10, Rect rect) {
        int width = view.getWidth();
        int height = view.getHeight();
        if (i10 == 17) {
            rect.set(width, 0, width, height);
            return rect;
        }
        if (i10 == 33) {
            rect.set(0, height, width, height);
            return rect;
        }
        if (i10 == 66) {
            rect.set(-1, 0, -1, height);
            return rect;
        }
        if (i10 != 130) {
            throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
        }
        rect.set(0, -1, width, -1);
        return rect;
    }

    private boolean E(Rect rect) {
        if (rect == null || rect.isEmpty() || this.f51725i.getWindowVisibility() != 0) {
            return false;
        }
        Object parent = this.f51725i.getParent();
        while (parent instanceof View) {
            View view = (View) parent;
            if (view.getAlpha() <= 0.0f || view.getVisibility() != 0) {
                return false;
            }
            parent = view.getParent();
        }
        return parent != null;
    }

    private static int F(int i10) {
        if (i10 == 19) {
            return 33;
        }
        if (i10 != 21) {
            return i10 != 22 ? 130 : 66;
        }
        return 17;
    }

    private boolean G(int i10, Rect rect) {
        h hVar;
        l<h> lVarY = y();
        int i11 = this.f51728l;
        h hVarG = i11 == Integer.MIN_VALUE ? null : lVarY.g(i11);
        if (i10 == 1 || i10 == 2) {
            hVar = (h) p249t0.b.d(lVarY, f51719p, f51718o, hVarG, i10, Q.y(this.f51725i) == 1, false);
        } else {
            if (i10 != 17 && i10 != 33 && i10 != 66 && i10 != 130) {
                throw new IllegalArgumentException("direction must be one of {FOCUS_FORWARD, FOCUS_BACKWARD, FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
            }
            Rect rect2 = new Rect();
            int i12 = this.f51728l;
            if (i12 != Integer.MIN_VALUE) {
                z(i12, rect2);
            } else if (rect != null) {
                rect2.set(rect);
            } else {
                D(this.f51725i, i10, rect2);
            }
            hVar = (h) p249t0.b.c(lVarY, f51719p, f51718o, hVarG, rect2, i10);
        }
        return T(hVar != null ? lVarY.n(lVarY.l(hVar)) : Integer.MIN_VALUE);
    }

    private boolean Q(int i10, int i11, Bundle bundle) {
        if (i11 == 1) {
            return T(i10);
        }
        if (i11 == 2) {
            return o(i10);
        }
        if (i11 != 64) {
            return i11 != 128 ? J(i10, i11, bundle) : n(i10);
        }
        return S(i10);
    }

    private boolean R(int i10, Bundle bundle) {
        return Q.Z(this.f51725i, i10, bundle);
    }

    private boolean S(int i10) {
        int i11;
        if (!this.f51724h.isEnabled() || !this.f51724h.isTouchExplorationEnabled() || (i11 = this.f51727k) == i10) {
            return false;
        }
        if (i11 != Integer.MIN_VALUE) {
            n(i11);
        }
        this.f51727k = i10;
        this.f51725i.invalidate();
        U(i10, 32768);
        return true;
    }

    private void V(int i10) {
        int i11 = this.f51729m;
        if (i11 == i10) {
            return;
        }
        this.f51729m = i10;
        U(i10, 128);
        U(i11, 256);
    }

    private boolean n(int i10) {
        if (this.f51727k != i10) {
            return false;
        }
        this.f51727k = Integer.MIN_VALUE;
        this.f51725i.invalidate();
        U(i10, 65536);
        return true;
    }

    private boolean p() {
        int i10 = this.f51728l;
        return i10 != Integer.MIN_VALUE && J(i10, 16, null);
    }

    private AccessibilityEvent q(int i10, int i11) {
        return i10 != -1 ? r(i10, i11) : s(i11);
    }

    private AccessibilityEvent r(int i10, int i11) {
        AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain(i11);
        h hVarH = H(i10);
        accessibilityEventObtain.getText().add(hVarH.w());
        accessibilityEventObtain.setContentDescription(hVarH.q());
        accessibilityEventObtain.setScrollable(hVarH.N());
        accessibilityEventObtain.setPassword(hVarH.M());
        accessibilityEventObtain.setEnabled(hVarH.G());
        accessibilityEventObtain.setChecked(hVarH.D());
        L(i10, accessibilityEventObtain);
        if (accessibilityEventObtain.getText().isEmpty() && accessibilityEventObtain.getContentDescription() == null) {
            throw new RuntimeException("Callbacks must add text or a content description in populateEventForVirtualViewId()");
        }
        accessibilityEventObtain.setClassName(hVarH.n());
        j.c(accessibilityEventObtain, this.f51725i, i10);
        accessibilityEventObtain.setPackageName(this.f51725i.getContext().getPackageName());
        return accessibilityEventObtain;
    }

    private AccessibilityEvent s(int i10) {
        AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain(i10);
        this.f51725i.onInitializeAccessibilityEvent(accessibilityEventObtain);
        return accessibilityEventObtain;
    }

    private h t(int i10) {
        h hVarS = h.S();
        hVarS.j0(true);
        hVarS.l0(true);
        hVarS.d0("android.view.View");
        Rect rect = f51717n;
        hVarS.Z(rect);
        hVarS.a0(rect);
        hVarS.t0(this.f51725i);
        N(i10, hVarS);
        if (hVarS.w() == null && hVarS.q() == null) {
            throw new RuntimeException("Callbacks must add text or a content description in populateNodeForVirtualViewId()");
        }
        hVarS.j(this.f51721e);
        if (this.f51721e.equals(rect)) {
            throw new RuntimeException("Callbacks must set parent bounds in populateNodeForVirtualViewId()");
        }
        int iH = hVarS.h();
        if ((iH & 64) != 0) {
            throw new RuntimeException("Callbacks must not add ACTION_ACCESSIBILITY_FOCUS in populateNodeForVirtualViewId()");
        }
        if ((iH & 128) != 0) {
            throw new RuntimeException("Callbacks must not add ACTION_CLEAR_ACCESSIBILITY_FOCUS in populateNodeForVirtualViewId()");
        }
        hVarS.r0(this.f51725i.getContext().getPackageName());
        hVarS.z0(this.f51725i, i10);
        if (this.f51727k == i10) {
            hVarS.Y(true);
            hVarS.a(128);
        } else {
            hVarS.Y(false);
            hVarS.a(64);
        }
        boolean z10 = this.f51728l == i10;
        if (z10) {
            hVarS.a(2);
        } else if (hVarS.H()) {
            hVarS.a(1);
        }
        hVarS.m0(z10);
        this.f51725i.getLocationOnScreen(this.f51723g);
        hVarS.k(this.f51720d);
        if (this.f51720d.equals(rect)) {
            hVarS.j(this.f51720d);
            if (hVarS.f48675b != -1) {
                h hVarS2 = h.S();
                for (int i11 = hVarS.f48675b; i11 != -1; i11 = hVarS2.f48675b) {
                    hVarS2.u0(this.f51725i, -1);
                    hVarS2.Z(f51717n);
                    N(i11, hVarS2);
                    hVarS2.j(this.f51721e);
                    Rect rect2 = this.f51720d;
                    Rect rect3 = this.f51721e;
                    rect2.offset(rect3.left, rect3.top);
                }
                hVarS2.W();
            }
            this.f51720d.offset(this.f51723g[0] - this.f51725i.getScrollX(), this.f51723g[1] - this.f51725i.getScrollY());
        }
        if (this.f51725i.getLocalVisibleRect(this.f51722f)) {
            this.f51722f.offset(this.f51723g[0] - this.f51725i.getScrollX(), this.f51723g[1] - this.f51725i.getScrollY());
            if (this.f51720d.intersect(this.f51722f)) {
                hVarS.a0(this.f51720d);
                if (E(this.f51720d)) {
                    hVarS.D0(true);
                }
            }
        }
        return hVarS;
    }

    private h u() {
        h hVarT = h.T(this.f51725i);
        Q.X(this.f51725i, hVarT);
        ArrayList arrayList = new ArrayList();
        C(arrayList);
        if (hVarT.m() > 0 && arrayList.size() > 0) {
            throw new RuntimeException("Views cannot have both real and virtual children");
        }
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            hVarT.c(this.f51725i, ((Integer) arrayList.get(i10)).intValue());
        }
        return hVarT;
    }

    private l<h> y() {
        ArrayList arrayList = new ArrayList();
        C(arrayList);
        l<h> lVar = new l<>();
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            lVar.o(arrayList.get(i10).intValue(), t(arrayList.get(i10).intValue()));
        }
        return lVar;
    }

    private void z(int i10, Rect rect) {
        H(i10).j(rect);
    }

    public final int A() {
        return this.f51728l;
    }

    protected abstract int B(float f10, float f11);

    protected abstract void C(List<Integer> list);

    h H(int i10) {
        return i10 == -1 ? u() : t(i10);
    }

    public final void I(boolean z10, int i10, Rect rect) {
        int i11 = this.f51728l;
        if (i11 != Integer.MIN_VALUE) {
            o(i11);
        }
        if (z10) {
            G(i10, rect);
        }
    }

    protected abstract boolean J(int i10, int i11, Bundle bundle);

    protected abstract void M(h hVar);

    protected abstract void N(int i10, h hVar);

    protected abstract void O(int i10, boolean z10);

    boolean P(int i10, int i11, Bundle bundle) {
        return i10 != -1 ? Q(i10, i11, bundle) : R(i11, bundle);
    }

    public final boolean T(int i10) {
        int i11;
        if ((!this.f51725i.isFocused() && !this.f51725i.requestFocus()) || (i11 = this.f51728l) == i10) {
            return false;
        }
        if (i11 != Integer.MIN_VALUE) {
            o(i11);
        }
        if (i10 == Integer.MIN_VALUE) {
            return false;
        }
        this.f51728l = i10;
        O(i10, true);
        U(i10, 8);
        return true;
    }

    public final boolean U(int i10, int i11) {
        ViewParent parent;
        if (i10 == Integer.MIN_VALUE || !this.f51724h.isEnabled() || (parent = this.f51725i.getParent()) == null) {
            return false;
        }
        return parent.requestSendAccessibilityEvent(this.f51725i, q(i10, i11));
    }

    @Override // p159m0.C4506a
    public i b(View view) {
        if (this.f51726j == null) {
            this.f51726j = new c();
        }
        return this.f51726j;
    }

    @Override // p159m0.C4506a
    public void f(View view, AccessibilityEvent accessibilityEvent) {
        super.f(view, accessibilityEvent);
        K(accessibilityEvent);
    }

    @Override // p159m0.C4506a
    public void g(View view, h hVar) {
        super.g(view, hVar);
        M(hVar);
    }

    public final boolean o(int i10) {
        if (this.f51728l != i10) {
            return false;
        }
        this.f51728l = Integer.MIN_VALUE;
        O(i10, false);
        U(i10, 8);
        return true;
    }

    public final boolean v(MotionEvent motionEvent) {
        if (this.f51724h.isEnabled() && this.f51724h.isTouchExplorationEnabled()) {
            int action = motionEvent.getAction();
            if (action != 7 && action != 9) {
                if (action != 10 || this.f51729m == Integer.MIN_VALUE) {
                    return false;
                }
                V(Integer.MIN_VALUE);
                return true;
            }
            int iB = B(motionEvent.getX(), motionEvent.getY());
            V(iB);
            if (iB != Integer.MIN_VALUE) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:18:0x0036  */
    public final boolean w(KeyEvent keyEvent) {
        int i10 = 0;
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
                                int iF = F(keyCode);
                                int repeatCount = keyEvent.getRepeatCount() + 1;
                                boolean z10 = false;
                                while (i10 < repeatCount && G(iF, null)) {
                                    i10++;
                                    z10 = true;
                                }
                                return z10;
                            }
                            break;
                        case 23:
                            if (keyEvent.hasNoModifiers() && keyEvent.getRepeatCount() == 0) {
                                p();
                                return true;
                            }
                            break;
                    }
                } else if (keyEvent.hasNoModifiers()) {
                    p();
                    return true;
                }
            } else {
                if (keyEvent.hasNoModifiers()) {
                    return G(2, null);
                }
                if (keyEvent.hasModifiers(1)) {
                    return G(1, null);
                }
            }
        }
        return false;
    }

    public final int x() {
        return this.f51727k;
    }

    protected void K(AccessibilityEvent accessibilityEvent) {
    }

    protected void L(int i10, AccessibilityEvent accessibilityEvent) {
    }
}
