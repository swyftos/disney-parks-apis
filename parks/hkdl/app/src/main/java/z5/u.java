package z5;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public final class u<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final i f24908a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Thread f24909b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final r f24910c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final b<T> f24911d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final CopyOnWriteArraySet<c<T>> f24912e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final ArrayDeque<Runnable> f24913f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final ArrayDeque<Runnable> f24914g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Object f24915h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f24916i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f24917j;

    public interface a<T> {
        void invoke(T t6);
    }

    public interface b<T> {
        void a(T t6, x5.n nVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    static final class c<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final T f24918a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private x5.n.b f24919b = new x5.n.b();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f24920c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f24921d;

        public c(T t6) {
            this.f24918a = t6;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void d(b<T> bVar) {
            this.f24921d = true;
            if (bVar == null || !this.f24920c) {
                return;
            }
            this.f24920c = false;
            bVar.a(this.f24918a, this.f24919b.e());
        }

        public void b(int i6, a<T> aVar) {
            if (this.f24921d) {
                return;
            }
            if (i6 != -1) {
                this.f24919b.a(i6);
            }
            this.f24920c = true;
            aVar.invoke(this.f24918a);
        }

        public void c(b<T> bVar) {
            if (this.f24921d || !this.f24920c) {
                return;
            }
            x5.n nVarE = this.f24919b.e();
            this.f24919b = new x5.n.b();
            this.f24920c = false;
            bVar.a(this.f24918a, nVarE);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || c.class != obj.getClass()) {
                return false;
            }
            return this.f24918a.equals(((c) obj).f24918a);
        }

        public int hashCode() {
            return this.f24918a.hashCode();
        }
    }

    public u(Looper looper) {
        this(looper.getThread());
    }

    public static /* synthetic */ void a(CopyOnWriteArraySet copyOnWriteArraySet, int i6, a aVar) {
        Iterator it = copyOnWriteArraySet.iterator();
        while (it.hasNext()) {
            ((c) it.next()).b(i6, aVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean f(Message message) {
        b<T> bVar = (b) com.google.common.base.p.s(this.f24911d);
        Iterator<c<T>> it = this.f24912e.iterator();
        while (it.hasNext()) {
            it.next().c(bVar);
            if (((r) com.google.common.base.p.s(this.f24910c)).c(1)) {
                break;
            }
        }
        return true;
    }

    private void m() {
        if (this.f24917j) {
            com.google.common.base.p.y(Thread.currentThread() == this.f24909b);
        }
    }

    public void c(T t6) {
        com.google.common.base.p.s(t6);
        synchronized (this.f24915h) {
            try {
                if (this.f24916i) {
                    return;
                }
                this.f24912e.add(new c<>(t6));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public u<T> d(Looper looper, i iVar, b<T> bVar) {
        com.google.common.base.p.y(iVar != null || bVar == null);
        return new u<>(this.f24912e, looper, looper.getThread(), iVar, bVar, this.f24917j);
    }

    public void e() {
        m();
        if (this.f24914g.isEmpty()) {
            return;
        }
        if (this.f24911d != null && !((r) com.google.common.base.p.s(this.f24910c)).c(1)) {
            r rVar = this.f24910c;
            rVar.g(rVar.b(1));
        }
        boolean zIsEmpty = this.f24913f.isEmpty();
        this.f24913f.addAll(this.f24914g);
        this.f24914g.clear();
        if (zIsEmpty) {
            while (!this.f24913f.isEmpty()) {
                this.f24913f.peekFirst().run();
                this.f24913f.removeFirst();
            }
        }
    }

    public void g(final int i6, final a<T> aVar) {
        m();
        final CopyOnWriteArraySet copyOnWriteArraySet = new CopyOnWriteArraySet(this.f24912e);
        this.f24914g.add(new Runnable() { // from class: z5.t
            @Override // java.lang.Runnable
            public final void run() {
                u.a(copyOnWriteArraySet, i6, aVar);
            }
        });
    }

    public void h() {
        m();
        synchronized (this.f24915h) {
            this.f24916i = true;
        }
        Iterator<c<T>> it = this.f24912e.iterator();
        while (it.hasNext()) {
            it.next().d(this.f24911d);
        }
        this.f24912e.clear();
    }

    public void i(T t6) {
        m();
        for (c<T> cVar : this.f24912e) {
            if (cVar.f24918a.equals(t6)) {
                cVar.d(this.f24911d);
                this.f24912e.remove(cVar);
            }
        }
    }

    public void j(int i6, a<T> aVar) {
        g(i6, aVar);
        e();
    }

    public void k(a<T> aVar) {
        j(-1, aVar);
    }

    @Deprecated
    public void l(boolean z6) {
        this.f24917j = z6;
    }

    public u(Thread thread) {
        this(new CopyOnWriteArraySet(), null, thread, null, null, true);
    }

    public u(Looper looper, i iVar, b<T> bVar) {
        this(new CopyOnWriteArraySet(), looper, looper.getThread(), iVar, bVar, true);
    }

    private u(CopyOnWriteArraySet<c<T>> copyOnWriteArraySet, Looper looper, Thread thread, i iVar, b<T> bVar, boolean z6) {
        this.f24908a = iVar;
        this.f24909b = thread;
        this.f24912e = copyOnWriteArraySet;
        this.f24911d = bVar;
        this.f24915h = new Object();
        this.f24913f = new ArrayDeque<>();
        this.f24914g = new ArrayDeque<>();
        if (looper != null && iVar != null && bVar != null) {
            this.f24910c = iVar.c(looper, new Handler.Callback() { // from class: z5.s
                @Override // android.os.Handler.Callback
                public final boolean handleMessage(Message message) {
                    return this.f24886a.f(message);
                }
            });
        } else {
            this.f24910c = null;
        }
        this.f24917j = z6;
    }
}
