package j4;

import android.os.SystemClock;
import android.view.Choreographer;
import androidx.collection.l1;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
class c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static c f16455b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static c f16456c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final ThreadLocal<a> f16457d = new ThreadLocal<>();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final InterfaceC0208c f16458a;

    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final l1<b, Long> f16459a = new l1<>();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final ArrayList<b> f16460b = new ArrayList<>();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        boolean f16461c = false;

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
            this.f16458a = new d();
        } else {
            this.f16458a = interfaceC0208c;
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
        ThreadLocal<a> threadLocal = f16457d;
        a aVar = threadLocal.get();
        if (aVar == null) {
            aVar = new a();
            threadLocal.set(aVar);
        }
        return aVar.f16460b;
    }

    private l1<b, Long> f() {
        ThreadLocal<a> threadLocal = f16457d;
        a aVar = threadLocal.get();
        if (aVar == null) {
            aVar = new a();
            threadLocal.set(aVar);
        }
        return aVar.f16459a;
    }

    public static c g() {
        c cVar = f16456c;
        if (cVar != null) {
            return cVar;
        }
        if (f16455b == null) {
            f16455b = new c(null);
        }
        return f16455b;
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
        ThreadLocal<a> threadLocal = f16457d;
        a aVar = threadLocal.get();
        if (aVar == null) {
            aVar = new a();
            threadLocal.set(aVar);
        }
        return aVar.f16461c;
    }

    private void l(boolean z5) {
        ThreadLocal<a> threadLocal = f16457d;
        a aVar = threadLocal.get();
        if (aVar == null) {
            aVar = new a();
            threadLocal.set(aVar);
        }
        aVar.f16461c = z5;
    }

    void a(b bVar) {
        if (e().size() == 0) {
            this.f16458a.b();
        }
        if (!e().contains(bVar)) {
            e().add(bVar);
        }
        this.f16458a.a(bVar);
    }

    void b(r rVar) {
        for (int size = e().size() - 1; size >= 0; size--) {
            b bVar = e().get(size);
            if (bVar != null && rVar.m0(bVar)) {
                ((j4.d) e().get(size)).cancel();
            }
        }
    }

    void j(long j6) {
        d(j6);
        if (e().size() > 0) {
            this.f16458a.b();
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
