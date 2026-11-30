package androidx.transition;

import android.annotation.SuppressLint;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.p0;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public class e extends p0 {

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
        public void e(k kVar) {
            kVar.h0(this);
            kVar.c(this);
        }

        @Override // androidx.transition.k.h
        public void f(k kVar) {
        }

        @Override // androidx.transition.k.h
        public void i(k kVar) {
            kVar.h0(this);
            this.a.setVisibility(8);
            int size = this.b.size();
            for (int i = 0; i < size; i++) {
                ((View) this.b.get(i)).setVisibility(0);
            }
        }

        @Override // androidx.transition.k.h
        public void k(k kVar) {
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
        public void e(k kVar) {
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
        public void i(k kVar) {
            kVar.h0(this);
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
        public void e(k kVar) {
        }

        @Override // androidx.transition.k.h
        public void f(k kVar) {
        }

        @Override // androidx.transition.k.h
        public void i(k kVar) {
            this.a.run();
        }

        @Override // androidx.transition.k.h
        public void k(k kVar) {
        }
    }

    /* JADX INFO: renamed from: androidx.transition.e$e, reason: collision with other inner class name */
    class C0045e extends k.e {
        final /* synthetic */ Rect a;

        C0045e(Rect rect) {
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
        return (p0.l(kVar.I()) && p0.l(kVar.J()) && p0.l(kVar.K())) ? false : true;
    }

    public void A(Object obj, ArrayList<View> arrayList, ArrayList<View> arrayList2) {
        v vVar = (v) obj;
        if (vVar != null) {
            vVar.L().clear();
            vVar.L().addAll(arrayList2);
            E(vVar, arrayList, arrayList2);
        }
    }

    public Object B(Object obj) {
        if (obj == null) {
            return null;
        }
        v vVar = new v();
        vVar.z0((k) obj);
        return vVar;
    }

    public void E(Object obj, @SuppressLint({"UnknownNullness"}) ArrayList<View> arrayList, @SuppressLint({"UnknownNullness"}) ArrayList<View> arrayList2) {
        k kVar = (k) obj;
        int i = 0;
        if (kVar instanceof v) {
            v vVar = (v) kVar;
            int iC0 = vVar.C0();
            while (i < iC0) {
                E(vVar.B0(i), arrayList, arrayList2);
                i++;
            }
            return;
        }
        if (D(kVar)) {
            return;
        }
        List<View> listL = kVar.L();
        if (listL.size() == arrayList.size() && listL.containsAll(arrayList)) {
            int size = arrayList2 == null ? 0 : arrayList2.size();
            while (i < size) {
                kVar.d(arrayList2.get(i));
                i++;
            }
            for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
                kVar.i0(arrayList.get(size2));
            }
        }
    }

    public void a(Object obj, View view) {
        if (obj != null) {
            ((k) obj).d(view);
        }
    }

    public void b(Object obj, ArrayList<View> arrayList) {
        k kVar = (k) obj;
        if (kVar == null) {
            return;
        }
        int i = 0;
        if (kVar instanceof v) {
            v vVar = (v) kVar;
            int iC0 = vVar.C0();
            while (i < iC0) {
                b(vVar.B0(i), arrayList);
                i++;
            }
            return;
        }
        if (D(kVar) || !p0.l(kVar.L())) {
            return;
        }
        int size = arrayList.size();
        while (i < size) {
            kVar.d(arrayList.get(i));
            i++;
        }
    }

    public void c(Object obj) {
        ((u) obj).d();
    }

    public void d(Object obj, Runnable runnable) {
        ((u) obj).j(runnable);
    }

    public void e(ViewGroup viewGroup, Object obj) {
        s.a(viewGroup, (k) obj);
    }

    public boolean g(Object obj) {
        return obj instanceof k;
    }

    public Object h(Object obj) {
        if (obj != null) {
            return ((k) obj).clone();
        }
        return null;
    }

    public Object j(ViewGroup viewGroup, Object obj) {
        return s.b(viewGroup, (k) obj);
    }

    public boolean m() {
        return true;
    }

    public boolean n(Object obj) {
        boolean zQ = ((k) obj).Q();
        if (!zQ) {
            Objects.toString(obj);
        }
        return zQ;
    }

    public Object o(Object obj, Object obj2, Object obj3) {
        k kVarI0 = (k) obj;
        k kVar = (k) obj2;
        k kVar2 = (k) obj3;
        if (kVarI0 != null && kVar != null) {
            kVarI0 = new v().z0(kVarI0).z0(kVar).I0(1);
        } else if (kVarI0 == null) {
            kVarI0 = kVar != null ? kVar : null;
        }
        if (kVar2 == null) {
            return kVarI0;
        }
        v vVar = new v();
        if (kVarI0 != null) {
            vVar.z0(kVarI0);
        }
        vVar.z0(kVar2);
        return vVar;
    }

    public Object p(Object obj, Object obj2, Object obj3) {
        v vVar = new v();
        if (obj != null) {
            vVar.z0((k) obj);
        }
        if (obj2 != null) {
            vVar.z0((k) obj2);
        }
        if (obj3 != null) {
            vVar.z0((k) obj3);
        }
        return vVar;
    }

    public void r(Object obj, View view, ArrayList<View> arrayList) {
        ((k) obj).c(new b(view, arrayList));
    }

    public void s(Object obj, Object obj2, ArrayList<View> arrayList, Object obj3, ArrayList<View> arrayList2, Object obj4, ArrayList<View> arrayList3) {
        ((k) obj).c(new c(obj2, arrayList, obj3, arrayList2, obj4, arrayList3));
    }

    public void t(Object obj, float f) {
        u uVar = (u) obj;
        if (uVar.isReady()) {
            long jC = (long) (f * uVar.c());
            if (jC == 0) {
                jC = 1;
            }
            if (jC == uVar.c()) {
                jC = uVar.c() - 1;
            }
            uVar.g(jC);
        }
    }

    public void u(Object obj, Rect rect) {
        if (obj != null) {
            ((k) obj).q0(new C0045e(rect));
        }
    }

    public void v(Object obj, View view) {
        if (view != null) {
            Rect rect = new Rect();
            k(view, rect);
            ((k) obj).q0(new a(rect));
        }
    }

    public void w(Fragment fragment, Object obj, p4.f fVar, Runnable runnable) {
        x(fragment, obj, fVar, null, runnable);
    }

    public void x(Fragment fragment, Object obj, p4.f fVar, final Runnable runnable, final Runnable runnable2) {
        final k kVar = (k) obj;
        fVar.c(new p4.f.a() { // from class: androidx.transition.d
            public final void onCancel() {
                e.C(runnable, kVar, runnable2);
            }
        });
        kVar.c(new d(runnable2));
    }

    public void z(Object obj, View view, ArrayList<View> arrayList) {
        v vVar = (v) obj;
        List<View> listL = vVar.L();
        listL.clear();
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            p0.f(listL, arrayList.get(i));
        }
        listL.add(view);
        arrayList.add(view);
        b(vVar, arrayList);
    }
}
