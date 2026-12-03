package p065vb;

import Eb.C0324c;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.net.Socket;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.collections.C1321q;
import p032kotlin.jvm.internal.C1346t;
import p050qb.B;
import p050qb.C1565a;
import p050qb.C1571g;
import p050qb.D;
import p050qb.InterfaceC1569e;
import p050qb.InterfaceC1570f;
import p050qb.p;
import p050qb.r;
import p050qb.v;
import p050qb.z;
import p053rb.d;
import p069wb.g;
import p069wb.j;
import p079za.C1965e;
import p079za.G;
import p080zb.h;

/* JADX INFO: compiled from: RealCall.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000§\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0015*\u0001Z\u0018\u00002\u00020\u0001:\u0002GKB\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ#\u0010\u0010\u001a\u00028\u0000\"\n\b\u0000\u0010\u000e*\u0004\u0018\u00010\r2\u0006\u0010\u000f\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\u0010\u0010\u0011J#\u0010\u0013\u001a\u00028\u0000\"\n\b\u0000\u0010\u000e*\u0004\u0018\u00010\r2\u0006\u0010\u0012\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\u0013\u0010\u0011J\u0017\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u0000H\u0016¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u0004H\u0016¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\nH\u0016¢\u0006\u0004\b#\u0010\fJ\u000f\u0010$\u001a\u00020\u0006H\u0016¢\u0006\u0004\b$\u0010%J\u000f\u0010'\u001a\u00020&H\u0016¢\u0006\u0004\b'\u0010(J\u0017\u0010\u000e\u001a\u00020\n2\u0006\u0010*\u001a\u00020)H\u0016¢\u0006\u0004\b\u000e\u0010+J\u000f\u0010,\u001a\u00020&H\u0000¢\u0006\u0004\b,\u0010(J\u001d\u0010.\u001a\u00020\n2\u0006\u0010!\u001a\u00020\u00042\u0006\u0010-\u001a\u00020\u0006¢\u0006\u0004\b.\u0010/J\u0017\u00103\u001a\u0002022\u0006\u00101\u001a\u000200H\u0000¢\u0006\u0004\b3\u00104J\u0015\u0010\u000f\u001a\u00020\n2\u0006\u00106\u001a\u000205¢\u0006\u0004\b\u000f\u00107J;\u0010;\u001a\u00028\u0000\"\n\b\u0000\u0010\u000e*\u0004\u0018\u00010\r2\u0006\u00108\u001a\u0002022\u0006\u00109\u001a\u00020\u00062\u0006\u0010:\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00028\u0000H\u0000¢\u0006\u0004\b;\u0010<J\u001b\u0010=\u001a\u0004\u0018\u00010\r2\b\u0010\u000f\u001a\u0004\u0018\u00010\rH\u0000¢\u0006\u0004\b=\u0010\u0011J\u0011\u0010?\u001a\u0004\u0018\u00010>H\u0000¢\u0006\u0004\b?\u0010@J\r\u0010A\u001a\u00020\n¢\u0006\u0004\bA\u0010\fJ\u0017\u0010C\u001a\u00020\n2\u0006\u0010B\u001a\u00020\u0006H\u0000¢\u0006\u0004\bC\u0010DJ\r\u0010E\u001a\u00020\u0006¢\u0006\u0004\bE\u0010%J\u000f\u0010F\u001a\u00020\u0019H\u0000¢\u0006\u0004\bF\u0010\u001bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bG\u0010H\u001a\u0004\bI\u0010JR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bK\u0010L\u001a\u0004\bM\u0010\"R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\bN\u0010O\u001a\u0004\bP\u0010%R\u0014\u0010T\u001a\u00020Q8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bR\u0010SR\u001a\u0010Y\u001a\u00020U8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u000f\u0010V\u001a\u0004\bW\u0010XR\u0014\u0010\\\u001a\u00020Z8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010[R\u0014\u0010_\u001a\u00020]8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010^R\u0018\u0010c\u001a\u0004\u0018\u00010`8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\ba\u0010bR\u0018\u0010g\u001a\u0004\u0018\u00010d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\be\u0010fR(\u00106\u001a\u0004\u0018\u0001052\b\u0010h\u001a\u0004\u0018\u0001058\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u001f\u0010i\u001a\u0004\bj\u0010kR\u0016\u0010m\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bl\u0010OR(\u0010q\u001a\u0004\u0018\u0001022\b\u0010h\u001a\u0004\u0018\u0001028\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\b\u0017\u0010n\u001a\u0004\bo\u0010pR\u0016\u0010r\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010OR\u0016\u0010s\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bC\u0010OR\u0016\u0010t\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bI\u0010OR\u0016\u0010u\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bj\u0010OR\u0018\u00108\u001a\u0004\u0018\u0001028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bW\u0010nR$\u0010x\u001a\u0004\u0018\u0001058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bP\u0010i\u001a\u0004\bv\u0010k\"\u0004\bw\u00107¨\u0006y"}, d2 = {"Lvb/e;", "Lqb/e;", "Lqb/z;", "client", "Lqb/B;", "originalRequest", "", "forWebSocket", "<init>", "(Lqb/z;Lqb/B;Z)V", "Lza/G;", "g", "()V", "Ljava/io/IOException;", "E", "e", "f", "(Ljava/io/IOException;)Ljava/io/IOException;", "cause", "F", "Lqb/v;", "url", "Lqb/a;", "l", "(Lqb/v;)Lqb/a;", "", "H", "()Ljava/lang/String;", "LEb/c;", "C", "()LEb/c;", "j", "()Lvb/e;", "request", "()Lqb/B;", "cancel", "isCanceled", "()Z", "Lqb/D;", "execute", "()Lqb/D;", "Lqb/f;", "responseCallback", "(Lqb/f;)V", "u", "newExchangeFinder", "m", "(Lqb/B;Z)V", "Lwb/g;", "chain", "Lvb/c;", "v", "(Lwb/g;)Lvb/c;", "Lvb/f;", "connection", "(Lvb/f;)V", "exchange", "requestDone", "responseDone", "w", "(Lvb/c;ZZLjava/io/IOException;)Ljava/io/IOException;", "x", "Ljava/net/Socket;", "z", "()Ljava/net/Socket;", "D", "closeExchange", "n", "(Z)V", "A", "y", "a", "Lqb/z;", "o", "()Lqb/z;", "b", "Lqb/B;", "t", "c", "Z", "r", "Lvb/g;", "d", "Lvb/g;", "connectionPool", "Lqb/r;", "Lqb/r;", "q", "()Lqb/r;", "eventListener", "vb/e$c", "Lvb/e$c;", "timeout", "Ljava/util/concurrent/atomic/AtomicBoolean;", "Ljava/util/concurrent/atomic/AtomicBoolean;", "executed", "", "h", "Ljava/lang/Object;", "callStackTrace", "Lvb/d;", "i", "Lvb/d;", "exchangeFinder", "<set-?>", "Lvb/f;", "p", "()Lvb/f;", "k", "timeoutEarlyExit", "Lvb/c;", "s", "()Lvb/c;", "interceptorScopedExchange", "requestBodyOpen", "responseBodyOpen", "expectMoreExchanges", "canceled", "getConnectionToCancel", "B", "connectionToCancel", "okhttp"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, 6, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class e implements InterfaceC1569e {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final z client;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final B originalRequest;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final boolean forWebSocket;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final g connectionPool;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final r eventListener;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final c timeout;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final AtomicBoolean executed;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private Object callStackTrace;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private d exchangeFinder;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private f connection;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private boolean timeoutEarlyExit;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private p065vb.c interceptorScopedExchange;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private boolean requestBodyOpen;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private boolean responseBodyOpen;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private boolean expectMoreExchanges;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    private volatile boolean canceled;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    private volatile p065vb.c exchange;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    private volatile f connectionToCancel;

    /* JADX INFO: compiled from: RealCall.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0080\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u00020\b2\n\u0010\u0007\u001a\u00060\u0000R\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0011R$\u0010\u0018\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00128\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u001c\u001a\u00020\u00198F¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\u001e\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u001d¨\u0006\u001f"}, d2 = {"Lvb/e$a;", "Ljava/lang/Runnable;", "Lqb/f;", "responseCallback", "<init>", "(Lvb/e;Lqb/f;)V", "Lvb/e;", "other", "Lza/G;", "e", "(Lvb/e$a;)V", "Ljava/util/concurrent/ExecutorService;", "executorService", "a", "(Ljava/util/concurrent/ExecutorService;)V", "run", "()V", "Lqb/f;", "Ljava/util/concurrent/atomic/AtomicInteger;", "<set-?>", "b", "Ljava/util/concurrent/atomic/AtomicInteger;", "c", "()Ljava/util/concurrent/atomic/AtomicInteger;", "callsPerHost", "", "d", "()Ljava/lang/String;", "host", "()Lvb/e;", "call", "okhttp"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, 6, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public final class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final InterfaceC1570f responseCallback;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private volatile AtomicInteger callsPerHost;
        final /* synthetic */ e c;

        public a(e this$0, InterfaceC1570f responseCallback) {
            C1346t.f(this$0, "this$0");
            C1346t.f(responseCallback, "responseCallback");
            this.c = this$0;
            this.responseCallback = responseCallback;
            this.callsPerHost = new AtomicInteger(0);
        }

        public final void a(ExecutorService executorService) {
            C1346t.f(executorService, "executorService");
            p dispatcher = this.c.getClient().getDispatcher();
            if (d.h && Thread.holdsLock(dispatcher)) {
                throw new AssertionError("Thread " + ((Object) Thread.currentThread().getName()) + " MUST NOT hold lock on " + dispatcher);
            }
            try {
                try {
                    executorService.execute(this);
                } catch (RejectedExecutionException e) {
                    InterruptedIOException interruptedIOException = new InterruptedIOException("executor rejected");
                    interruptedIOException.initCause(e);
                    this.c.x(interruptedIOException);
                    this.responseCallback.onFailure(this.c, interruptedIOException);
                    this.c.getClient().getDispatcher().f(this);
                }
            } catch (Throwable th) {
                this.c.getClient().getDispatcher().f(this);
                throw th;
            }
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final e getC() {
            return this.c;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final AtomicInteger getCallsPerHost() {
            return this.callsPerHost;
        }

        public final String d() {
            return this.c.t().getUrl().getHost();
        }

        public final void e(a other) {
            C1346t.f(other, "other");
            this.callsPerHost = other.callsPerHost;
        }

        @Override // java.lang.Runnable
        public void run() {
            boolean z;
            Throwable th;
            IOException e;
            p dispatcher;
            String strN = C1346t.n("OkHttp ", this.c.y());
            e eVar = this.c;
            Thread threadCurrentThread = Thread.currentThread();
            String name = threadCurrentThread.getName();
            threadCurrentThread.setName(strN);
            try {
                eVar.timeout.v();
                try {
                    try {
                        z = true;
                        try {
                            this.responseCallback.onResponse(eVar, eVar.u());
                            dispatcher = eVar.getClient().getDispatcher();
                        } catch (IOException e2) {
                            e = e2;
                            if (z) {
                                h.INSTANCE.g().j(C1346t.n("Callback failure for ", eVar.H()), 4, e);
                            } else {
                                this.responseCallback.onFailure(eVar, e);
                            }
                            dispatcher = eVar.getClient().getDispatcher();
                        } catch (Throwable th2) {
                            th = th2;
                            eVar.cancel();
                            if (!z) {
                                IOException iOException = new IOException(C1346t.n("canceled due to ", th));
                                C1965e.a(iOException, th);
                                this.responseCallback.onFailure(eVar, iOException);
                            }
                            throw th;
                        }
                    } catch (Throwable th3) {
                        eVar.getClient().getDispatcher().f(this);
                        throw th3;
                    }
                } catch (IOException e3) {
                    z = false;
                    e = e3;
                } catch (Throwable th4) {
                    z = false;
                    th = th4;
                }
                dispatcher.f(this);
                threadCurrentThread.setName(name);
            } catch (Throwable th5) {
                threadCurrentThread.setName(name);
                throw th5;
            }
        }
    }

    /* JADX INFO: compiled from: RealCall.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0007\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\b\u0010\n¨\u0006\u000b"}, d2 = {"Lvb/e$b;", "Ljava/lang/ref/WeakReference;", "Lvb/e;", "referent", "", "callStackTrace", "<init>", "(Lvb/e;Ljava/lang/Object;)V", "a", "Ljava/lang/Object;", "()Ljava/lang/Object;", "okhttp"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, 6, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class b extends WeakReference<e> {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final Object callStackTrace;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(e referent, Object obj) {
            super(referent);
            C1346t.f(referent, "referent");
            this.callStackTrace = obj;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final Object getCallStackTrace() {
            return this.callStackTrace;
        }
    }

    /* JADX INFO: compiled from: RealCall.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"vb/e$c", "LEb/c;", "Lza/G;", "B", "()V", "okhttp"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, 6, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class c extends C0324c {
        c() {
        }

        @Override // Eb.C0324c
        protected void B() {
            e.this.cancel();
        }
    }

    public e(z client, B originalRequest, boolean z) {
        C1346t.f(client, "client");
        C1346t.f(originalRequest, "originalRequest");
        this.client = client;
        this.originalRequest = originalRequest;
        this.forWebSocket = z;
        this.connectionPool = client.getConnectionPool().getDelegate();
        this.eventListener = client.getEventListenerFactory().a(this);
        c cVar = new c();
        cVar.g(getClient().getCallTimeoutMillis(), TimeUnit.MILLISECONDS);
        this.timeout = cVar;
        this.executed = new AtomicBoolean();
        this.expectMoreExchanges = true;
    }

    private final <E extends IOException> E F(E cause) {
        if (this.timeoutEarlyExit || !this.timeout.w()) {
            return cause;
        }
        InterruptedIOException interruptedIOException = new InterruptedIOException("timeout");
        if (cause != null) {
            interruptedIOException.initCause(cause);
        }
        return interruptedIOException;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String H() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(getCanceled() ? "canceled " : "");
        sb2.append(this.forWebSocket ? "web socket" : "call");
        sb2.append(" to ");
        sb2.append(y());
        return sb2.toString();
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private final <E extends IOException> E f(E e) {
        Socket socketZ;
        boolean z = d.h;
        if (z && Thread.holdsLock(this)) {
            throw new AssertionError("Thread " + ((Object) Thread.currentThread().getName()) + " MUST NOT hold lock on " + this);
        }
        f fVar = this.connection;
        if (fVar != null) {
            if (z && Thread.holdsLock(fVar)) {
                throw new AssertionError("Thread " + ((Object) Thread.currentThread().getName()) + " MUST NOT hold lock on " + fVar);
            }
            synchronized (fVar) {
                socketZ = z();
            }
            if (this.connection == null) {
                if (socketZ != null) {
                    d.n(socketZ);
                }
                this.eventListener.k(this, fVar);
            } else if (socketZ != null) {
                throw new IllegalStateException("Check failed.");
            }
        }
        E e2 = (E) F(e);
        if (e == null) {
            this.eventListener.c(this);
            return e2;
        }
        r rVar = this.eventListener;
        C1346t.c(e2);
        rVar.d(this, e2);
        return e2;
    }

    private final void g() {
        this.callStackTrace = h.INSTANCE.g().h("response.body().close()");
        this.eventListener.e(this);
    }

    private final C1565a l(v url) {
        SSLSocketFactory sSLSocketFactoryJ;
        HostnameVerifier hostnameVerifier;
        C1571g certificatePinner;
        if (url.getIsHttps()) {
            sSLSocketFactoryJ = this.client.J();
            hostnameVerifier = this.client.getHostnameVerifier();
            certificatePinner = this.client.getCertificatePinner();
        } else {
            sSLSocketFactoryJ = null;
            hostnameVerifier = null;
            certificatePinner = null;
        }
        return new C1565a(url.getHost(), url.getPort(), this.client.getDns(), this.client.getSocketFactory(), sSLSocketFactoryJ, hostnameVerifier, certificatePinner, this.client.getProxyAuthenticator(), this.client.getProxy(), this.client.A(), this.client.o(), this.client.getProxySelector());
    }

    public final boolean A() {
        d dVar = this.exchangeFinder;
        C1346t.c(dVar);
        return dVar.e();
    }

    public final void B(f fVar) {
        this.connectionToCancel = fVar;
    }

    @Override // p050qb.InterfaceC1569e
    /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
    public C0324c timeout() {
        return this.timeout;
    }

    public final void D() {
        if (this.timeoutEarlyExit) {
            throw new IllegalStateException("Check failed.");
        }
        this.timeoutEarlyExit = true;
        this.timeout.w();
    }

    @Override // p050qb.InterfaceC1569e
    public void E(InterfaceC1570f responseCallback) {
        C1346t.f(responseCallback, "responseCallback");
        if (!this.executed.compareAndSet(false, true)) {
            throw new IllegalStateException("Already Executed");
        }
        g();
        this.client.getDispatcher().a(new a(this, responseCallback));
    }

    @Override // p050qb.InterfaceC1569e
    public void cancel() {
        if (this.canceled) {
            return;
        }
        this.canceled = true;
        p065vb.c cVar = this.exchange;
        if (cVar != null) {
            cVar.b();
        }
        f fVar = this.connectionToCancel;
        if (fVar != null) {
            fVar.e();
        }
        this.eventListener.f(this);
    }

    public final void e(f connection) {
        C1346t.f(connection, "connection");
        if (!d.h || Thread.holdsLock(connection)) {
            if (this.connection != null) {
                throw new IllegalStateException("Check failed.");
            }
            this.connection = connection;
            connection.o().add(new b(this, this.callStackTrace));
            return;
        }
        throw new AssertionError("Thread " + ((Object) Thread.currentThread().getName()) + " MUST hold lock on " + connection);
    }

    @Override // p050qb.InterfaceC1569e
    public D execute() {
        if (!this.executed.compareAndSet(false, true)) {
            throw new IllegalStateException("Already Executed");
        }
        this.timeout.v();
        g();
        try {
            this.client.getDispatcher().b(this);
            return u();
        } finally {
            this.client.getDispatcher().g(this);
        }
    }

    @Override // p050qb.InterfaceC1569e
    /* JADX INFO: renamed from: isCanceled, reason: from getter */
    public boolean getCanceled() {
        return this.canceled;
    }

    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public e clone() {
        return new e(this.client, this.originalRequest, this.forWebSocket);
    }

    public final void m(B request, boolean newExchangeFinder) {
        C1346t.f(request, "request");
        if (this.interceptorScopedExchange != null) {
            throw new IllegalStateException("Check failed.");
        }
        synchronized (this) {
            if (this.responseBodyOpen) {
                throw new IllegalStateException("cannot make a new request because the previous response is still open: please call response.close()");
            }
            if (this.requestBodyOpen) {
                throw new IllegalStateException("Check failed.");
            }
            G g = G.a;
        }
        if (newExchangeFinder) {
            this.exchangeFinder = new d(this.connectionPool, l(request.getUrl()), this, this.eventListener);
        }
    }

    public final void n(boolean closeExchange) {
        p065vb.c cVar;
        synchronized (this) {
            if (!this.expectMoreExchanges) {
                throw new IllegalStateException("released");
            }
            G g = G.a;
        }
        if (closeExchange && (cVar = this.exchange) != null) {
            cVar.d();
        }
        this.interceptorScopedExchange = null;
    }

    /* JADX INFO: renamed from: o, reason: from getter */
    public final z getClient() {
        return this.client;
    }

    /* JADX INFO: renamed from: p, reason: from getter */
    public final f getConnection() {
        return this.connection;
    }

    /* JADX INFO: renamed from: q, reason: from getter */
    public final r getEventListener() {
        return this.eventListener;
    }

    /* JADX INFO: renamed from: r, reason: from getter */
    public final boolean getForWebSocket() {
        return this.forWebSocket;
    }

    @Override // p050qb.InterfaceC1569e
    /* JADX INFO: renamed from: request, reason: from getter */
    public B getOriginalRequest() {
        return this.originalRequest;
    }

    /* JADX INFO: renamed from: s, reason: from getter */
    public final p065vb.c getInterceptorScopedExchange() {
        return this.interceptorScopedExchange;
    }

    public final B t() {
        return this.originalRequest;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x00a1  */
    public final D u() throws Throwable {
        ArrayList arrayList = new ArrayList();
        C1321q.B(arrayList, this.client.x());
        arrayList.add(new j(this.client));
        arrayList.add(new p069wb.a(this.client.getCookieJar()));
        this.client.g();
        arrayList.add(new p059tb.a(null));
        arrayList.add(p065vb.a.a);
        if (!this.forWebSocket) {
            C1321q.B(arrayList, this.client.y());
        }
        arrayList.add(new p069wb.b(this.forWebSocket));
        g gVar = new g(this, arrayList, 0, null, this.originalRequest, this.client.getConnectTimeoutMillis(), this.client.getReadTimeoutMillis(), this.client.getWriteTimeoutMillis());
        boolean z = false;
        try {
            D dB = gVar.b(this.originalRequest);
            if (getCanceled()) {
                d.m(dB);
                throw new IOException("Canceled");
            }
            x(null);
            return dB;
        } catch (IOException e) {
            try {
                IOException iOExceptionX = x(e);
                if (iOExceptionX == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Throwable");
                }
                throw iOExceptionX;
            } catch (Throwable th) {
                th = th;
                z = true;
                if (!z) {
                    x(null);
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            if (!z) {
                x(null);
            }
            throw th;
        }
    }

    public final p065vb.c v(g chain) throws IOException {
        C1346t.f(chain, "chain");
        synchronized (this) {
            if (!this.expectMoreExchanges) {
                throw new IllegalStateException("released");
            }
            if (this.responseBodyOpen) {
                throw new IllegalStateException("Check failed.");
            }
            if (this.requestBodyOpen) {
                throw new IllegalStateException("Check failed.");
            }
            G g = G.a;
        }
        d dVar = this.exchangeFinder;
        C1346t.c(dVar);
        p065vb.c cVar = new p065vb.c(this, this.eventListener, dVar, dVar.a(this.client, chain));
        this.interceptorScopedExchange = cVar;
        this.exchange = cVar;
        synchronized (this) {
            this.requestBodyOpen = true;
            this.responseBodyOpen = true;
        }
        if (this.canceled) {
            throw new IOException("Canceled");
        }
        return cVar;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x001f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:17:0x0021 A[Catch: all -> 0x0017, TryCatch #0 {all -> 0x0017, blocks: (B:8:0x0012, B:17:0x0021, B:19:0x0025, B:20:0x0027, B:22:0x002c, B:27:0x0035, B:29:0x0039, B:34:0x0042, B:14:0x001b), top: B:47:0x0012 }] */
    /* JADX WARN: Code duplicated, block: B:19:0x0025 A[Catch: all -> 0x0017, TryCatch #0 {all -> 0x0017, blocks: (B:8:0x0012, B:17:0x0021, B:19:0x0025, B:20:0x0027, B:22:0x002c, B:27:0x0035, B:29:0x0039, B:34:0x0042, B:14:0x001b), top: B:47:0x0012 }] */
    /* JADX WARN: Code duplicated, block: B:25:0x0032  */
    public final <E extends IOException> E w(p065vb.c exchange, boolean requestDone, boolean responseDone, E e) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        C1346t.f(exchange, "exchange");
        if (C1346t.a(exchange, this.exchange)) {
            synchronized (this) {
                z = false;
                if (requestDone) {
                    try {
                        if (this.requestBodyOpen) {
                            if (requestDone) {
                                this.requestBodyOpen = false;
                            }
                            if (responseDone) {
                                this.responseBodyOpen = false;
                            }
                            z3 = this.requestBodyOpen;
                            if (z3) {
                                z4 = false;
                            } else {
                                z4 = false;
                            }
                            if (!z3) {
                                z = true;
                            }
                            z2 = z;
                            z = z4;
                        } else if (responseDone || !this.responseBodyOpen) {
                            z2 = false;
                        } else {
                            if (requestDone) {
                                this.requestBodyOpen = false;
                            }
                            if (responseDone) {
                                this.responseBodyOpen = false;
                            }
                            z3 = this.requestBodyOpen;
                            if (z3 || this.responseBodyOpen) {
                                z4 = false;
                            } else {
                                z4 = true;
                            }
                            if (!z3 && !this.responseBodyOpen && !this.expectMoreExchanges) {
                                z = true;
                            }
                            z2 = z;
                            z = z4;
                        }
                        G g = G.a;
                    } catch (Throwable th) {
                        throw th;
                    }
                } else {
                    if (responseDone) {
                    }
                    z2 = false;
                    G g2 = G.a;
                }
            }
            if (z) {
                this.exchange = null;
                f fVar = this.connection;
                if (fVar != null) {
                    fVar.t();
                }
            }
            if (z2) {
                return (E) f(e);
            }
        }
        return e;
    }

    public final IOException x(IOException e) {
        boolean z;
        synchronized (this) {
            try {
                z = false;
                if (this.expectMoreExchanges) {
                    this.expectMoreExchanges = false;
                    if (!this.requestBodyOpen && !this.responseBodyOpen) {
                        z = true;
                    }
                }
                G g = G.a;
            } catch (Throwable th) {
                throw th;
            }
        }
        return z ? f(e) : e;
    }

    public final String y() {
        return this.originalRequest.getUrl().p();
    }

    public final Socket z() {
        f fVar = this.connection;
        C1346t.c(fVar);
        if (d.h && !Thread.holdsLock(fVar)) {
            throw new AssertionError("Thread " + ((Object) Thread.currentThread().getName()) + " MUST hold lock on " + fVar);
        }
        List<Reference<e>> listO = fVar.o();
        Iterator<Reference<e>> it = listO.iterator();
        int i = 0;
        while (true) {
            if (!it.hasNext()) {
                i = -1;
                break;
            }
            if (C1346t.a(it.next().get(), this)) {
                break;
            }
            i++;
        }
        if (i == -1) {
            throw new IllegalStateException("Check failed.");
        }
        listO.remove(i);
        this.connection = null;
        if (listO.isEmpty()) {
            fVar.C(System.nanoTime());
            if (this.connectionPool.c(fVar)) {
                return fVar.E();
            }
        }
        return null;
    }
}
