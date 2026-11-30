package f4;

import android.os.SystemClock;
import android.view.Choreographer;
import androidx.collection.l1;
import java.util.ArrayList;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
class c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static c f12412b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static c f12413c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final ThreadLocal<a> f12414d = new ThreadLocal<>();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final InterfaceC0180c f12415a;

    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final l1<b, Long> f12416a = new l1<>();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final ArrayList<b> f12417b = new ArrayList<>();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        boolean f12418c = false;

        a() {
        }
    }

    interface b {
        boolean a(long j6);
    }

    /* JADX INFO: renamed from: f4.c$c, reason: collision with other inner class name */
    interface InterfaceC0180c {
        void a();

        void b(b bVar);
    }

    private class d implements InterfaceC0180c, Choreographer.FrameCallback {
        d() {
        }

        @Override // f4.c.InterfaceC0180c
        public void a() {
            Choreographer.getInstance().postFrameCallback(this);
        }

        @Override // f4.c.InterfaceC0180c
        public void b(b bVar) {
        }

        @Override // android.view.Choreographer.FrameCallback
        public void doFrame(long j6) {
            c.this.j(j6 / 1000000);
        }
    }

    c(InterfaceC0180c interfaceC0180c) {
        if (interfaceC0180c == null) {
            this.f12415a = new d();
        } else {
            this.f12415a = interfaceC0180c;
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
        ThreadLocal<a> threadLocal = f12414d;
        a aVar = threadLocal.get();
        if (aVar == null) {
            aVar = new a();
            threadLocal.set(aVar);
        }
        return aVar.f12417b;
    }

    private l1<b, Long> f() {
        ThreadLocal<a> threadLocal = f12414d;
        a aVar = threadLocal.get();
        if (aVar == null) {
            aVar = new a();
            threadLocal.set(aVar);
        }
        return aVar.f12416a;
    }

    public static c g() {
        c cVar = f12413c;
        if (cVar != null) {
            return cVar;
        }
        if (f12412b == null) {
            f12412b = new c(null);
        }
        return f12412b;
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
        ThreadLocal<a> threadLocal = f12414d;
        a aVar = threadLocal.get();
        if (aVar == null) {
            aVar = new a();
            threadLocal.set(aVar);
        }
        return aVar.f12418c;
    }

    private void l(boolean z6) {
        ThreadLocal<a> threadLocal = f12414d;
        a aVar = threadLocal.get();
        if (aVar == null) {
            aVar = new a();
            threadLocal.set(aVar);
        }
        aVar.f12418c = z6;
    }

    void a(b bVar) {
        if (e().size() == 0) {
            this.f12415a.a();
        }
        if (!e().contains(bVar)) {
            e().add(bVar);
        }
        this.f12415a.b(bVar);
    }

    void b(r rVar) {
        for (int size = e().size() - 1; size >= 0; size--) {
            b bVar = e().get(size);
            if (bVar != null && rVar.t0(bVar)) {
                ((f4.d) e().get(size)).cancel();
            }
        }
    }

    void j(long j6) {
        d(j6);
        if (e().size() > 0) {
            this.f12415a.a();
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
