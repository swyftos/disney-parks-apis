package xr0;

import android.os.SystemClock;
import android.util.Pair;
import android.view.Window;
import com.disney.wdpro.my_plans_ui.util.MyPlansAnalytics;
import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.Locale;
import java.util.Observable;
import java.util.Observer;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes10.dex */
public class b0 implements Observer {
    private static final Ffz i = Locale.US;
    private int b;
    private int c;
    private Future f;
    private DecimalFormat h;

    /* JADX INFO: Incorrect field signature: LMxH; */
    private long a = 0;
    private long d = 0;
    private ArrayList e = new ArrayList();
    private AtomicBoolean g = new AtomicBoolean(false);

    class a implements Callable {
        a() {
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Pair<String, Long> call() {
            return b0.this.a();
        }
    }

    public b0() {
        DecimalFormat decimalFormat = (DecimalFormat) NumberFormat.getNumberInstance(i);
        this.h = decimalFormat;
        decimalFormat.applyPattern("#");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Pair<String, Long> a() {
        long jA = 0;
        if (this.e.isEmpty()) {
            return new Pair<>("", 0L);
        }
        if (!this.g.compareAndSet(false, true)) {
            return null;
        }
        try {
            try {
                StringBuilder sb = new StringBuilder();
                long jUptimeMillis = SystemClock.uptimeMillis();
                for (o0 o0Var : this.e) {
                    sb.append(o0Var.b() + MyPlansAnalytics.COMMA_SEPARATOR + o0Var.a() + MyPlansAnalytics.COMMA_SEPARATOR + this.h.format(o0Var.c()) + MyPlansAnalytics.COMMA_SEPARATOR + this.h.format(o0Var.d()) + MyPlansAnalytics.COMMA_SEPARATOR + o0Var.e() + s0.b("\r,4") + o0Var.f() + s0.b("\r0)#") + o0Var.g() + MyPlansAnalytics.COMMA_SEPARATOR + o0Var.i() + MyPlansAnalytics.COMMA_SEPARATOR + o0Var.h() + ";");
                    jA += o0Var.a() + ((long) o0Var.b()) + h.h(this.h.format((double) o0Var.c())) + h.h(this.h.format((double) o0Var.d()));
                    jUptimeMillis = jUptimeMillis;
                }
                long jUptimeMillis2 = SystemClock.uptimeMillis() - jUptimeMillis;
                a.a.g(s0.b("urml]O@MKNMU"), s0.b("urml]\"dUOG\\\u0007mBYEw\n\u000e") + this.e.size() + s0.b("\u00015u`Cg\u001b\u0003") + this.b + s0.b("\r=m\u007fQmVM\u0010\t") + this.c + ")", new Throwable[0]);
                String strB = s0.b("urml]O@MKNMU");
                StringBuilder sb2 = new StringBuilder();
                sb2.append(s0.b("urml]\"rgiHDD\u0003yEFf\n\u000e"));
                sb2.append(jUptimeMillis2);
                sb2.append(s0.b("Ln"));
                a.a.g(strB, sb2.toString(), new Throwable[0]);
                Pair<String, Long> pair = new Pair<>(sb.toString(), Long.valueOf(jA));
                this.g.set(false);
                return pair;
            } catch (Exception e) {
                a.a.h(s0.b("urml]O@MKNMU"), s0.b("de{jEvHLD\tAI\u000eJI_wY@o D]FYQ\u0018RHXROA"), new Throwable[]{e});
                f0.b(e);
                this.g.set(false);
                return new Pair<>("", 0L);
            }
        } catch (Throwable th) {
            this.g.set(false);
            throw th;
        }
    }

    private void b() {
        try {
            Future future = this.f;
            if (future != null && !future.isCancelled() && !this.f.isDone()) {
                return;
            }
            ExecutorService executorServiceNewFixedThreadPool = Executors.newFixedThreadPool(1);
            this.f = executorServiceNewFixedThreadPool.submit(new a());
            executorServiceNewFixedThreadPool.shutdown();
        } catch (Exception e) {
            f0.b(e);
        }
    }

    private void d() {
        Future future = this.f;
        if (future != null && !future.isCancelled() && !this.f.isDone()) {
            this.f.cancel(true);
        }
        this.f = null;
    }

    public Pair<String, Long> e() {
        Pair<String, Long> pairA;
        Future future;
        synchronized (this) {
            Future future2 = this.f;
            if (future2 != null) {
                try {
                    pairA = (Pair) future2.get();
                } catch (InterruptedException e) {
                    a.a.h(s0.b("urml]O@MKNMU"), s0.b("g|qcPf\u0001WE\tOBZ\rXDvSF(dQFR\u0000\u0019") + e.getMessage(), new Throwable[0]);
                    pairA = null;
                } catch (ExecutionException e2) {
                    a.a.h(s0.b("urml]O@MKNMU"), s0.b("g|qcPf\u0001WE\tOBZ\rXDvSF(dQFR\u0000\u0019") + e2.getMessage(), new Throwable[0]);
                    pairA = null;
                }
                if (pairA == null && (pairA = a()) == null && (future = this.f) != null) {
                    try {
                        pairA = (Pair) future.get();
                    } catch (InterruptedException e3) {
                        a.a.h(s0.b("urml]O@MKNMU"), s0.b("g|qcPf\u0001WE\tOBZ\rXDvSF(dQFR\u0000\u0019") + e3.getMessage(), new Throwable[0]);
                    } catch (ExecutionException e4) {
                        a.a.h(s0.b("urml]O@MKNMU"), s0.b("g|qcPf\u0001WE\tOBZ\rXDvSF(dQFR\u0000\u0019") + e4.getMessage(), new Throwable[0]);
                    }
                }
            } else {
                pairA = null;
                if (pairA == null) {
                    pairA = (Pair) future.get();
                }
            }
            throw th;
        }
        return pairA;
    }

    public long f() {
        return this.d;
    }

    public void g(Window window) {
        a.a.g(s0.b("urml]O@MKNMU"), s0.b("mtk{PlHMM\tGI\u000eZEEg_Y"), new Throwable[0]);
        this.a = SystemClock.uptimeMillis();
        j jVar = new j(window.getCallback());
        window.setCallback(jVar);
        jVar.addObserver(this);
    }

    public void h() {
        this.b = 0;
        this.c = 0;
        this.d = 0L;
        this.a = SystemClock.uptimeMillis();
        this.e.clear();
        d();
    }

    public void i(Window window) {
        Window.Callback callback = window.getCallback();
        if (callback instanceof j) {
            ((j) callback).deleteObservers();
        }
    }

    @Override // java.util.Observer
    public void update(Observable observable, Object obj) {
        char c;
        int i2;
        if (obj == null) {
            return;
        }
        int i3 = 1;
        try {
            if (!this.g.get() && (obj instanceof g0)) {
                this.d++;
                g0 g0Var = (g0) obj;
                int pointerCount = g0Var.a().getPointerCount();
                int i4 = 50;
                if (g0Var.c() != 1 || this.b >= 50) {
                    if (g0Var.c() == 1 || this.c >= 50) {
                        return;
                    }
                }
                if (g0Var.c() == 1) {
                    int i5 = 0;
                    while (i5 < pointerCount) {
                        try {
                            if (this.b < i4) {
                                c = 0;
                                try {
                                    i2 = 50;
                                    this.e.add(new o0(g0Var.b(), g0Var.a().getEventTime() - this.a, g0Var.c(), pointerCount, g0Var.a().getY(i5), g0Var.a().getX(i5), g0Var.a().getToolType(i5), g0Var.a().getDeviceId(), g0Var.a().getSource(), g0Var.a().getSize()));
                                    this.b++;
                                } catch (Exception e) {
                                    e = e;
                                    String strB = s0.b("urml]O@MKNMU");
                                    String strB2 = s0.b("de{jEvHLD\tAI\u000e]^D`U]{i^U\u0013NVMTV\u001dYMWOt");
                                    Throwable[] thArr = new Throwable[1];
                                    thArr[c] = e;
                                    a.a.h(strB, strB2, thArr);
                                    f0.b(e);
                                    return;
                                }
                            } else {
                                i2 = i4;
                            }
                            i5++;
                            i4 = i2;
                            i3 = i3;
                        } catch (Exception e2) {
                            e = e2;
                            c = 0;
                            String strB3 = s0.b("urml]O@MKNMU");
                            String strB4 = s0.b("de{jEvHLD\tAI\u000e]^D`U]{i^U\u0013NVMTV\u001dYMWOt");
                            Throwable[] thArr2 = new Throwable[1];
                            thArr2[c] = e;
                            a.a.h(strB3, strB4, thArr2);
                            f0.b(e);
                            return;
                        }
                    }
                }
                int i6 = i4;
                c = 0;
                if (g0Var.c() != i3) {
                    this.e.add(new o0(g0Var.b(), g0Var.a().getEventTime() - this.a, g0Var.c(), pointerCount, g0Var.a().getY(), g0Var.a().getX(), g0Var.a().getToolType(g0Var.a().getActionIndex()), g0Var.a().getDeviceId(), g0Var.a().getSource(), g0Var.a().getSize()));
                    this.c++;
                }
                if (this.b >= i6 && this.c >= i6) {
                    b();
                }
                this.a = g0Var.a().getEventTime();
            }
        } catch (Exception e3) {
            e = e3;
        }
    }
}
