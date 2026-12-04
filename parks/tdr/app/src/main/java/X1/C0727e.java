package X1;

import android.annotation.SuppressLint;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.U;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: X1.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FragmentTransitionSupport.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
@SuppressLint({"RestrictedApi"})
public class C0727e extends U {

    /* JADX INFO: renamed from: X1.e$a */
    /* JADX INFO: compiled from: FragmentTransitionSupport.java */
    class a extends m.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Rect f5008a;

        a(Rect rect) {
            this.f5008a = rect;
        }

        @Override // X1.m.e
        public Rect a(m mVar) {
            return this.f5008a;
        }
    }

    /* JADX INFO: renamed from: X1.e$c */
    /* JADX INFO: compiled from: FragmentTransitionSupport.java */
    class c extends n {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Object f5013a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ArrayList f5014b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Object f5015c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ ArrayList f5016d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ Object f5017e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ ArrayList f5018f;

        c(Object obj, ArrayList arrayList, Object obj2, ArrayList arrayList2, Object obj3, ArrayList arrayList3) {
            this.f5013a = obj;
            this.f5014b = arrayList;
            this.f5015c = obj2;
            this.f5016d = arrayList2;
            this.f5017e = obj3;
            this.f5018f = arrayList3;
        }

        @Override // X1.m.f
        public void c(m mVar) {
            mVar.b0(this);
        }

        @Override // X1.n, X1.m.f
        public void e(m mVar) {
            Object obj = this.f5013a;
            if (obj != null) {
                C0727e.this.D(obj, this.f5014b, null);
            }
            Object obj2 = this.f5015c;
            if (obj2 != null) {
                C0727e.this.D(obj2, this.f5016d, null);
            }
            Object obj3 = this.f5017e;
            if (obj3 != null) {
                C0727e.this.D(obj3, this.f5018f, null);
            }
        }
    }

    /* JADX INFO: renamed from: X1.e$d */
    /* JADX INFO: compiled from: FragmentTransitionSupport.java */
    class d implements j0.e.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ m f5020a;

        d(m mVar) {
            this.f5020a = mVar;
        }

        @Override // j0.e.a
        public void a() {
            this.f5020a.cancel();
        }
    }

    /* JADX INFO: renamed from: X1.e$f */
    /* JADX INFO: compiled from: FragmentTransitionSupport.java */
    class f extends m.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Rect f5024a;

        f(Rect rect) {
            this.f5024a = rect;
        }

        @Override // X1.m.e
        public Rect a(m mVar) {
            Rect rect = this.f5024a;
            if (rect == null || rect.isEmpty()) {
                return null;
            }
            return this.f5024a;
        }
    }

    private static boolean C(m mVar) {
        return (U.l(mVar.F()) && U.l(mVar.H()) && U.l(mVar.I())) ? false : true;
    }

    @Override // androidx.fragment.app.U
    public void A(Object obj, ArrayList<View> arrayList, ArrayList<View> arrayList2) {
        q qVar = (q) obj;
        if (qVar != null) {
            qVar.J().clear();
            qVar.J().addAll(arrayList2);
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
        int i5 = 0;
        if (mVar instanceof q) {
            q qVar = (q) mVar;
            int iT0 = qVar.t0();
            while (i5 < iT0) {
                D(qVar.s0(i5), arrayList, arrayList2);
                i5++;
            }
            return;
        }
        if (C(mVar)) {
            return;
        }
        List<View> listJ = mVar.J();
        if (listJ.size() == arrayList.size() && listJ.containsAll(arrayList)) {
            int size = arrayList2 == null ? 0 : arrayList2.size();
            while (i5 < size) {
                mVar.d(arrayList2.get(i5));
                i5++;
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
        int i5 = 0;
        if (mVar instanceof q) {
            q qVar = (q) mVar;
            int iT0 = qVar.t0();
            while (i5 < iT0) {
                b(qVar.s0(i5), arrayList);
                i5++;
            }
            return;
        }
        if (C(mVar) || !U.l(mVar.J())) {
            return;
        }
        int size = arrayList.size();
        while (i5 < size) {
            mVar.d(arrayList.get(i5));
            i5++;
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
    public void w(Fragment fragment, Object obj, p047j0.e eVar, Runnable runnable) {
        m mVar = (m) obj;
        eVar.d(new d(mVar));
        mVar.b(new C0058e(runnable));
    }

    @Override // androidx.fragment.app.U
    public void z(Object obj, View view, ArrayList<View> arrayList) {
        q qVar = (q) obj;
        List<View> listJ = qVar.J();
        listJ.clear();
        int size = arrayList.size();
        for (int i5 = 0; i5 < size; i5++) {
            U.f(listJ, arrayList.get(i5));
        }
        listJ.add(view);
        arrayList.add(view);
        b(qVar, arrayList);
    }

    /* JADX INFO: renamed from: X1.e$b */
    /* JADX INFO: compiled from: FragmentTransitionSupport.java */
    class b implements m.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ View f5010a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ArrayList f5011b;

        b(View view, ArrayList arrayList) {
            this.f5010a = view;
            this.f5011b = arrayList;
        }

        @Override // X1.m.f
        public void c(m mVar) {
            mVar.b0(this);
            this.f5010a.setVisibility(8);
            int size = this.f5011b.size();
            for (int i5 = 0; i5 < size; i5++) {
                ((View) this.f5011b.get(i5)).setVisibility(0);
            }
        }

        @Override // X1.m.f
        public void e(m mVar) {
            mVar.b0(this);
            mVar.b(this);
        }

        @Override // X1.m.f
        public void a(m mVar) {
        }

        @Override // X1.m.f
        public void b(m mVar) {
        }

        @Override // X1.m.f
        public void d(m mVar) {
        }
    }

    /* JADX INFO: renamed from: X1.e$e, reason: collision with other inner class name */
    /* JADX INFO: compiled from: FragmentTransitionSupport.java */
    class C0058e implements m.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Runnable f5022a;

        C0058e(Runnable runnable) {
            this.f5022a = runnable;
        }

        @Override // X1.m.f
        public void c(m mVar) {
            this.f5022a.run();
        }

        @Override // X1.m.f
        public void a(m mVar) {
        }

        @Override // X1.m.f
        public void b(m mVar) {
        }

        @Override // X1.m.f
        public void d(m mVar) {
        }

        @Override // X1.m.f
        public void e(m mVar) {
        }
    }
}
