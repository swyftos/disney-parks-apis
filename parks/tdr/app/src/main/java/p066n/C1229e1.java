package p066n;

import android.hardware.camera2.CameraDevice;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executor;

/* JADX INFO: renamed from: n.e1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CaptureSessionRepository.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
class C1229e1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Executor f18710a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Object f18711b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final Set<H1> f18712c = new LinkedHashSet();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final Set<H1> f18713d = new LinkedHashSet();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final Set<H1> f18714e = new LinkedHashSet();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final CameraDevice.StateCallback f18715f = new a();

    C1229e1(Executor executor) {
        this.f18710a = executor;
    }

    private void a(H1 h5) {
        H1 next;
        Iterator<H1> it = f().iterator();
        while (it.hasNext() && (next = it.next()) != h5) {
            next.c();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void b(Set<H1> set) {
        for (H1 h5 : set) {
            h5.m().q(h5);
        }
    }

    CameraDevice.StateCallback c() {
        return this.f18715f;
    }

    List<H1> d() {
        ArrayList arrayList;
        synchronized (this.f18711b) {
            arrayList = new ArrayList(this.f18712c);
        }
        return arrayList;
    }

    List<H1> e() {
        ArrayList arrayList;
        synchronized (this.f18711b) {
            arrayList = new ArrayList(this.f18714e);
        }
        return arrayList;
    }

    List<H1> f() {
        ArrayList arrayList;
        synchronized (this.f18711b) {
            arrayList = new ArrayList();
            arrayList.addAll(d());
            arrayList.addAll(e());
        }
        return arrayList;
    }

    void g(H1 h5) {
        synchronized (this.f18711b) {
            this.f18712c.remove(h5);
            this.f18713d.remove(h5);
        }
    }

    void h(H1 h5) {
        synchronized (this.f18711b) {
            this.f18713d.add(h5);
        }
    }

    void i(H1 h5) {
        a(h5);
        synchronized (this.f18711b) {
            this.f18714e.remove(h5);
        }
    }

    void j(H1 h5) {
        synchronized (this.f18711b) {
            this.f18712c.add(h5);
            this.f18714e.remove(h5);
        }
        a(h5);
    }

    void k(H1 h5) {
        synchronized (this.f18711b) {
            this.f18714e.add(h5);
        }
    }

    /* JADX INFO: renamed from: n.e1$a */
    /* JADX INFO: compiled from: CaptureSessionRepository.java */
    class a extends CameraDevice.StateCallback {
        a() {
        }

        public static /* synthetic */ void a(LinkedHashSet linkedHashSet, int i5) {
            Iterator it = linkedHashSet.iterator();
            while (it.hasNext()) {
                ((H1) it.next()).e(i5);
            }
        }

        private void c() {
            List<H1> listF;
            synchronized (C1229e1.this.f18711b) {
                listF = C1229e1.this.f();
                C1229e1.this.f18714e.clear();
                C1229e1.this.f18712c.clear();
                C1229e1.this.f18713d.clear();
            }
            Iterator<H1> it = listF.iterator();
            while (it.hasNext()) {
                it.next().c();
            }
        }

        private void d(final int i5) {
            final LinkedHashSet linkedHashSet = new LinkedHashSet();
            synchronized (C1229e1.this.f18711b) {
                linkedHashSet.addAll(C1229e1.this.f18714e);
                linkedHashSet.addAll(C1229e1.this.f18712c);
            }
            C1229e1.this.f18710a.execute(new Runnable() { // from class: n.d1
                @Override // java.lang.Runnable
                public final void run() {
                    C1229e1.a.a(linkedHashSet, i5);
                }
            });
        }

        private void e() {
            final LinkedHashSet linkedHashSet = new LinkedHashSet();
            synchronized (C1229e1.this.f18711b) {
                linkedHashSet.addAll(C1229e1.this.f18714e);
                linkedHashSet.addAll(C1229e1.this.f18712c);
            }
            C1229e1.this.f18710a.execute(new Runnable() { // from class: n.c1
                @Override // java.lang.Runnable
                public final void run() {
                    C1229e1.b(linkedHashSet);
                }
            });
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onClosed(CameraDevice cameraDevice) {
            e();
            c();
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onDisconnected(CameraDevice cameraDevice) {
            e();
            c();
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onError(CameraDevice cameraDevice, int i5) {
            e();
            d(i5);
            c();
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onOpened(CameraDevice cameraDevice) {
        }
    }
}
