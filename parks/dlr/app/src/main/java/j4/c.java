package j4;

import android.os.SystemClock;
import android.view.Choreographer;
import androidx.collection.l1;
import java.util.ArrayList;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
class c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static c f17100b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static c f17101c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final ThreadLocal<a> f17102d = new ThreadLocal<>();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final InterfaceC0208c f17103a;

    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final l1<b, Long> f17104a = new l1<>();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final ArrayList<b> f17105b = new ArrayList<>();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        boolean f17106c = false;

        a() {
        }
    }

    interface b {
        boolean a(long j6);
    }

    /* JADX INFO: renamed from: j4.c$c, reason: collision with other inner class name */
    interface InterfaceC0208c {
        void a(b bVar);

        void b();
    }

    private class d implements InterfaceC0208c, Choreographer.FrameCallback {
        d() {
        }

        @Override // j4.c.InterfaceC0208c
        public void a(b bVar) {
        }

        @Override // j4.c.InterfaceC0208c
        public void b() {
            Choreographer.getInstance().postFrameCallback(this);
        }

        @Override // android.view.Choreographer.FrameCallback
        public void doFrame(long j6) {
            c.this.j(j6 / 1000000);
        }
    }

    c(InterfaceC0208c interfaceC0208c) {
        if (interfaceC0208c == null) {
            this.f17103a = new d();
        } else {
            this.f17103a = interfaceC0208c;
        }
    }

    private void c() {
        if (i()) {
            for (int size = e().size() - 1; size >= 0; size--) {
                if (e().get(size) == null) {
                    e().remove(size);
                }
            }
            l(false);
        }
    }

    private void d(long j6) {
        long jUptimeMillis = SystemClock.uptimeMillis();
        for (int i6 = 0; i6 < e().size(); i6++) {
            b bVar = e().get(i6);
            if (bVar != null && h(bVar, jUptimeMillis)) {
                bVar.a(j6);
            }
        }
        c();
    }

    private ArrayList<b> e() {
        ThreadLocal<a> threadLocal = f17102d;
        a aVar = threadLocal.get();
        if (aVar == null) {
            aVar = new a();
            threadLocal.set(aVar);
        }
        return aVar.f17105b;
    }

    private l1<b, Long> f() {
        ThreadLocal<a> threadLocal = f17102d;
        a aVar = threadLocal.get();
        if (aVar == null) {
            aVar = new a();
            threadLocal.set(aVar);
        }
        return aVar.f17104a;
    }

    public static c g() {
        c cVar = f17101c;
        if (cVar != null) {
            return cVar;
        }
        if (f17100b == null) {
            f17100b = new c(null);
        }
        return f17100b;
    }

    private boolean h(b bVar, long j6) {
        Long l6 = f().get(bVar);
        if (l6 == null) {
            return true;
        }
        if (l6.longValue() >= j6) {
            return false;
        }
        f().remove(bVar);
        return true;
    }

    private boolean i() {
        ThreadLocal<a> threadLocal = f17102d;
        a aVar = threadLocal.get();
        if (aVar == null) {
            aVar = new a();
            threadLocal.set(aVar);
        }
        return aVar.f17106c;
    }

    private void l(boolean z5) {
        ThreadLocal<a> threadLocal = f17102d;
        a aVar = threadLocal.get();
        if (aVar == null) {
            aVar = new a();
            threadLocal.set(aVar);
        }
        aVar.f17106c = z5;
    }

    void a(b bVar) {
        if (e().size() == 0) {
            this.f17103a.b();
        }
        if (!e().contains(bVar)) {
            e().add(bVar);
        }
        this.f17103a.a(bVar);
    }

    void b(r rVar) {
        for (int size = e().size() - 1; size >= 0; size--) {
            b bVar = e().get(size);
            if (bVar != null && rVar.q0(bVar)) {
                ((j4.d) e().get(size)).cancel();
            }
        }
    }

    void j(long j6) {
        d(j6);
        if (e().size() > 0) {
            this.f17103a.b();
        }
    }

    public void k(b bVar) {
        f().remove(bVar);
        int iIndexOf = e().indexOf(bVar);
        if (iIndexOf >= 0) {
            e().set(iIndexOf, null);
            l(true);
        }
    }
}
