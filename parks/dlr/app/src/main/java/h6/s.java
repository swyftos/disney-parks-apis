package h6;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class s<T> {
    private final g a;
    private final Thread b;
    private final p c;
    private final b<T> d;
    private final CopyOnWriteArraySet<c<T>> e;
    private final ArrayDeque<Runnable> f;
    private final ArrayDeque<Runnable> g;
    private final Object h;
    private boolean i;
    private boolean j;

    public interface a<T> {
        void invoke(T t);
    }

    public interface b<T> {
        void a(T t, e6.n nVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    static final class c<T> {
        public final T a;
        private e6.n.b b = new e6.n.b();
        private boolean c;
        private boolean d;

        public c(T t) {
            this.a = t;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void d(b<T> bVar) {
            this.d = true;
            if (bVar == null || !this.c) {
                return;
            }
            this.c = false;
            bVar.a(this.a, this.b.e());
        }

        public void b(int i, a<T> aVar) {
            if (this.d) {
                return;
            }
            if (i != -1) {
                this.b.a(i);
            }
            this.c = true;
            aVar.invoke(this.a);
        }

        public void c(b<T> bVar) {
            if (this.d || !this.c) {
                return;
            }
            e6.n nVarE = this.b.e();
            this.b = new e6.n.b();
            this.c = false;
            bVar.a(this.a, nVarE);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || c.class != obj.getClass()) {
                return false;
            }
            return this.a.equals(((c) obj).a);
        }

        public int hashCode() {
            return this.a.hashCode();
        }
    }

    public s(Looper looper) {
        this(looper.getThread());
    }

    public static /* synthetic */ void a(CopyOnWriteArraySet copyOnWriteArraySet, int i, a aVar) {
        Iterator it = copyOnWriteArraySet.iterator();
        while (it.hasNext()) {
            ((c) it.next()).b(i, aVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean f(Message message) {
        b<T> bVar = (b) com.google.common.base.s.s(this.d);
        Iterator<c<T>> it = this.e.iterator();
        while (it.hasNext()) {
            it.next().c(bVar);
            if (((p) com.google.common.base.s.s(this.c)).hasMessages(1)) {
                break;
            }
        }
        return true;
    }

    private void m() {
        if (this.j) {
            com.google.common.base.s.y(Thread.currentThread() == this.b);
        }
    }

    public void c(T t) {
        com.google.common.base.s.s(t);
        synchronized (this.h) {
            try {
                if (this.i) {
                    return;
                }
                this.e.add(new c<>(t));
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public s<T> d(Looper looper, g gVar, b<T> bVar) {
        com.google.common.base.s.y(gVar != null || bVar == null);
        return new s<>(this.e, looper, looper.getThread(), gVar, bVar, this.j);
    }

    public void e() {
        m();
        if (this.g.isEmpty()) {
            return;
        }
        if (this.d != null && !((p) com.google.common.base.s.s(this.c)).hasMessages(1)) {
            p pVar = this.c;
            pVar.a(pVar.obtainMessage(1));
        }
        boolean zIsEmpty = this.f.isEmpty();
        this.f.addAll(this.g);
        this.g.clear();
        if (zIsEmpty) {
            while (!this.f.isEmpty()) {
                this.f.peekFirst().run();
                this.f.removeFirst();
            }
        }
    }

    public void g(final int i, final a<T> aVar) {
        m();
        final CopyOnWriteArraySet copyOnWriteArraySet = new CopyOnWriteArraySet(this.e);
        this.g.add(new Runnable() { // from class: h6.r
            @Override // java.lang.Runnable
            public final void run() {
                s.a(copyOnWriteArraySet, i, aVar);
            }
        });
    }

    public void h() {
        m();
        synchronized (this.h) {
            this.i = true;
        }
        Iterator<c<T>> it = this.e.iterator();
        while (it.hasNext()) {
            it.next().d(this.d);
        }
        this.e.clear();
    }

    public void i(T t) {
        m();
        for (c<T> cVar : this.e) {
            if (cVar.a.equals(t)) {
                cVar.d(this.d);
                this.e.remove(cVar);
            }
        }
    }

    public void j(int i, a<T> aVar) {
        g(i, aVar);
        e();
    }

    public void k(a<T> aVar) {
        j(-1, aVar);
    }

    @Deprecated
    public void l(boolean z) {
        this.j = z;
    }

    public s(Thread thread) {
        this(new CopyOnWriteArraySet(), null, thread, null, null, true);
    }

    public s(Looper looper, g gVar, b<T> bVar) {
        this(new CopyOnWriteArraySet(), looper, looper.getThread(), gVar, bVar, true);
    }

    private s(CopyOnWriteArraySet<c<T>> copyOnWriteArraySet, Looper looper, Thread thread, g gVar, b<T> bVar, boolean z) {
        this.a = gVar;
        this.b = thread;
        this.e = copyOnWriteArraySet;
        this.d = bVar;
        this.h = new Object();
        this.f = new ArrayDeque<>();
        this.g = new ArrayDeque<>();
        if (looper != null && gVar != null && bVar != null) {
            this.c = gVar.createHandler(looper, new Handler.Callback() { // from class: h6.q
                @Override // android.os.Handler.Callback
                public final boolean handleMessage(Message message) {
                    return this.a.f(message);
                }
            });
        } else {
            this.c = null;
        }
        this.j = z;
    }
}
