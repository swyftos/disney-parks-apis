package org.chromium.base.task;

import internal.org.jni_zero.CalledByNative;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import org.chromium.base.ThreadUtils;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
public class PostTask {
    static final boolean a;
    private static final Object b;
    private static List<TaskRunnerImpl> c;
    private static volatile boolean d;
    private static volatile boolean e;
    private static f f;
    private static volatile Executor g;
    private static final ThreadLocal<i> h;
    private static final j[] i;
    static int j;

    public interface a {
    }

    private static class b implements Runnable {
        private final i a;
        private final Runnable b;

        b(i iVar, Runnable runnable) {
            this.a = iVar;
            this.b = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            ThreadLocal threadLocal = (ThreadLocal) cl0.b.a(PostTask.h);
            threadLocal.set(this.a);
            try {
                this.b.run();
                threadLocal.remove();
            } catch (Throwable th) {
                try {
                    org.chromium.base.k.a(PostTask.h(th));
                } finally {
                    threadLocal.remove();
                }
            }
        }
    }

    static {
        boolean z = cl0.a.a;
        a = z;
        b = new Object();
        c = new ArrayList();
        f = new f();
        h = z ? new ThreadLocal<>() : null;
        i = new j[10];
        resetTaskRunner();
    }

    public static boolean b(int i2) {
        return g(i2) && ThreadUtils.h() && c(i2);
    }

    static boolean c(int i2) {
        return i2 == 9 || !e;
    }

    static a d() {
        return null;
    }

    static Executor e() {
        return g != null ? g : f;
    }

    public static Exception f() {
        if (!a) {
            return null;
        }
        ThreadLocal<i> threadLocal = h;
        cl0.b.a(threadLocal);
        return threadLocal.get();
    }

    private static boolean g(int i2) {
        return i2 >= 6;
    }

    public static <T extends Throwable> T h(T t) {
        Exception excF = f();
        if (excF != null) {
            Throwable cause = t;
            while (cause.getCause() != null) {
                cause = cause.getCause();
            }
            try {
                cause.initCause(excF);
            } catch (Exception unused) {
            }
        }
        return t;
    }

    static Runnable i(i iVar, Runnable runnable) {
        return runnable instanceof b ? runnable : new b(iVar, runnable);
    }

    public static void j(int i2, Runnable runnable, long j2) {
        i[i2].n0(runnable, j2);
    }

    public static void k(int i2, Runnable runnable) {
        j(i2, runnable, 0L);
    }

    static boolean l(TaskRunnerImpl taskRunnerImpl) {
        synchronized (b) {
            try {
                List<TaskRunnerImpl> list = c;
                if (list == null) {
                    return false;
                }
                list.add(taskRunnerImpl);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void m(int i2, Runnable runnable) {
        if (b(i2)) {
            runnable.run();
        } else {
            k(i2, runnable);
        }
    }

    @CalledByNative
    private static void onNativeSchedulerReady() {
        List<TaskRunnerImpl> list;
        if (d) {
            return;
        }
        d = true;
        synchronized (b) {
            list = c;
            c = null;
        }
        Iterator<TaskRunnerImpl> it = list.iterator();
        while (it.hasNext()) {
            it.next().e();
        }
    }

    @CalledByNative
    private static void resetTaskRunner() {
        for (int i2 = 0; i2 <= 5; i2++) {
            i[i2] = new TaskRunnerImpl(i2);
        }
        for (int i3 = 6; i3 <= 9; i3++) {
            i[i3] = new m(i3);
        }
    }
}
