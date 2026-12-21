package M0;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: compiled from: ListenerSet.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class l<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final InterfaceC1468c f7433a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final i f7434b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final b<T> f7435c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final CopyOnWriteArraySet<c<T>> f7436d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final ArrayDeque<Runnable> f7437e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final ArrayDeque<Runnable> f7438f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Object f7439g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f7440h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f7441i;

    /* JADX INFO: compiled from: ListenerSet.java */
    public interface a<T> {
        void invoke(T t10);
    }

    /* JADX INFO: compiled from: ListenerSet.java */
    public interface b<T> {
        void a(T t10, J0.q qVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: ListenerSet.java */
    static final class c<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final T f7442a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private J0.q.b f7443b = new J0.q.b();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f7444c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f7445d;

        public c(T t10) {
            this.f7442a = t10;
        }

        public void a(int i10, a<T> aVar) {
            if (this.f7445d) {
                return;
            }
            if (i10 != -1) {
                this.f7443b.a(i10);
            }
            this.f7444c = true;
            aVar.invoke(this.f7442a);
        }

        public void b(b<T> bVar) {
            if (this.f7445d || !this.f7444c) {
                return;
            }
            J0.q qVarE = this.f7443b.e();
            this.f7443b = new J0.q.b();
            this.f7444c = false;
            bVar.a(this.f7442a, qVarE);
        }

        public void c(b<T> bVar) {
            this.f7445d = true;
            if (this.f7444c) {
                this.f7444c = false;
                bVar.a(this.f7442a, this.f7443b.e());
            }
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || c.class != obj.getClass()) {
                return false;
            }
            return this.f7442a.equals(((c) obj).f7442a);
        }

        public int hashCode() {
            return this.f7442a.hashCode();
        }
    }

    public l(Looper looper, InterfaceC1468c interfaceC1468c, b<T> bVar) {
        this(new CopyOnWriteArraySet(), looper, interfaceC1468c, bVar, true);
    }

    public static /* synthetic */ void a(CopyOnWriteArraySet copyOnWriteArraySet, int i10, a aVar) {
        Iterator it = copyOnWriteArraySet.iterator();
        while (it.hasNext()) {
            ((c) it.next()).a(i10, aVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean g(Message message) {
        Iterator<c<T>> it = this.f7436d.iterator();
        while (it.hasNext()) {
            it.next().b(this.f7435c);
            if (this.f7434b.c(1)) {
                break;
            }
        }
        return true;
    }

    private void l() {
        if (this.f7441i) {
            C1466a.g(Thread.currentThread() == this.f7434b.f().getThread());
        }
    }

    public void c(T t10) {
        C1466a.e(t10);
        synchronized (this.f7439g) {
            try {
                if (this.f7440h) {
                    return;
                }
                this.f7436d.add(new c<>(t10));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public l<T> d(Looper looper, InterfaceC1468c interfaceC1468c, b<T> bVar) {
        return new l<>(this.f7436d, looper, interfaceC1468c, bVar, this.f7441i);
    }

    public l<T> e(Looper looper, b<T> bVar) {
        return d(looper, this.f7433a, bVar);
    }

    public void f() {
        l();
        if (this.f7438f.isEmpty()) {
            return;
        }
        if (!this.f7434b.c(1)) {
            i iVar = this.f7434b;
            iVar.a(iVar.b(1));
        }
        boolean zIsEmpty = this.f7437e.isEmpty();
        this.f7437e.addAll(this.f7438f);
        this.f7438f.clear();
        if (zIsEmpty) {
            while (!this.f7437e.isEmpty()) {
                this.f7437e.peekFirst().run();
                this.f7437e.removeFirst();
            }
        }
    }

    public void h(final int i10, final a<T> aVar) {
        l();
        final CopyOnWriteArraySet copyOnWriteArraySet = new CopyOnWriteArraySet(this.f7436d);
        this.f7438f.add(new Runnable() { // from class: M0.k
            @Override // java.lang.Runnable
            public final void run() {
                l.a(copyOnWriteArraySet, i10, aVar);
            }
        });
    }

    public void i() {
        l();
        synchronized (this.f7439g) {
            this.f7440h = true;
        }
        Iterator<c<T>> it = this.f7436d.iterator();
        while (it.hasNext()) {
            it.next().c(this.f7435c);
        }
        this.f7436d.clear();
    }

    public void j(T t10) {
        l();
        for (c<T> cVar : this.f7436d) {
            if (cVar.f7442a.equals(t10)) {
                cVar.c(this.f7435c);
                this.f7436d.remove(cVar);
            }
        }
    }

    public void k(int i10, a<T> aVar) {
        h(i10, aVar);
        f();
    }

    private l(CopyOnWriteArraySet<c<T>> copyOnWriteArraySet, Looper looper, InterfaceC1468c interfaceC1468c, b<T> bVar, boolean z10) {
        this.f7433a = interfaceC1468c;
        this.f7436d = copyOnWriteArraySet;
        this.f7435c = bVar;
        this.f7439g = new Object();
        this.f7437e = new ArrayDeque<>();
        this.f7438f = new ArrayDeque<>();
        this.f7434b = interfaceC1468c.e(looper, new Handler.Callback() { // from class: M0.j
            @Override // android.os.Handler.Callback
            public final boolean handleMessage(Message message) {
                return this.f7429a.g(message);
            }
        });
        this.f7441i = z10;
    }
}
