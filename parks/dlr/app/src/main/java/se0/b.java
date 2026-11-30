package se0;

import com.google.gson.Gson;
import com.google.gson.JsonIOException;
import com.launchdarkly.sdk.LDContext;
import com.launchdarkly.sdk.LDValue;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.tracing.ActivityTrace;
import java.io.BufferedWriter;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.Semaphore;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public final class b implements Closeable {
    private static final Gson n = new Gson();
    private final q a;
    private final BlockingQueue<e> b;
    private final ScheduledExecutorService c;
    private final AtomicBoolean d;
    private final AtomicBoolean e;
    private final AtomicBoolean f = new AtomicBoolean(false);
    private final AtomicBoolean g;
    private final Object h;
    private ScheduledFuture<?> i;
    private ScheduledFuture<?> j;
    private ScheduledFuture<?> k;
    private volatile boolean l;
    private final le0.c m;

    class a implements Runnable {
        final /* synthetic */ h a;
        final /* synthetic */ j b;

        a(h hVar, j jVar) {
            this.a = hVar;
            this.b = jVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            b.this.n(this.a, this.b);
        }
    }

    /* JADX INFO: renamed from: se0.b$b, reason: collision with other inner class name */
    static /* synthetic */ class C0090b {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[h.values().length];
            a = iArr;
            try {
                iArr[h.EVENT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[h.FLUSH.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[h.FLUSH_USERS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[h.DIAGNOSTIC_INIT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[h.DIAGNOSTIC_STATS.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[h.SYNC.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[h.SHUTDOWN.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    private static final class c {
        final p b;
        private final int c;
        private final le0.c d;
        final List<j> a = new ArrayList();
        private boolean e = false;
        private long f = 0;

        c(int i, boolean z, le0.c cVar) {
            this.c = i;
            this.d = cVar;
            this.b = z ? new s() : new se0.a();
        }

        void a(j jVar) {
            if (this.a.size() < this.c) {
                this.e = false;
                this.a.add(jVar);
            } else {
                if (!this.e) {
                    this.e = true;
                    this.d.n("Exceeded event queue capacity. Increase capacity to avoid dropping events.");
                }
                this.f++;
            }
        }

        void b(j.b bVar) {
            this.b.c(bVar.b(), bVar.f(), bVar.k(), bVar.j(), bVar.i(), bVar.e(), bVar.a());
        }

        void c() {
            this.a.clear();
            this.b.clear();
        }

        long d() {
            long j = this.f;
            this.f = 0L;
            return j;
        }

        g e() {
            List<j> list = this.a;
            return new g((j[]) list.toArray(new j[list.size()]), this.b.a());
        }

        boolean f() {
            return this.a.isEmpty() && this.b.isEmpty();
        }
    }

    static final class d {
        final q a;
        private final BlockingQueue<e> b;
        private final AtomicBoolean c;
        private final AtomicBoolean d;
        private final AtomicBoolean e;
        private final List<i> f;
        private final AtomicInteger g;
        private final AtomicLong h;
        private final AtomicBoolean i;
        private final AtomicBoolean j;
        final se0.i k;
        private final ExecutorService l;
        private final le0.c m;
        private long n;

        class a implements ThreadFactory {
            final /* synthetic */ int a;

            a(int i) {
                this.a = i;
            }

            @Override // java.util.concurrent.ThreadFactory
            public Thread newThread(Runnable runnable) {
                Thread thread = new Thread(runnable);
                thread.setDaemon(true);
                thread.setName(String.format("LaunchDarkly-event-delivery-%d", Long.valueOf(thread.getId())));
                thread.setPriority(this.a);
                return thread;
            }
        }

        /* JADX INFO: renamed from: se0.b$d$b, reason: collision with other inner class name */
        class C0091b extends Thread {
            final /* synthetic */ BlockingQueue a;
            final /* synthetic */ c b;
            final /* synthetic */ BlockingQueue c;

            C0091b(BlockingQueue blockingQueue, c cVar, BlockingQueue blockingQueue2) {
                this.a = blockingQueue;
                this.b = cVar;
                this.c = blockingQueue2;
            }

            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                d.this.l(this.a, this.b, this.c);
            }
        }

        @Instrumented
        class c implements Runnable {
            final /* synthetic */ se0.g a;

            c(se0.g gVar) {
                this.a = gVar;
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.gson.JsonIOException */
            @Override // java.lang.Runnable
            public void run() throws JsonIOException {
                try {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(ActivityTrace.MAX_TRACES);
                    BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(byteArrayOutputStream, Charset.forName("UTF-8")), ActivityTrace.MAX_TRACES);
                    Gson gson = b.n;
                    LDValue lDValue = this.a.b;
                    if (gson == null) {
                        gson.toJson(lDValue, bufferedWriter);
                    } else {
                        GsonInstrumentation.toJson(gson, lDValue, bufferedWriter);
                    }
                    bufferedWriter.flush();
                    d.this.i(d.this.a.e.l(byteArrayOutputStream.toByteArray(), d.this.a.g));
                    if (this.a.a) {
                        d.this.j.set(true);
                    }
                } catch (Exception e) {
                    d.this.m.f("Unexpected error in event processor: {}", e.toString());
                    d.this.m.b(e.toString(), e);
                }
            }
        }

        /* synthetic */ d(q qVar, ExecutorService executorService, int i, BlockingQueue blockingQueue, AtomicBoolean atomicBoolean, AtomicBoolean atomicBoolean2, AtomicBoolean atomicBoolean3, le0.c cVar, a aVar) {
            this(qVar, executorService, i, blockingQueue, atomicBoolean, atomicBoolean2, atomicBoolean3, cVar);
        }

        private Runnable g(se0.g gVar) {
            return new c(gVar);
        }

        private void h() {
            p();
            this.i.set(true);
            Iterator<i> it = this.f.iterator();
            while (it.hasNext()) {
                it.next().a();
            }
            try {
                this.a.e.close();
            } catch (IOException e) {
                this.m.f("Unexpected error when closing event sender: {}", le0.e.b(e));
                this.m.a(le0.e.c(e));
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void i(n.a aVar) {
            if (aVar.a() != null) {
                this.h.set(aVar.a().getTime());
            }
            if (aVar.b()) {
                this.i.set(true);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void j(Thread thread, Throwable th) {
            this.m.g("Event processor thread was terminated by an unrecoverable error. No more analytics events will be sent. {} {}", le0.e.b(th), le0.e.c(th));
            this.e.set(true);
            ArrayList arrayList = new ArrayList();
            this.b.drainTo(arrayList);
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((e) it.next()).c();
            }
        }

        private void k(j jVar, c cVar) {
            boolean zN;
            if (this.i.get()) {
                return;
            }
            if (jVar instanceof j.e) {
                if (t.a(((j.e) jVar).c())) {
                    cVar.a(jVar);
                    return;
                }
                return;
            }
            LDContext lDContextA = jVar.a();
            if (lDContextA == null) {
                return;
            }
            boolean z = jVar instanceof j.b;
            j.b bVarO = null;
            if (z) {
                j.b bVar = (j.b) jVar;
                if (!bVar.m()) {
                    cVar.b(bVar);
                }
                zN = bVar.n();
                if (n(bVar)) {
                    bVarO = bVar.o();
                }
            } else {
                zN = true;
            }
            if (lDContextA.j() != null && !z) {
                boolean z2 = jVar instanceof j.a;
            }
            if (zN && t.a(jVar.c())) {
                cVar.a(jVar);
            }
            if (bVarO == null || !t.a(jVar.c())) {
                return;
            }
            cVar.a(bVarO);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Failed to find 'out' block for switch in B:7:0x0032. Please report as an issue. */
        public void l(BlockingQueue<e> blockingQueue, c cVar, BlockingQueue<g> blockingQueue2) {
            ArrayList<e> arrayList = new ArrayList(50);
            while (true) {
                try {
                    arrayList.clear();
                    arrayList.add(blockingQueue.take());
                    blockingQueue.drainTo(arrayList, 49);
                    for (e eVar : arrayList) {
                        switch (C0090b.a[eVar.a.ordinal()]) {
                            case 1:
                                k(eVar.b, cVar);
                                eVar.c();
                                break;
                            case 2:
                                if (!this.d.get()) {
                                    o(cVar, blockingQueue2);
                                }
                                eVar.c();
                                break;
                            case 3:
                                eVar.c();
                                break;
                            case 4:
                                if (!this.d.get() && !this.c.get() && !this.j.get()) {
                                    this.l.submit(g(this.k.b()));
                                }
                                eVar.c();
                                break;
                            case 5:
                                if (!this.d.get() && !this.c.get()) {
                                    m(cVar);
                                }
                                eVar.c();
                                break;
                            case 6:
                                p();
                                eVar.c();
                                break;
                            case 7:
                                break;
                            default:
                                eVar.c();
                                break;
                        }
                        h();
                        eVar.c();
                        return;
                    }
                } catch (InterruptedException unused) {
                } catch (Exception e) {
                    this.m.f("Unexpected error in event processor: {}", e.toString());
                    this.m.b(e.toString(), e);
                }
            }
        }

        private void m(c cVar) {
            if (this.i.get()) {
                return;
            }
            se0.g gVarA = this.k.a(cVar.d(), this.n);
            this.n = 0L;
            this.l.submit(g(gVarA));
        }

        private boolean n(j.b bVar) {
            Long lD = bVar.d();
            if (lD == null) {
                return false;
            }
            long jLongValue = lD.longValue();
            return jLongValue > 0 && jLongValue > this.h.get() && jLongValue > System.currentTimeMillis();
        }

        private void o(c cVar, BlockingQueue<g> blockingQueue) {
            if (this.i.get() || cVar.f()) {
                return;
            }
            g gVarE = cVar.e();
            if (this.k != null) {
                Iterator<o.b> it = gVarE.b.iterator();
                int i = 0;
                while (it.hasNext()) {
                    if (!it.next().b()) {
                        i++;
                    }
                }
                this.k.f(gVarE.a.length + i);
            }
            this.g.incrementAndGet();
            if (blockingQueue.offer(gVarE)) {
                cVar.c();
                return;
            }
            this.m.a("Skipped flushing because all workers are busy");
            cVar.b.b(gVarE.b);
            synchronized (this.g) {
                this.g.decrementAndGet();
                this.g.notify();
            }
        }

        private void p() {
            while (true) {
                try {
                    synchronized (this.g) {
                        try {
                            if (this.g.get() == 0) {
                                return;
                            } else {
                                this.g.wait();
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                } catch (InterruptedException unused) {
                }
            }
        }

        private d(q qVar, ExecutorService executorService, int i, BlockingQueue<e> blockingQueue, AtomicBoolean atomicBoolean, AtomicBoolean atomicBoolean2, AtomicBoolean atomicBoolean3, le0.c cVar) {
            this.h = new AtomicLong(0L);
            this.i = new AtomicBoolean(false);
            this.j = new AtomicBoolean(false);
            this.n = 0L;
            this.a = qVar;
            this.b = blockingQueue;
            this.c = atomicBoolean;
            this.d = atomicBoolean2;
            this.e = atomicBoolean3;
            this.l = executorService;
            this.k = qVar.d;
            this.g = new AtomicInteger(0);
            this.m = cVar;
            a aVar = new a(i);
            ArrayBlockingQueue arrayBlockingQueue = new ArrayBlockingQueue(1);
            Thread threadNewThread = aVar.newThread(new C0091b(blockingQueue, new c(qVar.b, qVar.l, cVar), arrayBlockingQueue));
            threadNewThread.setDaemon(true);
            threadNewThread.setUncaughtExceptionHandler(new Thread.UncaughtExceptionHandler() { // from class: se0.c
                @Override // java.lang.Thread.UncaughtExceptionHandler
                public final void uncaughtException(Thread thread, Throwable th) {
                    this.a.j(thread, th);
                }
            });
            threadNewThread.start();
            this.f = new ArrayList();
            f fVar = new f() { // from class: se0.d
                @Override // se0.b.f
                public final void a(n.a aVar2) {
                    this.a.i(aVar2);
                }
            };
            for (int i2 = 0; i2 < qVar.f; i2++) {
                this.f.add(new i(qVar, fVar, arrayBlockingQueue, this.g, aVar, cVar));
            }
        }
    }

    private static final class e {
        private final h a;
        private final j b;
        private final Semaphore c;

        /* synthetic */ e(h hVar, j jVar, boolean z, a aVar) {
            this(hVar, jVar, z);
        }

        void c() {
            Semaphore semaphore = this.c;
            if (semaphore != null) {
                semaphore.release();
            }
        }

        void d() {
            if (this.c == null) {
                return;
            }
            while (true) {
                try {
                    this.c.acquire();
                    return;
                } catch (InterruptedException unused) {
                }
            }
        }

        private e(h hVar, j jVar, boolean z) {
            this.a = hVar;
            this.b = jVar;
            this.c = z ? new Semaphore(0) : null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    interface f {
        void a(n.a aVar);
    }

    private static final class g {
        final j[] a;
        final List<o.b> b;

        g(j[] jVarArr, List<o.b> list) {
            this.a = jVarArr;
            this.b = list;
        }
    }

    private enum h {
        EVENT,
        FLUSH,
        FLUSH_USERS,
        DIAGNOSTIC_INIT,
        DIAGNOSTIC_STATS,
        SYNC,
        SHUTDOWN
    }

    private static final class i implements Runnable {
        private final q a;
        private final f b;
        private final BlockingQueue<g> c;
        private final AtomicInteger d;
        private final AtomicBoolean e = new AtomicBoolean(false);
        private final m f;
        private final Thread g;
        private final le0.c h;

        i(q qVar, f fVar, BlockingQueue<g> blockingQueue, AtomicInteger atomicInteger, ThreadFactory threadFactory, le0.c cVar) {
            this.a = qVar;
            this.f = new m(qVar);
            this.b = fVar;
            this.c = blockingQueue;
            this.d = atomicInteger;
            this.h = cVar;
            Thread threadNewThread = threadFactory.newThread(this);
            this.g = threadNewThread;
            threadNewThread.setDaemon(true);
            threadNewThread.start();
        }

        void a() {
            this.e.set(true);
            this.g.interrupt();
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.gson.JsonIOException */
        @Override // java.lang.Runnable
        public void run() throws JsonIOException {
            while (!this.e.get()) {
                try {
                    g gVarTake = this.c.take();
                    try {
                        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(ActivityTrace.MAX_TRACES);
                        BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(byteArrayOutputStream, Charset.forName("UTF-8")), ActivityTrace.MAX_TRACES);
                        int iL = this.f.l(gVarTake.a, gVarTake.b, bufferedWriter);
                        bufferedWriter.flush();
                        this.b.a(this.a.e.m0(byteArrayOutputStream.toByteArray(), iL, this.a.g));
                    } catch (Exception e) {
                        this.h.f("Unexpected error in event processor: {}", le0.e.b(e));
                        this.h.a(le0.e.c(e));
                    }
                    synchronized (this.d) {
                        this.d.decrementAndGet();
                        this.d.notifyAll();
                    }
                } catch (InterruptedException unused) {
                }
            }
        }
    }

    public b(q qVar, ScheduledExecutorService scheduledExecutorService, int i2, le0.c cVar) {
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        this.g = atomicBoolean;
        this.h = new Object();
        this.l = false;
        this.a = qVar;
        ArrayBlockingQueue arrayBlockingQueue = new ArrayBlockingQueue(qVar.b);
        this.b = arrayBlockingQueue;
        this.c = scheduledExecutorService;
        this.m = cVar;
        AtomicBoolean atomicBoolean2 = new AtomicBoolean(qVar.i);
        this.e = atomicBoolean2;
        AtomicBoolean atomicBoolean3 = new AtomicBoolean(qVar.j);
        this.d = atomicBoolean3;
        new d(qVar, scheduledExecutorService, i2, arrayBlockingQueue, atomicBoolean2, atomicBoolean3, atomicBoolean, cVar, null);
        D(qVar.i, qVar.j);
    }

    private void m(h hVar, j jVar) {
        e eVar = new e(hVar, jVar, true, null);
        if (u(eVar)) {
            eVar.d();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void n(h hVar, j jVar) {
        u(new e(hVar, jVar, false, null));
    }

    private Runnable q(h hVar, j jVar) {
        return new a(hVar, jVar);
    }

    private boolean u(e eVar) {
        if (this.b.offer(eVar)) {
            return true;
        }
        boolean z = this.l;
        this.l = true;
        if (z) {
            return false;
        }
        this.m.n("Events are being produced faster than they can be processed; some events will be dropped");
        return false;
    }

    void D(boolean z, boolean z2) {
        this.i = c(!z2, this.i, this.a.h, h.FLUSH);
        this.k = c((z2 || z || this.a.d == null) ? false : true, this.k, this.a.c, h.DIAGNOSTIC_STATS);
        if (z || z2 || this.f.get() || this.a.d == null) {
            return;
        }
        n(h.DIAGNOSTIC_INIT, null);
    }

    ScheduledFuture<?> c(boolean z, ScheduledFuture<?> scheduledFuture, long j, h hVar) {
        if (z) {
            return scheduledFuture != null ? scheduledFuture : this.c.scheduleAtFixedRate(q(hVar, null), j, j, TimeUnit.MILLISECONDS);
        }
        if (scheduledFuture != null) {
            scheduledFuture.cancel(false);
        }
        return null;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (this.g.compareAndSet(false, true)) {
            synchronized (this.h) {
                this.i = c(false, this.i, 0L, null);
                this.j = c(false, this.j, 0L, null);
                this.k = c(false, this.k, 0L, null);
            }
            n(h.FLUSH, null);
            m(h.SHUTDOWN, null);
        }
    }

    public void s1(boolean z) {
        synchronized (this.h) {
            try {
                if (this.e.getAndSet(z) == z) {
                    return;
                }
                D(z, this.d.get());
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void setOffline(boolean z) {
        synchronized (this.h) {
            try {
                if (this.d.getAndSet(z) == z) {
                    return;
                }
                D(this.e.get(), z);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void w(j jVar) {
        if (this.g.get()) {
            return;
        }
        n(h.EVENT, jVar);
    }
}
