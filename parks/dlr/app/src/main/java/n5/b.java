package n5;

import android.animation.ValueAnimator;
import android.os.Build;
import android.os.Looper;
import android.os.SystemClock;
import android.view.Choreographer;
import androidx.collection.l1;
import java.util.ArrayList;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
public class b {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final ThreadLocal<b> f20067j = new ThreadLocal<>();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private h f20072e;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public e f20076i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final l1<c, Long> f20068a = new l1<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final ArrayList<c> f20069b = new ArrayList<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final C0236b f20070c = new C0236b();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Runnable f20071d = new Runnable() { // from class: n5.a
        @Override // java.lang.Runnable
        public final void run() {
            this.f20066a.f20070c.a();
        }
    };

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    long f20073f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f20074g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f20075h = 1.0f;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: n5.b$b, reason: collision with other inner class name */
    class C0236b {
        private C0236b() {
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public void a() {
            b.this.f20073f = SystemClock.uptimeMillis();
            b bVar = b.this;
            bVar.f(bVar.f20073f);
            if (b.this.f20069b.size() > 0) {
                b.this.f20072e.a(b.this.f20071d);
            }
        }
    }

    interface c {
        boolean a(long j6);
    }

    public class d implements e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        ValueAnimator.DurationScaleChangeListener f20078a;

        public d() {
        }

        @Override // n5.b.e
        public boolean a() {
            if (this.f20078a != null) {
                return true;
            }
            ValueAnimator.DurationScaleChangeListener durationScaleChangeListener = new ValueAnimator.DurationScaleChangeListener() { // from class: n5.c
                @Override // android.animation.ValueAnimator.DurationScaleChangeListener
                public final void onChanged(float f6) {
                    b.this.f20075h = f6;
                }
            };
            this.f20078a = durationScaleChangeListener;
            return ValueAnimator.registerDurationScaleChangeListener(durationScaleChangeListener);
        }

        @Override // n5.b.e
        public boolean unregister() {
            boolean zUnregisterDurationScaleChangeListener = ValueAnimator.unregisterDurationScaleChangeListener(this.f20078a);
            this.f20078a = null;
            return zUnregisterDurationScaleChangeListener;
        }
    }

    public interface e {
        boolean a();

        boolean unregister();
    }

    static final class f implements h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Choreographer f20080a = Choreographer.getInstance();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Looper f20081b = Looper.myLooper();

        f() {
        }

        @Override // n5.h
        public void a(final Runnable runnable) {
            this.f20080a.postFrameCallback(new Choreographer.FrameCallback() { // from class: n5.d
                @Override // android.view.Choreographer.FrameCallback
                public final void doFrame(long j6) {
                    runnable.run();
                }
            });
        }

        @Override // n5.h
        public boolean b() {
            return Thread.currentThread() == this.f20081b.getThread();
        }
    }

    public b(h hVar) {
        this.f20072e = hVar;
    }

    private void e() {
        if (this.f20074g) {
            for (int size = this.f20069b.size() - 1; size >= 0; size--) {
                if (this.f20069b.get(size) == null) {
                    this.f20069b.remove(size);
                }
            }
            if (this.f20069b.size() == 0 && Build.VERSION.SDK_INT >= 33) {
                this.f20076i.unregister();
            }
            this.f20074g = false;
        }
    }

    static b h() {
        ThreadLocal<b> threadLocal = f20067j;
        if (threadLocal.get() == null) {
            threadLocal.set(new b(new f()));
        }
        return threadLocal.get();
    }

    private boolean i(c cVar, long j6) {
        Long l6 = this.f20068a.get(cVar);
        if (l6 == null) {
            return true;
        }
        if (l6.longValue() >= j6) {
            return false;
        }
        this.f20068a.remove(cVar);
        return true;
    }

    void d(c cVar, long j6) {
        if (this.f20069b.size() == 0) {
            this.f20072e.a(this.f20071d);
            if (Build.VERSION.SDK_INT >= 33) {
                this.f20075h = ValueAnimator.getDurationScale();
                if (this.f20076i == null) {
                    this.f20076i = new d();
                }
                this.f20076i.a();
            }
        }
        if (!this.f20069b.contains(cVar)) {
            this.f20069b.add(cVar);
        }
        if (j6 > 0) {
            this.f20068a.put(cVar, Long.valueOf(SystemClock.uptimeMillis() + j6));
        }
    }

    void f(long j6) {
        long jUptimeMillis = SystemClock.uptimeMillis();
        for (int i6 = 0; i6 < this.f20069b.size(); i6++) {
            c cVar = this.f20069b.get(i6);
            if (cVar != null && i(cVar, jUptimeMillis)) {
                cVar.a(j6);
            }
        }
        e();
    }

    public float g() {
        return this.f20075h;
    }

    boolean j() {
        return this.f20072e.b();
    }

    void k(c cVar) {
        this.f20068a.remove(cVar);
        int iIndexOf = this.f20069b.indexOf(cVar);
        if (iIndexOf >= 0) {
            this.f20069b.set(iIndexOf, null);
            this.f20074g = true;
        }
    }
}
