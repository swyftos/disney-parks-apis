package nf0;

import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.view.View;
import androidx.core.view.b1;
import androidx.core.view.c1;
import androidx.core.view.r0;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import nf0.e;

/* JADX INFO: loaded from: classes36.dex */
public abstract class b<T extends e> {
    private static TimeInterpolator e;
    protected final mf0.a a;
    protected final List<T> b = new ArrayList();
    protected final List<RecyclerView.g0> d = new ArrayList();
    protected final List<List<T>> c = new ArrayList();

    class a implements Runnable {
        final /* synthetic */ List a;

        a(List list) {
            this.a = list;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.lang.Runnable
        public void run() {
            Iterator it = this.a.iterator();
            while (it.hasNext()) {
                b.this.c((e) it.next());
            }
            this.a.clear();
            b.this.c.remove(this.a);
        }
    }

    /* JADX INFO: renamed from: nf0.b$b, reason: collision with other inner class name */
    protected static class C0020b implements c1 {
        private b a;
        private e b;
        private RecyclerView.g0 c;
        private b1 d;

        public C0020b(b bVar, e eVar, RecyclerView.g0 g0Var, b1 b1Var) {
            this.a = bVar;
            this.b = eVar;
            this.c = g0Var;
            this.d = b1Var;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public void onAnimationCancel(View view) {
            this.a.q(this.b, this.c);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public void onAnimationEnd(View view) {
            b bVar = this.a;
            e eVar = this.b;
            RecyclerView.g0 g0Var = this.c;
            this.d.g((c1) null);
            this.a = null;
            this.b = null;
            this.c = null;
            this.d = null;
            bVar.s(eVar, g0Var);
            bVar.e(eVar, g0Var);
            eVar.a(g0Var);
            bVar.d.remove(g0Var);
            bVar.f();
        }

        /* JADX WARN: Multi-variable type inference failed */
        public void onAnimationStart(View view) {
            this.a.g(this.b, this.c);
        }
    }

    public b(mf0.a aVar) {
        this.a = aVar;
    }

    private void a(RecyclerView.g0 g0Var) {
        if (g0Var == null) {
            throw new IllegalStateException("item is null");
        }
        this.d.add(g0Var);
    }

    public void b() {
        List<RecyclerView.g0> list = this.d;
        for (int size = list.size() - 1; size >= 0; size--) {
            r0.e(list.get(size).itemView).c();
        }
    }

    void c(T t) {
        t(t);
    }

    protected final boolean d() {
        return this.a.a();
    }

    public abstract void e(T t, RecyclerView.g0 g0Var);

    protected void f() {
        this.a.b();
    }

    public abstract void g(T t, RecyclerView.g0 g0Var);

    public void h() {
        k(null);
    }

    public void i() {
        m(null);
    }

    protected void j(RecyclerView.g0 g0Var) {
        this.a.endAnimation(g0Var);
    }

    public void k(RecyclerView.g0 g0Var) {
        for (int size = this.c.size() - 1; size >= 0; size--) {
            List<T> list = this.c.get(size);
            for (int size2 = list.size() - 1; size2 >= 0; size2--) {
                if (l(list.get(size2), g0Var) && g0Var != null) {
                    list.remove(size2);
                }
            }
            if (g0Var == null) {
                list.clear();
            }
            if (list.isEmpty()) {
                this.c.remove(list);
            }
        }
    }

    protected abstract boolean l(T t, RecyclerView.g0 g0Var);

    public void m(RecyclerView.g0 g0Var) {
        List<T> list = this.b;
        for (int size = list.size() - 1; size >= 0; size--) {
            if (l(list.get(size), g0Var) && g0Var != null) {
                list.remove(size);
            }
        }
        if (g0Var == null) {
            list.clear();
        }
    }

    protected void n(T t) {
        this.b.add(t);
    }

    public boolean o() {
        return !this.b.isEmpty();
    }

    public boolean p() {
        return (this.b.isEmpty() && this.d.isEmpty() && this.c.isEmpty()) ? false : true;
    }

    protected abstract void q(T t, RecyclerView.g0 g0Var);

    protected abstract void r(T t, RecyclerView.g0 g0Var);

    protected abstract void s(T t, RecyclerView.g0 g0Var);

    protected abstract void t(T t);

    public boolean u(RecyclerView.g0 g0Var) {
        return this.d.remove(g0Var);
    }

    protected void v(RecyclerView.g0 g0Var) {
        if (e == null) {
            e = new ValueAnimator().getInterpolator();
        }
        g0Var.itemView.animate().setInterpolator(e);
        j(g0Var);
    }

    public void w(boolean z, long j) {
        ArrayList arrayList = new ArrayList(this.b);
        this.b.clear();
        if (z) {
            this.c.add(arrayList);
            r0.g0(((e) arrayList.get(0)).b().itemView, new a(arrayList), j);
        } else {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                c((e) it.next());
            }
            arrayList.clear();
        }
    }

    protected void x(T t, RecyclerView.g0 g0Var, b1 b1Var) {
        b1Var.g(new C0020b(this, t, g0Var, b1Var));
        a(g0Var);
        b1Var.k();
    }
}
