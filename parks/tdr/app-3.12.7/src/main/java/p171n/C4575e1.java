package p171n;

import android.hardware.camera2.CameraDevice;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executor;

/* JADX INFO: renamed from: n.e1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CaptureSessionRepository.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
class C4575e1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Executor f48458a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Object f48459b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final Set<H1> f48460c = new LinkedHashSet();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final Set<H1> f48461d = new LinkedHashSet();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final Set<H1> f48462e = new LinkedHashSet();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final CameraDevice.StateCallback f48463f = new a();

    C4575e1(Executor executor) {
        this.f48458a = executor;
    }

    private void a(H1 h10) {
        H1 next;
        Iterator<H1> it = f().iterator();
        while (it.hasNext() && (next = it.next()) != h10) {
            next.c();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void b(Set<H1> set) {
        for (H1 h10 : set) {
            h10.m().q(h10);
        }
    }

    CameraDevice.StateCallback c() {
        return this.f48463f;
    }

    List<H1> d() {
        ArrayList arrayList;
        synchronized (this.f48459b) {
            arrayList = new ArrayList(this.f48460c);
        }
        return arrayList;
    }

    List<H1> e() {
        ArrayList arrayList;
        synchronized (this.f48459b) {
            arrayList = new ArrayList(this.f48462e);
        }
        return arrayList;
    }

    List<H1> f() {
        ArrayList arrayList;
        synchronized (this.f48459b) {
            arrayList = new ArrayList();
            arrayList.addAll(d());
            arrayList.addAll(e());
        }
        return arrayList;
    }

    void g(H1 h10) {
        synchronized (this.f48459b) {
            this.f48460c.remove(h10);
            this.f48461d.remove(h10);
        }
    }

    void h(H1 h10) {
        synchronized (this.f48459b) {
            this.f48461d.add(h10);
        }
    }

    void i(H1 h10) {
        a(h10);
        synchronized (this.f48459b) {
            this.f48462e.remove(h10);
        }
    }

    void j(H1 h10) {
        synchronized (this.f48459b) {
            this.f48460c.add(h10);
            this.f48462e.remove(h10);
        }
        a(h10);
    }

    void k(H1 h10) {
        synchronized (this.f48459b) {
            this.f48462e.add(h10);
        }
    }

    /* JADX INFO: renamed from: n.e1$a */
    /* JADX INFO: compiled from: CaptureSessionRepository.java */
    class a extends CameraDevice.StateCallback {
        a() {
        }

        public static /* synthetic */ void a(LinkedHashSet linkedHashSet, int i10) {
            Iterator it = linkedHashSet.iterator();
            while (it.hasNext()) {
                ((H1) it.next()).e(i10);
            }
        }

        private void c() {
            List<H1> listF;
            synchronized (C4575e1.this.f48459b) {
                listF = C4575e1.this.f();
                C4575e1.this.f48462e.clear();
                C4575e1.this.f48460c.clear();
                C4575e1.this.f48461d.clear();
            }
            Iterator<H1> it = listF.iterator();
            while (it.hasNext()) {
                it.next().c();
            }
        }

        private void d(final int i10) {
            final LinkedHashSet linkedHashSet = new LinkedHashSet();
            synchronized (C4575e1.this.f48459b) {
                linkedHashSet.addAll(C4575e1.this.f48462e);
                linkedHashSet.addAll(C4575e1.this.f48460c);
            }
            C4575e1.this.f48458a.execute(new Runnable() { // from class: n.d1
                @Override // java.lang.Runnable
                public final void run() {
                    C4575e1.a.a(linkedHashSet, i10);
                }
            });
        }

        private void e() {
            final LinkedHashSet linkedHashSet = new LinkedHashSet();
            synchronized (C4575e1.this.f48459b) {
                linkedHashSet.addAll(C4575e1.this.f48462e);
                linkedHashSet.addAll(C4575e1.this.f48460c);
            }
            C4575e1.this.f48458a.execute(new Runnable() { // from class: n.c1
                @Override // java.lang.Runnable
                public final void run() {
                    C4575e1.b(linkedHashSet);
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
        public void onError(CameraDevice cameraDevice, int i10) {
            e();
            d(i10);
            c();
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onOpened(CameraDevice cameraDevice) {
        }
    }
}
