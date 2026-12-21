package W1;

import android.annotation.SuppressLint;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.U;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: W1.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FragmentTransitionSupport.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
@SuppressLint({"RestrictedApi"})
public class C1965e extends U {

    /* JADX INFO: renamed from: W1.e$a */
    /* JADX INFO: compiled from: FragmentTransitionSupport.java */
    class a extends m.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Rect f12503a;

        a(Rect rect) {
            this.f12503a = rect;
        }

        @Override // W1.m.e
        public Rect a(m mVar) {
            return this.f12503a;
        }
    }

    /* JADX INFO: renamed from: W1.e$c */
    /* JADX INFO: compiled from: FragmentTransitionSupport.java */
    class c extends n {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Object f12508a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ArrayList f12509b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Object f12510c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ ArrayList f12511d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ Object f12512e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ ArrayList f12513f;

        c(Object obj, ArrayList arrayList, Object obj2, ArrayList arrayList2, Object obj3, ArrayList arrayList3) {
            this.f12508a = obj;
            this.f12509b = arrayList;
            this.f12510c = obj2;
            this.f12511d = arrayList2;
            this.f12512e = obj3;
            this.f12513f = arrayList3;
        }

        @Override // W1.n, W1.m.f
        public void a(m mVar) {
            Object obj = this.f12508a;
            if (obj != null) {
                C1965e.this.D(obj, this.f12509b, null);
            }
            Object obj2 = this.f12510c;
            if (obj2 != null) {
                C1965e.this.D(obj2, this.f12511d, null);
            }
            Object obj3 = this.f12512e;
            if (obj3 != null) {
                C1965e.this.D(obj3, this.f12513f, null);
            }
        }

        @Override // W1.m.f
        public void b(m mVar) {
            mVar.b0(this);
        }
    }

    /* JADX INFO: renamed from: W1.e$d */
    /* JADX INFO: compiled from: FragmentTransitionSupport.java */
    class d implements i0.e.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ m f12515a;

        d(m mVar) {
            this.f12515a = mVar;
        }

        @Override // i0.e.a
        public void a() {
            this.f12515a.cancel();
        }
    }

    /* JADX INFO: renamed from: W1.e$f */
    /* JADX INFO: compiled from: FragmentTransitionSupport.java */
    class f extends m.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Rect f12519a;

        f(Rect rect) {
            this.f12519a = rect;
        }

        @Override // W1.m.e
        public Rect a(m mVar) {
            Rect rect = this.f12519a;
            if (rect == null || rect.isEmpty()) {
                return null;
            }
            return this.f12519a;
        }
    }

    private static boolean C(m mVar) {
        return (U.l(mVar.F()) && U.l(mVar.G()) && U.l(mVar.J())) ? false : true;
    }

    @Override // androidx.fragment.app.U
    public void A(Object obj, ArrayList<View> arrayList, ArrayList<View> arrayList2) {
        q qVar = (q) obj;
        if (qVar != null) {
            qVar.L().clear();
            qVar.L().addAll(arrayList2);
            D(qVar, arrayList, arrayList2);
        }
    }

    @Override // androidx.fragment.app.U
    public Object B(Object obj) {
        if (obj == null) {
            return null;
        }
        q qVar = new q();
        qVar.q0((m) obj);
        return qVar;
    }

    public void D(Object obj, ArrayList<View> arrayList, ArrayList<View> arrayList2) {
        m mVar = (m) obj;
        int i10 = 0;
        if (mVar instanceof q) {
            q qVar = (q) mVar;
            int iT0 = qVar.t0();
            while (i10 < iT0) {
                D(qVar.s0(i10), arrayList, arrayList2);
                i10++;
            }
            return;
        }
        if (C(mVar)) {
            return;
        }
        List<View> listL = mVar.L();
        if (listL.size() == arrayList.size() && listL.containsAll(arrayList)) {
            int size = arrayList2 == null ? 0 : arrayList2.size();
            while (i10 < size) {
                mVar.d(arrayList2.get(i10));
                i10++;
            }
            for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
                mVar.c0(arrayList.get(size2));
            }
        }
    }

    @Override // androidx.fragment.app.U
    public void a(Object obj, View view) {
        if (obj != null) {
            ((m) obj).d(view);
        }
    }

    @Override // androidx.fragment.app.U
    public void b(Object obj, ArrayList<View> arrayList) {
        m mVar = (m) obj;
        if (mVar == null) {
            return;
        }
        int i10 = 0;
        if (mVar instanceof q) {
            q qVar = (q) mVar;
            int iT0 = qVar.t0();
            while (i10 < iT0) {
                b(qVar.s0(i10), arrayList);
                i10++;
            }
            return;
        }
        if (C(mVar) || !U.l(mVar.L())) {
            return;
        }
        int size = arrayList.size();
        while (i10 < size) {
            mVar.d(arrayList.get(i10));
            i10++;
        }
    }

    @Override // androidx.fragment.app.U
    public void e(ViewGroup viewGroup, Object obj) {
        o.a(viewGroup, (m) obj);
    }

    @Override // androidx.fragment.app.U
    public boolean g(Object obj) {
        return obj instanceof m;
    }

    @Override // androidx.fragment.app.U
    public Object h(Object obj) {
        if (obj != null) {
            return ((m) obj).clone();
        }
        return null;
    }

    @Override // androidx.fragment.app.U
    public Object o(Object obj, Object obj2, Object obj3) {
        m mVarY0 = (m) obj;
        m mVar = (m) obj2;
        m mVar2 = (m) obj3;
        if (mVarY0 != null && mVar != null) {
            mVarY0 = new q().q0(mVarY0).q0(mVar).y0(1);
        } else if (mVarY0 == null) {
            mVarY0 = mVar != null ? mVar : null;
        }
        if (mVar2 == null) {
            return mVarY0;
        }
        q qVar = new q();
        if (mVarY0 != null) {
            qVar.q0(mVarY0);
        }
        qVar.q0(mVar2);
        return qVar;
    }

    @Override // androidx.fragment.app.U
    public Object p(Object obj, Object obj2, Object obj3) {
        q qVar = new q();
        if (obj != null) {
            qVar.q0((m) obj);
        }
        if (obj2 != null) {
            qVar.q0((m) obj2);
        }
        if (obj3 != null) {
            qVar.q0((m) obj3);
        }
        return qVar;
    }

    @Override // androidx.fragment.app.U
    public void r(Object obj, View view, ArrayList<View> arrayList) {
        ((m) obj).b(new b(view, arrayList));
    }

    @Override // androidx.fragment.app.U
    public void s(Object obj, Object obj2, ArrayList<View> arrayList, Object obj3, ArrayList<View> arrayList2, Object obj4, ArrayList<View> arrayList3) {
        ((m) obj).b(new c(obj2, arrayList, obj3, arrayList2, obj4, arrayList3));
    }

    @Override // androidx.fragment.app.U
    public void u(Object obj, Rect rect) {
        if (obj != null) {
            ((m) obj).h0(new f(rect));
        }
    }

    @Override // androidx.fragment.app.U
    public void v(Object obj, View view) {
        if (view != null) {
            Rect rect = new Rect();
            k(view, rect);
            ((m) obj).h0(new a(rect));
        }
    }

    @Override // androidx.fragment.app.U
    public void w(Fragment fragment, Object obj, p106i0.e eVar, Runnable runnable) {
        m mVar = (m) obj;
        eVar.d(new d(mVar));
        mVar.b(new C0142e(runnable));
    }

    @Override // androidx.fragment.app.U
    public void z(Object obj, View view, ArrayList<View> arrayList) {
        q qVar = (q) obj;
        List<View> listL = qVar.L();
        listL.clear();
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            U.f(listL, arrayList.get(i10));
        }
        listL.add(view);
        arrayList.add(view);
        b(qVar, arrayList);
    }

    /* JADX INFO: renamed from: W1.e$b */
    /* JADX INFO: compiled from: FragmentTransitionSupport.java */
    class b implements m.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f12505a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ArrayList f12506b;

        b(View view, ArrayList arrayList) {
            this.f12505a = view;
            this.f12506b = arrayList;
        }

        @Override // W1.m.f
        public void a(m mVar) {
            mVar.b0(this);
            mVar.b(this);
        }

        @Override // W1.m.f
        public void b(m mVar) {
            mVar.b0(this);
            this.f12505a.setVisibility(8);
            int size = this.f12506b.size();
            for (int i10 = 0; i10 < size; i10++) {
                ((View) this.f12506b.get(i10)).setVisibility(0);
            }
        }

        @Override // W1.m.f
        public void c(m mVar) {
        }

        @Override // W1.m.f
        public void d(m mVar) {
        }

        @Override // W1.m.f
        public void e(m mVar) {
        }
    }

    /* JADX INFO: renamed from: W1.e$e, reason: collision with other inner class name */
    /* JADX INFO: compiled from: FragmentTransitionSupport.java */
    class C0142e implements m.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Runnable f12517a;

        C0142e(Runnable runnable) {
            this.f12517a = runnable;
        }

        @Override // W1.m.f
        public void b(m mVar) {
            this.f12517a.run();
        }

        @Override // W1.m.f
        public void a(m mVar) {
        }

        @Override // W1.m.f
        public void c(m mVar) {
        }

        @Override // W1.m.f
        public void d(m mVar) {
        }

        @Override // W1.m.f
        public void e(m mVar) {
        }
    }
}
