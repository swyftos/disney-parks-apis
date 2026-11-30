package n5;

import android.animation.ValueAnimator;
import android.os.Build;
import android.os.Looper;
import android.os.SystemClock;
import android.view.Choreographer;
import androidx.collection.l1;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final ThreadLocal<b> f19412j = new ThreadLocal<>();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private h f19417e;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public e f19421i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final l1<c, Long> f19413a = new l1<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final ArrayList<c> f19414b = new ArrayList<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final C0236b f19415c = new C0236b();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Runnable f19416d = new Runnable() { // from class: n5.a
        @Override // java.lang.Runnable
        public final void run() {
            this.f19411a.f19415c.a();
        }
    };

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    long f19418f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f19419g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f19420h = 1.0f;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: n5.b$b, reason: collision with other inner class name */
    class C0236b {
        private C0236b() {
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public void a() {
            b.this.f19418f = SystemClock.uptimeMillis();
            b bVar = b.this;
            bVar.f(bVar.f19418f);
            if (b.this.f19414b.size() > 0) {
                b.this.f19417e.a(b.this.f19416d);
            }
        }
    }

    interface c {
        boolean a(long j6);
    }

    public class d implements e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        ValueAnimator.DurationScaleChangeListener f19423a;

        public d() {
        }

        @Override // n5.b.e
        public boolean a() {
            if (this.f19423a != null) {
                return true;
            }
            ValueAnimator.DurationScaleChangeListener durationScaleChangeListener = new ValueAnimator.DurationScaleChangeListener() { // from class: n5.c
                @Override // android.animation.ValueAnimator.DurationScaleChangeListener
                public final void onChanged(float f6) {
                    b.this.f19420h = f6;
                }
            };
            this.f19423a = durationScaleChangeListener;
            return ValueAnimator.registerDurationScaleChangeListener(durationScaleChangeListener);
        }

        @Override // n5.b.e
        public boolean unregister() {
            boolean zUnregisterDurationScaleChangeListener = ValueAnimator.unregisterDurationScaleChangeListener(this.f19423a);
            this.f19423a = null;
            return zUnregisterDurationScaleChangeListener;
        }
    }

    public interface e {
        boolean a();

        boolean unregister();
    }

    static final class f implements h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Choreographer f19425a = Choreographer.getInstance();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Looper f19426b = Looper.myLooper();

        f() {
        }

        @Override // n5.h
        public void a(final Runnable runnable) {
            this.f19425a.postFrameCallback(new Choreographer.FrameCallback() { // from class: n5.d
                @Override // android.view.Choreographer.FrameCallback
                public final void doFrame(long j6) {
                    runnable.run();
                }
            });
        }

        @Override // n5.h
        public boolean b() {
            return Thread.currentThread() == this.f19426b.getThread();
        }
    }

    public b(h hVar) {
        this.f19417e = hVar;
    }

    private void e() {
        if (this.f19419g) {
            for (int size = this.f19414b.size() - 1; size >= 0; size--) {
                if (this.f19414b.get(size) == null) {
                    this.f19414b.remove(size);
                }
            }
            if (this.f19414b.size() == 0 && Build.VERSION.SDK_INT >= 33) {
                this.f19421i.unregister();
            }
            this.f19419g = false;
        }
    }

    static b h() {
        ThreadLocal<b> threadLocal = f19412j;
        if (threadLocal.get() == null) {
            threadLocal.set(new b(new f()));
        }
        return threadLocal.get();
    }

    private boolean i(c cVar, long j6) {
        Long l6 = this.f19413a.get(cVar);
        if (l6 == null) {
            return true;
        }
        if (l6.longValue() >= j6) {
            return false;
        }
        this.f19413a.remove(cVar);
        return true;
    }

    void d(c cVar, long j6) {
        if (this.f19414b.size() == 0) {
            this.f19417e.a(this.f19416d);
            if (Build.VERSION.SDK_INT >= 33) {
                this.f19420h = ValueAnimator.getDurationScale();
                if (this.f19421i == null) {
                    this.f19421i = new d();
                }
                this.f19421i.a();
            }
        }
        if (!this.f19414b.contains(cVar)) {
            this.f19414b.add(cVar);
        }
        if (j6 > 0) {
            this.f19413a.put(cVar, Long.valueOf(SystemClock.uptimeMillis() + j6));
        }
    }

    void f(long j6) {
        long jUptimeMillis = SystemClock.uptimeMillis();
        for (int i6 = 0; i6 < this.f19414b.size(); i6++) {
            c cVar = this.f19414b.get(i6);
            if (cVar != null && i(cVar, jUptimeMillis)) {
                cVar.a(j6);
            }
        }
        e();
    }

    public float g() {
        return this.f19420h;
    }

    boolean j() {
        return this.f19417e.b();
    }

    void k(c cVar) {
        this.f19413a.remove(cVar);
        int iIndexOf = this.f19414b.indexOf(cVar);
        if (iIndexOf >= 0) {
            this.f19414b.set(iIndexOf, null);
            this.f19419g = true;
        }
    }
}
