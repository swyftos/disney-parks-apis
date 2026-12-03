package N0;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: compiled from: ListenerSet.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class l<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final InterfaceC0576c f3086a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final i f3087b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final b<T> f3088c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final CopyOnWriteArraySet<c<T>> f3089d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final ArrayDeque<Runnable> f3090e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final ArrayDeque<Runnable> f3091f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Object f3092g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f3093h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f3094i;

    /* JADX INFO: compiled from: ListenerSet.java */
    public interface a<T> {
        void invoke(T t5);
    }

    /* JADX INFO: compiled from: ListenerSet.java */
    public interface b<T> {
        void a(T t5, K0.q qVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: ListenerSet.java */
    static final class c<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final T f3095a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private K0.q.b f3096b = new K0.q.b();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f3097c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f3098d;

        public c(T t5) {
            this.f3095a = t5;
        }

        public void a(int i5, a<T> aVar) {
            if (this.f3098d) {
                return;
            }
            if (i5 != -1) {
                this.f3096b.a(i5);
            }
            this.f3097c = true;
            aVar.invoke(this.f3095a);
        }

        public void b(b<T> bVar) {
            if (this.f3098d || !this.f3097c) {
                return;
            }
            K0.q qVarE = this.f3096b.e();
            this.f3096b = new K0.q.b();
            this.f3097c = false;
            bVar.a(this.f3095a, qVarE);
        }

        public void c(b<T> bVar) {
            this.f3098d = true;
            if (this.f3097c) {
                this.f3097c = false;
                bVar.a(this.f3095a, this.f3096b.e());
            }
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || c.class != obj.getClass()) {
                return false;
            }
            return this.f3095a.equals(((c) obj).f3095a);
        }

        public int hashCode() {
            return this.f3095a.hashCode();
        }
    }

    public l(Looper looper, InterfaceC0576c interfaceC0576c, b<T> bVar) {
        this(new CopyOnWriteArraySet(), looper, interfaceC0576c, bVar, true);
    }

    public static /* synthetic */ void a(CopyOnWriteArraySet copyOnWriteArraySet, int i5, a aVar) {
        Iterator it = copyOnWriteArraySet.iterator();
        while (it.hasNext()) {
            ((c) it.next()).a(i5, aVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean g(Message message) {
        Iterator<c<T>> it = this.f3089d.iterator();
        while (it.hasNext()) {
            it.next().b(this.f3088c);
            if (this.f3087b.b(1)) {
                break;
            }
        }
        return true;
    }

    private void l() {
        if (this.f3094i) {
            C0574a.g(Thread.currentThread() == this.f3087b.e().getThread());
        }
    }

    public void c(T t5) {
        C0574a.e(t5);
        synchronized (this.f3092g) {
            try {
                if (this.f3093h) {
                    return;
                }
                this.f3089d.add(new c<>(t5));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public l<T> d(Looper looper, InterfaceC0576c interfaceC0576c, b<T> bVar) {
        return new l<>(this.f3089d, looper, interfaceC0576c, bVar, this.f3094i);
    }

    public l<T> e(Looper looper, b<T> bVar) {
        return d(looper, this.f3086a, bVar);
    }

    public void f() {
        l();
        if (this.f3091f.isEmpty()) {
            return;
        }
        if (!this.f3087b.b(1)) {
            i iVar = this.f3087b;
            iVar.g(iVar.a(1));
        }
        boolean zIsEmpty = this.f3090e.isEmpty();
        this.f3090e.addAll(this.f3091f);
        this.f3091f.clear();
        if (zIsEmpty) {
            while (!this.f3090e.isEmpty()) {
                this.f3090e.peekFirst().run();
                this.f3090e.removeFirst();
            }
        }
    }

    public void h(final int i5, final a<T> aVar) {
        l();
        final CopyOnWriteArraySet copyOnWriteArraySet = new CopyOnWriteArraySet(this.f3089d);
        this.f3091f.add(new Runnable() { // from class: N0.k
            @Override // java.lang.Runnable
            public final void run() {
                l.a(copyOnWriteArraySet, i5, aVar);
            }
        });
    }

    public void i() {
        l();
        synchronized (this.f3092g) {
            this.f3093h = true;
        }
        Iterator<c<T>> it = this.f3089d.iterator();
        while (it.hasNext()) {
            it.next().c(this.f3088c);
        }
        this.f3089d.clear();
    }

    public void j(T t5) {
        l();
        for (c<T> cVar : this.f3089d) {
            if (cVar.f3095a.equals(t5)) {
                cVar.c(this.f3088c);
                this.f3089d.remove(cVar);
            }
        }
    }

    public void k(int i5, a<T> aVar) {
        h(i5, aVar);
        f();
    }

    private l(CopyOnWriteArraySet<c<T>> copyOnWriteArraySet, Looper looper, InterfaceC0576c interfaceC0576c, b<T> bVar, boolean z4) {
        this.f3086a = interfaceC0576c;
        this.f3089d = copyOnWriteArraySet;
        this.f3088c = bVar;
        this.f3092g = new Object();
        this.f3090e = new ArrayDeque<>();
        this.f3091f = new ArrayDeque<>();
        this.f3087b = interfaceC0576c.e(looper, new Handler.Callback() { // from class: N0.j
            @Override // android.os.Handler.Callback
            public final boolean handleMessage(Message message) {
                return this.f3082a.g(message);
            }
        });
        this.f3094i = z4;
    }
}
