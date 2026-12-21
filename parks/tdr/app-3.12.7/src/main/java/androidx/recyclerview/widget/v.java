package androidx.recyclerview.widget;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import java.util.Map;
import java.util.WeakHashMap;
import p159m0.C4506a;
import p159m0.Q;

/* JADX INFO: compiled from: RecyclerViewAccessibilityDelegate.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class v extends C4506a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final RecyclerView f21868d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final a f21869e;

    /* JADX INFO: compiled from: RecyclerViewAccessibilityDelegate.java */
    public static class a extends C4506a {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final v f21870d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private Map<View, C4506a> f21871e = new WeakHashMap();

        public a(v vVar) {
            this.f21870d = vVar;
        }

        @Override // p159m0.C4506a
        public boolean a(View view, AccessibilityEvent accessibilityEvent) {
            C4506a c4506a = this.f21871e.get(view);
            return c4506a != null ? c4506a.a(view, accessibilityEvent) : super.a(view, accessibilityEvent);
        }

        @Override // p159m0.C4506a
        public p172n0.i b(View view) {
            C4506a c4506a = this.f21871e.get(view);
            return c4506a != null ? c4506a.b(view) : super.b(view);
        }

        @Override // p159m0.C4506a
        public void f(View view, AccessibilityEvent accessibilityEvent) {
            C4506a c4506a = this.f21871e.get(view);
            if (c4506a != null) {
                c4506a.f(view, accessibilityEvent);
            } else {
                super.f(view, accessibilityEvent);
            }
        }

        @Override // p159m0.C4506a
        public void g(@SuppressLint({"InvalidNullabilityOverride"}) View view, @SuppressLint({"InvalidNullabilityOverride"}) p172n0.h hVar) {
            if (this.f21870d.o() || this.f21870d.f21868d.getLayoutManager() == null) {
                super.g(view, hVar);
                return;
            }
            this.f21870d.f21868d.getLayoutManager().W0(view, hVar);
            C4506a c4506a = this.f21871e.get(view);
            if (c4506a != null) {
                c4506a.g(view, hVar);
            } else {
                super.g(view, hVar);
            }
        }

        @Override // p159m0.C4506a
        public void h(View view, AccessibilityEvent accessibilityEvent) {
            C4506a c4506a = this.f21871e.get(view);
            if (c4506a != null) {
                c4506a.h(view, accessibilityEvent);
            } else {
                super.h(view, accessibilityEvent);
            }
        }

        @Override // p159m0.C4506a
        public boolean i(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
            C4506a c4506a = this.f21871e.get(viewGroup);
            return c4506a != null ? c4506a.i(viewGroup, view, accessibilityEvent) : super.i(viewGroup, view, accessibilityEvent);
        }

        @Override // p159m0.C4506a
        public boolean j(@SuppressLint({"InvalidNullabilityOverride"}) View view, int i10, @SuppressLint({"InvalidNullabilityOverride"}) Bundle bundle) {
            if (this.f21870d.o() || this.f21870d.f21868d.getLayoutManager() == null) {
                return super.j(view, i10, bundle);
            }
            C4506a c4506a = this.f21871e.get(view);
            if (c4506a != null) {
                if (c4506a.j(view, i10, bundle)) {
                    return true;
                }
            } else if (super.j(view, i10, bundle)) {
                return true;
            }
            return this.f21870d.f21868d.getLayoutManager().q1(view, i10, bundle);
        }

        @Override // p159m0.C4506a
        public void l(View view, int i10) {
            C4506a c4506a = this.f21871e.get(view);
            if (c4506a != null) {
                c4506a.l(view, i10);
            } else {
                super.l(view, i10);
            }
        }

        @Override // p159m0.C4506a
        public void m(View view, AccessibilityEvent accessibilityEvent) {
            C4506a c4506a = this.f21871e.get(view);
            if (c4506a != null) {
                c4506a.m(view, accessibilityEvent);
            } else {
                super.m(view, accessibilityEvent);
            }
        }

        C4506a n(View view) {
            return this.f21871e.remove(view);
        }

        void o(View view) {
            C4506a c4506aK = Q.k(view);
            if (c4506aK == null || c4506aK == this) {
                return;
            }
            this.f21871e.put(view, c4506aK);
        }
    }

    public v(RecyclerView recyclerView) {
        this.f21868d = recyclerView;
        C4506a c4506aN = n();
        if (c4506aN == null || !(c4506aN instanceof a)) {
            this.f21869e = new a(this);
        } else {
            this.f21869e = (a) c4506aN;
        }
    }

    @Override // p159m0.C4506a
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

    @Override // p159m0.C4506a
    public void g(@SuppressLint({"InvalidNullabilityOverride"}) View view, @SuppressLint({"InvalidNullabilityOverride"}) p172n0.h hVar) {
        super.g(view, hVar);
        if (o() || this.f21868d.getLayoutManager() == null) {
            return;
        }
        this.f21868d.getLayoutManager().V0(hVar);
    }

    @Override // p159m0.C4506a
    public boolean j(@SuppressLint({"InvalidNullabilityOverride"}) View view, int i10, @SuppressLint({"InvalidNullabilityOverride"}) Bundle bundle) {
        if (super.j(view, i10, bundle)) {
            return true;
        }
        if (o() || this.f21868d.getLayoutManager() == null) {
            return false;
        }
        return this.f21868d.getLayoutManager().o1(i10, bundle);
    }

    public C4506a n() {
        return this.f21869e;
    }

    boolean o() {
        return this.f21868d.D0();
    }
}
