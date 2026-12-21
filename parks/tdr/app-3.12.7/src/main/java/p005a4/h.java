package p005a4;

import U3.C1869d;
import android.content.Context;
import android.os.Build;
import com.disney.id.android.InterfaceC2539h;
import java.util.HashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;
import p139k7.a;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;
import p144kotlin.jvm.internal.N;
import p314y0.e;
import p337za.G;

/* JADX INFO: compiled from: OneIDEventQueue.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
@Metadata(d1 = {"\u0000\u0087\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\b\u0005*\u0001H\b\u0000\u0018\u0000 K2\u00020\u0001:\u0002\u000f\u0011B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000f\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0011\u0010\nR\"\u0010\u0018\u001a\u00020\u00128\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\"\u0010\u001f\u001a\u00020\u00198\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b\u0011\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\"\u0010'\u001a\u00020 8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R0\u0010,\u001a\u001e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\r0(j\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\r`)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R\u0014\u00100\u001a\u00020-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/R\u0014\u00102\u001a\u00020-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u0010/R\u001c\u00107\u001a\n 4*\u0004\u0018\u000103038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00106R\u0016\u0010;\u001a\u0002088\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010:R\u0014\u0010?\u001a\u00020<8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010>R\u001c\u0010C\u001a\n 4*\u0004\u0018\u00010@0@8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010BR\u0018\u0010G\u001a\u0004\u0018\u00010D8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010FR\u0014\u0010J\u001a\u00020H8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010I¨\u0006L"}, d2 = {"La4/h;", "La4/d;", "Landroid/content/Context;", "appContext", "<init>", "(Landroid/content/Context;)V", "La4/k;", "event", "Lza/G;", "l", "(La4/k;)V", "", "key", "", "value", "a", "(Ljava/lang/String;Ljava/lang/Object;)V", "b", "LX3/a;", "LX3/a;", "o", "()LX3/a;", "setLogger$OneID_release", "(LX3/a;)V", "logger", "La4/m;", "La4/m;", "p", "()La4/m;", "setSender$OneID_release", "(La4/m;)V", "sender", "Lcom/disney/id/android/h;", "c", "Lcom/disney/id/android/h;", "n", "()Lcom/disney/id/android/h;", "setConnectivity$OneID_release", "(Lcom/disney/id/android/h;)V", "connectivity", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "d", "Ljava/util/HashMap;", "baseParameters", "", "e", "J", "delayAfterSuccessfulLogAttempt", "f", "timeToWaitAfterFailure", "Ljava/util/concurrent/ExecutorService;", "kotlin.jvm.PlatformType", "g", "Ljava/util/concurrent/ExecutorService;", "serialExecutor", "La4/a;", "h", "La4/a;", "requestQueue", "Ljava/util/concurrent/locks/ReentrantLock;", "i", "Ljava/util/concurrent/locks/ReentrantLock;", "lock", "Ljava/util/concurrent/locks/Condition;", "j", "Ljava/util/concurrent/locks/Condition;", "condition", "Ljava/lang/Thread;", "k", "Ljava/lang/Thread;", "mThread", "a4/h$c", "La4/h$c;", "eventQueueConnectivityListener", "m", "OneID_release"}, k = 1, mv = {1, e.DOUBLE_FIELD_NUMBER, 1}, xi = 48)
public final class h implements d {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final String f14700n = h.class.getSimpleName();

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @a
    public X3.a logger;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @a
    public m sender;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @a
    public InterfaceC2539h connectivity;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final HashMap<String, Object> baseParameters;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final long delayAfterSuccessfulLogAttempt;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final long timeToWaitAfterFailure;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final ExecutorService serialExecutor;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private a requestQueue;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private final ReentrantLock lock;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final Condition condition;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private Thread mThread;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    private final c eventQueueConnectivityListener;

    /* JADX INFO: compiled from: OneIDEventQueue.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0080\u0004\u0018\u00002\u00020\u0001B\t\b\u0000¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"La4/h$b;", "Ljava/lang/Thread;", "<init>", "(La4/h;)V", "Lza/G;", "run", "()V", "OneID_release"}, k = 1, mv = {1, e.DOUBLE_FIELD_NUMBER, 1}, xi = 48)
    public final class b extends Thread {

        /* JADX INFO: compiled from: OneIDEventQueue.kt */
        @Metadata(k = 3, mv = {1, e.DOUBLE_FIELD_NUMBER, 1}, xi = 48)
        public /* synthetic */ class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f14714a;

            static {
                int[] iArr = new int[m.a.values().length];
                try {
                    iArr[m.a.SUCCESS.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[m.a.FAILURE.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[m.a.FAILURE_PERMANENT.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                f14714a = iArr;
            }
        }

        public b() {
            super("EventQueueThread");
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r4v3, types: [T, a4.k] */
        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            ReentrantLock reentrantLock;
            while (!Thread.currentThread().isInterrupted()) {
                try {
                    try {
                        N n10 = new N();
                        ReentrantLock reentrantLock2 = h.this.lock;
                        h hVar = h.this;
                        reentrantLock2.lock();
                        try {
                            if (hVar.n().b() && hVar.requestQueue.j() != 0) {
                                n10.f47257a = hVar.requestQueue.h();
                                G g10 = G.f62060a;
                                reentrantLock2.unlock();
                                k kVar = (k) n10.f47257a;
                                m.a aVarA = kVar != null ? h.this.p().a(kVar) : null;
                                int i10 = aVarA == null ? -1 : a.f14714a[aVarA.ordinal()];
                                if (i10 == 1) {
                                    h.this.requestQueue.e();
                                } else if (i10 != 2) {
                                    if (i10 != 3) {
                                        X3.a aVarO = h.this.o();
                                        String TAG = h.f14700n;
                                        C4448t.e(TAG, "TAG");
                                        X3.a.C0149a.b(aVarO, TAG, "SenderThread: response case not found", null, 4, null);
                                    } else {
                                        h.this.requestQueue.f();
                                    }
                                }
                                Thread.sleep(aVarA == m.a.SUCCESS ? h.this.delayAfterSuccessfulLogAttempt : h.this.timeToWaitAfterFailure);
                            }
                            reentrantLock2.unlock();
                            ReentrantLock reentrantLock3 = h.this.lock;
                            h hVar2 = h.this;
                            reentrantLock3.lock();
                            hVar2.mThread = null;
                            G g11 = G.f62060a;
                            reentrantLock3.unlock();
                            return;
                        } catch (Throwable th) {
                            reentrantLock2.unlock();
                            throw th;
                        }
                    } catch (Throwable th2) {
                        ReentrantLock reentrantLock4 = h.this.lock;
                        h hVar3 = h.this;
                        reentrantLock4.lock();
                        try {
                            hVar3.mThread = null;
                            G g12 = G.f62060a;
                            throw th2;
                        } finally {
                            reentrantLock4.unlock();
                        }
                    }
                } catch (InterruptedException unused) {
                    Thread.currentThread().interrupt();
                    reentrantLock = h.this.lock;
                    h hVar4 = h.this;
                    reentrantLock.lock();
                    try {
                        hVar4.mThread = null;
                        G g13 = G.f62060a;
                        return;
                    } finally {
                        reentrantLock.unlock();
                    }
                } catch (Exception e10) {
                    X3.a aVarO2 = h.this.o();
                    String TAG2 = h.f14700n;
                    C4448t.e(TAG2, "TAG");
                    X3.a.C0149a.b(aVarO2, TAG2, e10.toString(), null, 4, null);
                    reentrantLock = h.this.lock;
                    h hVar5 = h.this;
                    reentrantLock.lock();
                    try {
                        hVar5.mThread = null;
                        G g14 = G.f62060a;
                        return;
                    } finally {
                        reentrantLock.unlock();
                    }
                }
            }
            ReentrantLock reentrantLock5 = h.this.lock;
            h hVar6 = h.this;
            reentrantLock5.lock();
            try {
                hVar6.mThread = null;
                G g15 = G.f62060a;
            } finally {
                reentrantLock5.unlock();
            }
        }
    }

    /* JADX INFO: compiled from: OneIDEventQueue.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0004¨\u0006\u0006"}, d2 = {"a4/h$c", "Lcom/disney/id/android/h$a;", "Lza/G;", "a", "()V", "b", "OneID_release"}, k = 1, mv = {1, e.DOUBLE_FIELD_NUMBER, 1}, xi = 48)
    public static final class c implements InterfaceC2539h.a {
        c() {
        }

        @Override // com.disney.id.android.InterfaceC2539h.a
        public void a() {
            X3.a aVarO = h.this.o();
            String TAG = h.f14700n;
            C4448t.e(TAG, "TAG");
            X3.a.C0149a.a(aVarO, TAG, "Received onConnect", null, 4, null);
            ReentrantLock reentrantLock = h.this.lock;
            h hVar = h.this;
            reentrantLock.lock();
            try {
                if (hVar.requestQueue.j() > 0) {
                    if (hVar.mThread == null) {
                        hVar.mThread = hVar.new b();
                        Thread thread = hVar.mThread;
                        C4448t.d(thread, "null cannot be cast to non-null type com.disney.id.android.tracker.OneIDEventQueue.SenderThread");
                        ((b) thread).start();
                    }
                    hVar.condition.signal();
                }
                G g10 = G.f62060a;
            } finally {
                reentrantLock.unlock();
            }
        }

        @Override // com.disney.id.android.InterfaceC2539h.a
        public void b() {
            X3.a aVarO = h.this.o();
            String TAG = h.f14700n;
            C4448t.e(TAG, "TAG");
            X3.a.C0149a.a(aVarO, TAG, "Received onDisconnect", null, 4, null);
        }
    }

    public h(Context appContext) {
        C4448t.f(appContext, "appContext");
        HashMap<String, Object> map = new HashMap<>();
        this.baseParameters = map;
        this.delayAfterSuccessfulLogAttempt = TimeUnit.SECONDS.toMillis(2L);
        this.timeToWaitAfterFailure = TimeUnit.MINUTES.toMillis(1L);
        this.serialExecutor = Executors.newFixedThreadPool(1);
        this.requestQueue = new a(appContext, "tracking_event");
        ReentrantLock reentrantLock = new ReentrantLock();
        this.lock = reentrantLock;
        this.condition = reentrantLock.newCondition();
        c cVar = new c();
        this.eventQueueConnectivityListener = cVar;
        C1869d.a().B(this);
        map.put("make_model", Build.MANUFACTURER + " " + Build.MODEL);
        map.put("os", "Android " + Build.VERSION.RELEASE);
        map.put("sdk_version", "Android 4.10.3");
        n().c(cVar);
    }

    private final void l(final k event) {
        this.serialExecutor.execute(new Runnable() { // from class: a4.g
            @Override // java.lang.Runnable
            public final void run() {
                h.m(this.f14697a, event);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void m(h this$0, k event) {
        C4448t.f(this$0, "this$0");
        C4448t.f(event, "$event");
        this$0.requestQueue.a(event);
        ReentrantLock reentrantLock = this$0.lock;
        reentrantLock.lock();
        try {
            if (this$0.n().b()) {
                if (this$0.mThread == null) {
                    b bVar = this$0.new b();
                    this$0.mThread = bVar;
                    C4448t.d(bVar, "null cannot be cast to non-null type com.disney.id.android.tracker.OneIDEventQueue.SenderThread");
                    bVar.start();
                }
                this$0.condition.signal();
            }
            G g10 = G.f62060a;
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // p005a4.d
    public void a(String key, Object value) {
        C4448t.f(key, "key");
        C4448t.f(value, "value");
        this.baseParameters.put(key, value);
    }

    @Override // p005a4.d
    public void b(k event) {
        C4448t.f(event, "event");
        for (String key : this.baseParameters.keySet()) {
            Object obj = this.baseParameters.get(key);
            if (obj != null) {
                C4448t.e(key, "key");
                event.p(key, (String) obj);
            }
        }
        l(event);
    }

    public final InterfaceC2539h n() {
        InterfaceC2539h interfaceC2539h = this.connectivity;
        if (interfaceC2539h != null) {
            return interfaceC2539h;
        }
        C4448t.w("connectivity");
        return null;
    }

    public final X3.a o() {
        X3.a aVar = this.logger;
        if (aVar != null) {
            return aVar;
        }
        C4448t.w("logger");
        return null;
    }

    public final m p() {
        m mVar = this.sender;
        if (mVar != null) {
            return mVar;
        }
        C4448t.w("sender");
        return null;
    }
}
