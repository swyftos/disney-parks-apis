package androidx.recyclerview.widget;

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
import p159m0.Q;

/* JADX INFO: compiled from: DefaultItemAnimator.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class g extends x {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static TimeInterpolator f21654s;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private ArrayList<RecyclerView.F> f21655h = new ArrayList<>();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private ArrayList<RecyclerView.F> f21656i = new ArrayList<>();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private ArrayList<j> f21657j = new ArrayList<>();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private ArrayList<i> f21658k = new ArrayList<>();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    ArrayList<ArrayList<RecyclerView.F>> f21659l = new ArrayList<>();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    ArrayList<ArrayList<j>> f21660m = new ArrayList<>();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    ArrayList<ArrayList<i>> f21661n = new ArrayList<>();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    ArrayList<RecyclerView.F> f21662o = new ArrayList<>();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    ArrayList<RecyclerView.F> f21663p = new ArrayList<>();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    ArrayList<RecyclerView.F> f21664q = new ArrayList<>();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    ArrayList<RecyclerView.F> f21665r = new ArrayList<>();

    /* JADX INFO: compiled from: DefaultItemAnimator.java */
    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ArrayList f21666a;

        a(ArrayList arrayList) {
            this.f21666a = arrayList;
        }

        @Override // java.lang.Runnable
        public void run() {
            for (j jVar : this.f21666a) {
                g.this.U(jVar.f21700a, jVar.f21701b, jVar.f21702c, jVar.f21703d, jVar.f21704e);
            }
            this.f21666a.clear();
            g.this.f21660m.remove(this.f21666a);
        }
    }

    /* JADX INFO: compiled from: DefaultItemAnimator.java */
    class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ArrayList f21668a;

        b(ArrayList arrayList) {
            this.f21668a = arrayList;
        }

        @Override // java.lang.Runnable
        public void run() {
            Iterator it = this.f21668a.iterator();
            while (it.hasNext()) {
                g.this.T((i) it.next());
            }
            this.f21668a.clear();
            g.this.f21661n.remove(this.f21668a);
        }
    }

    /* JADX INFO: compiled from: DefaultItemAnimator.java */
    class c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ArrayList f21670a;

        c(ArrayList arrayList) {
            this.f21670a = arrayList;
        }

        @Override // java.lang.Runnable
        public void run() {
            Iterator it = this.f21670a.iterator();
            while (it.hasNext()) {
                g.this.S((RecyclerView.F) it.next());
            }
            this.f21670a.clear();
            g.this.f21659l.remove(this.f21670a);
        }
    }

    /* JADX INFO: compiled from: DefaultItemAnimator.java */
    class d extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ RecyclerView.F f21672a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ViewPropertyAnimator f21673b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ View f21674c;

        d(RecyclerView.F f10, ViewPropertyAnimator viewPropertyAnimator, View view) {
            this.f21672a = f10;
            this.f21673b = viewPropertyAnimator;
            this.f21674c = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f21673b.setListener(null);
            this.f21674c.setAlpha(1.0f);
            g.this.H(this.f21672a);
            g.this.f21664q.remove(this.f21672a);
            g.this.X();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            g.this.I(this.f21672a);
        }
    }

    /* JADX INFO: compiled from: DefaultItemAnimator.java */
    class e extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ RecyclerView.F f21676a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ View f21677b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ ViewPropertyAnimator f21678c;

        e(RecyclerView.F f10, View view, ViewPropertyAnimator viewPropertyAnimator) {
            this.f21676a = f10;
            this.f21677b = view;
            this.f21678c = viewPropertyAnimator;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f21677b.setAlpha(1.0f);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f21678c.setListener(null);
            g.this.B(this.f21676a);
            g.this.f21662o.remove(this.f21676a);
            g.this.X();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            g.this.C(this.f21676a);
        }
    }

    /* JADX INFO: compiled from: DefaultItemAnimator.java */
    class f extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ RecyclerView.F f21680a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f21681b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ View f21682c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f21683d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ ViewPropertyAnimator f21684e;

        f(RecyclerView.F f10, int i10, View view, int i11, ViewPropertyAnimator viewPropertyAnimator) {
            this.f21680a = f10;
            this.f21681b = i10;
            this.f21682c = view;
            this.f21683d = i11;
            this.f21684e = viewPropertyAnimator;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            if (this.f21681b != 0) {
                this.f21682c.setTranslationX(0.0f);
            }
            if (this.f21683d != 0) {
                this.f21682c.setTranslationY(0.0f);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f21684e.setListener(null);
            g.this.F(this.f21680a);
            g.this.f21663p.remove(this.f21680a);
            g.this.X();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            g.this.G(this.f21680a);
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.g$g, reason: collision with other inner class name */
    /* JADX INFO: compiled from: DefaultItemAnimator.java */
    class C0243g extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ i f21686a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ViewPropertyAnimator f21687b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ View f21688c;

        C0243g(i iVar, ViewPropertyAnimator viewPropertyAnimator, View view) {
            this.f21686a = iVar;
            this.f21687b = viewPropertyAnimator;
            this.f21688c = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f21687b.setListener(null);
            this.f21688c.setAlpha(1.0f);
            this.f21688c.setTranslationX(0.0f);
            this.f21688c.setTranslationY(0.0f);
            g.this.D(this.f21686a.f21694a, true);
            g.this.f21665r.remove(this.f21686a.f21694a);
            g.this.X();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            g.this.E(this.f21686a.f21694a, true);
        }
    }

    /* JADX INFO: compiled from: DefaultItemAnimator.java */
    class h extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ i f21690a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ViewPropertyAnimator f21691b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ View f21692c;

        h(i iVar, ViewPropertyAnimator viewPropertyAnimator, View view) {
            this.f21690a = iVar;
            this.f21691b = viewPropertyAnimator;
            this.f21692c = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.f21691b.setListener(null);
            this.f21692c.setAlpha(1.0f);
            this.f21692c.setTranslationX(0.0f);
            this.f21692c.setTranslationY(0.0f);
            g.this.D(this.f21690a.f21695b, false);
            g.this.f21665r.remove(this.f21690a.f21695b);
            g.this.X();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            g.this.E(this.f21690a.f21695b, false);
        }
    }

    /* JADX INFO: compiled from: DefaultItemAnimator.java */
    private static class j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public RecyclerView.F f21700a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f21701b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f21702c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f21703d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f21704e;

        j(RecyclerView.F f10, int i10, int i11, int i12, int i13) {
            this.f21700a = f10;
            this.f21701b = i10;
            this.f21702c = i11;
            this.f21703d = i12;
            this.f21704e = i13;
        }
    }

    private void V(RecyclerView.F f10) {
        View view = f10.itemView;
        ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
        this.f21664q.add(f10);
        viewPropertyAnimatorAnimate.setDuration(o()).alpha(0.0f).setListener(new d(f10, viewPropertyAnimatorAnimate, view)).start();
    }

    private void Y(List<i> list, RecyclerView.F f10) {
        for (int size = list.size() - 1; size >= 0; size--) {
            i iVar = list.get(size);
            if (a0(iVar, f10) && iVar.f21694a == null && iVar.f21695b == null) {
                list.remove(iVar);
            }
        }
    }

    private void Z(i iVar) {
        RecyclerView.F f10 = iVar.f21694a;
        if (f10 != null) {
            a0(iVar, f10);
        }
        RecyclerView.F f11 = iVar.f21695b;
        if (f11 != null) {
            a0(iVar, f11);
        }
    }

    private boolean a0(i iVar, RecyclerView.F f10) {
        boolean z10 = false;
        if (iVar.f21695b == f10) {
            iVar.f21695b = null;
        } else {
            if (iVar.f21694a != f10) {
                return false;
            }
            iVar.f21694a = null;
            z10 = true;
        }
        f10.itemView.setAlpha(1.0f);
        f10.itemView.setTranslationX(0.0f);
        f10.itemView.setTranslationY(0.0f);
        D(f10, z10);
        return true;
    }

    private void b0(RecyclerView.F f10) {
        if (f21654s == null) {
            f21654s = new ValueAnimator().getInterpolator();
        }
        f10.itemView.animate().setInterpolator(f21654s);
        j(f10);
    }

    @Override // androidx.recyclerview.widget.x
    @SuppressLint({"UnknownNullness"})
    public boolean A(RecyclerView.F f10) {
        b0(f10);
        this.f21655h.add(f10);
        return true;
    }

    void S(RecyclerView.F f10) {
        View view = f10.itemView;
        ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
        this.f21662o.add(f10);
        viewPropertyAnimatorAnimate.alpha(1.0f).setDuration(l()).setListener(new e(f10, view, viewPropertyAnimatorAnimate)).start();
    }

    void T(i iVar) {
        RecyclerView.F f10 = iVar.f21694a;
        View view = f10 == null ? null : f10.itemView;
        RecyclerView.F f11 = iVar.f21695b;
        View view2 = f11 != null ? f11.itemView : null;
        if (view != null) {
            ViewPropertyAnimator duration = view.animate().setDuration(m());
            this.f21665r.add(iVar.f21694a);
            duration.translationX(iVar.f21698e - iVar.f21696c);
            duration.translationY(iVar.f21699f - iVar.f21697d);
            duration.alpha(0.0f).setListener(new C0243g(iVar, duration, view)).start();
        }
        if (view2 != null) {
            ViewPropertyAnimator viewPropertyAnimatorAnimate = view2.animate();
            this.f21665r.add(iVar.f21695b);
            viewPropertyAnimatorAnimate.translationX(0.0f).translationY(0.0f).setDuration(m()).alpha(1.0f).setListener(new h(iVar, viewPropertyAnimatorAnimate, view2)).start();
        }
    }

    void U(RecyclerView.F f10, int i10, int i11, int i12, int i13) {
        View view = f10.itemView;
        int i14 = i12 - i10;
        int i15 = i13 - i11;
        if (i14 != 0) {
            view.animate().translationX(0.0f);
        }
        if (i15 != 0) {
            view.animate().translationY(0.0f);
        }
        ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
        this.f21663p.add(f10);
        viewPropertyAnimatorAnimate.setDuration(n()).setListener(new f(f10, i14, view, i15, viewPropertyAnimatorAnimate)).start();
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
    public boolean g(RecyclerView.F f10, List<Object> list) {
        return !list.isEmpty() || super.g(f10, list);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    @SuppressLint({"UnknownNullness"})
    public void j(RecyclerView.F f10) {
        View view = f10.itemView;
        view.animate().cancel();
        int size = this.f21657j.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            if (this.f21657j.get(size).f21700a == f10) {
                view.setTranslationY(0.0f);
                view.setTranslationX(0.0f);
                F(f10);
                this.f21657j.remove(size);
            }
        }
        Y(this.f21658k, f10);
        if (this.f21655h.remove(f10)) {
            view.setAlpha(1.0f);
            H(f10);
        }
        if (this.f21656i.remove(f10)) {
            view.setAlpha(1.0f);
            B(f10);
        }
        for (int size2 = this.f21661n.size() - 1; size2 >= 0; size2--) {
            ArrayList<i> arrayList = this.f21661n.get(size2);
            Y(arrayList, f10);
            if (arrayList.isEmpty()) {
                this.f21661n.remove(size2);
            }
        }
        for (int size3 = this.f21660m.size() - 1; size3 >= 0; size3--) {
            ArrayList<j> arrayList2 = this.f21660m.get(size3);
            for (int size4 = arrayList2.size() - 1; size4 >= 0; size4--) {
                if (arrayList2.get(size4).f21700a == f10) {
                    view.setTranslationY(0.0f);
                    view.setTranslationX(0.0f);
                    F(f10);
                    arrayList2.remove(size4);
                    if (!arrayList2.isEmpty()) {
                        break;
                    }
                    this.f21660m.remove(size3);
                    break;
                }
            }
        }
        for (int size5 = this.f21659l.size() - 1; size5 >= 0; size5--) {
            ArrayList<RecyclerView.F> arrayList3 = this.f21659l.get(size5);
            if (arrayList3.remove(f10)) {
                view.setAlpha(1.0f);
                B(f10);
                if (arrayList3.isEmpty()) {
                    this.f21659l.remove(size5);
                }
            }
        }
        this.f21664q.remove(f10);
        this.f21662o.remove(f10);
        this.f21665r.remove(f10);
        this.f21663p.remove(f10);
        X();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public void k() {
        int size = this.f21657j.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            j jVar = this.f21657j.get(size);
            View view = jVar.f21700a.itemView;
            view.setTranslationY(0.0f);
            view.setTranslationX(0.0f);
            F(jVar.f21700a);
            this.f21657j.remove(size);
        }
        for (int size2 = this.f21655h.size() - 1; size2 >= 0; size2--) {
            H(this.f21655h.get(size2));
            this.f21655h.remove(size2);
        }
        int size3 = this.f21656i.size();
        while (true) {
            size3--;
            if (size3 < 0) {
                break;
            }
            RecyclerView.F f10 = this.f21656i.get(size3);
            f10.itemView.setAlpha(1.0f);
            B(f10);
            this.f21656i.remove(size3);
        }
        for (int size4 = this.f21658k.size() - 1; size4 >= 0; size4--) {
            Z(this.f21658k.get(size4));
        }
        this.f21658k.clear();
        if (p()) {
            for (int size5 = this.f21660m.size() - 1; size5 >= 0; size5--) {
                ArrayList<j> arrayList = this.f21660m.get(size5);
                for (int size6 = arrayList.size() - 1; size6 >= 0; size6--) {
                    j jVar2 = arrayList.get(size6);
                    View view2 = jVar2.f21700a.itemView;
                    view2.setTranslationY(0.0f);
                    view2.setTranslationX(0.0f);
                    F(jVar2.f21700a);
                    arrayList.remove(size6);
                    if (arrayList.isEmpty()) {
                        this.f21660m.remove(arrayList);
                    }
                }
            }
            for (int size7 = this.f21659l.size() - 1; size7 >= 0; size7--) {
                ArrayList<RecyclerView.F> arrayList2 = this.f21659l.get(size7);
                for (int size8 = arrayList2.size() - 1; size8 >= 0; size8--) {
                    RecyclerView.F f11 = arrayList2.get(size8);
                    f11.itemView.setAlpha(1.0f);
                    B(f11);
                    arrayList2.remove(size8);
                    if (arrayList2.isEmpty()) {
                        this.f21659l.remove(arrayList2);
                    }
                }
            }
            for (int size9 = this.f21661n.size() - 1; size9 >= 0; size9--) {
                ArrayList<i> arrayList3 = this.f21661n.get(size9);
                for (int size10 = arrayList3.size() - 1; size10 >= 0; size10--) {
                    Z(arrayList3.get(size10));
                    if (arrayList3.isEmpty()) {
                        this.f21661n.remove(arrayList3);
                    }
                }
            }
            W(this.f21664q);
            W(this.f21663p);
            W(this.f21662o);
            W(this.f21665r);
            i();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public boolean p() {
        return (this.f21656i.isEmpty() && this.f21658k.isEmpty() && this.f21657j.isEmpty() && this.f21655h.isEmpty() && this.f21663p.isEmpty() && this.f21664q.isEmpty() && this.f21662o.isEmpty() && this.f21665r.isEmpty() && this.f21660m.isEmpty() && this.f21659l.isEmpty() && this.f21661n.isEmpty()) ? false : true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public void v() {
        boolean zIsEmpty = this.f21655h.isEmpty();
        boolean zIsEmpty2 = this.f21657j.isEmpty();
        boolean zIsEmpty3 = this.f21658k.isEmpty();
        boolean zIsEmpty4 = this.f21656i.isEmpty();
        if (zIsEmpty && zIsEmpty2 && zIsEmpty4 && zIsEmpty3) {
            return;
        }
        Iterator<RecyclerView.F> it = this.f21655h.iterator();
        while (it.hasNext()) {
            V(it.next());
        }
        this.f21655h.clear();
        if (!zIsEmpty2) {
            ArrayList<j> arrayList = new ArrayList<>();
            arrayList.addAll(this.f21657j);
            this.f21660m.add(arrayList);
            this.f21657j.clear();
            a aVar = new a(arrayList);
            if (zIsEmpty) {
                aVar.run();
            } else {
                Q.d0(arrayList.get(0).f21700a.itemView, aVar, o());
            }
        }
        if (!zIsEmpty3) {
            ArrayList<i> arrayList2 = new ArrayList<>();
            arrayList2.addAll(this.f21658k);
            this.f21661n.add(arrayList2);
            this.f21658k.clear();
            b bVar = new b(arrayList2);
            if (zIsEmpty) {
                bVar.run();
            } else {
                Q.d0(arrayList2.get(0).f21694a.itemView, bVar, o());
            }
        }
        if (zIsEmpty4) {
            return;
        }
        ArrayList<RecyclerView.F> arrayList3 = new ArrayList<>();
        arrayList3.addAll(this.f21656i);
        this.f21659l.add(arrayList3);
        this.f21656i.clear();
        c cVar = new c(arrayList3);
        if (zIsEmpty && zIsEmpty2 && zIsEmpty3) {
            cVar.run();
        } else {
            Q.d0(arrayList3.get(0).itemView, cVar, (!zIsEmpty ? o() : 0L) + Math.max(!zIsEmpty2 ? n() : 0L, zIsEmpty3 ? 0L : m()));
        }
    }

    @Override // androidx.recyclerview.widget.x
    @SuppressLint({"UnknownNullness"})
    public boolean x(RecyclerView.F f10) {
        b0(f10);
        f10.itemView.setAlpha(0.0f);
        this.f21656i.add(f10);
        return true;
    }

    @Override // androidx.recyclerview.widget.x
    @SuppressLint({"UnknownNullness"})
    public boolean y(RecyclerView.F f10, RecyclerView.F f11, int i10, int i11, int i12, int i13) {
        if (f10 == f11) {
            return z(f10, i10, i11, i12, i13);
        }
        float translationX = f10.itemView.getTranslationX();
        float translationY = f10.itemView.getTranslationY();
        float alpha = f10.itemView.getAlpha();
        b0(f10);
        int i14 = (int) ((i12 - i10) - translationX);
        int i15 = (int) ((i13 - i11) - translationY);
        f10.itemView.setTranslationX(translationX);
        f10.itemView.setTranslationY(translationY);
        f10.itemView.setAlpha(alpha);
        if (f11 != null) {
            b0(f11);
            f11.itemView.setTranslationX(-i14);
            f11.itemView.setTranslationY(-i15);
            f11.itemView.setAlpha(0.0f);
        }
        this.f21658k.add(new i(f10, f11, i10, i11, i12, i13));
        return true;
    }

    @Override // androidx.recyclerview.widget.x
    @SuppressLint({"UnknownNullness"})
    public boolean z(RecyclerView.F f10, int i10, int i11, int i12, int i13) {
        View view = f10.itemView;
        int translationX = i10 + ((int) view.getTranslationX());
        int translationY = i11 + ((int) f10.itemView.getTranslationY());
        b0(f10);
        int i14 = i12 - translationX;
        int i15 = i13 - translationY;
        if (i14 == 0 && i15 == 0) {
            F(f10);
            return false;
        }
        if (i14 != 0) {
            view.setTranslationX(-i14);
        }
        if (i15 != 0) {
            view.setTranslationY(-i15);
        }
        this.f21657j.add(new j(f10, translationX, translationY, i12, i13));
        return true;
    }

    /* JADX INFO: compiled from: DefaultItemAnimator.java */
    private static class i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public RecyclerView.F f21694a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public RecyclerView.F f21695b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f21696c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f21697d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f21698e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f21699f;

        private i(RecyclerView.F f10, RecyclerView.F f11) {
            this.f21694a = f10;
            this.f21695b = f11;
        }

        @SuppressLint({"UnknownNullness"})
        public String toString() {
            return "ChangeInfo{oldHolder=" + this.f21694a + ", newHolder=" + this.f21695b + ", fromX=" + this.f21696c + ", fromY=" + this.f21697d + ", toX=" + this.f21698e + ", toY=" + this.f21699f + '}';
        }

        i(RecyclerView.F f10, RecyclerView.F f11, int i10, int i11, int i12, int i13) {
            this(f10, f11);
            this.f21696c = i10;
            this.f21697d = i11;
            this.f21698e = i12;
            this.f21699f = i13;
        }
    }
}
