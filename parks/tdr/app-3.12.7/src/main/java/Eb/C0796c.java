package Eb;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p337za.G;

/* JADX INFO: renamed from: Eb.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AsyncTimeout.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0011\b\u0016\u0018\u0000 $2\u00020\u0001:\u0002%&B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\u0003J\r\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\bH\u0014¢\u0006\u0004\b\r\u0010\u0003J\u0015\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0018\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0019\u0010\u001a\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0014¢\u0006\u0004\b\u001a\u0010\u0019R\u0016\u0010\u001d\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0018\u0010 \u001a\u0004\u0018\u00010\u00008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0016\u0010#\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\"¨\u0006'"}, d2 = {"LEb/c;", "LEb/B;", "<init>", "()V", "", "now", "y", "(J)J", "Lza/G;", "v", "", "w", "()Z", "B", "LEb/y;", "sink", "z", "(LEb/y;)LEb/y;", "LEb/A;", "source", "A", "(LEb/A;)LEb/A;", "Ljava/io/IOException;", "cause", "p", "(Ljava/io/IOException;)Ljava/io/IOException;", "x", "f", "Z", "inQueue", "g", "LEb/c;", "next", "h", "J", "timeoutAt", "i", "a", "b", "okio"}, k = 1, mv = {1, 9, 0}, xi = 48)
public class C0796c extends B {

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final ReentrantLock f1888j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final Condition f1889k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final long f1890l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final long f1891m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static C0796c f1892n;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private boolean inQueue;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private C0796c next;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private long timeoutAt;

    /* JADX INFO: renamed from: Eb.c$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: AsyncTimeout.kt */
    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0011\u0010\u000f\u001a\u0004\u0018\u00010\u0004H\u0000¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0012\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0017\u001a\u00020\u00168\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001b\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010\u001d\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001cR\u0014\u0010\u001f\u001a\u00020\u001e8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0018\u0010!\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\"¨\u0006#"}, d2 = {"LEb/c$a;", "", "<init>", "()V", "LEb/c;", "node", "", "timeoutNanos", "", "hasDeadline", "Lza/G;", "g", "(LEb/c;JZ)V", "d", "(LEb/c;)Z", "c", "()LEb/c;", "Ljava/util/concurrent/locks/ReentrantLock;", "lock", "Ljava/util/concurrent/locks/ReentrantLock;", "f", "()Ljava/util/concurrent/locks/ReentrantLock;", "Ljava/util/concurrent/locks/Condition;", "condition", "Ljava/util/concurrent/locks/Condition;", "e", "()Ljava/util/concurrent/locks/Condition;", "IDLE_TIMEOUT_MILLIS", "J", "IDLE_TIMEOUT_NANOS", "", "TIMEOUT_WRITE_SIZE", "I", "head", "LEb/c;", "okio"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C4440k c4440k) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean d(C0796c node) {
            ReentrantLock reentrantLockF = C0796c.INSTANCE.f();
            reentrantLockF.lock();
            try {
                if (!node.inQueue) {
                    return false;
                }
                node.inQueue = false;
                for (C0796c c0796c = C0796c.f1892n; c0796c != null; c0796c = c0796c.next) {
                    if (c0796c.next == node) {
                        c0796c.next = node.next;
                        node.next = null;
                        return false;
                    }
                }
                return true;
            } finally {
                reentrantLockF.unlock();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void g(C0796c node, long timeoutNanos, boolean hasDeadline) {
            ReentrantLock reentrantLockF = C0796c.INSTANCE.f();
            reentrantLockF.lock();
            try {
                if (node.inQueue) {
                    throw new IllegalStateException("Unbalanced enter/exit");
                }
                node.inQueue = true;
                if (C0796c.f1892n == null) {
                    C0796c.f1892n = new C0796c();
                    new b().start();
                }
                long jNanoTime = System.nanoTime();
                if (timeoutNanos != 0 && hasDeadline) {
                    node.timeoutAt = Math.min(timeoutNanos, node.c() - jNanoTime) + jNanoTime;
                } else if (timeoutNanos != 0) {
                    node.timeoutAt = timeoutNanos + jNanoTime;
                } else {
                    if (!hasDeadline) {
                        throw new AssertionError();
                    }
                    node.timeoutAt = node.c();
                }
                long jY = node.y(jNanoTime);
                C0796c c0796c = C0796c.f1892n;
                C4448t.c(c0796c);
                while (c0796c.next != null) {
                    C0796c c0796c2 = c0796c.next;
                    C4448t.c(c0796c2);
                    if (jY < c0796c2.y(jNanoTime)) {
                        break;
                    }
                    c0796c = c0796c.next;
                    C4448t.c(c0796c);
                }
                node.next = c0796c.next;
                c0796c.next = node;
                if (c0796c == C0796c.f1892n) {
                    C0796c.INSTANCE.e().signal();
                }
                G g10 = G.f62060a;
                reentrantLockF.unlock();
            } catch (Throwable th) {
                reentrantLockF.unlock();
                throw th;
            }
        }

        public final C0796c c() throws InterruptedException {
            C0796c c0796c = C0796c.f1892n;
            C4448t.c(c0796c);
            C0796c c0796c2 = c0796c.next;
            if (c0796c2 == null) {
                long jNanoTime = System.nanoTime();
                e().await(C0796c.f1890l, TimeUnit.MILLISECONDS);
                C0796c c0796c3 = C0796c.f1892n;
                C4448t.c(c0796c3);
                if (c0796c3.next != null || System.nanoTime() - jNanoTime < C0796c.f1891m) {
                    return null;
                }
                return C0796c.f1892n;
            }
            long jY = c0796c2.y(System.nanoTime());
            if (jY > 0) {
                e().await(jY, TimeUnit.NANOSECONDS);
                return null;
            }
            C0796c c0796c4 = C0796c.f1892n;
            C4448t.c(c0796c4);
            c0796c4.next = c0796c2.next;
            c0796c2.next = null;
            return c0796c2;
        }

        public final Condition e() {
            return C0796c.f1889k;
        }

        public final ReentrantLock f() {
            return C0796c.f1888j;
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: Eb.c$b */
    /* JADX INFO: compiled from: AsyncTimeout.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0002\u0018\u00002\u00020\u0001B\t\b\u0000¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0003¨\u0006\u0006"}, d2 = {"LEb/c$b;", "Ljava/lang/Thread;", "<init>", "()V", "Lza/G;", "run", "okio"}, k = 1, mv = {1, 9, 0}, xi = 48)
    private static final class b extends Thread {
        public b() {
            super("Okio Watchdog");
            setDaemon(true);
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            while (true) {
                try {
                    Companion companion = C0796c.INSTANCE;
                    ReentrantLock reentrantLockF = companion.f();
                    reentrantLockF.lock();
                    try {
                        C0796c c0796cC = companion.c();
                        if (c0796cC == C0796c.f1892n) {
                            C0796c.f1892n = null;
                            reentrantLockF.unlock();
                            return;
                        } else {
                            G g10 = G.f62060a;
                            reentrantLockF.unlock();
                            if (c0796cC != null) {
                                c0796cC.B();
                            }
                        }
                    } catch (Throwable th) {
                        reentrantLockF.unlock();
                        throw th;
                    }
                } catch (InterruptedException unused) {
                }
            }
        }
    }

    /* JADX INFO: renamed from: Eb.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AsyncTimeout.kt */
    @Metadata(d1 = {"\u0000-\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000b\u0010\nJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Eb/c$c", "LEb/y;", "LEb/d;", "source", "", "byteCount", "Lza/G;", "R0", "(LEb/d;J)V", "flush", "()V", "close", "LEb/c;", "a", "()LEb/c;", "", "toString", "()Ljava/lang/String;", "okio"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class C0033c implements y {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ y f1897b;

        C0033c(y yVar) {
            this.f1897b = yVar;
        }

        @Override // Eb.y
        public void R0(C0797d source, long byteCount) throws IOException {
            C4448t.f(source, "source");
            C0795b.b(source.getSize(), 0L, byteCount);
            while (true) {
                long j10 = 0;
                if (byteCount <= 0) {
                    return;
                }
                v vVar = source.head;
                C4448t.c(vVar);
                while (j10 < 65536) {
                    j10 += (long) (vVar.limit - vVar.pos);
                    if (j10 >= byteCount) {
                        j10 = byteCount;
                        break;
                    } else {
                        vVar = vVar.next;
                        C4448t.c(vVar);
                    }
                }
                C0796c c0796c = C0796c.this;
                y yVar = this.f1897b;
                c0796c.v();
                try {
                    try {
                        yVar.R0(source, j10);
                        G g10 = G.f62060a;
                        if (c0796c.w()) {
                            throw c0796c.p(null);
                        }
                        byteCount -= j10;
                    } catch (IOException e10) {
                        if (!c0796c.w()) {
                            throw e10;
                        }
                        throw c0796c.p(e10);
                    }
                } catch (Throwable th) {
                    c0796c.w();
                    throw th;
                }
            }
        }

        @Override // Eb.y
        /* JADX INFO: renamed from: a, reason: from getter and merged with bridge method [inline-methods] */
        public C0796c timeout() {
            return C0796c.this;
        }

        @Override // Eb.y, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            C0796c c0796c = C0796c.this;
            y yVar = this.f1897b;
            c0796c.v();
            try {
                try {
                    yVar.close();
                    G g10 = G.f62060a;
                    if (c0796c.w()) {
                        throw c0796c.p(null);
                    }
                } catch (IOException e10) {
                    if (!c0796c.w()) {
                        throw e10;
                    }
                    throw c0796c.p(e10);
                }
            } catch (Throwable th) {
                c0796c.w();
                throw th;
            }
        }

        @Override // Eb.y, java.io.Flushable
        public void flush() throws IOException {
            C0796c c0796c = C0796c.this;
            y yVar = this.f1897b;
            c0796c.v();
            try {
                try {
                    yVar.flush();
                    G g10 = G.f62060a;
                    if (c0796c.w()) {
                        throw c0796c.p(null);
                    }
                } catch (IOException e10) {
                    if (!c0796c.w()) {
                        throw e10;
                    }
                    throw c0796c.p(e10);
                }
            } catch (Throwable th) {
                c0796c.w();
                throw th;
            }
        }

        public String toString() {
            return "AsyncTimeout.sink(" + this.f1897b + ')';
        }
    }

    /* JADX INFO: renamed from: Eb.c$d */
    /* JADX INFO: compiled from: AsyncTimeout.kt */
    @Metadata(d1 = {"\u0000/\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Eb/c$d", "LEb/A;", "LEb/d;", "sink", "", "byteCount", "read", "(LEb/d;J)J", "Lza/G;", "close", "()V", "LEb/c;", "a", "()LEb/c;", "", "toString", "()Ljava/lang/String;", "okio"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class d implements A {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ A f1899b;

        d(A a10) {
            this.f1899b = a10;
        }

        @Override // Eb.A
        /* JADX INFO: renamed from: a, reason: from getter and merged with bridge method [inline-methods] */
        public C0796c timeout() {
            return C0796c.this;
        }

        @Override // Eb.A, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            C0796c c0796c = C0796c.this;
            A a10 = this.f1899b;
            c0796c.v();
            try {
                try {
                    a10.close();
                    G g10 = G.f62060a;
                    if (c0796c.w()) {
                        throw c0796c.p(null);
                    }
                } catch (IOException e10) {
                    if (!c0796c.w()) {
                        throw e10;
                    }
                    throw c0796c.p(e10);
                }
            } catch (Throwable th) {
                c0796c.w();
                throw th;
            }
        }

        @Override // Eb.A
        public long read(C0797d sink, long byteCount) throws IOException {
            C4448t.f(sink, "sink");
            C0796c c0796c = C0796c.this;
            A a10 = this.f1899b;
            c0796c.v();
            try {
                try {
                    long j10 = a10.read(sink, byteCount);
                    if (c0796c.w()) {
                        throw c0796c.p(null);
                    }
                    return j10;
                } catch (IOException e10) {
                    if (c0796c.w()) {
                        throw c0796c.p(e10);
                    }
                    throw e10;
                }
            } catch (Throwable th) {
                c0796c.w();
                throw th;
            }
        }

        public String toString() {
            return "AsyncTimeout.source(" + this.f1899b + ')';
        }
    }

    static {
        ReentrantLock reentrantLock = new ReentrantLock();
        f1888j = reentrantLock;
        Condition conditionNewCondition = reentrantLock.newCondition();
        C4448t.e(conditionNewCondition, "newCondition(...)");
        f1889k = conditionNewCondition;
        long millis = TimeUnit.SECONDS.toMillis(60L);
        f1890l = millis;
        f1891m = TimeUnit.MILLISECONDS.toNanos(millis);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final long y(long now) {
        return this.timeoutAt - now;
    }

    public final A A(A source) {
        C4448t.f(source, "source");
        return new d(source);
    }

    public final IOException p(IOException cause) {
        return x(cause);
    }

    public final void v() {
        long timeoutNanos = getTimeoutNanos();
        boolean hasDeadline = getHasDeadline();
        if (timeoutNanos != 0 || hasDeadline) {
            INSTANCE.g(this, timeoutNanos, hasDeadline);
        }
    }

    public final boolean w() {
        return INSTANCE.d(this);
    }

    protected IOException x(IOException cause) {
        InterruptedIOException interruptedIOException = new InterruptedIOException("timeout");
        if (cause != null) {
            interruptedIOException.initCause(cause);
        }
        return interruptedIOException;
    }

    public final y z(y sink) {
        C4448t.f(sink, "sink");
        return new C0033c(sink);
    }

    protected void B() {
    }
}
