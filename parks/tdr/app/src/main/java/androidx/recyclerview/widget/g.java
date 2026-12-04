package androidx.recyclerview.widget;

import Ta.Q;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.view.View;
import android.view.ViewPropertyAnimator;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: DefaultItemAnimator.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class g extends x {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static TimeInterpolator f12302s;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private ArrayList<RecyclerView.F> f12303h = new ArrayList<>();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private ArrayList<RecyclerView.F> f12304i = new ArrayList<>();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private ArrayList<j> f12305j = new ArrayList<>();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private ArrayList<i> f12306k = new ArrayList<>();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    ArrayList<ArrayList<RecyclerView.F>> f12307l = new ArrayList<>();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    ArrayList<ArrayList<j>> f12308m = new ArrayList<>();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    ArrayList<ArrayList<i>> f12309n = new ArrayList<>();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    ArrayList<RecyclerView.F> f12310o = new ArrayList<>();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    ArrayList<RecyclerView.F> f12311p = new ArrayList<>();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    ArrayList<RecyclerView.F> f12312q = new ArrayList<>();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    ArrayList<RecyclerView.F> f12313r = new ArrayList<>();

    /* JADX INFO: compiled from: DefaultItemAnimator.java */
    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ArrayList f12314a;

        a(ArrayList arrayList) {
            this.f12314a = arrayList;
        }

        @Override // java.lang.Runnable
        public void run() {
            for (j jVar : this.f12314a) {
                g.this.U(jVar.f12348a, jVar.f12349b, jVar.f12350c, jVar.f12351d, jVar.f12352e);
            }
            this.f12314a.clear();
            g.this.f12308m.remove(this.f12314a);
        }
    }

    /* JADX INFO: compiled from: DefaultItemAnimator.java */
    class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ArrayList f12316a;

        b(ArrayList arrayList) {
            this.f12316a = arrayList;
        }

        @Override // java.lang.Runnable
        public void run() {
            Iterator it = this.f12316a.iterator();
            while (it.hasNext()) {
                g.this.T((i) it.next());
            }
            this.f12316a.clear();
            g.this.f12309n.remove(this.f12316a);
        }
    }

    /* JADX INFO: compiled from: DefaultItemAnimator.java */
    class c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ArrayList f12318a;

        c(ArrayList arrayList) {
            this.f12318a = arrayList;
        }

        @Override // java.lang.Runnable
        public void run() {
            Iterator it = this.f12318a.iterator();
            while (it.hasNext()) {
                g.this.S((RecyclerView.F) it.next());
            }
            this.f12318a.clear();
            g.this.f12307l.remove(this.f12318a);
        }
    }

    /* JADX INFO: compiled from: DefaultItemAnimator.java */
    class d extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ RecyclerView.F f12320a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ViewPropertyAnimator f12321b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ View f12322c;

        d(RecyclerView.F f5, ViewPropertyAnimator viewPropertyAnimator, View view) {
            this.f12320a = f5;
            this.f12321b = viewPropertyAnimator;
            this.f12322c = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f12321b.setListener(null);
            this.f12322c.setAlpha(1.0f);
            g.this.H(this.f12320a);
            g.this.f12312q.remove(this.f12320a);
            g.this.X();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            g.this.I(this.f12320a);
        }
    }

    /* JADX INFO: compiled from: DefaultItemAnimator.java */
    class e extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ RecyclerView.F f12324a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ View f12325b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ ViewPropertyAnimator f12326c;

        e(RecyclerView.F f5, View view, ViewPropertyAnimator viewPropertyAnimator) {
            this.f12324a = f5;
            this.f12325b = view;
            this.f12326c = viewPropertyAnimator;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f12325b.setAlpha(1.0f);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f12326c.setListener(null);
            g.this.B(this.f12324a);
            g.this.f12310o.remove(this.f12324a);
            g.this.X();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            g.this.C(this.f12324a);
        }
    }

    /* JADX INFO: compiled from: DefaultItemAnimator.java */
    class f extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ RecyclerView.F f12328a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f12329b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ View f12330c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f12331d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ ViewPropertyAnimator f12332e;

        f(RecyclerView.F f5, int i5, View view, int i6, ViewPropertyAnimator viewPropertyAnimator) {
            this.f12328a = f5;
            this.f12329b = i5;
            this.f12330c = view;
            this.f12331d = i6;
            this.f12332e = viewPropertyAnimator;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            if (this.f12329b != 0) {
                this.f12330c.setTranslationX(0.0f);
            }
            if (this.f12331d != 0) {
                this.f12330c.setTranslationY(0.0f);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f12332e.setListener(null);
            g.this.F(this.f12328a);
            g.this.f12311p.remove(this.f12328a);
            g.this.X();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            g.this.G(this.f12328a);
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.g$g, reason: collision with other inner class name */
    /* JADX INFO: compiled from: DefaultItemAnimator.java */
    class C0127g extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ i f12334a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ViewPropertyAnimator f12335b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ View f12336c;

        C0127g(i iVar, ViewPropertyAnimator viewPropertyAnimator, View view) {
            this.f12334a = iVar;
            this.f12335b = viewPropertyAnimator;
            this.f12336c = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f12335b.setListener(null);
            this.f12336c.setAlpha(1.0f);
            this.f12336c.setTranslationX(0.0f);
            this.f12336c.setTranslationY(0.0f);
            g.this.D(this.f12334a.f12342a, true);
            g.this.f12313r.remove(this.f12334a.f12342a);
            g.this.X();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            g.this.E(this.f12334a.f12342a, true);
        }
    }

    /* JADX INFO: compiled from: DefaultItemAnimator.java */
    class h extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ i f12338a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ViewPropertyAnimator f12339b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ View f12340c;

        h(i iVar, ViewPropertyAnimator viewPropertyAnimator, View view) {
            this.f12338a = iVar;
            this.f12339b = viewPropertyAnimator;
            this.f12340c = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f12339b.setListener(null);
            this.f12340c.setAlpha(1.0f);
            this.f12340c.setTranslationX(0.0f);
            this.f12340c.setTranslationY(0.0f);
            g.this.D(this.f12338a.f12343b, false);
            g.this.f12313r.remove(this.f12338a.f12343b);
            g.this.X();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            g.this.E(this.f12338a.f12343b, false);
        }
    }

    /* JADX INFO: compiled from: DefaultItemAnimator.java */
    private static class j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public RecyclerView.F f12348a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f12349b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f12350c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f12351d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f12352e;

        j(RecyclerView.F f5, int i5, int i6, int i7, int i8) {
            this.f12348a = f5;
            this.f12349b = i5;
            this.f12350c = i6;
            this.f12351d = i7;
            this.f12352e = i8;
        }
    }

    private void V(RecyclerView.F f5) {
        View view = f5.itemView;
        ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
        this.f12312q.add(f5);
        viewPropertyAnimatorAnimate.setDuration(o()).alpha(0.0f).setListener(new d(f5, viewPropertyAnimatorAnimate, view)).start();
    }

    private void Y(List<i> list, RecyclerView.F f5) {
        for (int size = list.size() - 1; size >= 0; size--) {
            i iVar = list.get(size);
            if (a0(iVar, f5) && iVar.f12342a == null && iVar.f12343b == null) {
                list.remove(iVar);
            }
        }
    }

    private void Z(i iVar) {
        RecyclerView.F f5 = iVar.f12342a;
        if (f5 != null) {
            a0(iVar, f5);
        }
        RecyclerView.F f6 = iVar.f12343b;
        if (f6 != null) {
            a0(iVar, f6);
        }
    }

    private boolean a0(i iVar, RecyclerView.F f5) {
        boolean z4 = false;
        if (iVar.f12343b == f5) {
            iVar.f12343b = null;
        } else {
            if (iVar.f12342a != f5) {
                return false;
            }
            iVar.f12342a = null;
            z4 = true;
        }
        f5.itemView.setAlpha(1.0f);
        f5.itemView.setTranslationX(0.0f);
        f5.itemView.setTranslationY(0.0f);
        D(f5, z4);
        return true;
    }

    private void b0(RecyclerView.F f5) {
        if (f12302s == null) {
            f12302s = new ValueAnimator().getInterpolator();
        }
        f5.itemView.animate().setInterpolator(f12302s);
        j(f5);
    }

    @Override // androidx.recyclerview.widget.x
    @SuppressLint({"UnknownNullness"})
    public boolean A(RecyclerView.F f5) {
        b0(f5);
        this.f12303h.add(f5);
        return true;
    }

    void S(RecyclerView.F f5) {
        View view = f5.itemView;
        ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
        this.f12310o.add(f5);
        viewPropertyAnimatorAnimate.alpha(1.0f).setDuration(l()).setListener(new e(f5, view, viewPropertyAnimatorAnimate)).start();
    }

    void T(i iVar) {
        RecyclerView.F f5 = iVar.f12342a;
        View view = f5 == null ? null : f5.itemView;
        RecyclerView.F f6 = iVar.f12343b;
        View view2 = f6 != null ? f6.itemView : null;
        if (view != null) {
            ViewPropertyAnimator duration = view.animate().setDuration(m());
            this.f12313r.add(iVar.f12342a);
            duration.translationX(iVar.f12346e - iVar.f12344c);
            duration.translationY(iVar.f12347f - iVar.f12345d);
            duration.alpha(0.0f).setListener(new C0127g(iVar, duration, view)).start();
        }
        if (view2 != null) {
            ViewPropertyAnimator viewPropertyAnimatorAnimate = view2.animate();
            this.f12313r.add(iVar.f12343b);
            viewPropertyAnimatorAnimate.translationX(0.0f).translationY(0.0f).setDuration(m()).alpha(1.0f).setListener(new h(iVar, viewPropertyAnimatorAnimate, view2)).start();
        }
    }

    void U(RecyclerView.F f5, int i5, int i6, int i7, int i8) {
        View view = f5.itemView;
        int i9 = i7 - i5;
        int i10 = i8 - i6;
        if (i9 != 0) {
            view.animate().translationX(0.0f);
        }
        if (i10 != 0) {
            view.animate().translationY(0.0f);
        }
        ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
        this.f12311p.add(f5);
        viewPropertyAnimatorAnimate.setDuration(n()).setListener(new f(f5, i9, view, i10, viewPropertyAnimatorAnimate)).start();
    }

    void W(List<RecyclerView.F> list) {
        for (int size = list.size() - 1; size >= 0; size--) {
            list.get(size).itemView.animate().cancel();
        }
    }

    void X() {
        if (p()) {
            return;
        }
        i();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public boolean g(RecyclerView.F f5, List<Object> list) {
        return !list.isEmpty() || super.g(f5, list);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    @SuppressLint({"UnknownNullness"})
    public void j(RecyclerView.F f5) {
        View view = f5.itemView;
        view.animate().cancel();
        int size = this.f12305j.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            if (this.f12305j.get(size).f12348a == f5) {
                view.setTranslationY(0.0f);
                view.setTranslationX(0.0f);
                F(f5);
                this.f12305j.remove(size);
            }
        }
        Y(this.f12306k, f5);
        if (this.f12303h.remove(f5)) {
            view.setAlpha(1.0f);
            H(f5);
        }
        if (this.f12304i.remove(f5)) {
            view.setAlpha(1.0f);
            B(f5);
        }
        for (int size2 = this.f12309n.size() - 1; size2 >= 0; size2--) {
            ArrayList<i> arrayList = this.f12309n.get(size2);
            Y(arrayList, f5);
            if (arrayList.isEmpty()) {
                this.f12309n.remove(size2);
            }
        }
        for (int size3 = this.f12308m.size() - 1; size3 >= 0; size3--) {
            ArrayList<j> arrayList2 = this.f12308m.get(size3);
            for (int size4 = arrayList2.size() - 1; size4 >= 0; size4--) {
                if (arrayList2.get(size4).f12348a == f5) {
                    view.setTranslationY(0.0f);
                    view.setTranslationX(0.0f);
                    F(f5);
                    arrayList2.remove(size4);
                    if (!arrayList2.isEmpty()) {
                        break;
                    }
                    this.f12308m.remove(size3);
                    break;
                }
            }
        }
        for (int size5 = this.f12307l.size() - 1; size5 >= 0; size5--) {
            ArrayList<RecyclerView.F> arrayList3 = this.f12307l.get(size5);
            if (arrayList3.remove(f5)) {
                view.setAlpha(1.0f);
                B(f5);
                if (arrayList3.isEmpty()) {
                    this.f12307l.remove(size5);
                }
            }
        }
        this.f12312q.remove(f5);
        this.f12310o.remove(f5);
        this.f12313r.remove(f5);
        this.f12311p.remove(f5);
        X();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public void k() {
        int size = this.f12305j.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            j jVar = this.f12305j.get(size);
            View view = jVar.f12348a.itemView;
            view.setTranslationY(0.0f);
            view.setTranslationX(0.0f);
            F(jVar.f12348a);
            this.f12305j.remove(size);
        }
        for (int size2 = this.f12303h.size() - 1; size2 >= 0; size2--) {
            H(this.f12303h.get(size2));
            this.f12303h.remove(size2);
        }
        int size3 = this.f12304i.size();
        while (true) {
            size3--;
            if (size3 < 0) {
                break;
            }
            RecyclerView.F f5 = this.f12304i.get(size3);
            f5.itemView.setAlpha(1.0f);
            B(f5);
            this.f12304i.remove(size3);
        }
        for (int size4 = this.f12306k.size() - 1; size4 >= 0; size4--) {
            Z(this.f12306k.get(size4));
        }
        this.f12306k.clear();
        if (p()) {
            for (int size5 = this.f12308m.size() - 1; size5 >= 0; size5--) {
                ArrayList<j> arrayList = this.f12308m.get(size5);
                for (int size6 = arrayList.size() - 1; size6 >= 0; size6--) {
                    j jVar2 = arrayList.get(size6);
                    View view2 = jVar2.f12348a.itemView;
                    view2.setTranslationY(0.0f);
                    view2.setTranslationX(0.0f);
                    F(jVar2.f12348a);
                    arrayList.remove(size6);
                    if (arrayList.isEmpty()) {
                        this.f12308m.remove(arrayList);
                    }
                }
            }
            for (int size7 = this.f12307l.size() - 1; size7 >= 0; size7--) {
                ArrayList<RecyclerView.F> arrayList2 = this.f12307l.get(size7);
                for (int size8 = arrayList2.size() - 1; size8 >= 0; size8--) {
                    RecyclerView.F f6 = arrayList2.get(size8);
                    f6.itemView.setAlpha(1.0f);
                    B(f6);
                    arrayList2.remove(size8);
                    if (arrayList2.isEmpty()) {
                        this.f12307l.remove(arrayList2);
                    }
                }
            }
            for (int size9 = this.f12309n.size() - 1; size9 >= 0; size9--) {
                ArrayList<i> arrayList3 = this.f12309n.get(size9);
                for (int size10 = arrayList3.size() - 1; size10 >= 0; size10--) {
                    Z(arrayList3.get(size10));
                    if (arrayList3.isEmpty()) {
                        this.f12309n.remove(arrayList3);
                    }
                }
            }
            W(this.f12312q);
            W(this.f12311p);
            W(this.f12310o);
            W(this.f12313r);
            i();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public boolean p() {
        return (this.f12304i.isEmpty() && this.f12306k.isEmpty() && this.f12305j.isEmpty() && this.f12303h.isEmpty() && this.f12311p.isEmpty() && this.f12312q.isEmpty() && this.f12310o.isEmpty() && this.f12313r.isEmpty() && this.f12308m.isEmpty() && this.f12307l.isEmpty() && this.f12309n.isEmpty()) ? false : true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public void v() {
        boolean zIsEmpty = this.f12303h.isEmpty();
        boolean zIsEmpty2 = this.f12305j.isEmpty();
        boolean zIsEmpty3 = this.f12306k.isEmpty();
        boolean zIsEmpty4 = this.f12304i.isEmpty();
        if (zIsEmpty && zIsEmpty2 && zIsEmpty4 && zIsEmpty3) {
            return;
        }
        Iterator<RecyclerView.F> it = this.f12303h.iterator();
        while (it.hasNext()) {
            V(it.next());
        }
        this.f12303h.clear();
        if (!zIsEmpty2) {
            ArrayList<j> arrayList = new ArrayList<>();
            arrayList.addAll(this.f12305j);
            this.f12308m.add(arrayList);
            this.f12305j.clear();
            a aVar = new a(arrayList);
            if (zIsEmpty) {
                aVar.run();
            } else {
                Q.d0(arrayList.get(0).f12348a.itemView, aVar, o());
            }
        }
        if (!zIsEmpty3) {
            ArrayList<i> arrayList2 = new ArrayList<>();
            arrayList2.addAll(this.f12306k);
            this.f12309n.add(arrayList2);
            this.f12306k.clear();
            b bVar = new b(arrayList2);
            if (zIsEmpty) {
                bVar.run();
            } else {
                Q.d0(arrayList2.get(0).f12342a.itemView, bVar, o());
            }
        }
        if (zIsEmpty4) {
            return;
        }
        ArrayList<RecyclerView.F> arrayList3 = new ArrayList<>();
        arrayList3.addAll(this.f12304i);
        this.f12307l.add(arrayList3);
        this.f12304i.clear();
        c cVar = new c(arrayList3);
        if (zIsEmpty && zIsEmpty2 && zIsEmpty3) {
            cVar.run();
        } else {
            Q.d0(arrayList3.get(0).itemView, cVar, (!zIsEmpty ? o() : 0L) + Math.max(!zIsEmpty2 ? n() : 0L, zIsEmpty3 ? 0L : m()));
        }
    }

    @Override // androidx.recyclerview.widget.x
    @SuppressLint({"UnknownNullness"})
    public boolean x(RecyclerView.F f5) {
        b0(f5);
        f5.itemView.setAlpha(0.0f);
        this.f12304i.add(f5);
        return true;
    }

    @Override // androidx.recyclerview.widget.x
    @SuppressLint({"UnknownNullness"})
    public boolean y(RecyclerView.F f5, RecyclerView.F f6, int i5, int i6, int i7, int i8) {
        if (f5 == f6) {
            return z(f5, i5, i6, i7, i8);
        }
        float translationX = f5.itemView.getTranslationX();
        float translationY = f5.itemView.getTranslationY();
        float alpha = f5.itemView.getAlpha();
        b0(f5);
        int i9 = (int) ((i7 - i5) - translationX);
        int i10 = (int) ((i8 - i6) - translationY);
        f5.itemView.setTranslationX(translationX);
        f5.itemView.setTranslationY(translationY);
        f5.itemView.setAlpha(alpha);
        if (f6 != null) {
            b0(f6);
            f6.itemView.setTranslationX(-i9);
            f6.itemView.setTranslationY(-i10);
            f6.itemView.setAlpha(0.0f);
        }
        this.f12306k.add(new i(f5, f6, i5, i6, i7, i8));
        return true;
    }

    @Override // androidx.recyclerview.widget.x
    @SuppressLint({"UnknownNullness"})
    public boolean z(RecyclerView.F f5, int i5, int i6, int i7, int i8) {
        View view = f5.itemView;
        int translationX = i5 + ((int) view.getTranslationX());
        int translationY = i6 + ((int) f5.itemView.getTranslationY());
        b0(f5);
        int i9 = i7 - translationX;
        int i10 = i8 - translationY;
        if (i9 == 0 && i10 == 0) {
            F(f5);
            return false;
        }
        if (i9 != 0) {
            view.setTranslationX(-i9);
        }
        if (i10 != 0) {
            view.setTranslationY(-i10);
        }
        this.f12305j.add(new j(f5, translationX, translationY, i7, i8));
        return true;
    }

    /* JADX INFO: compiled from: DefaultItemAnimator.java */
    private static class i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public RecyclerView.F f12342a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public RecyclerView.F f12343b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f12344c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f12345d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f12346e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f12347f;

        private i(RecyclerView.F f5, RecyclerView.F f6) {
            this.f12342a = f5;
            this.f12343b = f6;
        }

        @SuppressLint({"UnknownNullness"})
        public String toString() {
            return "ChangeInfo{oldHolder=" + this.f12342a + ", newHolder=" + this.f12343b + ", fromX=" + this.f12344c + ", fromY=" + this.f12345d + ", toX=" + this.f12346e + ", toY=" + this.f12347f + '}';
        }

        i(RecyclerView.F f5, RecyclerView.F f6, int i5, int i6, int i7, int i8) {
            this(f5, f6);
            this.f12344c = i5;
            this.f12345d = i6;
            this.f12346e = i7;
            this.f12347f = i8;
        }
    }
}
