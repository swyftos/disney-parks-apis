package androidx.customview.widget;

import android.graphics.Rect;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import androidx.collection.m1;
import androidx.core.view.r0;
import java.util.ArrayList;
import java.util.List;
import y4.j;
import y4.k;
import y4.l;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
public abstract class a extends androidx.core.view.a {
    private static final String DEFAULT_CLASS_NAME = "android.view.View";
    public static final int HOST_ID = -1;
    public static final int INVALID_ID = Integer.MIN_VALUE;
    private static final Rect INVALID_PARENT_BOUNDS = new Rect(Integer.MAX_VALUE, Integer.MAX_VALUE, INVALID_ID, INVALID_ID);
    private static final androidx.customview.widget.b.a<j> NODE_ADAPTER = new C0096a();
    private static final androidx.customview.widget.b.InterfaceC0097b<m1<j>, j> SPARSE_VALUES_ADAPTER = new b();
    private final View mHost;
    private final AccessibilityManager mManager;
    private c mNodeProvider;
    private final Rect mTempScreenRect = new Rect();
    private final Rect mTempParentRect = new Rect();
    private final Rect mTempVisibleRect = new Rect();
    private final int[] mTempGlobalRect = new int[2];
    int mAccessibilityFocusedVirtualViewId = INVALID_ID;
    int mKeyboardFocusedVirtualViewId = INVALID_ID;
    private int mHoveredVirtualViewId = INVALID_ID;

    /* JADX INFO: renamed from: androidx.customview.widget.a$a, reason: collision with other inner class name */
    class C0096a implements androidx.customview.widget.b.a<j> {
        C0096a() {
        }

        @Override // androidx.customview.widget.b.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(j jVar, Rect rect) {
            jVar.k(rect);
        }
    }

    class b implements androidx.customview.widget.b.InterfaceC0097b<m1<j>, j> {
        b() {
        }

        @Override // androidx.customview.widget.b.InterfaceC0097b
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public j a(m1<j> m1Var, int i6) {
            return m1Var.p(i6);
        }

        @Override // androidx.customview.widget.b.InterfaceC0097b
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public int b(m1<j> m1Var) {
            return m1Var.o();
        }
    }

    private class c extends k {
        c() {
        }

        @Override // y4.k
        public j b(int i6) {
            return j.e0(a.this.obtainAccessibilityNodeInfo(i6));
        }

        @Override // y4.k
        public j d(int i6) {
            int i7 = i6 == 2 ? a.this.mAccessibilityFocusedVirtualViewId : a.this.mKeyboardFocusedVirtualViewId;
            if (i7 == Integer.MIN_VALUE) {
                return null;
            }
            return b(i7);
        }

        @Override // y4.k
        public boolean f(int i6, int i7, Bundle bundle) {
            return a.this.performAction(i6, i7, bundle);
        }
    }

    public a(View view) {
        if (view == null) {
            throw new IllegalArgumentException("View may not be null");
        }
        this.mHost = view;
        this.mManager = (AccessibilityManager) view.getContext().getSystemService("accessibility");
        view.setFocusable(true);
        if (r0.x(view) == 0) {
            r0.v0(view, 1);
        }
    }

    private boolean clearAccessibilityFocus(int i6) {
        if (this.mAccessibilityFocusedVirtualViewId != i6) {
            return false;
        }
        this.mAccessibilityFocusedVirtualViewId = INVALID_ID;
        this.mHost.invalidate();
        sendEventForVirtualView(i6, 65536);
        return true;
    }

    private boolean clickKeyboardFocusedVirtualView() {
        int i6 = this.mKeyboardFocusedVirtualViewId;
        return i6 != Integer.MIN_VALUE && onPerformActionForVirtualView(i6, 16, null);
    }

    private AccessibilityEvent createEvent(int i6, int i7) {
        return i6 != -1 ? createEventForChild(i6, i7) : createEventForHost(i7);
    }

    private AccessibilityEvent createEventForChild(int i6, int i7) {
        AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain(i7);
        j jVarObtainAccessibilityNodeInfo = obtainAccessibilityNodeInfo(i6);
        accessibilityEventObtain.getText().add(jVarObtainAccessibilityNodeInfo.E());
        accessibilityEventObtain.setContentDescription(jVarObtainAccessibilityNodeInfo.u());
        accessibilityEventObtain.setScrollable(jVarObtainAccessibilityNodeInfo.X());
        accessibilityEventObtain.setPassword(jVarObtainAccessibilityNodeInfo.W());
        accessibilityEventObtain.setEnabled(jVarObtainAccessibilityNodeInfo.P());
        accessibilityEventObtain.setChecked(jVarObtainAccessibilityNodeInfo.M());
        onPopulateEventForVirtualView(i6, accessibilityEventObtain);
        if (accessibilityEventObtain.getText().isEmpty() && accessibilityEventObtain.getContentDescription() == null) {
            throw new RuntimeException("Callbacks must add text or a content description in populateEventForVirtualViewId()");
        }
        accessibilityEventObtain.setClassName(jVarObtainAccessibilityNodeInfo.q());
        l.e(accessibilityEventObtain, this.mHost, i6);
        accessibilityEventObtain.setPackageName(this.mHost.getContext().getPackageName());
        return accessibilityEventObtain;
    }

    private AccessibilityEvent createEventForHost(int i6) {
        AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain(i6);
        this.mHost.onInitializeAccessibilityEvent(accessibilityEventObtain);
        return accessibilityEventObtain;
    }

    private j createNodeForChild(int i6) {
        j jVarC0 = j.c0();
        jVarC0.z0(true);
        jVarC0.B0(true);
        jVarC0.q0(DEFAULT_CLASS_NAME);
        Rect rect = INVALID_PARENT_BOUNDS;
        jVarC0.m0(rect);
        jVarC0.n0(rect);
        jVarC0.O0(this.mHost);
        onPopulateNodeForVirtualView(i6, jVarC0);
        if (jVarC0.E() == null && jVarC0.u() == null) {
            throw new RuntimeException("Callbacks must add text or a content description in populateNodeForVirtualViewId()");
        }
        jVarC0.k(this.mTempParentRect);
        if (this.mTempParentRect.equals(rect)) {
            throw new RuntimeException("Callbacks must set parent bounds in populateNodeForVirtualViewId()");
        }
        int i7 = jVarC0.i();
        if ((i7 & 64) != 0) {
            throw new RuntimeException("Callbacks must not add ACTION_ACCESSIBILITY_FOCUS in populateNodeForVirtualViewId()");
        }
        if ((i7 & 128) != 0) {
            throw new RuntimeException("Callbacks must not add ACTION_CLEAR_ACCESSIBILITY_FOCUS in populateNodeForVirtualViewId()");
        }
        jVarC0.M0(this.mHost.getContext().getPackageName());
        jVarC0.Y0(this.mHost, i6);
        if (this.mAccessibilityFocusedVirtualViewId == i6) {
            jVarC0.j0(true);
            jVarC0.a(128);
        } else {
            jVarC0.j0(false);
            jVarC0.a(64);
        }
        boolean z5 = this.mKeyboardFocusedVirtualViewId == i6;
        if (z5) {
            jVarC0.a(2);
        } else if (jVarC0.R()) {
            jVarC0.a(1);
        }
        jVarC0.C0(z5);
        this.mHost.getLocationOnScreen(this.mTempGlobalRect);
        jVarC0.l(this.mTempScreenRect);
        if (this.mTempScreenRect.equals(rect)) {
            jVarC0.k(this.mTempScreenRect);
            if (jVarC0.f22920b != -1) {
                j jVarC1 = j.c0();
                for (int i8 = jVarC0.f22920b; i8 != -1; i8 = jVarC1.f22920b) {
                    jVarC1.P0(this.mHost, -1);
                    jVarC1.m0(INVALID_PARENT_BOUNDS);
                    onPopulateNodeForVirtualView(i8, jVarC1);
                    jVarC1.k(this.mTempParentRect);
                    Rect rect2 = this.mTempScreenRect;
                    Rect rect3 = this.mTempParentRect;
                    rect2.offset(rect3.left, rect3.top);
                }
                jVarC1.g0();
            }
            this.mTempScreenRect.offset(this.mTempGlobalRect[0] - this.mHost.getScrollX(), this.mTempGlobalRect[1] - this.mHost.getScrollY());
        }
        if (this.mHost.getLocalVisibleRect(this.mTempVisibleRect)) {
            this.mTempVisibleRect.offset(this.mTempGlobalRect[0] - this.mHost.getScrollX(), this.mTempGlobalRect[1] - this.mHost.getScrollY());
            if (this.mTempScreenRect.intersect(this.mTempVisibleRect)) {
                jVarC0.n0(this.mTempScreenRect);
                if (isVisibleToUser(this.mTempScreenRect)) {
                    jVarC0.h1(true);
                }
            }
        }
        return jVarC0;
    }

    private j createNodeForHost() {
        j jVarD0 = j.d0(this.mHost);
        r0.a0(this.mHost, jVarD0);
        ArrayList arrayList = new ArrayList();
        getVisibleVirtualViews(arrayList);
        if (jVarD0.p() > 0 && arrayList.size() > 0) {
            throw new RuntimeException("Views cannot have both real and virtual children");
        }
        int size = arrayList.size();
        for (int i6 = 0; i6 < size; i6++) {
            jVarD0.d(this.mHost, ((Integer) arrayList.get(i6)).intValue());
        }
        return jVarD0;
    }

    private m1<j> getAllNodes() {
        ArrayList arrayList = new ArrayList();
        getVisibleVirtualViews(arrayList);
        m1<j> m1Var = new m1<>();
        for (int i6 = 0; i6 < arrayList.size(); i6++) {
            m1Var.k(arrayList.get(i6).intValue(), createNodeForChild(arrayList.get(i6).intValue()));
        }
        return m1Var;
    }

    private void getBoundsInParent(int i6, Rect rect) {
        obtainAccessibilityNodeInfo(i6).k(rect);
    }

    private static Rect guessPreviouslyFocusedRect(View view, int i6, Rect rect) {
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

    private boolean isVisibleToUser(Rect rect) {
        if (rect == null || rect.isEmpty() || this.mHost.getWindowVisibility() != 0) {
            return false;
        }
        Object parent = this.mHost.getParent();
        while (parent instanceof View) {
            View view = (View) parent;
            if (view.getAlpha() <= 0.0f || view.getVisibility() != 0) {
                return false;
            }
            parent = view.getParent();
        }
        return parent != null;
    }

    private static int keyToDirection(int i6) {
        if (i6 == 19) {
            return 33;
        }
        if (i6 != 21) {
            return i6 != 22 ? 130 : 66;
        }
        return 17;
    }

    private boolean moveFocus(int i6, Rect rect) {
        j jVar;
        m1<j> allNodes = getAllNodes();
        int i7 = this.mKeyboardFocusedVirtualViewId;
        int iJ = INVALID_ID;
        j jVarE = i7 == Integer.MIN_VALUE ? null : allNodes.e(i7);
        if (i6 == 1 || i6 == 2) {
            jVar = (j) androidx.customview.widget.b.d(allNodes, SPARSE_VALUES_ADAPTER, NODE_ADAPTER, jVarE, i6, r0.z(this.mHost) == 1, false);
        } else {
            if (i6 != 17 && i6 != 33 && i6 != 66 && i6 != 130) {
                throw new IllegalArgumentException("direction must be one of {FOCUS_FORWARD, FOCUS_BACKWARD, FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
            }
            Rect rect2 = new Rect();
            int i8 = this.mKeyboardFocusedVirtualViewId;
            if (i8 != Integer.MIN_VALUE) {
                getBoundsInParent(i8, rect2);
            } else if (rect != null) {
                rect2.set(rect);
            } else {
                guessPreviouslyFocusedRect(this.mHost, i6, rect2);
            }
            jVar = (j) androidx.customview.widget.b.c(allNodes, SPARSE_VALUES_ADAPTER, NODE_ADAPTER, jVarE, rect2, i6);
        }
        if (jVar != null) {
            iJ = allNodes.j(allNodes.h(jVar));
        }
        return requestKeyboardFocusForVirtualView(iJ);
    }

    private boolean performActionForChild(int i6, int i7, Bundle bundle) {
        if (i7 == 1) {
            return requestKeyboardFocusForVirtualView(i6);
        }
        if (i7 == 2) {
            return clearKeyboardFocusForVirtualView(i6);
        }
        if (i7 != 64) {
            return i7 != 128 ? onPerformActionForVirtualView(i6, i7, bundle) : clearAccessibilityFocus(i6);
        }
        return requestAccessibilityFocus(i6);
    }

    private boolean performActionForHost(int i6, Bundle bundle) {
        return r0.c0(this.mHost, i6, bundle);
    }

    private boolean requestAccessibilityFocus(int i6) {
        int i7;
        if (!this.mManager.isEnabled() || !this.mManager.isTouchExplorationEnabled() || (i7 = this.mAccessibilityFocusedVirtualViewId) == i6) {
            return false;
        }
        if (i7 != Integer.MIN_VALUE) {
            clearAccessibilityFocus(i7);
        }
        this.mAccessibilityFocusedVirtualViewId = i6;
        this.mHost.invalidate();
        sendEventForVirtualView(i6, 32768);
        return true;
    }

    private void updateHoveredVirtualView(int i6) {
        int i7 = this.mHoveredVirtualViewId;
        if (i7 == i6) {
            return;
        }
        this.mHoveredVirtualViewId = i6;
        sendEventForVirtualView(i6, 128);
        sendEventForVirtualView(i7, 256);
    }

    public final boolean clearKeyboardFocusForVirtualView(int i6) {
        if (this.mKeyboardFocusedVirtualViewId != i6) {
            return false;
        }
        this.mKeyboardFocusedVirtualViewId = INVALID_ID;
        onVirtualViewKeyboardFocusChanged(i6, false);
        sendEventForVirtualView(i6, 8);
        return true;
    }

    public final boolean dispatchHoverEvent(MotionEvent motionEvent) {
        if (this.mManager.isEnabled() && this.mManager.isTouchExplorationEnabled()) {
            int action = motionEvent.getAction();
            if (action != 7 && action != 9) {
                if (action != 10 || this.mHoveredVirtualViewId == Integer.MIN_VALUE) {
                    return false;
                }
                updateHoveredVirtualView(INVALID_ID);
                return true;
            }
            int virtualViewAt = getVirtualViewAt(motionEvent.getX(), motionEvent.getY());
            updateHoveredVirtualView(virtualViewAt);
            if (virtualViewAt != Integer.MIN_VALUE) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:18:0x0036  */
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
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
                                int iKeyToDirection = keyToDirection(keyCode);
                                int repeatCount = keyEvent.getRepeatCount() + 1;
                                boolean z5 = false;
                                while (i6 < repeatCount && moveFocus(iKeyToDirection, null)) {
                                    i6++;
                                    z5 = true;
                                }
                                return z5;
                            }
                            break;
                        case 23:
                            if (keyEvent.hasNoModifiers() && keyEvent.getRepeatCount() == 0) {
                                clickKeyboardFocusedVirtualView();
                                return true;
                            }
                            break;
                    }
                } else if (keyEvent.hasNoModifiers()) {
                    clickKeyboardFocusedVirtualView();
                    return true;
                }
            } else {
                if (keyEvent.hasNoModifiers()) {
                    return moveFocus(2, null);
                }
                if (keyEvent.hasModifiers(1)) {
                    return moveFocus(1, null);
                }
            }
        }
        return false;
    }

    public final int getAccessibilityFocusedVirtualViewId() {
        return this.mAccessibilityFocusedVirtualViewId;
    }

    @Override // androidx.core.view.a
    public k getAccessibilityNodeProvider(View view) {
        if (this.mNodeProvider == null) {
            this.mNodeProvider = new c();
        }
        return this.mNodeProvider;
    }

    @Deprecated
    public int getFocusedVirtualView() {
        return getAccessibilityFocusedVirtualViewId();
    }

    public final int getKeyboardFocusedVirtualViewId() {
        return this.mKeyboardFocusedVirtualViewId;
    }

    protected abstract int getVirtualViewAt(float f6, float f7);

    protected abstract void getVisibleVirtualViews(List<Integer> list);

    public final void invalidateRoot() {
        invalidateVirtualView(-1, 1);
    }

    public final void invalidateVirtualView(int i6) {
        invalidateVirtualView(i6, 0);
    }

    j obtainAccessibilityNodeInfo(int i6) {
        return i6 == -1 ? createNodeForHost() : createNodeForChild(i6);
    }

    public final void onFocusChanged(boolean z5, int i6, Rect rect) {
        int i7 = this.mKeyboardFocusedVirtualViewId;
        if (i7 != Integer.MIN_VALUE) {
            clearKeyboardFocusForVirtualView(i7);
        }
        if (z5) {
            moveFocus(i6, rect);
        }
    }

    @Override // androidx.core.view.a
    public void onInitializeAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(view, accessibilityEvent);
        onPopulateEventForHost(accessibilityEvent);
    }

    @Override // androidx.core.view.a
    public void onInitializeAccessibilityNodeInfo(View view, j jVar) {
        super.onInitializeAccessibilityNodeInfo(view, jVar);
        onPopulateNodeForHost(jVar);
    }

    protected abstract boolean onPerformActionForVirtualView(int i6, int i7, Bundle bundle);

    protected void onPopulateEventForHost(AccessibilityEvent accessibilityEvent) {
    }

    protected void onPopulateEventForVirtualView(int i6, AccessibilityEvent accessibilityEvent) {
    }

    protected void onPopulateNodeForHost(j jVar) {
    }

    protected abstract void onPopulateNodeForVirtualView(int i6, j jVar);

    protected void onVirtualViewKeyboardFocusChanged(int i6, boolean z5) {
    }

    boolean performAction(int i6, int i7, Bundle bundle) {
        return i6 != -1 ? performActionForChild(i6, i7, bundle) : performActionForHost(i7, bundle);
    }

    public final boolean requestKeyboardFocusForVirtualView(int i6) {
        int i7;
        if ((!this.mHost.isFocused() && !this.mHost.requestFocus()) || (i7 = this.mKeyboardFocusedVirtualViewId) == i6) {
            return false;
        }
        if (i7 != Integer.MIN_VALUE) {
            clearKeyboardFocusForVirtualView(i7);
        }
        if (i6 == Integer.MIN_VALUE) {
            return false;
        }
        this.mKeyboardFocusedVirtualViewId = i6;
        onVirtualViewKeyboardFocusChanged(i6, true);
        sendEventForVirtualView(i6, 8);
        return true;
    }

    public final boolean sendEventForVirtualView(int i6, int i7) {
        ViewParent parent;
        if (i6 == Integer.MIN_VALUE || !this.mManager.isEnabled() || (parent = this.mHost.getParent()) == null) {
            return false;
        }
        return parent.requestSendAccessibilityEvent(this.mHost, createEvent(i6, i7));
    }

    public final void invalidateVirtualView(int i6, int i7) {
        ViewParent parent;
        if (i6 == Integer.MIN_VALUE || !this.mManager.isEnabled() || (parent = this.mHost.getParent()) == null) {
            return;
        }
        AccessibilityEvent accessibilityEventCreateEvent = createEvent(i6, 2048);
        y4.b.d(accessibilityEventCreateEvent, i7);
        parent.requestSendAccessibilityEvent(this.mHost, accessibilityEventCreateEvent);
    }
}
