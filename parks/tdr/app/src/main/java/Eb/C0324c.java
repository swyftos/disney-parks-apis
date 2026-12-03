package Eb;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;
import p079za.G;

/* JADX INFO: renamed from: Eb.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AsyncTimeout.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0011\b\u0016\u0018\u0000 $2\u00020\u0001:\u0002%&B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\u0003J\r\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\bH\u0014¢\u0006\u0004\b\r\u0010\u0003J\u0015\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0018\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0019\u0010\u001a\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0014¢\u0006\u0004\b\u001a\u0010\u0019R\u0016\u0010\u001d\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0018\u0010 \u001a\u0004\u0018\u00010\u00008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0016\u0010#\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\"¨\u0006'"}, d2 = {"LEb/c;", "LEb/B;", "<init>", "()V", "", "now", "y", "(J)J", "Lza/G;", "v", "", "w", "()Z", "B", "LEb/y;", "sink", "z", "(LEb/y;)LEb/y;", "LEb/A;", "source", "A", "(LEb/A;)LEb/A;", "Ljava/io/IOException;", "cause", "p", "(Ljava/io/IOException;)Ljava/io/IOException;", "x", "f", "Z", "inQueue", "g", "LEb/c;", "next", "h", "J", "timeoutAt", "i", "a", "b", "okio"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, 8, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public class C0324c extends B {

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final ReentrantLock j;
    private static final Condition k;
    private static final long l;
    private static final long m;
    private static C0324c n;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private boolean inQueue;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private C0324c next;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private long timeoutAt;

    /* JADX INFO: renamed from: Eb.c$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: AsyncTimeout.kt */
    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0011\u0010\u000f\u001a\u0004\u0018\u00010\u0004H\u0000¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0012\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0017\u001a\u00020\u00168\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001b\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010\u001d\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001cR\u0014\u0010\u001f\u001a\u00020\u001e8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0018\u0010!\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\"¨\u0006#"}, d2 = {"LEb/c$a;", "", "<init>", "()V", "LEb/c;", "node", "", "timeoutNanos", "", "hasDeadline", "Lza/G;", "g", "(LEb/c;JZ)V", "d", "(LEb/c;)Z", "c", "()LEb/c;", "Ljava/util/concurrent/locks/ReentrantLock;", "lock", "Ljava/util/concurrent/locks/ReentrantLock;", "f", "()Ljava/util/concurrent/locks/ReentrantLock;", "Ljava/util/concurrent/locks/Condition;", "condition", "Ljava/util/concurrent/locks/Condition;", "e", "()Ljava/util/concurrent/locks/Condition;", "IDLE_TIMEOUT_MILLIS", "J", "IDLE_TIMEOUT_NANOS", "", "TIMEOUT_WRITE_SIZE", "I", "head", "LEb/c;", "okio"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, 8, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C1338k c1338k) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean d(C0324c node) {
            ReentrantLock reentrantLockF = C0324c.INSTANCE.f();
            reentrantLockF.lock();
            try {
                if (!node.inQueue) {
                    return false;
                }
                node.inQueue = false;
                for (C0324c c0324c = C0324c.n; c0324c != null; c0324c = c0324c.next) {
                    if (c0324c.next == node) {
                        c0324c.next = node.next;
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
        public final void g(C0324c node, long timeoutNanos, boolean hasDeadline) {
            ReentrantLock reentrantLockF = C0324c.INSTANCE.f();
            reentrantLockF.lock();
            try {
                if (node.inQueue) {
                    throw new IllegalStateException("Unbalanced enter/exit");
                }
                node.inQueue = true;
                if (C0324c.n == null) {
                    C0324c.n = new C0324c();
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
                C0324c c0324c = C0324c.n;
                C1346t.c(c0324c);
                while (c0324c.next != null) {
                    C0324c c0324c2 = c0324c.next;
                    C1346t.c(c0324c2);
                    if (jY < c0324c2.y(jNanoTime)) {
                        break;
                    }
                    c0324c = c0324c.next;
                    C1346t.c(c0324c);
                }
                node.next = c0324c.next;
                c0324c.next = node;
                if (c0324c == C0324c.n) {
                    C0324c.INSTANCE.e().signal();
                }
                G g = G.a;
                reentrantLockF.unlock();
            } catch (Throwable th) {
                reentrantLockF.unlock();
                throw th;
            }
        }

        public final C0324c c() throws InterruptedException {
            C0324c c0324c = C0324c.n;
            C1346t.c(c0324c);
            C0324c c0324c2 = c0324c.next;
            if (c0324c2 == null) {
                long jNanoTime = System.nanoTime();
                e().await(C0324c.l, TimeUnit.MILLISECONDS);
                C0324c c0324c3 = C0324c.n;
                C1346t.c(c0324c3);
                if (c0324c3.next != null || System.nanoTime() - jNanoTime < C0324c.m) {
                    return null;
                }
                return C0324c.n;
            }
            long jY = c0324c2.y(System.nanoTime());
            if (jY > 0) {
                e().await(jY, TimeUnit.NANOSECONDS);
                return null;
            }
            C0324c c0324c4 = C0324c.n;
            C1346t.c(c0324c4);
            c0324c4.next = c0324c2.next;
            c0324c2.next = null;
            return c0324c2;
        }

        public final Condition e() {
            return C0324c.k;
        }

        public final ReentrantLock f() {
            return C0324c.j;
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: Eb.c$b */
    /* JADX INFO: compiled from: AsyncTimeout.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0002\u0018\u00002\u00020\u0001B\t\b\u0000¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0003¨\u0006\u0006"}, d2 = {"LEb/c$b;", "Ljava/lang/Thread;", "<init>", "()V", "Lza/G;", "run", "okio"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, 8, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    private static final class b extends Thread {
        public b() {
            super("Okio Watchdog");
            setDaemon(true);
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            while (true) {
                try {
                    Companion companion = C0324c.INSTANCE;
                    ReentrantLock reentrantLockF = companion.f();
                    reentrantLockF.lock();
                    try {
                        C0324c c0324cC = companion.c();
                        if (c0324cC == C0324c.n) {
                            C0324c.n = null;
                            reentrantLockF.unlock();
                            return;
                        } else {
                            G g = G.a;
                            reentrantLockF.unlock();
                            if (c0324cC != null) {
                                c0324cC.B();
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
    @Metadata(d1 = {"\u0000-\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000b\u0010\nJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Eb/c$c", "LEb/y;", "LEb/d;", "source", "", "byteCount", "Lza/G;", "R0", "(LEb/d;J)V", "flush", "()V", "close", "LEb/c;", "a", "()LEb/c;", "", "toString", "()Ljava/lang/String;", "okio"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, 8, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class C0020c implements y {
        final /* synthetic */ y b;

        C0020c(y yVar) {
            this.b = yVar;
        }

        @Override // Eb.y
        public void R0(C0325d source, long byteCount) throws IOException {
            C1346t.f(source, "source");
            C0323b.b(source.getSize(), 0L, byteCount);
            while (true) {
                long j = 0;
                if (byteCount <= 0) {
                    return;
                }
                v vVar = source.head;
                C1346t.c(vVar);
                while (j < 65536) {
                    j += (long) (vVar.limit - vVar.pos);
                    if (j >= byteCount) {
                        j = byteCount;
                        break;
                    } else {
                        vVar = vVar.next;
                        C1346t.c(vVar);
                    }
                }
                C0324c c0324c = C0324c.this;
                y yVar = this.b;
                c0324c.v();
                try {
                    try {
                        yVar.R0(source, j);
                        G g = G.a;
                        if (c0324c.w()) {
                            throw c0324c.p(null);
                        }
                        byteCount -= j;
                    } catch (IOException e) {
                        if (!c0324c.w()) {
                            throw e;
                        }
                        throw c0324c.p(e);
                    }
                } catch (Throwable th) {
                    c0324c.w();
                    throw th;
                }
            }
        }

        @Override // Eb.y
        /* JADX INFO: renamed from: a, reason: from getter and merged with bridge method [inline-methods] */
        public C0324c timeout() {
            return C0324c.this;
        }

        @Override // Eb.y, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            C0324c c0324c = C0324c.this;
            y yVar = this.b;
            c0324c.v();
            try {
                try {
                    yVar.close();
                    G g = G.a;
                    if (c0324c.w()) {
                        throw c0324c.p(null);
                    }
                } catch (IOException e) {
                    if (!c0324c.w()) {
                        throw e;
                    }
                    throw c0324c.p(e);
                }
            } catch (Throwable th) {
                c0324c.w();
                throw th;
            }
        }

        @Override // Eb.y, java.io.Flushable
        public void flush() throws IOException {
            C0324c c0324c = C0324c.this;
            y yVar = this.b;
            c0324c.v();
            try {
                try {
                    yVar.flush();
                    G g = G.a;
                    if (c0324c.w()) {
                        throw c0324c.p(null);
                    }
                } catch (IOException e) {
                    if (!c0324c.w()) {
                        throw e;
                    }
                    throw c0324c.p(e);
                }
            } catch (Throwable th) {
                c0324c.w();
                throw th;
            }
        }

        public String toString() {
            return "AsyncTimeout.sink(" + this.b + ')';
        }
    }

    /* JADX INFO: renamed from: Eb.c$d */
    /* JADX INFO: compiled from: AsyncTimeout.kt */
    @Metadata(d1 = {"\u0000/\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Eb/c$d", "LEb/A;", "LEb/d;", "sink", "", "byteCount", "read", "(LEb/d;J)J", "Lza/G;", "close", "()V", "LEb/c;", "a", "()LEb/c;", "", "toString", "()Ljava/lang/String;", "okio"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, 8, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class d implements A {
        final /* synthetic */ A b;

        d(A a) {
            this.b = a;
        }

        @Override // Eb.A
        /* JADX INFO: renamed from: a, reason: from getter and merged with bridge method [inline-methods] */
        public C0324c timeout() {
            return C0324c.this;
        }

        @Override // Eb.A, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            C0324c c0324c = C0324c.this;
            A a = this.b;
            c0324c.v();
            try {
                try {
                    a.close();
                    G g = G.a;
                    if (c0324c.w()) {
                        throw c0324c.p(null);
                    }
                } catch (IOException e) {
                    if (!c0324c.w()) {
                        throw e;
                    }
                    throw c0324c.p(e);
                }
            } catch (Throwable th) {
                c0324c.w();
                throw th;
            }
        }

        @Override // Eb.A
        public long read(C0325d sink, long byteCount) throws IOException {
            C1346t.f(sink, "sink");
            C0324c c0324c = C0324c.this;
            A a = this.b;
            c0324c.v();
            try {
                try {
                    long j = a.read(sink, byteCount);
                    if (c0324c.w()) {
                        throw c0324c.p(null);
                    }
                    return j;
                } catch (IOException e) {
                    if (c0324c.w()) {
                        throw c0324c.p(e);
                    }
                    throw e;
                }
            } catch (Throwable th) {
                c0324c.w();
                throw th;
            }
        }

        public String toString() {
            return "AsyncTimeout.source(" + this.b + ')';
        }
    }

    static {
        ReentrantLock reentrantLock = new ReentrantLock();
        j = reentrantLock;
        Condition conditionNewCondition = reentrantLock.newCondition();
        C1346t.e(conditionNewCondition, "lock.newCondition()");
        k = conditionNewCondition;
        long millis = TimeUnit.SECONDS.toMillis(60L);
        l = millis;
        m = TimeUnit.MILLISECONDS.toNanos(millis);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final long y(long now) {
        return this.timeoutAt - now;
    }

    public final A A(A source) {
        C1346t.f(source, "source");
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
        C1346t.f(sink, "sink");
        return new C0020c(sink);
    }

    protected void B() {
    }
}
