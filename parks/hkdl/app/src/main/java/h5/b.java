package h5;

import android.animation.ValueAnimator;
import android.os.Build;
import android.os.Looper;
import android.os.SystemClock;
import android.view.Choreographer;
import androidx.collection.l1;
import java.util.ArrayList;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public class b {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final ThreadLocal<b> f16703j = new ThreadLocal<>();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private h f16708e;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public e f16712i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final l1<c, Long> f16704a = new l1<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final ArrayList<c> f16705b = new ArrayList<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final C0219b f16706c = new C0219b();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Runnable f16707d = new Runnable() { // from class: h5.a
        @Override // java.lang.Runnable
        public final void run() {
            this.f16702a.f16706c.a();
        }
    };

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    long f16709f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f16710g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f16711h = 1.0f;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h5.b$b, reason: collision with other inner class name */
    class C0219b {
        private C0219b() {
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public void a() {
            b.this.f16709f = SystemClock.uptimeMillis();
            b bVar = b.this;
            bVar.f(bVar.f16709f);
            if (b.this.f16705b.size() > 0) {
                b.this.f16708e.a(b.this.f16707d);
            }
        }
    }

    interface c {
        boolean a(long j6);
    }

    public class d implements e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        ValueAnimator.DurationScaleChangeListener f16714a;

        public d() {
        }

        @Override // h5.b.e
        public boolean a() {
            boolean zUnregisterDurationScaleChangeListener = ValueAnimator.unregisterDurationScaleChangeListener(this.f16714a);
            this.f16714a = null;
            return zUnregisterDurationScaleChangeListener;
        }

        @Override // h5.b.e
        public boolean b() {
            if (this.f16714a != null) {
                return true;
            }
            ValueAnimator.DurationScaleChangeListener durationScaleChangeListener = new ValueAnimator.DurationScaleChangeListener() { // from class: h5.c
                @Override // android.animation.ValueAnimator.DurationScaleChangeListener
                public final void onChanged(float f6) {
                    b.this.f16711h = f6;
                }
            };
            this.f16714a = durationScaleChangeListener;
            return ValueAnimator.registerDurationScaleChangeListener(durationScaleChangeListener);
        }
    }

    public interface e {
        boolean a();

        boolean b();
    }

    static final class f implements h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Choreographer f16716a = Choreographer.getInstance();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Looper f16717b = Looper.myLooper();

        f() {
        }

        @Override // h5.h
        public void a(final Runnable runnable) {
            this.f16716a.postFrameCallback(new Choreographer.FrameCallback() { // from class: h5.d
                @Override // android.view.Choreographer.FrameCallback
                public final void doFrame(long j6) {
                    runnable.run();
                }
            });
        }

        @Override // h5.h
        public boolean b() {
            return Thread.currentThread() == this.f16717b.getThread();
        }
    }

    public b(h hVar) {
        this.f16708e = hVar;
    }

    private void e() {
        if (this.f16710g) {
            for (int size = this.f16705b.size() - 1; size >= 0; size--) {
                if (this.f16705b.get(size) == null) {
                    this.f16705b.remove(size);
                }
            }
            if (this.f16705b.size() == 0 && Build.VERSION.SDK_INT >= 33) {
                this.f16712i.a();
            }
            this.f16710g = false;
        }
    }

    static b h() {
        ThreadLocal<b> threadLocal = f16703j;
        if (threadLocal.get() == null) {
            threadLocal.set(new b(new f()));
        }
        return threadLocal.get();
    }

    private boolean i(c cVar, long j6) {
        Long l6 = this.f16704a.get(cVar);
        if (l6 == null) {
            return true;
        }
        if (l6.longValue() >= j6) {
            return false;
        }
        this.f16704a.remove(cVar);
        return true;
    }

    void d(c cVar, long j6) {
        if (this.f16705b.size() == 0) {
            this.f16708e.a(this.f16707d);
            if (Build.VERSION.SDK_INT >= 33) {
                this.f16711h = ValueAnimator.getDurationScale();
                if (this.f16712i == null) {
                    this.f16712i = new d();
                }
                this.f16712i.b();
            }
        }
        if (!this.f16705b.contains(cVar)) {
            this.f16705b.add(cVar);
        }
        if (j6 > 0) {
            this.f16704a.put(cVar, Long.valueOf(SystemClock.uptimeMillis() + j6));
        }
    }

    void f(long j6) {
        long jUptimeMillis = SystemClock.uptimeMillis();
        for (int i6 = 0; i6 < this.f16705b.size(); i6++) {
            c cVar = this.f16705b.get(i6);
            if (cVar != null && i(cVar, jUptimeMillis)) {
                cVar.a(j6);
            }
        }
        e();
    }

    public float g() {
        return this.f16711h;
    }

    boolean j() {
        return this.f16708e.b();
    }

    void k(c cVar) {
        this.f16704a.remove(cVar);
        int iIndexOf = this.f16705b.indexOf(cVar);
        if (iIndexOf >= 0) {
            this.f16705b.set(iIndexOf, null);
            this.f16710g = true;
        }
    }
}
