package com.braze.managers;

import Xa.L;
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
import java.util.concurrent.CancellationException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.NoWhenBranchMatchedException;
import za.G;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class w {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final String f14733n = BrazeLogger.getBrazeLogTag((Class<?>) w.class);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final long f14734o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final long f14735p;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f14736a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final k1 f14737b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.braze.events.d f14738c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.braze.events.e f14739d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final AlarmManager f14740e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f14741f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f14742g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ReentrantLock f14743h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f14744i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final u f14745j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Xa.w0 f14746k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public com.braze.models.n f14747l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final LinkedHashMap f14748m;

    static {
        TimeUnit timeUnit = TimeUnit.SECONDS;
        f14734o = timeUnit.toMillis(10L);
        f14735p = timeUnit.toMillis(10L);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public w(Context context, k1 k1Var, com.braze.events.d dVar, com.braze.events.e eVar, AlarmManager alarmManager, int i5, boolean z4) throws NoWhenBranchMatchedException {
        kotlin.jvm.internal.t.f(context, "applicationContext");
        kotlin.jvm.internal.t.f(k1Var, "sessionStorageManager");
        kotlin.jvm.internal.t.f(dVar, "internalEventPublisher");
        kotlin.jvm.internal.t.f(eVar, "externalEventPublisher");
        kotlin.jvm.internal.t.f(alarmManager, "alarmManager");
        this.f14736a = context;
        this.f14737b = k1Var;
        this.f14738c = dVar;
        this.f14739d = eVar;
        this.f14740e = alarmManager;
        this.f14741f = i5;
        this.f14742g = z4;
        this.f14743h = new ReentrantLock();
        this.f14746k = Xa.y0.b((Xa.w0) null, 1, (Object) null);
        this.f14748m = new LinkedHashMap();
        u uVar = new u(this);
        this.f14745j = uVar;
        String str = context.getPackageName() + ".intent.BRAZE_SESSION_SHOULD_SEAL";
        this.f14744i = str;
        try {
            if (Build.VERSION.SDK_INT >= 33) {
                context.registerReceiver(uVar, new IntentFilter(str), 2);
            } else {
                context.registerReceiver(uVar, new IntentFilter(str));
            }
        } catch (Exception e5) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.E, (Throwable) e5, false, new Ka.a() { // from class: M2.H3
                public final Object invoke() {
                    return com.braze.managers.w.a(this.f2862a);
                }
            }, 4, (Object) null);
            this.f14745j = null;
        }
    }

    public static final String a(w wVar) {
        return "Failed to register dynamic receiver for " + wVar.f14744i;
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

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void c(final String str) throws NoWhenBranchMatchedException {
        if (str != null) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.V, (Throwable) null, false, new Ka.a() { // from class: M2.E3
                public final Object invoke() {
                    return com.braze.managers.w.d(str);
                }
            }, 6, (Object) null);
            a(str, true);
        } else {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.V, (Throwable) null, false, new Ka.a() { // from class: M2.F3
                public final Object invoke() {
                    return com.braze.managers.w.a();
                }
            }, 6, (Object) null);
            a("$/! global session context sentinel", true);
        }
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.V, (Throwable) null, false, new Ka.a() { // from class: M2.G3
            public final Object invoke() {
                return com.braze.managers.w.c(this.f2861a);
            }
        }, 6, (Object) null);
    }

    public final boolean g() {
        ReentrantLock reentrantLock = this.f14743h;
        reentrantLock.lock();
        try {
            j();
            final com.braze.models.n nVar = this.f14747l;
            boolean z4 = true;
            if (nVar == null || nVar.f14837d) {
                i();
                if (nVar != null && nVar.f14837d) {
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: M2.C3
                        public final Object invoke() {
                            return com.braze.managers.w.a(nVar);
                        }
                    }, 7, (Object) null);
                    this.f14737b.a(nVar.f14834a.f14839b);
                }
            } else if (nVar.f14836c != null) {
                nVar.f14836c = null;
            } else {
                z4 = false;
            }
            return z4;
        } finally {
            reentrantLock.unlock();
        }
    }

    public final com.braze.models.q h() {
        ReentrantLock reentrantLock = this.f14743h;
        reentrantLock.lock();
        try {
            j();
            com.braze.models.n nVar = this.f14747l;
            return nVar != null ? nVar.f14834a : null;
        } finally {
            reentrantLock.unlock();
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void i() throws NoWhenBranchMatchedException {
        final com.braze.models.n nVar = new com.braze.models.n();
        this.f14747l = nVar;
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.I, (Throwable) null, false, new Ka.a() { // from class: M2.D3
            public final Object invoke() {
                return com.braze.managers.w.b(nVar);
            }
        }, 6, (Object) null);
        this.f14738c.b(new com.braze.events.internal.y(nVar), com.braze.events.internal.y.class);
        ((com.braze.events.d) this.f14739d).b(new SessionStateChangedEvent(nVar.f14834a.f14839b, SessionStateChangedEvent.ChangeType.SESSION_STARTED), SessionStateChangedEvent.class);
    }

    /* JADX WARN: Code duplicated, block: B:27:0x009a A[Catch: all -> 0x0033, TryCatch #0 {all -> 0x0033, blocks: (B:3:0x0007, B:5:0x000c, B:7:0x0023, B:11:0x0037, B:12:0x0039, B:14:0x003d, B:16:0x0050, B:18:0x0054, B:20:0x006b, B:25:0x0083, B:27:0x009a, B:29:0x009e, B:23:0x0079, B:30:0x00a7), top: B:35:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:28:0x009d  */
    public final void j() {
        com.braze.models.n nVar;
        com.braze.models.q qVar;
        ReentrantLock reentrantLock = this.f14743h;
        reentrantLock.lock();
        try {
            if (this.f14747l == null) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: M2.L3
                    public final Object invoke() {
                        return com.braze.managers.w.k();
                    }
                }, 7, (Object) null);
                com.braze.models.p pVarC = this.f14737b.c();
                this.f14747l = pVarC != null ? new com.braze.models.n(pVarC.f14834a, pVarC.f14835b, pVarC.e(), pVarC.f14837d) : null;
            }
            final com.braze.models.n nVar2 = this.f14747l;
            if (nVar2 != null) {
                BrazeLogger brazeLogger = BrazeLogger.INSTANCE;
                BrazeLogger.brazelog$default(brazeLogger, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: M2.q3
                    public final Object invoke() {
                        return com.braze.managers.w.c(nVar2);
                    }
                }, 7, (Object) null);
                Double d5 = nVar2.f14836c;
                if (d5 != null && !nVar2.f14837d) {
                    double d6 = nVar2.f14835b;
                    double dDoubleValue = d5.doubleValue();
                    int i5 = this.f14741f;
                    boolean z4 = this.f14742g;
                    long jNowInMilliseconds = DateTimeUtils.nowInMilliseconds();
                    TimeUnit timeUnit = TimeUnit.SECONDS;
                    long millis = timeUnit.toMillis(i5);
                    if (z4) {
                        if (timeUnit.toMillis((long) d6) + millis + f14735p <= jNowInMilliseconds) {
                            BrazeLogger.brazelog$default(brazeLogger, (Object) this, BrazeLogger.Priority.I, (Throwable) null, false, new Ka.a() { // from class: M2.r3
                                public final Object invoke() {
                                    return com.braze.managers.w.d(nVar2);
                                }
                            }, 6, (Object) null);
                            l();
                            k1 k1Var = this.f14737b;
                            nVar = this.f14747l;
                            if (nVar != null) {
                                qVar = nVar.f14834a;
                            } else {
                                qVar = null;
                            }
                            k1Var.a(String.valueOf(qVar));
                            this.f14747l = null;
                        }
                    } else if (timeUnit.toMillis((long) dDoubleValue) + millis <= jNowInMilliseconds) {
                        BrazeLogger.brazelog$default(brazeLogger, (Object) this, BrazeLogger.Priority.I, (Throwable) null, false, new Ka.a() { // from class: M2.r3
                            public final Object invoke() {
                                return com.braze.managers.w.d(nVar2);
                            }
                        }, 6, (Object) null);
                        l();
                        k1 k1Var2 = this.f14737b;
                        nVar = this.f14747l;
                        if (nVar != null) {
                            qVar = nVar.f14834a;
                        } else {
                            qVar = null;
                        }
                        k1Var2.a(String.valueOf(qVar));
                        this.f14747l = null;
                    }
                }
                G g5 = G.a;
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    public final void l() {
        final com.braze.models.n nVar = this.f14747l;
        if (nVar != null) {
            ReentrantLock reentrantLock = this.f14743h;
            reentrantLock.lock();
            try {
                nVar.f14837d = true;
                nVar.f14836c = Double.valueOf(DateTimeUtils.nowInSecondsPrecise());
                this.f14737b.a(nVar);
                this.f14738c.b(new com.braze.events.internal.z(nVar), com.braze.events.internal.z.class);
                ((com.braze.events.d) this.f14739d).b(new SessionStateChangedEvent(nVar.f14834a.f14839b, SessionStateChangedEvent.ChangeType.SESSION_ENDED), SessionStateChangedEvent.class);
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.V, (Throwable) null, false, new Ka.a() { // from class: M2.w3
                    public final Object invoke() {
                        return com.braze.managers.w.e(nVar);
                    }
                }, 6, (Object) null);
                G g5 = G.a;
            } finally {
                reentrantLock.unlock();
            }
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void m() throws NoWhenBranchMatchedException {
        try {
            u uVar = this.f14745j;
            if (uVar != null) {
                this.f14736a.unregisterReceiver(uVar);
            }
        } catch (Exception e5) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.E, (Throwable) e5, false, new Ka.a() { // from class: M2.t3
                public final Object invoke() {
                    return com.braze.managers.w.n();
                }
            }, 4, (Object) null);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void o() throws NoWhenBranchMatchedException {
        com.braze.models.n nVar;
        ReentrantLock reentrantLock = this.f14743h;
        reentrantLock.lock();
        try {
            if (g() && (nVar = this.f14747l) != null) {
                this.f14737b.a(nVar);
            }
            Xa.w0.a.a(this.f14746k, (CancellationException) null, 1, (Object) null);
            b();
            this.f14738c.b(com.braze.events.internal.a0.f14445a, com.braze.events.internal.a0.class);
            G g5 = G.a;
            reentrantLock.unlock();
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.V, (Throwable) null, false, new Ka.a() { // from class: M2.s3
                public final Object invoke() {
                    return com.braze.managers.w.d(this.f2993a);
                }
            }, 6, (Object) null);
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void p() throws NoWhenBranchMatchedException {
        ReentrantLock reentrantLock = this.f14743h;
        reentrantLock.lock();
        try {
            g();
            final com.braze.models.n nVar = this.f14747l;
            if (nVar != null) {
                nVar.f14836c = Double.valueOf(DateTimeUtils.nowInSecondsPrecise());
                this.f14737b.a(nVar);
                Xa.w0.a.a(this.f14746k, (CancellationException) null, 1, (Object) null);
                this.f14746k = Xa.g.d(BrazeCoroutineScope.INSTANCE, (Ca.i) null, (L) null, new v(this, null), 3, (Object) null);
                e();
                this.f14738c.b(com.braze.events.internal.b0.f14446a, com.braze.events.internal.b0.class);
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: M2.u3
                    public final Object invoke() {
                        return com.braze.managers.w.f(nVar);
                    }
                }, 7, (Object) null);
                G g5 = G.a;
            }
            reentrantLock.unlock();
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.V, (Throwable) null, false, new Ka.a() { // from class: M2.v3
                public final Object invoke() {
                    return com.braze.managers.w.e(this.f3003a);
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

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void a(final String str) throws NoWhenBranchMatchedException {
        kotlin.jvm.internal.t.f(str, "sessionContextId");
        BrazeLogger brazeLogger = BrazeLogger.INSTANCE;
        BrazeLogger.Priority priority = BrazeLogger.Priority.V;
        BrazeLogger.brazelog$default(brazeLogger, (Object) this, priority, (Throwable) null, false, new Ka.a() { // from class: M2.p3
            public final Object invoke() {
                return com.braze.managers.w.b(str);
            }
        }, 6, (Object) null);
        a(str, false);
        BrazeLogger.brazelog$default(brazeLogger, (Object) this, priority, (Throwable) null, false, new Ka.a() { // from class: M2.A3
            public final Object invoke() {
                return com.braze.managers.w.b(this.f2847a);
            }
        }, 6, (Object) null);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void e() throws NoWhenBranchMatchedException {
        com.braze.models.n nVar = this.f14747l;
        if (nVar != null) {
            int i5 = this.f14741f;
            boolean z4 = this.f14742g;
            kotlin.jvm.internal.t.f(nVar, "mutableSession");
            TimeUnit timeUnit = TimeUnit.SECONDS;
            long millis = timeUnit.toMillis(i5);
            if (z4) {
                millis = Math.max(f14735p, (timeUnit.toMillis((long) nVar.f14835b) + millis) - DateTimeUtils.nowInMilliseconds());
            }
            final long j5 = millis;
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: M2.x3
                public final Object invoke() {
                    return com.braze.managers.w.a(j5);
                }
            }, 7, (Object) null);
            try {
                Intent intent = new Intent(this.f14744i);
                intent.putExtra("session_id", nVar.toString());
                this.f14740e.set(1, DateTimeUtils.nowInMilliseconds() + j5, PendingIntent.getBroadcast(this.f14736a, 0, intent, IntentUtils.getImmutablePendingIntentFlags() | 1073741824));
            } catch (Exception e5) {
                BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.E, (Throwable) e5, false, new Ka.a() { // from class: M2.y3
                    public final Object invoke() {
                        return com.braze.managers.w.f();
                    }
                }, 4, (Object) null);
            }
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final void b() throws NoWhenBranchMatchedException {
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, (BrazeLogger.Priority) null, (Throwable) null, false, new Ka.a() { // from class: M2.z3
            public final Object invoke() {
                return com.braze.managers.w.c();
            }
        }, 7, (Object) null);
        try {
            Intent intent = new Intent(this.f14744i);
            intent.putExtra("session_id", String.valueOf(this.f14747l));
            this.f14740e.cancel(PendingIntent.getBroadcast(this.f14736a, 0, intent, IntentUtils.getImmutablePendingIntentFlags() | 1073741824));
        } catch (Exception e5) {
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.E, (Throwable) e5, false, new Ka.a() { // from class: M2.B3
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

    public final void a(String str, boolean z4) {
        kotlin.jvm.internal.t.f(str, "sessionContextId");
        ReentrantLock reentrantLock = this.f14743h;
        reentrantLock.lock();
        int i5 = z4 ? 1 : -1;
        try {
            Object obj = this.f14748m.get(str);
            if (obj == null) {
                obj = 0;
            }
            this.f14748m.put(str, Integer.valueOf(((Number) obj).intValue() + i5));
            final int iV0 = kotlin.collections.q.V0(this.f14748m.values());
            BrazeLogger brazeLogger = BrazeLogger.INSTANCE;
            BrazeLogger.Priority priority = BrazeLogger.Priority.V;
            BrazeLogger.brazelog$default(brazeLogger, (Object) this, priority, (Throwable) null, false, new Ka.a() { // from class: M2.I3
                public final Object invoke() {
                    return com.braze.managers.w.a(iV0, this);
                }
            }, 6, (Object) null);
            if (iV0 > 0) {
                BrazeLogger.brazelog$default(brazeLogger, (Object) this, priority, (Throwable) null, false, new Ka.a() { // from class: M2.J3
                    public final Object invoke() {
                        return com.braze.managers.w.q();
                    }
                }, 6, (Object) null);
                o();
            } else {
                BrazeLogger.brazelog$default(brazeLogger, (Object) this, priority, (Throwable) null, false, new Ka.a() { // from class: M2.K3
                    public final Object invoke() {
                        return com.braze.managers.w.r();
                    }
                }, 6, (Object) null);
                p();
            }
            G g5 = G.a;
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

    public static final String a(int i5, w wVar) {
        return "Session context identifier map updated. sum: " + i5 + " map: " + wVar.f14748m;
    }

    public static final String a(com.braze.models.n nVar) {
        return "Clearing completely dispatched sealed session " + nVar.f();
    }

    public static final String a(long j5) {
        return "Creating a session seal alarm with a delay of " + j5 + " ms";
    }
}
