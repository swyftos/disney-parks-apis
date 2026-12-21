package W1;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import p159m0.Q;

/* JADX INFO: compiled from: TransitionManager.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static m f12579a = new C1962b();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static ThreadLocal<WeakReference<S.a<ViewGroup, ArrayList<m>>>> f12580b = new ThreadLocal<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static ArrayList<ViewGroup> f12581c = new ArrayList<>();

    public static void a(ViewGroup viewGroup, m mVar) {
        if (f12581c.contains(viewGroup) || !Q.P(viewGroup)) {
            return;
        }
        f12581c.add(viewGroup);
        if (mVar == null) {
            mVar = f12579a;
        }
        m mVarClone = mVar.clone();
        d(viewGroup, mVarClone);
        C1970j.c(viewGroup, null);
        c(viewGroup, mVarClone);
    }

    static S.a<ViewGroup, ArrayList<m>> b() {
        S.a<ViewGroup, ArrayList<m>> aVar;
        WeakReference<S.a<ViewGroup, ArrayList<m>>> weakReference = f12580b.get();
        if (weakReference != null && (aVar = weakReference.get()) != null) {
            return aVar;
        }
        S.a<ViewGroup, ArrayList<m>> aVar2 = new S.a<>();
        f12580b.set(new WeakReference<>(aVar2));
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
        C1970j c1970jB = C1970j.b(viewGroup);
        if (c1970jB != null) {
            c1970jB.a();
        }
    }

    /* JADX INFO: compiled from: TransitionManager.java */
    private static class a implements ViewTreeObserver.OnPreDrawListener, View.OnAttachStateChangeListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        m f12582a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        ViewGroup f12583b;

        /* JADX INFO: renamed from: W1.o$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: TransitionManager.java */
        class C0143a extends n {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ S.a f12584a;

            C0143a(S.a aVar) {
                this.f12584a = aVar;
            }

            @Override // W1.m.f
            public void b(m mVar) {
                ((ArrayList) this.f12584a.get(a.this.f12583b)).remove(mVar);
                mVar.b0(this);
            }
        }

        a(m mVar, ViewGroup viewGroup) {
            this.f12582a = mVar;
            this.f12583b = viewGroup;
        }

        private void a() {
            this.f12583b.getViewTreeObserver().removeOnPreDrawListener(this);
            this.f12583b.removeOnAttachStateChangeListener(this);
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            a();
            if (!o.f12581c.remove(this.f12583b)) {
                return true;
            }
            S.a<ViewGroup, ArrayList<m>> aVarB = o.b();
            ArrayList<m> arrayList = aVarB.get(this.f12583b);
            ArrayList arrayList2 = null;
            if (arrayList == null) {
                arrayList = new ArrayList<>();
                aVarB.put(this.f12583b, arrayList);
            } else if (arrayList.size() > 0) {
                arrayList2 = new ArrayList(arrayList);
            }
            arrayList.add(this.f12582a);
            this.f12582a.b(new C0143a(aVarB));
            this.f12582a.o(this.f12583b, false);
            if (arrayList2 != null) {
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    ((m) it.next()).d0(this.f12583b);
                }
            }
            this.f12582a.a0(this.f12583b);
            return true;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            a();
            o.f12581c.remove(this.f12583b);
            ArrayList<m> arrayList = o.b().get(this.f12583b);
            if (arrayList != null && arrayList.size() > 0) {
                Iterator<m> it = arrayList.iterator();
                while (it.hasNext()) {
                    it.next().d0(this.f12583b);
                }
            }
            this.f12582a.p(true);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
        }
    }
}
