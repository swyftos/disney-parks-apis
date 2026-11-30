package androidx.transition;

import android.annotation.SuppressLint;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.q0;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public class e extends q0 {

    class a extends k.e {
        final /* synthetic */ Rect a;

        a(Rect rect) {
            this.a = rect;
        }
    }

    class b implements k.h {
        final /* synthetic */ View a;
        final /* synthetic */ ArrayList b;

        b(View view, ArrayList arrayList) {
            this.a = view;
            this.b = arrayList;
        }

        @Override // androidx.transition.k.h
        public void a(k kVar) {
        }

        @Override // androidx.transition.k.h
        public void d(k kVar) {
            kVar.d0(this);
            kVar.c(this);
        }

        @Override // androidx.transition.k.h
        public void e(k kVar) {
        }

        @Override // androidx.transition.k.h
        public void h(k kVar) {
            kVar.d0(this);
            this.a.setVisibility(8);
            int size = this.b.size();
            for (int i = 0; i < size; i++) {
                ((View) this.b.get(i)).setVisibility(0);
            }
        }

        @Override // androidx.transition.k.h
        public void j(k kVar) {
        }
    }

    class c extends r {
        final /* synthetic */ Object a;
        final /* synthetic */ ArrayList b;
        final /* synthetic */ Object c;
        final /* synthetic */ ArrayList d;
        final /* synthetic */ Object e;
        final /* synthetic */ ArrayList f;

        c(Object obj, ArrayList arrayList, Object obj2, ArrayList arrayList2, Object obj3, ArrayList arrayList3) {
            this.a = obj;
            this.b = arrayList;
            this.c = obj2;
            this.d = arrayList2;
            this.e = obj3;
            this.f = arrayList3;
        }

        @Override // androidx.transition.r, androidx.transition.k.h
        public void d(k kVar) {
            Object obj = this.a;
            if (obj != null) {
                e.this.E(obj, this.b, null);
            }
            Object obj2 = this.c;
            if (obj2 != null) {
                e.this.E(obj2, this.d, null);
            }
            Object obj3 = this.e;
            if (obj3 != null) {
                e.this.E(obj3, this.f, null);
            }
        }

        @Override // androidx.transition.r, androidx.transition.k.h
        public void h(k kVar) {
            kVar.d0(this);
        }
    }

    class d implements k.h {
        final /* synthetic */ Runnable a;

        d(Runnable runnable) {
            this.a = runnable;
        }

        @Override // androidx.transition.k.h
        public void a(k kVar) {
        }

        @Override // androidx.transition.k.h
        public void d(k kVar) {
        }

        @Override // androidx.transition.k.h
        public void e(k kVar) {
        }

        @Override // androidx.transition.k.h
        public void h(k kVar) {
            this.a.run();
        }

        @Override // androidx.transition.k.h
        public void j(k kVar) {
        }
    }

    /* JADX INFO: renamed from: androidx.transition.e$e, reason: collision with other inner class name */
    class C0053e extends k.e {
        final /* synthetic */ Rect a;

        C0053e(Rect rect) {
            this.a = rect;
        }
    }

    public static /* synthetic */ void C(Runnable runnable, k kVar, Runnable runnable2) {
        if (runnable != null) {
            runnable.run();
        } else {
            kVar.cancel();
            runnable2.run();
        }
    }

    private static boolean D(k kVar) {
        return (q0.l(kVar.F()) && q0.l(kVar.G()) && q0.l(kVar.I())) ? false : true;
    }

    @Override // androidx.fragment.app.q0
    public void A(Object obj, ArrayList<View> arrayList, ArrayList<View> arrayList2) {
        v vVar = (v) obj;
        if (vVar != null) {
            vVar.J().clear();
            vVar.J().addAll(arrayList2);
            E(vVar, arrayList, arrayList2);
        }
    }

    @Override // androidx.fragment.app.q0
    public Object B(Object obj) {
        if (obj == null) {
            return null;
        }
        v vVar = new v();
        vVar.w0((k) obj);
        return vVar;
    }

    public void E(Object obj, @SuppressLint({"UnknownNullness"}) ArrayList<View> arrayList, @SuppressLint({"UnknownNullness"}) ArrayList<View> arrayList2) {
        k kVar = (k) obj;
        int i = 0;
        if (kVar instanceof v) {
            v vVar = (v) kVar;
            int iZ0 = vVar.z0();
            while (i < iZ0) {
                E(vVar.y0(i), arrayList, arrayList2);
                i++;
            }
            return;
        }
        if (D(kVar)) {
            return;
        }
        List<View> listJ = kVar.J();
        if (listJ.size() == arrayList.size() && listJ.containsAll(arrayList)) {
            int size = arrayList2 == null ? 0 : arrayList2.size();
            while (i < size) {
                kVar.d(arrayList2.get(i));
                i++;
            }
            for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
                kVar.e0(arrayList.get(size2));
            }
        }
    }

    @Override // androidx.fragment.app.q0
    public void a(Object obj, View view) {
        if (obj != null) {
            ((k) obj).d(view);
        }
    }

    @Override // androidx.fragment.app.q0
    public void b(Object obj, ArrayList<View> arrayList) {
        k kVar = (k) obj;
        if (kVar == null) {
            return;
        }
        int i = 0;
        if (kVar instanceof v) {
            v vVar = (v) kVar;
            int iZ0 = vVar.z0();
            while (i < iZ0) {
                b(vVar.y0(i), arrayList);
                i++;
            }
            return;
        }
        if (D(kVar) || !q0.l(kVar.J())) {
            return;
        }
        int size = arrayList.size();
        while (i < size) {
            kVar.d(arrayList.get(i));
            i++;
        }
    }

    @Override // androidx.fragment.app.q0
    public void c(Object obj) {
        ((u) obj).c();
    }

    @Override // androidx.fragment.app.q0
    public void d(Object obj, Runnable runnable) {
        ((u) obj).i(runnable);
    }

    @Override // androidx.fragment.app.q0
    public void e(ViewGroup viewGroup, Object obj) {
        s.a(viewGroup, (k) obj);
    }

    @Override // androidx.fragment.app.q0
    public boolean g(Object obj) {
        return obj instanceof k;
    }

    @Override // androidx.fragment.app.q0
    public Object h(Object obj) {
        if (obj != null) {
            return ((k) obj).clone();
        }
        return null;
    }

    @Override // androidx.fragment.app.q0
    public Object j(ViewGroup viewGroup, Object obj) {
        return s.b(viewGroup, (k) obj);
    }

    @Override // androidx.fragment.app.q0
    public boolean m() {
        return true;
    }

    @Override // androidx.fragment.app.q0
    public boolean n(Object obj) {
        boolean zO = ((k) obj).O();
        if (!zO) {
            Objects.toString(obj);
        }
        return zO;
    }

    @Override // androidx.fragment.app.q0
    public Object o(Object obj, Object obj2, Object obj3) {
        k kVarF0 = (k) obj;
        k kVar = (k) obj2;
        k kVar2 = (k) obj3;
        if (kVarF0 != null && kVar != null) {
            kVarF0 = new v().w0(kVarF0).w0(kVar).F0(1);
        } else if (kVarF0 == null) {
            kVarF0 = kVar != null ? kVar : null;
        }
        if (kVar2 == null) {
            return kVarF0;
        }
        v vVar = new v();
        if (kVarF0 != null) {
            vVar.w0(kVarF0);
        }
        vVar.w0(kVar2);
        return vVar;
    }

    @Override // androidx.fragment.app.q0
    public Object p(Object obj, Object obj2, Object obj3) {
        v vVar = new v();
        if (obj != null) {
            vVar.w0((k) obj);
        }
        if (obj2 != null) {
            vVar.w0((k) obj2);
        }
        if (obj3 != null) {
            vVar.w0((k) obj3);
        }
        return vVar;
    }

    @Override // androidx.fragment.app.q0
    public void r(Object obj, View view, ArrayList<View> arrayList) {
        ((k) obj).c(new b(view, arrayList));
    }

    @Override // androidx.fragment.app.q0
    public void s(Object obj, Object obj2, ArrayList<View> arrayList, Object obj3, ArrayList<View> arrayList2, Object obj4, ArrayList<View> arrayList3) {
        ((k) obj).c(new c(obj2, arrayList, obj3, arrayList2, obj4, arrayList3));
    }

    @Override // androidx.fragment.app.q0
    public void t(Object obj, float f) {
        u uVar = (u) obj;
        if (uVar.isReady()) {
            long durationMillis = (long) (f * uVar.getDurationMillis());
            if (durationMillis == 0) {
                durationMillis = 1;
            }
            if (durationMillis == uVar.getDurationMillis()) {
                durationMillis = uVar.getDurationMillis() - 1;
            }
            uVar.f(durationMillis);
        }
    }

    @Override // androidx.fragment.app.q0
    public void u(Object obj, Rect rect) {
        if (obj != null) {
            ((k) obj).l0(new C0053e(rect));
        }
    }

    @Override // androidx.fragment.app.q0
    public void v(Object obj, View view) {
        if (view != null) {
            Rect rect = new Rect();
            k(view, rect);
            ((k) obj).l0(new a(rect));
        }
    }

    @Override // androidx.fragment.app.q0
    public void w(Fragment fragment, Object obj, t4.f fVar, Runnable runnable) {
        x(fragment, obj, fVar, null, runnable);
    }

    @Override // androidx.fragment.app.q0
    public void x(Fragment fragment, Object obj, t4.f fVar, final Runnable runnable, final Runnable runnable2) {
        final k kVar = (k) obj;
        fVar.c(new t4.f.a() { // from class: androidx.transition.d
            public final void onCancel() {
                e.C(runnable, kVar, runnable2);
            }
        });
        kVar.c(new d(runnable2));
    }

    @Override // androidx.fragment.app.q0
    public void z(Object obj, View view, ArrayList<View> arrayList) {
        v vVar = (v) obj;
        List<View> listJ = vVar.J();
        listJ.clear();
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            q0.f(listJ, arrayList.get(i));
        }
        listJ.add(view);
        arrayList.add(view);
        b(vVar, arrayList);
    }
}
