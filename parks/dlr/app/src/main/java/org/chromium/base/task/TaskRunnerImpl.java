package org.chromium.base.task;

import android.util.Pair;
import internal.org.jni_zero.CalledByNative;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import org.chromium.base.TraceEvent;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
public class TaskRunnerImpl implements j {
    private static final Runnable[] l;
    private static int m;
    protected final int a;
    private final String b;
    private final int c;
    private volatile long d;
    protected final Runnable e;
    private final Object f;
    private boolean g;
    private Queue<Runnable> h;
    private List<Pair<Runnable, Long>> i;
    private static final ReferenceQueue<Object> j = new ReferenceQueue<>();
    private static final Object k = new Object();
    private static final Map<Integer, Runnable> n = new HashMap();
    private static final Set<b> o = new HashSet();

    interface a {
        void a(long j);

        void b(long j, long j2, int i);

        long c(int i, int i2);
    }

    private static class b extends WeakReference<TaskRunnerImpl> {
        final long a;

        b(TaskRunnerImpl taskRunnerImpl) {
            super(taskRunnerImpl, TaskRunnerImpl.j);
            this.a = taskRunnerImpl.d;
        }

        void a() {
            l.d().a(this.a);
        }
    }

    static {
        Runnable[] runnableArr = new Runnable[50];
        l = runnableArr;
        m = runnableArr.length;
    }

    TaskRunnerImpl(int i) {
        this(i, "TaskRunnerImpl", 0);
        d();
    }

    private static Runnable c(int i) {
        Runnable runnableRemove;
        synchronized (k) {
            try {
                Runnable[] runnableArr = l;
                if (i < runnableArr.length) {
                    runnableRemove = runnableArr[i];
                    runnableArr[i] = null;
                } else {
                    runnableRemove = n.remove(Integer.valueOf(i));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return runnableRemove;
    }

    private static void d() {
        while (true) {
            b bVar = (b) j.poll();
            if (bVar == null) {
                return;
            }
            bVar.a();
            Set<b> set = o;
            synchronized (set) {
                set.remove(bVar);
            }
        }
    }

    private void f() {
        if (this.g) {
            return;
        }
        this.g = true;
        if (!PostTask.l(this)) {
            e();
        } else {
            this.h = new ArrayDeque();
            this.i = new ArrayList();
        }
    }

    private static void g(long j2, Runnable runnable, long j3) {
        l.d().b(j2, j3, h(runnable, j3 == 0));
    }

    private static int h(Runnable runnable, boolean z) {
        synchronized (k) {
            int i = 0;
            while (z) {
                try {
                    Runnable[] runnableArr = l;
                    if (i >= runnableArr.length) {
                        break;
                    }
                    if (runnableArr[i] == null) {
                        runnableArr[i] = runnable;
                        return i;
                    }
                    i++;
                } catch (Throwable th) {
                    throw th;
                }
            }
            int i2 = m;
            m = i2 + 1;
            n.put(Integer.valueOf(i2), runnable);
            return i2;
        }
    }

    @CalledByNative
    static void runTask(int i) {
        c(i).run();
    }

    void e() {
        long jC = l.d().c(this.c, this.a);
        synchronized (this.f) {
            try {
                Queue<Runnable> queue = this.h;
                if (queue != null) {
                    Iterator<Runnable> it = queue.iterator();
                    while (it.hasNext()) {
                        g(jC, it.next(), 0L);
                    }
                    this.h = null;
                }
                List<Pair<Runnable, Long>> list = this.i;
                if (list != null) {
                    for (Pair<Runnable, Long> pair : list) {
                        g(jC, (Runnable) pair.first, ((Long) pair.second).longValue());
                    }
                    this.i = null;
                }
                this.d = jC;
            } catch (Throwable th) {
                throw th;
            }
        }
        Set<b> set = o;
        synchronized (set) {
            set.add(new b(this));
        }
        d();
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        n0(runnable, 0L);
    }

    protected void i() {
        TraceEvent traceEventW = TraceEvent.W(this.b);
        try {
            synchronized (this.f) {
                Queue<Runnable> queue = this.h;
                if (queue == null) {
                    if (traceEventW != null) {
                        traceEventW.close();
                    }
                } else {
                    queue.poll().run();
                    if (traceEventW != null) {
                        traceEventW.close();
                    }
                }
            }
        } catch (Throwable th) {
            if (traceEventW != null) {
                try {
                    traceEventW.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    protected boolean j(Runnable runnable, long j2) {
        PostTask.d();
        return false;
    }

    protected void k() {
        PostTask.e().execute(this.e);
    }

    @Override // org.chromium.base.task.j
    public final void n0(Runnable runnable, long j2) {
        if (PostTask.a) {
            runnable = PostTask.i(new i(), runnable);
        }
        if (this.d != 0) {
            g(this.d, runnable, j2);
            return;
        }
        synchronized (this.f) {
            try {
                f();
                if (this.d != 0) {
                    g(this.d, runnable, j2);
                    return;
                }
                if (j2 == 0) {
                    ((Queue) cl0.b.a(this.h)).add(runnable);
                    k();
                } else if (!j(runnable, j2)) {
                    ((List) cl0.b.a(this.i)).add(new Pair(runnable, Long.valueOf(j2)));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    protected TaskRunnerImpl(int i, String str, int i2) {
        this.e = new Runnable() { // from class: org.chromium.base.task.k
            @Override // java.lang.Runnable
            public final void run() {
                this.a.i();
            }
        };
        this.f = new Object();
        this.a = i;
        this.b = str + ".PreNativeTask.run";
        this.c = i2;
    }
}
