package com.braze.managers;

import Xa.B0;
import Xa.C2057k;
import Xa.InterfaceC2085y0;
import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import com.braze.coroutine.BrazeCoroutineScope;
import com.braze.events.SessionStateChangedEvent;
import com.braze.storage.k1;
import com.braze.support.BrazeLogger;
import com.braze.support.DateTimeUtils;
import com.braze.support.IntentUtils;
import java.util.LinkedHashMap;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReentrantLock;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4448t;
import p337za.G;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class w {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final String f24211n = BrazeLogger.getBrazeLogTag((Class<?>) w.class);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final long f24212o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final long f24213p;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f24214a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final k1 f24215b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.braze.events.d f24216c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.braze.events.e f24217d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final AlarmManager f24218e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f24219f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f24220g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ReentrantLock f24221h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f24222i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final u f24223j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public InterfaceC2085y0 f24224k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public com.braze.models.n f24225l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final LinkedHashMap f24226m;

    static {
        TimeUnit timeUnit = TimeUnit.SECONDS;
        f24212o = timeUnit.toMillis(10L);
        f24213p = timeUnit.toMillis(10L);
    }

    public w(Context applicationContext, k1 sessionStorageManager, com.braze.events.d internalEventPublisher, com.braze.events.e externalEventPublisher, AlarmManager alarmManager, int i10, boolean z10) {
        C4448t.f(applicationContext, "applicationContext");
        C4448t.f(sessionStorageManager, "sessionStorageManager");
        C4448t.f(internalEventPublisher, "internalEventPublisher");
        C4448t.f(externalEventPublisher, "externalEventPublisher");
        C4448t.f(alarmManager, "alarmManager");
        this.f24214a = applicationContext;
        this.f24215b = sessionStorageManager;
        this.f24216c = internalEventPublisher;
        this.f24217d = externalEventPublisher;
        this.f24218e = alarmManager;
        this.f24219f = i10;
        this.f24220g = z10;
        this.f24221h = new ReentrantLock();
        this.f24224k = B0.b(null, 1, null);
        this.f24226m = new LinkedHashMap();
        u uVar = new u(this);
        this.f24223j = uVar;
        String str = applicationContext.getPackageName() + ".intent.BRAZE_SESSION_SHOULD_SEAL";
        this.f24222i = str;
        try {
            if (Build.VERSION.SDK_INT >= 33) {
                applicationContext.registerReceiver(uVar, new IntentFilter(str), 2);
            } else {
                applicationContext.registerReceiver(uVar, new IntentFilter(str));
            }
        } catch (Exception e10) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.E, (Throwable) e10, false, new Ka.a() { // from class: L2.H3
                @Override // Ka.a
                public final Object invoke() {
                    return com.braze.managers.w.a(this.f5185a);
                }
            }, 4, (Object) null);
            this.f24223j = null;
        }
    }

    public static final String a(w wVar) {
        return "Failed to register dynamic receiver for " + wVar.f24222i;
    }

    public static final String b(String str) {
        return "Attempting to close session with context: " + str;
    }

    public static final String d(String str) {
        return "Attempting to open session with context: " + str;
    }

    public static final String e(w wVar) {
        return "Completed the stopSession call. Current session: " + wVar.h();
    }

    public static final String f(com.braze.models.n nVar) {
        return "Closed session with id " + nVar.f();
    }

    public static final String k() {
        return "Getting the stored open session";
    }

    public static final String n() {
        return "Failed to unregister session seal receiver.";
    }

    public static final String q() {
        return "At least one session context is open. Calling startSession.";
    }

    public static final String r() {
        return "No session contexts are open. Calling stopSession.";
    }

    public final void c(final String str) {
        if (str != null) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.V, (Throwable) null, false, new Ka.a() { // from class: L2.E3
                @Override // Ka.a
                public final Object invoke() {
                    return com.braze.managers.w.d(str);
                }
            }, 6, (Object) null);
            a(str, true);
        } else {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.V, (Throwable) null, false, new Ka.a() { // from class: L2.F3
                @Override // Ka.a
                public final Object invoke() {
                    return com.braze.managers.w.a();
                }
            }, 6, (Object) null);
            a("$/! global session context sentinel", true);
        }
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.V, (Throwable) null, false, new Ka.a() { // from class: L2.G3
            @Override // Ka.a
            public final Object invoke() {
                return com.braze.managers.w.c(this.f5184a);
            }
        }, 6, (Object) null);
    }

    public final boolean g() {
        ReentrantLock reentrantLock = this.f24221h;
        reentrantLock.lock();
        try {
            j();
            final com.braze.models.n nVar = this.f24225l;
            boolean z10 = true;
            if (nVar == null || nVar.f24315d) {
                i();
                if (nVar != null && nVar.f24315d) {
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: L2.C3
                        @Override // Ka.a
                        public final Object invoke() {
                            return com.braze.managers.w.a(nVar);
                        }
                    }, 7, (Object) null);
                    this.f24215b.a(nVar.f24312a.f24317b);
                }
            } else if (nVar.f24314c != null) {
                nVar.f24314c = null;
            } else {
                z10 = false;
            }
            return z10;
        } finally {
            reentrantLock.unlock();
        }
    }

    public final com.braze.models.q h() {
        ReentrantLock reentrantLock = this.f24221h;
        reentrantLock.lock();
        try {
            j();
            com.braze.models.n nVar = this.f24225l;
            return nVar != null ? nVar.f24312a : null;
        } finally {
            reentrantLock.unlock();
        }
    }

    public final void i() {
        final com.braze.models.n nVar = new com.braze.models.n();
        this.f24225l = nVar;
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.I, (Throwable) null, false, new Ka.a() { // from class: L2.D3
            @Override // Ka.a
            public final Object invoke() {
                return com.braze.managers.w.b(nVar);
            }
        }, 6, (Object) null);
        this.f24216c.b(new com.braze.events.internal.y(nVar), com.braze.events.internal.y.class);
        ((com.braze.events.d) this.f24217d).b(new SessionStateChangedEvent(nVar.f24312a.f24317b, SessionStateChangedEvent.ChangeType.SESSION_STARTED), SessionStateChangedEvent.class);
    }

    /* JADX WARN: Code duplicated, block: B:27:0x009a A[Catch: all -> 0x0033, TryCatch #0 {all -> 0x0033, blocks: (B:3:0x0007, B:5:0x000c, B:7:0x0023, B:11:0x0037, B:12:0x0039, B:14:0x003d, B:16:0x0050, B:18:0x0054, B:20:0x006b, B:25:0x0083, B:27:0x009a, B:29:0x009e, B:23:0x0079, B:30:0x00a7), top: B:35:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:28:0x009d  */
    public final void j() {
        com.braze.models.n nVar;
        com.braze.models.q qVar;
        ReentrantLock reentrantLock = this.f24221h;
        reentrantLock.lock();
        try {
            if (this.f24225l == null) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: L2.L3
                    @Override // Ka.a
                    public final Object invoke() {
                        return com.braze.managers.w.k();
                    }
                }, 7, (Object) null);
                com.braze.models.p pVarC = this.f24215b.c();
                this.f24225l = pVarC != null ? new com.braze.models.n(pVarC.f24312a, pVarC.f24313b, pVarC.e(), pVarC.f24315d) : null;
            }
            final com.braze.models.n nVar2 = this.f24225l;
            if (nVar2 != null) {
                BrazeLogger brazeLogger = BrazeLogger.INSTANCE;
                BrazeLogger.brazelog$default(brazeLogger, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: L2.q3
                    @Override // Ka.a
                    public final Object invoke() {
                        return com.braze.managers.w.c(nVar2);
                    }
                }, 7, (Object) null);
                Double d10 = nVar2.f24314c;
                if (d10 != null && !nVar2.f24315d) {
                    double d11 = nVar2.f24313b;
                    double dDoubleValue = d10.doubleValue();
                    int i10 = this.f24219f;
                    boolean z10 = this.f24220g;
                    long jNowInMilliseconds = DateTimeUtils.nowInMilliseconds();
                    TimeUnit timeUnit = TimeUnit.SECONDS;
                    long millis = timeUnit.toMillis(i10);
                    if (z10) {
                        if (timeUnit.toMillis((long) d11) + millis + f24213p <= jNowInMilliseconds) {
                            BrazeLogger.brazelog$default(brazeLogger, (Object) this, BrazeLogger.Priority.I, (Throwable) null, false, new Ka.a() { // from class: L2.r3
                                @Override // Ka.a
                                public final Object invoke() {
                                    return com.braze.managers.w.d(nVar2);
                                }
                            }, 6, (Object) null);
                            l();
                            k1 k1Var = this.f24215b;
                            nVar = this.f24225l;
                            if (nVar != null) {
                                qVar = nVar.f24312a;
                            } else {
                                qVar = null;
                            }
                            k1Var.a(String.valueOf(qVar));
                            this.f24225l = null;
                        }
                    } else if (timeUnit.toMillis((long) dDoubleValue) + millis <= jNowInMilliseconds) {
                        BrazeLogger.brazelog$default(brazeLogger, (Object) this, BrazeLogger.Priority.I, (Throwable) null, false, new Ka.a() { // from class: L2.r3
                            @Override // Ka.a
                            public final Object invoke() {
                                return com.braze.managers.w.d(nVar2);
                            }
                        }, 6, (Object) null);
                        l();
                        k1 k1Var2 = this.f24215b;
                        nVar = this.f24225l;
                        if (nVar != null) {
                            qVar = nVar.f24312a;
                        } else {
                            qVar = null;
                        }
                        k1Var2.a(String.valueOf(qVar));
                        this.f24225l = null;
                    }
                }
                G g10 = G.f62060a;
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    public final void l() {
        final com.braze.models.n nVar = this.f24225l;
        if (nVar != null) {
            ReentrantLock reentrantLock = this.f24221h;
            reentrantLock.lock();
            try {
                nVar.f24315d = true;
                nVar.f24314c = Double.valueOf(DateTimeUtils.nowInSecondsPrecise());
                this.f24215b.a(nVar);
                this.f24216c.b(new com.braze.events.internal.z(nVar), com.braze.events.internal.z.class);
                ((com.braze.events.d) this.f24217d).b(new SessionStateChangedEvent(nVar.f24312a.f24317b, SessionStateChangedEvent.ChangeType.SESSION_ENDED), SessionStateChangedEvent.class);
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.V, (Throwable) null, false, new Ka.a() { // from class: L2.w3
                    @Override // Ka.a
                    public final Object invoke() {
                        return com.braze.managers.w.e(nVar);
                    }
                }, 6, (Object) null);
                G g10 = G.f62060a;
            } finally {
                reentrantLock.unlock();
            }
        }
    }

    public final void m() {
        try {
            u uVar = this.f24223j;
            if (uVar != null) {
                this.f24214a.unregisterReceiver(uVar);
            }
        } catch (Exception e10) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.E, (Throwable) e10, false, new Ka.a() { // from class: L2.t3
                @Override // Ka.a
                public final Object invoke() {
                    return com.braze.managers.w.n();
                }
            }, 4, (Object) null);
        }
    }

    public final void o() {
        com.braze.models.n nVar;
        ReentrantLock reentrantLock = this.f24221h;
        reentrantLock.lock();
        try {
            if (g() && (nVar = this.f24225l) != null) {
                this.f24215b.a(nVar);
            }
            InterfaceC2085y0.a.a(this.f24224k, null, 1, null);
            b();
            this.f24216c.b(com.braze.events.internal.a0.f23923a, com.braze.events.internal.a0.class);
            G g10 = G.f62060a;
            reentrantLock.unlock();
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.V, (Throwable) null, false, new Ka.a() { // from class: L2.s3
                @Override // Ka.a
                public final Object invoke() {
                    return com.braze.managers.w.d(this.f5316a);
                }
            }, 6, (Object) null);
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    public final void p() {
        ReentrantLock reentrantLock = this.f24221h;
        reentrantLock.lock();
        try {
            g();
            final com.braze.models.n nVar = this.f24225l;
            if (nVar != null) {
                nVar.f24314c = Double.valueOf(DateTimeUtils.nowInSecondsPrecise());
                this.f24215b.a(nVar);
                InterfaceC2085y0.a.a(this.f24224k, null, 1, null);
                this.f24224k = C2057k.d(BrazeCoroutineScope.INSTANCE, null, null, new v(this, null), 3, null);
                e();
                this.f24216c.b(com.braze.events.internal.b0.f23924a, com.braze.events.internal.b0.class);
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: L2.u3
                    @Override // Ka.a
                    public final Object invoke() {
                        return com.braze.managers.w.f(nVar);
                    }
                }, 7, (Object) null);
                G g10 = G.f62060a;
            }
            reentrantLock.unlock();
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.V, (Throwable) null, false, new Ka.a() { // from class: L2.v3
                @Override // Ka.a
                public final Object invoke() {
                    return com.braze.managers.w.e(this.f5326a);
                }
            }, 6, (Object) null);
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    public static final String a() {
        return "Opening a session with a global context identifier.";
    }

    public static final String b(w wVar) {
        return "Completed the attemptToCloseSession call. Current session: " + wVar.h();
    }

    public static final String d(w wVar) {
        return "Completed the startSession call. Current session: " + wVar.h();
    }

    public static final String e(com.braze.models.n nVar) {
        return "Sealed session with id " + nVar.f();
    }

    public static final String f() {
        return "Failed to create session seal alarm";
    }

    public static final String b(com.braze.models.n nVar) {
        return "New session created with ID: " + nVar.f();
    }

    public static final String d(com.braze.models.n nVar) {
        return "Session [" + nVar.f() + "] being sealed because its end time is over the grace period. Session: " + nVar;
    }

    public final void a(final String sessionContextId) {
        C4448t.f(sessionContextId, "sessionContextId");
        BrazeLogger brazeLogger = BrazeLogger.INSTANCE;
        BrazeLogger.Priority priority = BrazeLogger.Priority.V;
        BrazeLogger.brazelog$default(brazeLogger, (Object) this, priority, (Throwable) null, false, new Ka.a() { // from class: L2.p3
            @Override // Ka.a
            public final Object invoke() {
                return com.braze.managers.w.b(sessionContextId);
            }
        }, 6, (Object) null);
        a(sessionContextId, false);
        BrazeLogger.brazelog$default(brazeLogger, (Object) this, priority, (Throwable) null, false, new Ka.a() { // from class: L2.A3
            @Override // Ka.a
            public final Object invoke() {
                return com.braze.managers.w.b(this.f5170a);
            }
        }, 6, (Object) null);
    }

    public final void e() {
        com.braze.models.n mutableSession = this.f24225l;
        if (mutableSession != null) {
            int i10 = this.f24219f;
            boolean z10 = this.f24220g;
            C4448t.f(mutableSession, "mutableSession");
            TimeUnit timeUnit = TimeUnit.SECONDS;
            long millis = timeUnit.toMillis(i10);
            if (z10) {
                millis = Math.max(f24213p, (timeUnit.toMillis((long) mutableSession.f24313b) + millis) - DateTimeUtils.nowInMilliseconds());
            }
            final long j10 = millis;
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: L2.x3
                @Override // Ka.a
                public final Object invoke() {
                    return com.braze.managers.w.a(j10);
                }
            }, 7, (Object) null);
            try {
                Intent intent = new Intent(this.f24222i);
                intent.putExtra("session_id", mutableSession.toString());
                this.f24218e.set(1, DateTimeUtils.nowInMilliseconds() + j10, PendingIntent.getBroadcast(this.f24214a, 0, intent, IntentUtils.getImmutablePendingIntentFlags() | 1073741824));
            } catch (Exception e10) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.E, (Throwable) e10, false, new Ka.a() { // from class: L2.y3
                    @Override // Ka.a
                    public final Object invoke() {
                        return com.braze.managers.w.f();
                    }
                }, 4, (Object) null);
            }
        }
    }

    public final void b() {
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: L2.z3
            @Override // Ka.a
            public final Object invoke() {
                return com.braze.managers.w.c();
            }
        }, 7, (Object) null);
        try {
            Intent intent = new Intent(this.f24222i);
            intent.putExtra("session_id", String.valueOf(this.f24225l));
            this.f24218e.cancel(PendingIntent.getBroadcast(this.f24214a, 0, intent, IntentUtils.getImmutablePendingIntentFlags() | 1073741824));
        } catch (Exception e10) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.E, (Throwable) e10, false, new Ka.a() { // from class: L2.B3
                @Override // Ka.a
                public final Object invoke() {
                    return com.braze.managers.w.d();
                }
            }, 4, (Object) null);
        }
    }

    public static final String d() {
        return "Failed to cancel session seal alarm";
    }

    public static final String c(w wVar) {
        return "Completed the attemptToOpenSession call. Current session: " + wVar.h();
    }

    public final void a(String sessionContextId, boolean z10) {
        C4448t.f(sessionContextId, "sessionContextId");
        ReentrantLock reentrantLock = this.f24221h;
        reentrantLock.lock();
        int i10 = z10 ? 1 : -1;
        try {
            Object obj = this.f24226m.get(sessionContextId);
            if (obj == null) {
                obj = 0;
            }
            this.f24226m.put(sessionContextId, Integer.valueOf(((Number) obj).intValue() + i10));
            final int iV0 = C4423q.V0(this.f24226m.values());
            BrazeLogger brazeLogger = BrazeLogger.INSTANCE;
            BrazeLogger.Priority priority = BrazeLogger.Priority.V;
            BrazeLogger.brazelog$default(brazeLogger, (Object) this, priority, (Throwable) null, false, new Ka.a() { // from class: L2.I3
                @Override // Ka.a
                public final Object invoke() {
                    return com.braze.managers.w.a(iV0, this);
                }
            }, 6, (Object) null);
            if (iV0 > 0) {
                BrazeLogger.brazelog$default(brazeLogger, (Object) this, priority, (Throwable) null, false, new Ka.a() { // from class: L2.J3
                    @Override // Ka.a
                    public final Object invoke() {
                        return com.braze.managers.w.q();
                    }
                }, 6, (Object) null);
                o();
            } else {
                BrazeLogger.brazelog$default(brazeLogger, (Object) this, priority, (Throwable) null, false, new Ka.a() { // from class: L2.K3
                    @Override // Ka.a
                    public final Object invoke() {
                        return com.braze.managers.w.r();
                    }
                }, 6, (Object) null);
                p();
            }
            G g10 = G.f62060a;
        } finally {
            reentrantLock.unlock();
        }
    }

    public static final String c(com.braze.models.n nVar) {
        return "Checking if this session needs to be sealed: " + nVar.f();
    }

    public static final String c() {
        return "Cancelling session seal alarm";
    }

    public static final String a(int i10, w wVar) {
        return "Session context identifier map updated. sum: " + i10 + " map: " + wVar.f24226m;
    }

    public static final String a(com.braze.models.n nVar) {
        return "Clearing completely dispatched sealed session " + nVar.f();
    }

    public static final String a(long j10) {
        return "Creating a session seal alarm with a delay of " + j10 + " ms";
    }
}
