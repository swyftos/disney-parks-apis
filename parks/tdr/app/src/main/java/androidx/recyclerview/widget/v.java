package androidx.recyclerview.widget;

import Ta.C1292a;
import Ta.Q;
import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: RecyclerViewAccessibilityDelegate.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class v extends C1292a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final RecyclerView f12516d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final a f12517e;

    /* JADX INFO: compiled from: RecyclerViewAccessibilityDelegate.java */
    public static class a extends C1292a {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final v f12518d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private Map<View, C1292a> f12519e = new WeakHashMap();

        public a(v vVar) {
            this.f12518d = vVar;
        }

        @Override // Ta.C1292a
        public boolean a(View view, AccessibilityEvent accessibilityEvent) {
            C1292a c1292a = this.f12519e.get(view);
            return c1292a != null ? c1292a.a(view, accessibilityEvent) : super.a(view, accessibilityEvent);
        }

        @Override // Ta.C1292a
        public p071o0.i b(View view) {
            C1292a c1292a = this.f12519e.get(view);
            return c1292a != null ? c1292a.b(view) : super.b(view);
        }

        @Override // Ta.C1292a
        public void f(View view, AccessibilityEvent accessibilityEvent) {
            C1292a c1292a = this.f12519e.get(view);
            if (c1292a != null) {
                c1292a.f(view, accessibilityEvent);
            } else {
                super.f(view, accessibilityEvent);
            }
        }

        @Override // Ta.C1292a
        public void g(@SuppressLint({"InvalidNullabilityOverride"}) View view, @SuppressLint({"InvalidNullabilityOverride"}) p071o0.h hVar) {
            if (this.f12518d.o() || this.f12518d.f12516d.getLayoutManager() == null) {
                super.g(view, hVar);
                return;
            }
            this.f12518d.f12516d.getLayoutManager().W0(view, hVar);
            C1292a c1292a = this.f12519e.get(view);
            if (c1292a != null) {
                c1292a.g(view, hVar);
            } else {
                super.g(view, hVar);
            }
        }

        @Override // Ta.C1292a
        public void h(View view, AccessibilityEvent accessibilityEvent) {
            C1292a c1292a = this.f12519e.get(view);
            if (c1292a != null) {
                c1292a.h(view, accessibilityEvent);
            } else {
                super.h(view, accessibilityEvent);
            }
        }

        @Override // Ta.C1292a
        public boolean i(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
            C1292a c1292a = this.f12519e.get(viewGroup);
            return c1292a != null ? c1292a.i(viewGroup, view, accessibilityEvent) : super.i(viewGroup, view, accessibilityEvent);
        }

        @Override // Ta.C1292a
        public boolean j(@SuppressLint({"InvalidNullabilityOverride"}) View view, int i5, @SuppressLint({"InvalidNullabilityOverride"}) Bundle bundle) {
            if (this.f12518d.o() || this.f12518d.f12516d.getLayoutManager() == null) {
                return super.j(view, i5, bundle);
            }
            C1292a c1292a = this.f12519e.get(view);
            if (c1292a != null) {
                if (c1292a.j(view, i5, bundle)) {
                    return true;
                }
            } else if (super.j(view, i5, bundle)) {
                return true;
            }
            return this.f12518d.f12516d.getLayoutManager().q1(view, i5, bundle);
        }

        @Override // Ta.C1292a
        public void l(View view, int i5) {
            C1292a c1292a = this.f12519e.get(view);
            if (c1292a != null) {
                c1292a.l(view, i5);
            } else {
                super.l(view, i5);
            }
        }

        @Override // Ta.C1292a
        public void m(View view, AccessibilityEvent accessibilityEvent) {
            C1292a c1292a = this.f12519e.get(view);
            if (c1292a != null) {
                c1292a.m(view, accessibilityEvent);
            } else {
                super.m(view, accessibilityEvent);
            }
        }

        C1292a n(View view) {
            return this.f12519e.remove(view);
        }

        void o(View view) {
            C1292a c1292aK = Q.k(view);
            if (c1292aK == null || c1292aK == this) {
                return;
            }
            this.f12519e.put(view, c1292aK);
        }
    }

    public v(RecyclerView recyclerView) {
        this.f12516d = recyclerView;
        C1292a c1292aN = n();
        if (c1292aN == null || !(c1292aN instanceof a)) {
            this.f12517e = new a(this);
        } else {
            this.f12517e = (a) c1292aN;
        }
    }

    @Override // Ta.C1292a
    public void f(@SuppressLint({"InvalidNullabilityOverride"}) View view, @SuppressLint({"InvalidNullabilityOverride"}) AccessibilityEvent accessibilityEvent) {
        super.f(view, accessibilityEvent);
        if (!(view instanceof RecyclerView) || o()) {
            return;
        }
        RecyclerView recyclerView = (RecyclerView) view;
        if (recyclerView.getLayoutManager() != null) {
            recyclerView.getLayoutManager().S0(accessibilityEvent);
        }
    }

    @Override // Ta.C1292a
    public void g(@SuppressLint({"InvalidNullabilityOverride"}) View view, @SuppressLint({"InvalidNullabilityOverride"}) p071o0.h hVar) {
        super.g(view, hVar);
        if (o() || this.f12516d.getLayoutManager() == null) {
            return;
        }
        this.f12516d.getLayoutManager().V0(hVar);
    }

    @Override // Ta.C1292a
    public boolean j(@SuppressLint({"InvalidNullabilityOverride"}) View view, int i5, @SuppressLint({"InvalidNullabilityOverride"}) Bundle bundle) {
        if (super.j(view, i5, bundle)) {
            return true;
        }
        if (o() || this.f12516d.getLayoutManager() == null) {
            return false;
        }
        return this.f12516d.getLayoutManager().o1(i5, bundle);
    }

    public C1292a n() {
        return this.f12517e;
    }

    boolean o() {
        return this.f12516d.D0();
    }
}
