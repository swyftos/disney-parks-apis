package Ta;

import android.os.Bundle;
import android.text.style.ClickableSpan;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityNodeProvider;
import androidx.core.R$id;
import java.lang.ref.WeakReference;
import java.util.Collections;
import java.util.List;
import p071o0.h;
import p071o0.i;

/* JADX INFO: renamed from: n0.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AccessibilityDelegateCompat.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class C1292a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final View.AccessibilityDelegate f18969c = new View.AccessibilityDelegate();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final View.AccessibilityDelegate f18970a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final View.AccessibilityDelegate f18971b;

    /* JADX INFO: renamed from: n0.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AccessibilityDelegateCompat.java */
    static final class C0194a extends View.AccessibilityDelegate {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final C1292a f18972a;

        C0194a(C1292a c1292a) {
            this.f18972a = c1292a;
        }

        @Override // android.view.View.AccessibilityDelegate
        public boolean dispatchPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            return this.f18972a.a(view, accessibilityEvent);
        }

        @Override // android.view.View.AccessibilityDelegate
        public AccessibilityNodeProvider getAccessibilityNodeProvider(View view) {
            i iVarB = this.f18972a.b(view);
            if (iVarB != null) {
                return (AccessibilityNodeProvider) iVarB.e();
            }
            return null;
        }

        @Override // android.view.View.AccessibilityDelegate
        public void onInitializeAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            this.f18972a.f(view, accessibilityEvent);
        }

        @Override // android.view.View.AccessibilityDelegate
        public void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
            h hVarF0 = h.F0(accessibilityNodeInfo);
            hVarF0.w0(Q.S(view));
            hVarF0.n0(Q.N(view));
            hVarF0.s0(Q.m(view));
            hVarF0.A0(Q.F(view));
            this.f18972a.g(view, hVarF0);
            hVarF0.d(accessibilityNodeInfo.getText(), view);
            List<h.a> listC = C1292a.c(view);
            for (int i5 = 0; i5 < listC.size(); i5++) {
                hVarF0.b(listC.get(i5));
            }
        }

        @Override // android.view.View.AccessibilityDelegate
        public void onPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            this.f18972a.h(view, accessibilityEvent);
        }

        @Override // android.view.View.AccessibilityDelegate
        public boolean onRequestSendAccessibilityEvent(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
            return this.f18972a.i(viewGroup, view, accessibilityEvent);
        }

        @Override // android.view.View.AccessibilityDelegate
        public boolean performAccessibilityAction(View view, int i5, Bundle bundle) {
            return this.f18972a.j(view, i5, bundle);
        }

        @Override // android.view.View.AccessibilityDelegate
        public void sendAccessibilityEvent(View view, int i5) {
            this.f18972a.l(view, i5);
        }

        @Override // android.view.View.AccessibilityDelegate
        public void sendAccessibilityEventUnchecked(View view, AccessibilityEvent accessibilityEvent) {
            this.f18972a.m(view, accessibilityEvent);
        }
    }

    public C1292a() {
        this(f18969c);
    }

    static List<h.a> c(View view) {
        List<h.a> list = (List) view.getTag(R$id.tag_accessibility_actions);
        return list == null ? Collections.EMPTY_LIST : list;
    }

    private boolean e(ClickableSpan clickableSpan, View view) {
        if (clickableSpan != null) {
            ClickableSpan[] clickableSpanArrO = h.o(view.createAccessibilityNodeInfo().getText());
            for (int i5 = 0; clickableSpanArrO != null && i5 < clickableSpanArrO.length; i5++) {
                if (clickableSpan.equals(clickableSpanArrO[i5])) {
                    return true;
                }
            }
        }
        return false;
    }

    private boolean k(int i5, View view) {
        WeakReference weakReference;
        SparseArray sparseArray = (SparseArray) view.getTag(R$id.tag_accessibility_clickable_spans);
        if (sparseArray == null || (weakReference = (WeakReference) sparseArray.get(i5)) == null) {
            return false;
        }
        ClickableSpan clickableSpan = (ClickableSpan) weakReference.get();
        if (!e(clickableSpan, view)) {
            return false;
        }
        clickableSpan.onClick(view);
        return true;
    }

    public boolean a(View view, AccessibilityEvent accessibilityEvent) {
        return this.f18970a.dispatchPopulateAccessibilityEvent(view, accessibilityEvent);
    }

    public i b(View view) {
        AccessibilityNodeProvider accessibilityNodeProvider = this.f18970a.getAccessibilityNodeProvider(view);
        if (accessibilityNodeProvider != null) {
            return new i(accessibilityNodeProvider);
        }
        return null;
    }

    View.AccessibilityDelegate d() {
        return this.f18971b;
    }

    public void f(View view, AccessibilityEvent accessibilityEvent) {
        this.f18970a.onInitializeAccessibilityEvent(view, accessibilityEvent);
    }

    public void g(View view, h hVar) {
        this.f18970a.onInitializeAccessibilityNodeInfo(view, hVar.E0());
    }

    public void h(View view, AccessibilityEvent accessibilityEvent) {
        this.f18970a.onPopulateAccessibilityEvent(view, accessibilityEvent);
    }

    public boolean i(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
        return this.f18970a.onRequestSendAccessibilityEvent(viewGroup, view, accessibilityEvent);
    }

    public boolean j(View view, int i5, Bundle bundle) {
        List<h.a> listC = c(view);
        boolean zPerformAccessibilityAction = false;
        for (int i6 = 0; i6 < listC.size(); i6++) {
            h.a aVar = listC.get(i6);
            if (aVar.b() == i5) {
                zPerformAccessibilityAction = aVar.d(view, bundle);
                break;
            }
        }
        if (!zPerformAccessibilityAction) {
            zPerformAccessibilityAction = this.f18970a.performAccessibilityAction(view, i5, bundle);
        }
        return (zPerformAccessibilityAction || i5 != R$id.accessibility_action_clickable_span || bundle == null) ? zPerformAccessibilityAction : k(bundle.getInt("ACCESSIBILITY_CLICKABLE_SPAN_ID", -1), view);
    }

    public void l(View view, int i5) {
        this.f18970a.sendAccessibilityEvent(view, i5);
    }

    public void m(View view, AccessibilityEvent accessibilityEvent) {
        this.f18970a.sendAccessibilityEventUnchecked(view, accessibilityEvent);
    }

    public C1292a(View.AccessibilityDelegate accessibilityDelegate) {
        this.f18970a = accessibilityDelegate;
        this.f18971b = new C0194a(this);
    }
}
