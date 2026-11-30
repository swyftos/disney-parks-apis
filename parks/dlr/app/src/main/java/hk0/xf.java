package hk0;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.util.LinkedHashMap;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
@Instrumented
public abstract class xf {
    public static final long a;
    public static final re b;
    public static final Object c;
    public static final com.google.common.base.z d;

    static {
        Runtime.getRuntime().availableProcessors();
        new LinkedHashMap();
        a = 0L;
        b = new re(ha.WORK_SCHEDULING);
        c = new Object();
        Intrinsics.checkNotNullExpressionValue(com.google.common.base.a0.a(new com.google.common.base.z() { // from class: hk0.of
            public final Object get() {
                return xf.h();
            }
        }), "memoize {\n        val pr…ory.executor = it }\n    }");
        Intrinsics.checkNotNullExpressionValue(com.google.common.base.a0.a(new com.google.common.base.z() { // from class: hk0.pf
            public final Object get() {
                return xf.k();
            }
        }), "memoize {\n        create…THREAD_PRIORITY, 1)\n    }");
        com.google.common.base.z zVarA = com.google.common.base.a0.a(new com.google.common.base.z() { // from class: hk0.qf
            public final Object get() {
                return xf.g();
            }
        });
        Intrinsics.checkNotNullExpressionValue(zVarA, "memoize {\n        create…RITY_BACKGROUND, 1)\n    }");
        d = zVarA;
        Intrinsics.checkNotNullExpressionValue(com.google.common.base.a0.a(new com.google.common.base.z() { // from class: hk0.rf
            public final Object get() {
                return xf.f();
            }
        }), "memoize {\n        val si…Scheduler(executor)\n    }");
        Intrinsics.checkNotNullExpressionValue(com.google.common.base.a0.a(new com.google.common.base.z() { // from class: hk0.sf
            public final Object get() {
                return xf.b();
            }
        }), "memoize {\n        Delega…        )\n        )\n    }");
        com.google.common.base.z delegate = com.google.common.base.a0.a(new com.google.common.base.z() { // from class: hk0.tf
            public final Object get() {
                return xf.i();
            }
        });
        Intrinsics.checkNotNullExpressionValue(delegate, "memoize {\n            cr…1\n            )\n        }");
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        Intrinsics.checkNotNullExpressionValue(com.google.common.base.a0.a(new com.google.common.base.z() { // from class: hk0.uf
            public final Object get() {
                return xf.e();
            }
        }), "memoize {\n        create…ND_THREAD_PRIORITY)\n    }");
        Intrinsics.checkNotNullExpressionValue(com.google.common.base.a0.a(new com.google.common.base.z() { // from class: hk0.vf
            public final Object get() {
                return xf.d();
            }
        }), "memoize {\n        create…ND_THREAD_PRIORITY)\n    }");
        Intrinsics.checkNotNullExpressionValue(com.google.common.base.a0.a(new com.google.common.base.z() { // from class: hk0.wf
            public final Object get() {
                return xf.j();
            }
        }), "memoize {\n        create…RK_THREAD_PRIORITY)\n    }");
    }

    public static final Looper a(String name, int i) {
        Looper looper;
        Intrinsics.checkNotNullParameter(name, "name");
        oh ohVar = new oh(name, i);
        ohVar.start();
        synchronized (ohVar.b) {
            while (ohVar.isAlive() && !Thread.currentThread().isInterrupted() && ohVar.c == null) {
                try {
                    ohVar.b.wait();
                } catch (InterruptedException unused) {
                    Thread.currentThread().interrupt();
                }
            }
            looper = ohVar.c;
            Intrinsics.checkNotNull(looper);
        }
        return looper;
    }

    public static final s9 b() {
        Intrinsics.checkNotNullParameter("anr_watchdog", "name");
        Intrinsics.checkNotNullParameter("anr_watchdog", "name");
        return new h3(new ch(1, new hd("anr_watchdog", 0), "anr_watchdog"));
    }

    public static void c(Function0 threadStart) {
        Intrinsics.checkNotNullParameter(threadStart, "threadStart");
        try {
            threadStart.invoke();
        } catch (InternalError e) {
            if (!Intrinsics.areEqual("Thread starting during runtime shutdown", e.getMessage())) {
                throw e;
            }
            LogInstrumentation.d("SnapScheduling", "Thread start encountered an exception during JVM shutdown", e);
        }
    }

    public static final Handler d() {
        HandlerThread handlerThread = new HandlerThread("LocationHand", 10);
        c(new pc(handlerThread));
        return new Handler(handlerThread.getLooper());
    }

    public static final Handler e() {
        HandlerThread handlerThread = new HandlerThread("QSHand", 10);
        c(new pc(handlerThread));
        return new Handler(handlerThread.getLooper());
    }

    public static final s9 f() {
        vn vnVarA = b.a("single_timer");
        Object obj = d.get();
        Intrinsics.checkNotNullExpressionValue(obj, "SINGLE_TIMER.get()");
        return new h3(new c0((n6) obj, vnVarA, so.DEFAULT));
    }

    public static final ch g() {
        Intrinsics.checkNotNullParameter("scheduled", "name");
        Intrinsics.checkNotNullParameter("scheduled", "name");
        return new ch(1, new hd("scheduled", -3), "scheduled");
    }

    public static final f h() {
        return new f(new hd("network", 4));
    }

    public static final ch i() {
        Intrinsics.checkNotNullParameter("inflation", "name");
        Intrinsics.checkNotNullParameter("inflation", "name");
        return new ch(1, new hd("inflation", -1), "inflation");
    }

    public static final af j() {
        af afVar = new af(a);
        c(new vd(afVar));
        return afVar;
    }

    public static final ch k() {
        Intrinsics.checkNotNullParameter("SINGLE_CPU", "name");
        Intrinsics.checkNotNullParameter("SINGLE_CPU", "name");
        return new ch(1, new hd("SINGLE_CPU", 10), "SINGLE_CPU");
    }

    public static long l() {
        return a;
    }
}
