package p099u0;

import S.l;
import Ta.C1292a;
import Ta.Q;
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
import p071o0.h;
import p071o0.i;
import p071o0.j;

/* JADX INFO: compiled from: ExploreByTouchHelper.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public abstract class a extends C1292a {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final Rect f20165n = new Rect(Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final u0.b.a<h> f20166o = new C0211a();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final p099u0.b.InterfaceC0212b<l<h>, h> f20167p = new b();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final AccessibilityManager f20172h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final View f20173i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private c f20174j;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Rect f20168d = new Rect();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Rect f20169e = new Rect();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Rect f20170f = new Rect();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int[] f20171g = new int[2];

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    int f20175k = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    int f20176l = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f20177m = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: u0.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ExploreByTouchHelper.java */
    class C0211a implements u0.b.a<h> {
        C0211a() {
        }

        @Override // u0.b.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(h hVar, Rect rect) {
            hVar.j(rect);
        }
    }

    /* JADX INFO: compiled from: ExploreByTouchHelper.java */
    class b implements p099u0.b.InterfaceC0212b<l<h>, h> {
        b() {
        }

        @Override // p099u0.b.InterfaceC0212b
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public h a(l<h> lVar, int i5) {
            return lVar.s(i5);
        }

        @Override // p099u0.b.InterfaceC0212b
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public int b(l<h> lVar) {
            return lVar.r();
        }
    }

    /* JADX INFO: compiled from: ExploreByTouchHelper.java */
    private class c extends i {
        c() {
        }

        @Override // p071o0.i
        public h b(int i5) {
            return h.U(a.this.H(i5));
        }

        @Override // p071o0.i
        public h d(int i5) {
            int i6 = i5 == 2 ? a.this.f20175k : a.this.f20176l;
            if (i6 == Integer.MIN_VALUE) {
                return null;
            }
            return b(i6);
        }

        @Override // p071o0.i
        public boolean f(int i5, int i6, Bundle bundle) {
            return a.this.P(i5, i6, bundle);
        }
    }

    public a(View view) {
        if (view == null) {
            throw new IllegalArgumentException("View may not be null");
        }
        this.f20173i = view;
        this.f20172h = (AccessibilityManager) view.getContext().getSystemService("accessibility");
        view.setFocusable(true);
        if (Q.w(view) == 0) {
            Q.v0(view, 1);
        }
    }

    private static Rect D(View view, int i5, Rect rect) {
        int width = view.getWidth();
        int height = view.getHeight();
        if (i5 == 17) {
            rect.set(width, 0, width, height);
            return rect;
        }
        if (i5 == 33) {
            rect.set(0, height, width, height);
            return rect;
        }
        if (i5 == 66) {
            rect.set(-1, 0, -1, height);
            return rect;
        }
        if (i5 != 130) {
            throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
        }
        rect.set(0, -1, width, -1);
        return rect;
    }

    private boolean E(Rect rect) {
        if (rect == null || rect.isEmpty() || this.f20173i.getWindowVisibility() != 0) {
            return false;
        }
        Object parent = this.f20173i.getParent();
        while (parent instanceof View) {
            View view = (View) parent;
            if (view.getAlpha() <= 0.0f || view.getVisibility() != 0) {
                return false;
            }
            parent = view.getParent();
        }
        return parent != null;
    }

    private static int F(int i5) {
        if (i5 == 19) {
            return 33;
        }
        if (i5 != 21) {
            return i5 != 22 ? 130 : 66;
        }
        return 17;
    }

    private boolean G(int i5, Rect rect) {
        h hVar;
        l<h> lVarY = y();
        int i6 = this.f20176l;
        h hVarG = i6 == Integer.MIN_VALUE ? null : lVarY.g(i6);
        if (i5 == 1 || i5 == 2) {
            hVar = (h) p099u0.b.d(lVarY, f20167p, f20166o, hVarG, i5, Q.y(this.f20173i) == 1, false);
        } else {
            if (i5 != 17 && i5 != 33 && i5 != 66 && i5 != 130) {
                throw new IllegalArgumentException("direction must be one of {FOCUS_FORWARD, FOCUS_BACKWARD, FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
            }
            Rect rect2 = new Rect();
            int i7 = this.f20176l;
            if (i7 != Integer.MIN_VALUE) {
                z(i7, rect2);
            } else if (rect != null) {
                rect2.set(rect);
            } else {
                D(this.f20173i, i5, rect2);
            }
            hVar = (h) p099u0.b.c(lVarY, f20167p, f20166o, hVarG, rect2, i5);
        }
        return T(hVar != null ? lVarY.n(lVarY.l(hVar)) : Integer.MIN_VALUE);
    }

    private boolean Q(int i5, int i6, Bundle bundle) {
        if (i6 == 1) {
            return T(i5);
        }
        if (i6 == 2) {
            return o(i5);
        }
        if (i6 != 64) {
            return i6 != 128 ? J(i5, i6, bundle) : n(i5);
        }
        return S(i5);
    }

    private boolean R(int i5, Bundle bundle) {
        return Q.Z(this.f20173i, i5, bundle);
    }

    private boolean S(int i5) {
        int i6;
        if (!this.f20172h.isEnabled() || !this.f20172h.isTouchExplorationEnabled() || (i6 = this.f20175k) == i5) {
            return false;
        }
        if (i6 != Integer.MIN_VALUE) {
            n(i6);
        }
        this.f20175k = i5;
        this.f20173i.invalidate();
        U(i5, 32768);
        return true;
    }

    private void V(int i5) {
        int i6 = this.f20177m;
        if (i6 == i5) {
            return;
        }
        this.f20177m = i5;
        U(i5, 128);
        U(i6, 256);
    }

    private boolean n(int i5) {
        if (this.f20175k != i5) {
            return false;
        }
        this.f20175k = Integer.MIN_VALUE;
        this.f20173i.invalidate();
        U(i5, 65536);
        return true;
    }

    private boolean p() {
        int i5 = this.f20176l;
        return i5 != Integer.MIN_VALUE && J(i5, 16, null);
    }

    private AccessibilityEvent q(int i5, int i6) {
        return i5 != -1 ? r(i5, i6) : s(i6);
    }

    private AccessibilityEvent r(int i5, int i6) {
        AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain(i6);
        h hVarH = H(i5);
        accessibilityEventObtain.getText().add(hVarH.w());
        accessibilityEventObtain.setContentDescription(hVarH.q());
        accessibilityEventObtain.setScrollable(hVarH.N());
        accessibilityEventObtain.setPassword(hVarH.M());
        accessibilityEventObtain.setEnabled(hVarH.G());
        accessibilityEventObtain.setChecked(hVarH.D());
        L(i5, accessibilityEventObtain);
        if (accessibilityEventObtain.getText().isEmpty() && accessibilityEventObtain.getContentDescription() == null) {
            throw new RuntimeException("Callbacks must add text or a content description in populateEventForVirtualViewId()");
        }
        accessibilityEventObtain.setClassName(hVarH.n());
        j.c(accessibilityEventObtain, this.f20173i, i5);
        accessibilityEventObtain.setPackageName(this.f20173i.getContext().getPackageName());
        return accessibilityEventObtain;
    }

    private AccessibilityEvent s(int i5) {
        AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain(i5);
        this.f20173i.onInitializeAccessibilityEvent(accessibilityEventObtain);
        return accessibilityEventObtain;
    }

    private h t(int i5) {
        h hVarS = h.S();
        hVarS.j0(true);
        hVarS.l0(true);
        hVarS.d0("android.view.View");
        Rect rect = f20165n;
        hVarS.Z(rect);
        hVarS.a0(rect);
        hVarS.t0(this.f20173i);
        N(i5, hVarS);
        if (hVarS.w() == null && hVarS.q() == null) {
            throw new RuntimeException("Callbacks must add text or a content description in populateNodeForVirtualViewId()");
        }
        hVarS.j(this.f20169e);
        if (this.f20169e.equals(rect)) {
            throw new RuntimeException("Callbacks must set parent bounds in populateNodeForVirtualViewId()");
        }
        int iH = hVarS.h();
        if ((iH & 64) != 0) {
            throw new RuntimeException("Callbacks must not add ACTION_ACCESSIBILITY_FOCUS in populateNodeForVirtualViewId()");
        }
        if ((iH & 128) != 0) {
            throw new RuntimeException("Callbacks must not add ACTION_CLEAR_ACCESSIBILITY_FOCUS in populateNodeForVirtualViewId()");
        }
        hVarS.r0(this.f20173i.getContext().getPackageName());
        hVarS.z0(this.f20173i, i5);
        if (this.f20175k == i5) {
            hVarS.Y(true);
            hVarS.a(128);
        } else {
            hVarS.Y(false);
            hVarS.a(64);
        }
        boolean z4 = this.f20176l == i5;
        if (z4) {
            hVarS.a(2);
        } else if (hVarS.H()) {
            hVarS.a(1);
        }
        hVarS.m0(z4);
        this.f20173i.getLocationOnScreen(this.f20171g);
        hVarS.k(this.f20168d);
        if (this.f20168d.equals(rect)) {
            hVarS.j(this.f20168d);
            if (hVarS.f19081b != -1) {
                h hVarS2 = h.S();
                for (int i6 = hVarS.f19081b; i6 != -1; i6 = hVarS2.f19081b) {
                    hVarS2.u0(this.f20173i, -1);
                    hVarS2.Z(f20165n);
                    N(i6, hVarS2);
                    hVarS2.j(this.f20169e);
                    Rect rect2 = this.f20168d;
                    Rect rect3 = this.f20169e;
                    rect2.offset(rect3.left, rect3.top);
                }
                hVarS2.W();
            }
            this.f20168d.offset(this.f20171g[0] - this.f20173i.getScrollX(), this.f20171g[1] - this.f20173i.getScrollY());
        }
        if (this.f20173i.getLocalVisibleRect(this.f20170f)) {
            this.f20170f.offset(this.f20171g[0] - this.f20173i.getScrollX(), this.f20171g[1] - this.f20173i.getScrollY());
            if (this.f20168d.intersect(this.f20170f)) {
                hVarS.a0(this.f20168d);
                if (E(this.f20168d)) {
                    hVarS.D0(true);
                }
            }
        }
        return hVarS;
    }

    private h u() {
        h hVarT = h.T(this.f20173i);
        Q.X(this.f20173i, hVarT);
        ArrayList arrayList = new ArrayList();
        C(arrayList);
        if (hVarT.m() > 0 && arrayList.size() > 0) {
            throw new RuntimeException("Views cannot have both real and virtual children");
        }
        int size = arrayList.size();
        for (int i5 = 0; i5 < size; i5++) {
            hVarT.c(this.f20173i, ((Integer) arrayList.get(i5)).intValue());
        }
        return hVarT;
    }

    private l<h> y() {
        ArrayList arrayList = new ArrayList();
        C(arrayList);
        l<h> lVar = new l<>();
        for (int i5 = 0; i5 < arrayList.size(); i5++) {
            lVar.o(arrayList.get(i5).intValue(), t(arrayList.get(i5).intValue()));
        }
        return lVar;
    }

    private void z(int i5, Rect rect) {
        H(i5).j(rect);
    }

    public final int A() {
        return this.f20176l;
    }

    protected abstract int B(float f5, float f6);

    protected abstract void C(List<Integer> list);

    h H(int i5) {
        return i5 == -1 ? u() : t(i5);
    }

    public final void I(boolean z4, int i5, Rect rect) {
        int i6 = this.f20176l;
        if (i6 != Integer.MIN_VALUE) {
            o(i6);
        }
        if (z4) {
            G(i5, rect);
        }
    }

    protected abstract boolean J(int i5, int i6, Bundle bundle);

    protected abstract void M(h hVar);

    protected abstract void N(int i5, h hVar);

    protected abstract void O(int i5, boolean z4);

    boolean P(int i5, int i6, Bundle bundle) {
        return i5 != -1 ? Q(i5, i6, bundle) : R(i6, bundle);
    }

    public final boolean T(int i5) {
        int i6;
        if ((!this.f20173i.isFocused() && !this.f20173i.requestFocus()) || (i6 = this.f20176l) == i5) {
            return false;
        }
        if (i6 != Integer.MIN_VALUE) {
            o(i6);
        }
        if (i5 == Integer.MIN_VALUE) {
            return false;
        }
        this.f20176l = i5;
        O(i5, true);
        U(i5, 8);
        return true;
    }

    public final boolean U(int i5, int i6) {
        ViewParent parent;
        if (i5 == Integer.MIN_VALUE || !this.f20172h.isEnabled() || (parent = this.f20173i.getParent()) == null) {
            return false;
        }
        return parent.requestSendAccessibilityEvent(this.f20173i, q(i5, i6));
    }

    @Override // Ta.C1292a
    public i b(View view) {
        if (this.f20174j == null) {
            this.f20174j = new c();
        }
        return this.f20174j;
    }

    @Override // Ta.C1292a
    public void f(View view, AccessibilityEvent accessibilityEvent) {
        super.f(view, accessibilityEvent);
        K(accessibilityEvent);
    }

    @Override // Ta.C1292a
    public void g(View view, h hVar) {
        super.g(view, hVar);
        M(hVar);
    }

    public final boolean o(int i5) {
        if (this.f20176l != i5) {
            return false;
        }
        this.f20176l = Integer.MIN_VALUE;
        O(i5, false);
        U(i5, 8);
        return true;
    }

    public final boolean v(MotionEvent motionEvent) {
        if (this.f20172h.isEnabled() && this.f20172h.isTouchExplorationEnabled()) {
            int action = motionEvent.getAction();
            if (action != 7 && action != 9) {
                if (action != 10 || this.f20177m == Integer.MIN_VALUE) {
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
        int i5 = 0;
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
                                boolean z4 = false;
                                while (i5 < repeatCount && G(iF, null)) {
                                    i5++;
                                    z4 = true;
                                }
                                return z4;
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
        return this.f20175k;
    }

    protected void K(AccessibilityEvent accessibilityEvent) {
    }

    protected void L(int i5, AccessibilityEvent accessibilityEvent) {
    }
}
