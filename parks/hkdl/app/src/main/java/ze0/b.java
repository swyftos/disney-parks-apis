package ze0;

import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.view.View;
import androidx.core.view.a1;
import androidx.core.view.b1;
import androidx.core.view.q0;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import ze0.e;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public abstract class b<T extends e> {
    private static TimeInterpolator e;
    protected final ye0.a a;
    protected final List<T> b = new ArrayList();
    protected final List<RecyclerView.f0> d = new ArrayList();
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

    /* JADX INFO: renamed from: ze0.b$b, reason: collision with other inner class name */
    protected static class C0059b implements b1 {
        private b a;
        private e b;
        private RecyclerView.f0 c;
        private a1 d;

        public C0059b(b bVar, e eVar, RecyclerView.f0 f0Var, a1 a1Var) {
            this.a = bVar;
            this.b = eVar;
            this.c = f0Var;
            this.d = a1Var;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public void onAnimationCancel(View view) {
            this.a.q(this.b, this.c);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public void onAnimationEnd(View view) {
            b bVar = this.a;
            e eVar = this.b;
            RecyclerView.f0 f0Var = this.c;
            this.d.g((b1) null);
            this.a = null;
            this.b = null;
            this.c = null;
            this.d = null;
            bVar.s(eVar, f0Var);
            bVar.e(eVar, f0Var);
            eVar.a(f0Var);
            bVar.d.remove(f0Var);
            bVar.f();
        }

        /* JADX WARN: Multi-variable type inference failed */
        public void onAnimationStart(View view) {
            this.a.g(this.b, this.c);
        }
    }

    public b(ye0.a aVar) {
        this.a = aVar;
    }

    private void a(RecyclerView.f0 f0Var) {
        if (f0Var == null) {
            throw new IllegalStateException("item is null");
        }
        this.d.add(f0Var);
    }

    public void b() {
        List<RecyclerView.f0> list = this.d;
        for (int size = list.size() - 1; size >= 0; size--) {
            q0.e(list.get(size).itemView).c();
        }
    }

    void c(T t) {
        t(t);
    }

    protected final boolean d() {
        return this.a.a();
    }

    public abstract void e(T t, RecyclerView.f0 f0Var);

    protected void f() {
        this.a.b();
    }

    public abstract void g(T t, RecyclerView.f0 f0Var);

    public void h() {
        k(null);
    }

    public void i() {
        m(null);
    }

    protected void j(RecyclerView.f0 f0Var) {
        this.a.endAnimation(f0Var);
    }

    public void k(RecyclerView.f0 f0Var) {
        for (int size = this.c.size() - 1; size >= 0; size--) {
            List<T> list = this.c.get(size);
            for (int size2 = list.size() - 1; size2 >= 0; size2--) {
                if (l(list.get(size2), f0Var) && f0Var != null) {
                    list.remove(size2);
                }
            }
            if (f0Var == null) {
                list.clear();
            }
            if (list.isEmpty()) {
                this.c.remove(list);
            }
        }
    }

    protected abstract boolean l(T t, RecyclerView.f0 f0Var);

    public void m(RecyclerView.f0 f0Var) {
        List<T> list = this.b;
        for (int size = list.size() - 1; size >= 0; size--) {
            if (l(list.get(size), f0Var) && f0Var != null) {
                list.remove(size);
            }
        }
        if (f0Var == null) {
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

    protected abstract void q(T t, RecyclerView.f0 f0Var);

    protected abstract void r(T t, RecyclerView.f0 f0Var);

    protected abstract void s(T t, RecyclerView.f0 f0Var);

    protected abstract void t(T t);

    public boolean u(RecyclerView.f0 f0Var) {
        return this.d.remove(f0Var);
    }

    protected void v(RecyclerView.f0 f0Var) {
        if (e == null) {
            e = new ValueAnimator().getInterpolator();
        }
        f0Var.itemView.animate().setInterpolator(e);
        j(f0Var);
    }

    public void w(boolean z, long j) {
        ArrayList arrayList = new ArrayList(this.b);
        this.b.clear();
        if (z) {
            this.c.add(arrayList);
            q0.e0(((e) arrayList.get(0)).b().itemView, new a(arrayList), j);
        } else {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                c((e) it.next());
            }
            arrayList.clear();
        }
    }

    protected void x(T t, RecyclerView.f0 f0Var, a1 a1Var) {
        a1Var.g(new C0059b(this, t, f0Var, a1Var));
        a(f0Var);
        a1Var.k();
    }
}
