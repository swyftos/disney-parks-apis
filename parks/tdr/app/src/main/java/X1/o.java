package X1;

import Ta.Q;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: TransitionManager.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static m f5084a = new C0724b();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static ThreadLocal<WeakReference<S.a<ViewGroup, ArrayList<m>>>> f5085b = new ThreadLocal<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static ArrayList<ViewGroup> f5086c = new ArrayList<>();

    public static void a(ViewGroup viewGroup, m mVar) {
        if (f5086c.contains(viewGroup) || !Q.P(viewGroup)) {
            return;
        }
        f5086c.add(viewGroup);
        if (mVar == null) {
            mVar = f5084a;
        }
        m mVarClone = mVar.clone();
        d(viewGroup, mVarClone);
        C0732j.c(viewGroup, null);
        c(viewGroup, mVarClone);
    }

    static S.a<ViewGroup, ArrayList<m>> b() {
        S.a<ViewGroup, ArrayList<m>> aVar;
        WeakReference<S.a<ViewGroup, ArrayList<m>>> weakReference = f5085b.get();
        if (weakReference != null && (aVar = weakReference.get()) != null) {
            return aVar;
        }
        S.a<ViewGroup, ArrayList<m>> aVar2 = new S.a<>();
        f5085b.set(new WeakReference<>(aVar2));
        return aVar2;
    }

    private static void c(ViewGroup viewGroup, m mVar) {
        if (mVar == null || viewGroup == null) {
            return;
        }
        a aVar = new a(mVar, viewGroup);
        viewGroup.addOnAttachStateChangeListener(aVar);
        viewGroup.getViewTreeObserver().addOnPreDrawListener(aVar);
    }

    private static void d(ViewGroup viewGroup, m mVar) {
        ArrayList<m> arrayList = b().get(viewGroup);
        if (arrayList != null && arrayList.size() > 0) {
            Iterator<m> it = arrayList.iterator();
            while (it.hasNext()) {
                it.next().Z(viewGroup);
            }
        }
        if (mVar != null) {
            mVar.o(viewGroup, true);
        }
        C0732j c0732jB = C0732j.b(viewGroup);
        if (c0732jB != null) {
            c0732jB.a();
        }
    }

    /* JADX INFO: compiled from: TransitionManager.java */
    private static class a implements ViewTreeObserver.OnPreDrawListener, View.OnAttachStateChangeListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        m f5087a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        ViewGroup f5088b;

        /* JADX INFO: renamed from: X1.o$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: TransitionManager.java */
        class C0059a extends n {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ S.a f5089a;

            C0059a(S.a aVar) {
                this.f5089a = aVar;
            }

            @Override // X1.m.f
            public void c(m mVar) {
                ((ArrayList) this.f5089a.get(a.this.f5088b)).remove(mVar);
                mVar.b0(this);
            }
        }

        a(m mVar, ViewGroup viewGroup) {
            this.f5087a = mVar;
            this.f5088b = viewGroup;
        }

        private void a() {
            this.f5088b.getViewTreeObserver().removeOnPreDrawListener(this);
            this.f5088b.removeOnAttachStateChangeListener(this);
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            a();
            if (!o.f5086c.remove(this.f5088b)) {
                return true;
            }
            S.a<ViewGroup, ArrayList<m>> aVarB = o.b();
            ArrayList<m> arrayList = aVarB.get(this.f5088b);
            ArrayList arrayList2 = null;
            if (arrayList == null) {
                arrayList = new ArrayList<>();
                aVarB.put(this.f5088b, arrayList);
            } else if (arrayList.size() > 0) {
                arrayList2 = new ArrayList(arrayList);
            }
            arrayList.add(this.f5087a);
            this.f5087a.b(new C0059a(aVarB));
            this.f5087a.o(this.f5088b, false);
            if (arrayList2 != null) {
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    ((m) it.next()).d0(this.f5088b);
                }
            }
            this.f5087a.a0(this.f5088b);
            return true;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            a();
            o.f5086c.remove(this.f5088b);
            ArrayList<m> arrayList = o.b().get(this.f5088b);
            if (arrayList != null && arrayList.size() > 0) {
                Iterator<m> it = arrayList.iterator();
                while (it.hasNext()) {
                    it.next().d0(this.f5088b);
                }
            }
            this.f5087a.p(true);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
        }
    }
}
